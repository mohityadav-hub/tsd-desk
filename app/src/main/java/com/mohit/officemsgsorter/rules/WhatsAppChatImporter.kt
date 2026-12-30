package com.mohit.officemsgsorter.rules

import android.content.Context
import android.net.Uri
import android.util.Log
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.MessageDao
import com.mohit.officemsgsorter.storage.toSavedEntity
import com.mohit.officemsgsorter.storage.upsertSmart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.zip.ZipInputStream

object WhatsAppChatImporter {
    private const val TAG = "TSDDesk"
    private const val MAX_CHAT_CHARS = 20_000_000
    private const val MAX_ZIP_ENTRY_BYTES = 25L * 1024L * 1024L
    private const val MAX_ZIP_TOTAL_BYTES = 60L * 1024L * 1024L
    private const val MAX_HEADER_SCAN_LINES = 200
    private const val SENDER_COLON_LIMIT = 120

    private val lineHeaderDash = Regex(
        "^(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\s*-\\s*(.*)$",
        RegexOption.IGNORE_CASE
    )
    private val lineHeaderBracket = Regex(
        "^\\[(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\]\\s*(.*)$",
        RegexOption.IGNORE_CASE
    )
    private val dayFirstDateFormats = listOf("dd/MM/yy", "dd/MM/yyyy")
    private val monthFirstDateFormats = listOf("MM/dd/yy", "MM/dd/yyyy")
    private val timeFormats = listOf("hh:mm a", "hh:mm:ss a", "HH:mm", "HH:mm:ss")

    private class ImportAccumulator {
        var totalParsed = 0
        var matched = 0
        var inserted = 0
        var skippedDuplicate = 0
        var skippedOld = 0

        fun toSummary() = ImportSummary(totalParsed, matched, inserted, skippedDuplicate, skippedOld)
    }

    /** Bounded whole-text read for callers that still need the full chat string. */
    fun readChatTextFromUri(context: Context, uri: Uri): String {
        return openChatStream(context, uri)?.use { readBoundedText(it) }.orEmpty()
    }

    private fun stripInvisiblePrefix(line: String): String =
        line.trimStart('\uFEFF', '\u200E', '\u200F')

    /**
     * Streaming alternative to [readChatTextFromUri] + [importChatText]: reads ZIP/text
     * once (using a temp file for ZIPs) and imports entries line-by-line.
     */
    suspend fun importChatFromUri(
        context: Context,
        uri: Uri,
        groupTitle: String,
        sinceMillis: Long,
        dao: MessageDao
    ): ImportSummary = withContext(Dispatchers.IO) {
        val tempFile = java.io.File.createTempFile("tsd_chat_import_", ".txt", context.cacheDir)
        try {
            val copied = openChatStream(context, uri)?.use { input ->
                tempFile.outputStream().use { out ->
                    val buf = ByteArray(8192)
                    var total = 0L
                    while (total < MAX_ZIP_ENTRY_BYTES) {
                        val n = input.read(buf, 0, minOf(buf.size.toLong(), MAX_ZIP_ENTRY_BYTES - total).toInt())
                        if (n < 0) break
                        out.write(buf, 0, n)
                        total += n
                    }
                }
                true
            } ?: false
            if (!copied) return@withContext ImportSummary(0, 0, 0, 0, 0)
            val monthFirst = tempFile.bufferedReader(Charsets.UTF_8).use { detectMonthFirst(it.lineSequence()) }
            tempFile.bufferedReader(Charsets.UTF_8).use { reader ->
                importLines(context, reader.lineSequence(), monthFirst, groupTitle, sinceMillis, dao)
            }
        } finally {
            runCatching { tempFile.delete() }
        }
    }

    suspend fun importChatText(
        context: Context,
        rawChat: String,
        groupTitle: String,
        sinceMillis: Long,
        dao: MessageDao
    ): ImportSummary = withContext(Dispatchers.IO) {
        val monthFirst = detectMonthFirst(rawChat.lineSequence())
        importLines(context, rawChat.lineSequence(), monthFirst, groupTitle, sinceMillis, dao)
    }

