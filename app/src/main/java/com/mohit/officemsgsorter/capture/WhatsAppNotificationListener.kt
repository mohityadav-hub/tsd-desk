package com.mohit.officemsgsorter.capture

import android.app.Notification
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Icon
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import androidx.core.app.NotificationCompat
import com.mohit.officemsgsorter.helpers.CaptureStatusNotifier
import com.mohit.officemsgsorter.helpers.NotificationCenter
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.toSavedEntity
import com.mohit.officemsgsorter.storage.upsertSmart
import com.mohit.officemsgsorter.widget.DeskWidgetProvider
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class WhatsAppNotificationListener : NotificationListenerService() {
    private companion object {
        const val TAG = "TSDDesk"
        const val PREFS = "tsd_desk_prefs"
        const val KEY_PROCESSED_KEYS = "listener_processed_notif_keys"
        const val MAX_PROCESSED_KEYS = 200
        val processedLock = Any()
    }

    private val exceptionHandler = CoroutineExceptionHandler { _, t ->
        Log.w(TAG, "WhatsApp notification processing failed", t)
    }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO + exceptionHandler)
    @Volatile
    private var serviceConnectedTime = 0L

    override fun onListenerConnected() {
        serviceConnectedTime = System.currentTimeMillis()
        super.onListenerConnected()
        AppPrefs.syncClassifierKeyword(applicationContext)
        CaptureStatusNotifier.hide(applicationContext)
        // Replay active notifications from the last 6 hours; claimProcessedKey() prevents
        // duplicates while ensuring messages that arrived during brief OS restarts aren't lost.
        val replayCutoff = serviceConnectedTime - (6L * 60L * 60L * 1000L)
        runCatching {
            activeNotifications?.forEach { sbn ->
                if (sbn.postTime > 0L && sbn.postTime < replayCutoff) return@forEach
                processStatusBarNotification(sbn)
            }
        }.onFailure { Log.w(TAG, "Notification replay failed", it) }
    }

    private fun claimProcessedKey(sbn: StatusBarNotification): Boolean {
        val key = "${sbn.key}|${sbn.postTime}"
        if (key.length < 4) return true
        synchronized(processedLock) {
            val sp = applicationContext.getSharedPreferences(PREFS, MODE_PRIVATE)
            val current = LinkedHashSet(sp.getString(KEY_PROCESSED_KEYS, "")?.split('\n')?.filter { it.isNotBlank() } ?: emptyList())
            if (!current.add(key)) return false
            while (current.size > MAX_PROCESSED_KEYS) {
                current.remove(current.iterator().next())
            }
            sp.edit().putString(KEY_PROCESSED_KEYS, current.joinToString("\n")).apply()
            return true
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        sbn ?: return
        processStatusBarNotification(sbn)
    }

    private data class UriCandidate(
        val uri: Uri,
        val timestampMillis: Long,
        val hintText: String?
    )

    private fun processStatusBarNotification(sbn: StatusBarNotification) {
        val pkg = sbn.packageName
        if (pkg != "com.whatsapp" && pkg != "com.whatsapp.w4b") return
        val notification = sbn.notification ?: return
        if ((notification.flags and Notification.FLAG_GROUP_SUMMARY) != 0) return

        AppPrefs.syncClassifierKeyword(applicationContext)
        val extras = notification.extras ?: return

        val title = extras.getCharSequence(NotificationCompat.EXTRA_TITLE)?.toString()?.trim().orEmpty()
        val conversationTitle = extras.getCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE)?.toString()?.trim().orEmpty()
        // Strictly use the conversation/group title when present so a sender name inside an
        // unconnected group (e.g. "TSD Ravi" inside "Family Group") never falsely matches.
        val groupTitle = if (conversationTitle.isNotEmpty()) conversationTitle else title

        if (!MessageClassifier.matchesTargetGroup(groupTitle)) return
        if (!claimProcessedKey(sbn)) return

        val messageEntries = extractMessageEntries(extras, sbn.postTime)
        val photoBitmaps = extractPhotoBitmaps(extras, sbn.postTime)
        val photoUris = extractImageUriCandidates(extras, sbn.postTime)
        val pdfCandidates = extractPdfCandidates(extras, sbn.postTime)

        if (messageEntries.isEmpty() && photoBitmaps.isEmpty() && photoUris.isEmpty() && pdfCandidates.isEmpty()) return

        scope.launch {
            runCatching {
                val dao = AppDatabase.get(applicationContext).messageDao()
                var anyInserted = false
                var anyPdfInserted = false
                var ingestedPhotoCount = 0
                var ingestedPdfCount = 0
                val matchedBellTexts = mutableListOf<String>()
                var bellRecorded = false
                var sawPhotoHint = false
                var sawDocHint = false
                var needsPdfRetry = false
                var captionHint: String? = null
                val expectedPdfNames = linkedSetOf<String>()

                // Record the in-app bell once with only matched messages & actually-ingested media.
                fun recordBellOnce() {
                    if (bellRecorded) return
                    bellRecorded = true
                    runCatching {
                        NotificationCenter.recordWhatsApp(
                            context = applicationContext,
                            group = groupTitle,
                            messages = matchedBellTexts.ifEmpty { emptyList() },
                            photoCount = ingestedPhotoCount,
                            pdfCount = ingestedPdfCount,
                            postTime = sbn.postTime
                        )
                    }.onFailure { Log.w(TAG, "Bell recording failed", it) }
                }

                for (cand in pdfCandidates) {
                    extractPdfFilenames(cand.hintText).forEach { expectedPdfNames.add(it) }
                    extractPdfFilenames(cand.uri.lastPathSegment).forEach { expectedPdfNames.add(it) }
                }

                for ((text, ts) in messageEntries) {
                    extractPdfFilenames(text).forEach { expectedPdfNames.add(it) }
                    val isPhotoPlaceholder = looksLikePhotoPlaceholder(text)
                    val isDocPlaceholder = looksLikeDocumentPlaceholder(text)
                    if (isPhotoPlaceholder || isDocPlaceholder) {
                        if (isPhotoPlaceholder) sawPhotoHint = true
                        if (isDocPlaceholder) sawDocHint = true
                        val cleaned = cleanPlaceholderHint(text)
                        if (!cleaned.isNullOrBlank()) captionHint = cleaned
                        continue
                    }
                    // Preserve any short non-placeholder caption alongside media notifications
                    if (captionHint == null && text.length in 6..240) {
                        captionHint = text
                    }
                    val results = MessageClassifier.classifyAll(groupTitle, text)
                    if (results.isEmpty()) {
                        // Strict rule: unmatched messages go ONLY to the Teaching Inbox, never a tab.
                        AppPrefs.recordSkippedMessage(applicationContext, text, ts)
                    }
                    for (res in results) {
                        val entity = res.toSavedEntity(groupTitle, text, ts)
                        val rowId = upsertSmart(dao, entity)
                        if (rowId > 0L) {
                            anyInserted = true
                            if (matchedBellTexts.none { it == text }) matchedBellTexts.add(text)
                            recordBellOnce()
                            DeskAlertNotifier.notifyCapturedMessage(
                                context = applicationContext,
                                result = res,
                                contentHash = entity.contentHash,
                                rawBody = text,
                                rowId = rowId
                            )
                        }
                    }
                }

                // 1. Direct Image URIs inside EXTRA_MESSAGES (100% isolated to this connected chat!)
                for (cand in photoUris) {
                    val summary = AutoDocumentIngestor.ingestImageUri(
                        context = applicationContext,
                        uri = cand.uri,
                        groupTitle = groupTitle,
                        sourceTag = "WA_PHOTO",
                        timestampMillis = cand.timestampMillis,
                        hintText = cand.hintText ?: captionHint
                    )
                    if (summary != null && summary.inserted > 0) {
                        anyInserted = true
                        ingestedPhotoCount += summary.inserted
                        recordBellOnce()
                    }
                }

                // 2. Direct Bitmaps (EXTRA_PICTURE; skip when full-res URIs already ingested to avoid double OCR)
                if (photoUris.isEmpty() && photoBitmaps.isNotEmpty()) {
                    for ((bitmap, ts) in photoBitmaps) {
                        val summary = AutoDocumentIngestor.ingestBitmap(
                            context = applicationContext,
                            bitmap = bitmap,
                            groupTitle = groupTitle,
                            sourceTag = "WA_PHOTO",
                            timestampMillis = ts,
                            hintText = captionHint
                        )
                        if (summary.inserted > 0) {
                            anyInserted = true
                            ingestedPhotoCount += summary.inserted
                            recordBellOnce()
                        }
                    }
                } else if (photoUris.isEmpty() && sawPhotoHint && !sawDocHint) {
                    val largeIcon = extractLargeIconBitmap(extras)
                    if (largeIcon != null && largeIcon.width >= 220 && largeIcon.height >= 220) {
                        val summary = AutoDocumentIngestor.ingestBitmap(
                            context = applicationContext,
                            bitmap = largeIcon,
                            groupTitle = groupTitle,
                            sourceTag = "WA_PHOTO",
                            timestampMillis = sbn.postTime,
                            hintText = captionHint
                        )
                        if (summary.inserted > 0) {
                            anyInserted = true
                            ingestedPhotoCount += summary.inserted
                            recordBellOnce()
                        }
                    }
                }

                // 3. Direct PDF URIs inside EXTRA_MESSAGES (100% isolated to this connected chat!)
                for (cand in pdfCandidates) {
                    val summary = AutoDocumentIngestor.ingestPdfUri(
                        context = applicationContext,
                        uri = cand.uri,
                        groupTitle = groupTitle,
                        sourceTag = "WA_PDF",
                        timestampMillis = cand.timestampMillis,
                        hintText = cand.hintText ?: captionHint
                    )
                    if (summary == null || summary.ocrFailed) {
                        needsPdfRetry = true
                    } else if (summary.inserted > 0) {
                        anyInserted = true
                        anyPdfInserted = true
                        ingestedPdfCount += summary.inserted
                        recordBellOnce()
                    }
                }

                if (anyInserted) {
                    DeskWidgetProvider.requestUpdate(applicationContext)
                }

                // 4. NEVER sweep shared WhatsApp Images/Documents folders automatically!
                // ONLY retry exact PDF filename lookup when the connected chat's own notification
                // explicitly named a .pdf file that wasn't readable directly from the notification URI.
                if (expectedPdfNames.isNotEmpty() && ((sawDocHint && !anyPdfInserted) || needsPdfRetry)) {
                    runExactPdfRetry(expectedPdfNames, groupTitle, sbn.postTime)
                }
            }.onFailure { Log.w(TAG, "Notification ingestion failed", it) }
        }
    }

    private suspend fun runExactPdfRetry(
        expectedPdfNames: Set<String>,
        groupTitle: String,
        notificationPostTime: Long
    ) {
        val anchorTime = if (notificationPostTime > 0L) notificationPostTime else System.currentTimeMillis()
        val delaysMs = listOf(0L, 4_000L, 12_000L, 25_000L)
        for (wait in delaysMs) {
            if (wait > 0L) delay(wait)
            val scan = runCatching {
                AutoMediaScanner.scanExactPdfsByName(
                    context = applicationContext,
                    expectedFilenames = expectedPdfNames,
                    groupTitle = groupTitle,
                    windowStartMillis = anchorTime
                )
            }
                .onFailure { Log.w("TSDDesk", "Exact PDF retry failed: ${it.message}") }
                .getOrNull() ?: continue
            if (scan.inserted > 0) {
                runCatching {
                    NotificationCenter.recordWhatsApp(
                        context = applicationContext,
                        group = groupTitle,
                        messages = emptyList(),
                        photoCount = 0,
                        pdfCount = scan.inserted,
                        postTime = anchorTime
                    )
                }.onFailure { Log.w(TAG, "Retry PDF bell recording failed", it) }
                DeskWidgetProvider.requestUpdate(applicationContext)
                break
            }
        }
    }

    private fun extractPdfFilenames(text: String?): Set<String> {
        if (text.isNullOrBlank()) return emptySet()
        val regex = Regex("([^\\r\\n/\\\\:*?\"<>|]+?\\.pdf)\\b", RegexOption.IGNORE_CASE)
        return regex.findAll(text)
            .map { match ->
                match.groupValues[1]
                    .replace("📄", "")
                    .trim()
            }
            .filter { it.length >= 5 }
            .toSet()
    }

    private fun extractMessageEntries(extras: Bundle, fallbackTime: Long): List<Pair<String, Long>> {
        val out = mutableListOf<Pair<String, Long>>()
        val messagesArr = getExtraMessages(extras)

        if (messagesArr != null && messagesArr.isNotEmpty()) {
            for (obj in messagesArr) {
                val b = obj as? Bundle ?: continue
                val text = b.getCharSequence("text")?.toString()?.trim().orEmpty()
                val time = b.getLong("time", fallbackTime).let { if (it > 0L) it else fallbackTime }
                if (text.isNotEmpty()) out.add(text to time)
            }
            if (out.isNotEmpty()) return out
        }

        val textLines = extras.getCharSequenceArray(NotificationCompat.EXTRA_TEXT_LINES)
        if (textLines != null && textLines.isNotEmpty()) {
            for (line in textLines) {
                val t = line?.toString()?.trim().orEmpty()
                if (t.isNotEmpty()) out.add(t to fallbackTime)
            }
            if (out.isNotEmpty()) return out
        }

        val bigText = extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT)?.toString()?.trim().orEmpty()
        val text = extras.getCharSequence(NotificationCompat.EXTRA_TEXT)?.toString()?.trim().orEmpty()
        val best = bigText.ifEmpty { text }
        if (best.isNotEmpty()) out.add(best to fallbackTime)
        return out
    }

    private fun extractPhotoBitmaps(extras: Bundle, fallbackTime: Long): List<Pair<Bitmap, Long>> {
        val out = mutableListOf<Pair<Bitmap, Long>>()
        val pic = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            extras.getParcelable(NotificationCompat.EXTRA_PICTURE, Bitmap::class.java)
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelable(NotificationCompat.EXTRA_PICTURE)
        }
        if (pic != null && pic.width >= 200 && pic.height >= 200) {
            out.add(pic to fallbackTime)
        }
        return out
    }

    private fun extractImageUriCandidates(extras: Bundle, fallbackTime: Long): List<UriCandidate> {
        val out = mutableListOf<UriCandidate>()
        val messagesArr = getExtraMessages(extras) ?: return out
        for (obj in messagesArr) {
            val b = obj as? Bundle ?: continue
            val type = b.getString("type").orEmpty().lowercase(Locale.ROOT)
            val uri = getBundleUri(b) ?: continue
            val text = b.getCharSequence("text")?.toString()?.trim()
            val time = b.getLong("time", fallbackTime).let { if (it > 0L) it else fallbackTime }
            val uriLower = uri.toString().lowercase(Locale.ROOT)
            val isImage = type.startsWith("image/") ||
                uriLower.endsWith(".jpg") || uriLower.endsWith(".jpeg") ||
                uriLower.endsWith(".png") || uriLower.endsWith(".webp")
            if (isImage) {
                out.add(UriCandidate(uri, time, cleanPlaceholderHint(text)))
            }
        }
        return out
    }

    private fun extractPdfCandidates(extras: Bundle, fallbackTime: Long): List<UriCandidate> {
        val out = mutableListOf<UriCandidate>()
        val messagesArr = getExtraMessages(extras) ?: return out
        for (obj in messagesArr) {
            val b = obj as? Bundle ?: continue
            val type = b.getString("type").orEmpty().lowercase(Locale.ROOT)
            val uri = getBundleUri(b) ?: continue
            val text = b.getCharSequence("text")?.toString()?.trim()
            val time = b.getLong("time", fallbackTime).let { if (it > 0L) it else fallbackTime }
            val uriLower = uri.toString().lowercase(Locale.ROOT)
            val textLower = text.orEmpty().lowercase(Locale.ROOT)
            val isPdf = type.contains("pdf") ||
                type.contains("document") ||
                type.contains("octet-stream") ||
                uriLower.contains(".pdf") ||
                textLower.contains(".pdf")
            if (isPdf) {
                out.add(UriCandidate(uri, time, cleanPlaceholderHint(text)))
            }
        }
        return out
    }

    private fun getExtraMessages(extras: Bundle): Array<out Any>? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            extras.getParcelableArray(NotificationCompat.EXTRA_MESSAGES, Bundle::class.java)
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelableArray(NotificationCompat.EXTRA_MESSAGES)
        }
    }

    private fun getBundleUri(b: Bundle): Uri? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            b.getParcelable("uri", Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            b.getParcelable("uri")
        }
    }

    private fun extractLargeIconBitmap(extras: Bundle): Bitmap? {
        @Suppress("DEPRECATION")
        return when (val raw = extras.get(NotificationCompat.EXTRA_LARGE_ICON)) {
            is Bitmap -> raw
            is Icon -> (runCatching { raw.loadDrawable(applicationContext) }.getOrNull() as? BitmapDrawable)?.bitmap
            else -> null
        }
    }

    private fun looksLikePhotoPlaceholder(text: String): Boolean {
        val clean = text.trim()
        if (clean.length > 140) return false
        val lower = clean.lowercase(Locale.ROOT)
        return clean.contains("📷") ||
            lower.contains("sent a photo") ||
            lower == "photo" ||
            lower.endsWith(" photo") ||
            lower == "image"
    }

    private fun looksLikeDocumentPlaceholder(text: String): Boolean {
        val clean = text.trim()
        if (clean.length > 160 || clean.lines().size > 2) return false
        val lower = clean.lowercase(Locale.ROOT)
        return clean.contains("📄") ||
            lower.contains("sent a document") ||
            lower == "document" ||
            (lower.endsWith(".pdf") && !clean.contains('\n')) ||
            Regex("\\.pdf\\s*\\(\\d+\\s*page", RegexOption.IGNORE_CASE).containsMatchIn(lower)
    }

    private fun cleanPlaceholderHint(text: String?): String? {
        if (text.isNullOrBlank()) return null
        val cleaned = text
            .replace("📷", "")
            .replace("📄", "")
            .replace(Regex("\\(\\d+\\s*pages?\\)", RegexOption.IGNORE_CASE), "")
            .replace(Regex("(?i)\\bsent a (photo|document)\\b"), "")
            .trim()
        val lower = cleaned.lowercase(Locale.ROOT)
        if (lower == "photo" || lower == "image" || lower == "document" || cleaned.length < 4) {
            return null
        }
        return AutoMediaScanner.cleanFilenameHint(cleaned) ?: cleaned
    }

    override fun onDestroy() {
        CaptureStatusNotifier.hide(applicationContext)
        scope.cancel()
        super.onDestroy()
    }
}
