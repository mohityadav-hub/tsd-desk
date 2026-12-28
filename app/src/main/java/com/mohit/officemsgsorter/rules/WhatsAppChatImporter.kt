package com.mohit.officemsgsorter.rules

import android.content.Context
import android.net.Uri
import com.mohit.officemsgsorter.storage.MessageDao
import com.mohit.officemsgsorter.storage.toSavedEntity
import com.mohit.officemsgsorter.storage.upsertSmart
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.zip.ZipInputStream

object WhatsAppChatImporter {
    private val lineHeaderDash = Regex(
        "^(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\s*-\\s*(.*)$",
        RegexOption.IGNORE_CASE
    )
    private val lineHeaderBracket = Regex(
        "^\\[(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\]\\s*(.*)$",
        RegexOption.IGNORE_CASE
    )
    private val dateFormats = listOf(
        "dd/MM/yy hh:mm a",
        "dd/MM/yyyy hh:mm a",
        "dd/MM/yy hh:mm:ss a",
        "dd/MM/yyyy hh:mm:ss a",
        "dd/MM/yy HH:mm",
        "dd/MM/yyyy HH:mm",
        "dd/MM/yy HH:mm:ss",
        "dd/MM/yyyy HH:mm:ss"
    )

    fun readChatTextFromUri(context: Context, uri: Uri): String {
        val resolver = context.contentResolver
        val mime = resolver.getType(uri).orEmpty().lowercase(Locale.ROOT)
        val pathHint = uri.lastPathSegment.orEmpty().lowercase(Locale.ROOT)
        val isZip = mime.contains("zip") || pathHint.endsWith(".zip")

        if (isZip) {
            resolver.openInputStream(uri)?.use { rawStream ->
                ZipInputStream(rawStream).use { zis ->
                    var entry = zis.nextEntry
                    while (entry != null) {
                        if (!entry.isDirectory && entry.name.endsWith(".txt", ignoreCase = true)) {
                            return zis.bufferedReader(Charsets.UTF_8).readText()
                        }
                        entry = zis.nextEntry
                    }
                }
            }
            return ""
        }
        return resolver.openInputStream(uri)?.use { stream ->
            stream.bufferedReader(Charsets.UTF_8).readText()
        }.orEmpty()
    }

    suspend fun importChatText(
        rawChat: String,
        groupTitle: String,
        sinceMillis: Long,
        dao: MessageDao
    ): ImportSummary {
        val entries = mutableListOf<ParsedEntry>()
        var currentTs: Long? = null
        val currentLines = mutableListOf<String>()

        fun flush() {
            val ts = currentTs ?: return
            if (currentLines.isNotEmpty()) {
                val joined = currentLines.joinToString("\n").trim()
                if (joined.isNotBlank()) {
                    entries.add(ParsedEntry(ts, joined))
                }
            }
            currentTs = null
            currentLines.clear()
        }

        for (rawLine in rawChat.lineSequence()) {
            val match = lineHeaderDash.matchEntire(rawLine) ?: lineHeaderBracket.matchEntire(rawLine)
            if (match != null) {
                flush()
                val ts = parseExportTimestamp(match.groupValues[1], match.groupValues[2])
                val content = match.groupValues[3]
                val colonIdx = content.indexOf(": ")
                val body = if (colonIdx in 1..60) content.substring(colonIdx + 2) else content
                currentTs = ts ?: System.currentTimeMillis()
                currentLines.add(body)
            } else if (currentTs != null) {
                currentLines.add(rawLine)
            }
        }
        flush()

        var matched = 0
        var inserted = 0
        var skippedDuplicate = 0
        var skippedOld = 0

        for (entry in entries) {
            if (sinceMillis > 0L && entry.timestampMillis < sinceMillis) {
                skippedOld++
                continue
            }
            val classifications = MessageClassifier.classifyAll(groupTitle, entry.body)
            if (classifications.isEmpty()) continue
            matched++
            for (result in classifications) {
                val entity = result.toSavedEntity(groupTitle, entry.body, entry.timestampMillis)
                val id = upsertSmart(dao, entity)
                if (id > 0L) inserted++ else skippedDuplicate++
            }
        }

        return ImportSummary(
            totalParsed = entries.size,
            matched = matched,
            inserted = inserted,
            skippedDuplicate = skippedDuplicate,
            skippedOld = skippedOld
        )
    }

    private fun parseExportTimestamp(datePart: String, timePart: String): Long? {
        val cleanTime = Regex("\\s+").replace(
            timePart.replace('\u202F', ' ').replace('\u00A0', ' '),
            " "
        ).trim().uppercase(Locale.US)
        val combined = "$datePart $cleanTime"
        for (pattern in dateFormats) {
            val parsed = runCatching {
                SimpleDateFormat(pattern, Locale.US).apply { isLenient = false }.parse(combined)
            }.getOrNull()
            if (parsed != null) return parsed.time
        }
        return null
    }
}