    private suspend fun importLines(
        context: Context,
        lines: Sequence<String>,
        monthFirst: Boolean,
        groupTitle: String,
        sinceMillis: Long,
        dao: MessageDao
    ): ImportSummary {
        val counts = ImportAccumulator()
        var currentTs: Long? = null
        var lastValidTs: Long? = null
        val currentLines = mutableListOf<String>()
        val pendingSkipped = mutableListOf<SkippedMessage>()

        suspend fun flush() {
            val ts = currentTs ?: return
            val joined = currentLines.joinToString("\n").trim()
            if (joined.isNotBlank()) {
                counts.totalParsed++
                if (sinceMillis > 0L && ts < sinceMillis) {
                    counts.skippedOld++
                } else {
                    val classifications = MessageClassifier.classifyAll(groupTitle, joined)
                    if (classifications.isNotEmpty()) {
                        counts.matched++
                        for (result in classifications) {
                            val entity = result.toSavedEntity(groupTitle, joined, ts)
                            val id = upsertSmart(dao, entity)
                            if (id > 0L) counts.inserted++ else counts.skippedDuplicate++
                        }
                    } else if (pendingSkipped.size < 400) {
                        pendingSkipped.add(SkippedMessage(joined, ts))
                    }
                }
            }
            currentTs = null
            currentLines.clear()
        }

        for (rawLine in lines) {
            val cleanedLine = stripInvisiblePrefix(rawLine)
            val match = lineHeaderDash.matchEntire(cleanedLine) ?: lineHeaderBracket.matchEntire(cleanedLine)
            if (match != null) {
                flush()
                val parsedTs = parseExportTimestamp(match.groupValues[1], match.groupValues[2], monthFirst)
                // Never stamp unparseable headers with System.currentTimeMillis(); carry
                // forward the last valid timestamp, or skip until a valid header appears.
                val effectiveTs = parsedTs ?: lastValidTs
                if (effectiveTs != null) {
                    if (parsedTs != null) lastValidTs = parsedTs
                    currentTs = effectiveTs
                    val content = match.groupValues[3]
                    val colonIdx = content.indexOf(": ")
                    // A wider limit tolerates long WhatsApp display names while keeping
                    // the ": " message-body heuristic.
                    val body = if (colonIdx in 1..SENDER_COLON_LIMIT) content.substring(colonIdx + 2) else content
                    currentLines.add(body)
                }
            } else if (currentTs != null) {
                currentLines.add(rawLine)
            }
        }
        flush()
        if (pendingSkipped.isNotEmpty()) {
            AppPrefs.recordSkippedMessagesBatch(context, pendingSkipped)
        }
        return counts.toSummary()
    }

    /**
     * Detects dd/MM vs MM/dd from unambiguous dates in the leading headers.
     * Ambiguous dates default to dd/MM (Indian Android WhatsApp exports use dd/MM
     * together with 12-hour am/pm time).
     */
    private fun detectMonthFirst(lines: Sequence<String>): Boolean {
        var monthVotes = 0
        var dayVotes = 0
        var seen = 0
        for (rawLine in lines) {
            val line = stripInvisiblePrefix(rawLine)
            val m = lineHeaderDash.matchEntire(line) ?: lineHeaderBracket.matchEntire(line) ?: continue
            if (seen++ >= MAX_HEADER_SCAN_LINES) break
            val parts = m.groupValues[1].split('/').mapNotNull { it.toIntOrNull() }
            if (parts.size >= 2) {
                if (parts[0] > 12 && parts[1] <= 12) dayVotes++
                else if (parts[1] > 12 && parts[0] <= 12) monthVotes++
            }
            if (monthVotes + dayVotes >= 8) break
        }
        return monthVotes > dayVotes
    }

    private fun parseExportTimestamp(datePart: String, timePart: String, monthFirstDefault: Boolean): Long? {
        val cleanTime = Regex("\\s+").replace(
            timePart.replace('\u202F', ' ').replace('\u00A0', ' '),
            " "
        ).trim().uppercase(Locale.US)
        val parts = datePart.split('/').mapNotNull { it.toIntOrNull() }
        val monthFirst = if (parts.size >= 2) {
            when {
                parts[0] > 12 && parts[1] <= 12 -> false
                parts[1] > 12 && parts[0] <= 12 -> true
                else -> monthFirstDefault
            }
        } else {
            monthFirstDefault
        }
        val combined = "$datePart $cleanTime"
        val dateFormats = if (monthFirst) monthFirstDateFormats else dayFirstDateFormats
        for (df in dateFormats) {
            for (tf in timeFormats) {
                val parsed = runCatching {
                    SimpleDateFormat("$df $tf", Locale.US).apply { isLenient = false }.parse(combined)
                }.getOrNull()
                if (parsed != null) return parsed.time
            }
        }
        return null
    }

    private fun readBoundedText(stream: InputStream): String {
        val sb = StringBuilder()
        val buf = CharArray(8192)
        stream.bufferedReader(Charsets.UTF_8).use { reader ->
            var total = 0
            while (total < MAX_CHAT_CHARS) {
                val n = reader.read(buf, 0, minOf(buf.size, MAX_CHAT_CHARS - total))
                if (n < 0) break
                sb.append(buf, 0, n)
                total += n
            }
        }
        return sb.toString()
    }

    /**
     * Opens the chat input stream. For ZIP archives, chooses the main `_chat.txt` entry
     * when present, else the largest `.txt` entry, skipping entries over the uncompressed
     * size cap and bounding total inflated bytes (zip-bomb protection).
     */
    private fun openChatStream(context: Context, uri: Uri): InputStream? {
        val resolver = context.contentResolver
        val mime = resolver.getType(uri).orEmpty().lowercase(Locale.ROOT)
        val pathHint = uri.lastPathSegment.orEmpty().lowercase(Locale.ROOT)
        val isZip = mime.contains("zip") || pathHint.endsWith(".zip")
        val raw = resolver.openInputStream(uri) ?: return null
        if (!isZip) return raw
        return runCatching {
            val scan = ZipInputStream(raw)
            var bestName: String? = null
            var bestScore = Long.MIN_VALUE
            var totalDrained = 0L
            val drainBuf = ByteArray(8192)
            var entry = scan.nextEntry
            while (entry != null) {
                val entryName = entry.name
                val declared = entry.size
                val isTxt = !entry.isDirectory && entryName.endsWith(".txt", ignoreCase = true)
                // Bounded drain while advancing the ZIP central directory: cap both a
                // single entry and total inflated bytes to defend against zip bombs.
                var drained = 0L
                while (drained < MAX_ZIP_ENTRY_BYTES && totalDrained + drained < MAX_ZIP_TOTAL_BYTES) {
                    val n = scan.read(
                        drainBuf,
                        0,
                        minOf(drainBuf.size, (MAX_ZIP_ENTRY_BYTES - drained).toInt())
                    )
                    if (n < 0) break
                    drained += n
                }
                totalDrained += drained
                val effectiveSize = if (declared > 0L) declared else drained
                if (isTxt && effectiveSize <= MAX_ZIP_ENTRY_BYTES && totalDrained <= MAX_ZIP_TOTAL_BYTES) {
                    val name = entryName.lowercase(Locale.ROOT)
                    val score = when {
                        name.endsWith("_chat.txt") -> 1_000_000_000L + effectiveSize
                        name.contains("chat") -> 100_000_000L + effectiveSize
                        else -> effectiveSize
                    }
                    if (score > bestScore) {
                        bestScore = score
                        bestName = entryName
                    }
                }
                if (totalDrained >= MAX_ZIP_TOTAL_BYTES) break
                entry = scan.nextEntry
            }
            scan.close()
            val target = bestName ?: return@runCatching null

            val reopened = ZipInputStream(resolver.openInputStream(uri) ?: return@runCatching null)
            var candidate = reopened.nextEntry
            while (candidate != null) {
                if (candidate.name == target) return@runCatching reopened
                candidate = reopened.nextEntry
            }
            reopened.close()
            null
        }.getOrElse { err ->
            Log.w(TAG, "Failed to open chat ZIP for $uri: ${err.message}")
            raw.close()
            null
        }
    }
}
