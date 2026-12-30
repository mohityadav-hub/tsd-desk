package com.mohit.officemsgsorter.capture

import android.content.ContentUris
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.documentfile.provider.DocumentFile
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.rules.PdfDocumentAnalyzer
import com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.toSavedEntity
import com.mohit.officemsgsorter.storage.upsertSmart
import com.mohit.officemsgsorter.widget.DeskWidgetProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

data class AutoIngestSummary(
    val sourceTag: String,
    val ocrChars: Int,
    val matched: Int,
    val inserted: Int,
    val skippedDuplicate: Int,
    val ocrFailed: Boolean = false
)

data class MediaScanSummary(
    val imagesScanned: Int,
    val pdfsScanned: Int,
    val inserted: Int,
    val skippedDuplicate: Int,
    val ocrFailures: Int = 0
)

data class FolderScanSummary(
    val filesScanned: Int,
    val inserted: Int,
    val skippedDuplicate: Int,
    val ocrFailures: Int = 0
)

data class AutoScanSummary(
    val media: MediaScanSummary,
    val folder: FolderScanSummary?
) {
    val totalInserted: Int get() = media.inserted + (folder?.inserted ?: 0)
    val totalScanned: Int get() = media.imagesScanned + media.pdfsScanned + (folder?.filesScanned ?: 0)
    val totalOcrFailures: Int get() = media.ocrFailures + (folder?.ocrFailures ?: 0)
}

object AutoDocumentIngestor {
    suspend fun ingestOcrText(
        context: Context,
        ocrText: String,
        groupTitle: String,
        sourceTag: String,
        timestampMillis: Long = System.currentTimeMillis(),
        previewBitmap: Bitmap? = null,
        hintText: String? = null,
        ocrFailed: Boolean = false
    ): AutoIngestSummary = withContext(Dispatchers.IO) {
        val cleanOcr = ocrText.trim()
        val cleanHint = hintText?.trim().orEmpty()
            .replace('_', ' ')
            .replace(Regex("\\s+"), " ")
            .trim()

        val combined = when {
            cleanOcr.isNotEmpty() && cleanHint.isNotEmpty() &&
                !cleanOcr.contains(cleanHint, ignoreCase = true) -> "$cleanHint\n$cleanOcr"
            cleanOcr.isNotEmpty() -> cleanOcr
            else -> cleanHint
        }.trim()

        if (combined.length < 6) {
            return@withContext AutoIngestSummary(sourceTag, combined.length, 0, 0, 0, ocrFailed = ocrFailed)
        }

        AppPrefs.syncClassifierKeyword(context)
        val results = MessageClassifier.classifyAll(groupTitle, combined)
        if (results.isEmpty()) {
            AppPrefs.recordSkippedMessage(context, combined, timestampMillis)
        }
        val dao = AppDatabase.get(context).messageDao()
        var inserted = 0
        var skipped = 0

        for (res in results) {
            val entity = res.toSavedEntity(groupTitle, combined, timestampMillis)
            val rowId = upsertSmart(dao, entity)
            if (rowId > 0L) {
                inserted++
                if (previewBitmap != null) {
                    AppPrefs.savePhotoForHash(context, entity.contentHash, previewBitmap)
                }
                DeskAlertNotifier.notifyCapturedMessage(context, res, entity.contentHash, combined, rowId)
            } else {
                skipped++
            }
        }
        if (inserted > 0) DeskWidgetProvider.requestUpdate(context)
        // Propagate the true OCR failure regardless of a filename hint: a hint must not
        // mask an OCR error and permanently mark the document as scanned.
        AutoIngestSummary(sourceTag, combined.length, results.size, inserted, skipped, ocrFailed = ocrFailed)
    }

    suspend fun ingestBitmap(
        context: Context,
        bitmap: Bitmap,
        groupTitle: String,
        sourceTag: String = "PHOTO",
        timestampMillis: Long = System.currentTimeMillis(),
        hintText: String? = null
    ): AutoIngestSummary = withContext(Dispatchers.IO) {
        val ocr = PhotoMessageAnalyzer.recognizeBitmap(bitmap)
        ingestOcrText(
            context = context,
            ocrText = ocr.text,
            groupTitle = groupTitle,
            sourceTag = sourceTag,
            timestampMillis = timestampMillis,
            previewBitmap = bitmap,
            hintText = hintText,
            ocrFailed = ocr.failed
        )
    }

    suspend fun ingestImageUri(
        context: Context,
        uri: Uri,
        groupTitle: String,
        sourceTag: String = "PHOTO",
        timestampMillis: Long = System.currentTimeMillis(),
        hintText: String? = null
    ): AutoIngestSummary? = withContext(Dispatchers.IO) {
        val bitmap = PhotoMessageAnalyzer.decodeScaledBitmap(context, uri, 2000) ?: return@withContext null
        try {
            ingestBitmap(context, bitmap, groupTitle, sourceTag, timestampMillis, hintText)
        } finally {
            bitmap.recycle()
        }
    }

    suspend fun ingestPdfUri(
        context: Context,
        uri: Uri,
        groupTitle: String,
        sourceTag: String = "PDF",
        timestampMillis: Long = System.currentTimeMillis(),
        hintText: String? = null
    ): AutoIngestSummary? = withContext(Dispatchers.IO) {
        val output = PdfDocumentAnalyzer.extractTextFromPdfUri(context, uri) ?: return@withContext null
        ingestOcrText(
            context = context,
            ocrText = output.text,
            groupTitle = groupTitle,
            sourceTag = sourceTag,
            timestampMillis = timestampMillis,
            previewBitmap = null,
            hintText = hintText,
            ocrFailed = output.ocrFailed
        )
    }
}

object AutoMediaScanner {
    private const val TAG = "TSDDesk"
    private const val DEFAULT_LOOKBACK_MS = 24L * 60L * 60L * 1000L
    private const val MAX_IMAGES_PER_SCAN = 12
    private const val MAX_PDFS_PER_SCAN = 8
    private const val MIN_IMAGE_BYTES = 5000L
    private const val MIN_PDF_BYTES = 500L
    private val scanMutex = Mutex()
    private val inFlightLock = Any()
    private val inFlightDocKeys = mutableSetOf<String>()
    private val docRetryCounts = mutableMapOf<String, Int>()
    private const val MAX_OCR_RETRIES = 3

    internal fun shouldStopRetrying(docKey: String): Boolean = synchronized(inFlightLock) {
        val next = (docRetryCounts[docKey] ?: 0) + 1
        docRetryCounts[docKey] = next
        if (next >= MAX_OCR_RETRIES) {
            docRetryCounts.remove(docKey)
            true
        } else false
    }

    internal fun clearRetryCount(docKey: String) {
        synchronized(inFlightLock) { docRetryCounts.remove(docKey) }
    }

    internal fun tryClaimDocKey(docKey: String): Boolean = synchronized(inFlightLock) {
        inFlightDocKeys.add(docKey)
    }

    internal fun releaseDocKey(docKey: String) {
        synchronized(inFlightLock) { inFlightDocKeys.remove(docKey) }
    }

    private const val READ_MEDIA_IMAGES = "android.permission.READ_MEDIA_IMAGES"
    private const val READ_MEDIA_VISUAL_USER_SELECTED = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
    private const val READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE"

    /** Incremented whenever the app re-evaluates media permissions (e.g. on Activity resume). */
    private val _permissionRevision = MutableStateFlow(0)
    val permissionRevision: StateFlow<Int> = _permissionRevision.asStateFlow()

    fun notePermissionStateChanged() {
        _permissionRevision.value += 1
    }

    /** True when full images access OR Android 14/15 selected-photos access is granted. */
    fun hasImagePermission(context: Context): Boolean {
        return when {
            Build.VERSION.SDK_INT >= 34 ->
                isGranted(context, READ_MEDIA_IMAGES) || isGranted(context, READ_MEDIA_VISUAL_USER_SELECTED)
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
                isGranted(context, READ_MEDIA_IMAGES)
            else -> isGranted(context, READ_EXTERNAL_STORAGE)
        }
    }

    fun hasPdfScanAccess(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            hasImagePermission(context)
        }
    }

    /**
     * On Android 14/15 both READ_MEDIA_IMAGES and READ_MEDIA_VISUAL_USER_SELECTED
     * must be requested together so the user can pick "Select photos" safely.
     */
    fun permissionsToRequest(): Array<String> {
        return when {
            Build.VERSION.SDK_INT >= 34 ->
                arrayOf(READ_MEDIA_IMAGES, READ_MEDIA_VISUAL_USER_SELECTED)
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
                arrayOf(READ_MEDIA_IMAGES)
            else -> arrayOf(READ_EXTERNAL_STORAGE)
        }
    }

    private fun isGranted(context: Context, permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    private data class MediaCandidate(
        val uri: Uri,
        val timestampMillis: Long,
        val docKey: String,
        val sourceTag: String,
        val displayName: String? = null
    )

    suspend fun scanRecentMedia(
        context: Context,
        groupTitle: String,
        lookbackMillis: Long = DEFAULT_LOOKBACK_MS
    ): MediaScanSummary = withContext(Dispatchers.IO) {
        // Collect candidates under the lock only; release it before OCR/DB work.
        val (uniqueImages, uniquePdfs) = scanMutex.withLock {
            val cutoffMillis = System.currentTimeMillis() - lookbackMillis
            val cutoffSeconds = cutoffMillis / 1000L

            val imageCandidates = mutableListOf<MediaCandidate>()
            val pdfCandidates = mutableListOf<MediaCandidate>()

            // 1. Direct WhatsApp Media directories (highest accuracy when All Files access is granted)
            if (hasPdfScanAccess(context)) {
                imageCandidates.addAll(collectDirectWhatsAppFiles(cutoffMillis, isPdf = false, limit = MAX_IMAGES_PER_SCAN))
                pdfCandidates.addAll(collectDirectWhatsAppFiles(cutoffMillis, isPdf = true, limit = MAX_PDFS_PER_SCAN))
            }

            // 2. MediaStore Images (STRICTLY WhatsApp folders only — never phone screenshots or gallery photos!)
            if (hasImagePermission(context) && imageCandidates.size < MAX_IMAGES_PER_SCAN) {
                imageCandidates.addAll(
                    collectMediaStoreImages(
                        context = context,
                        cutoffSeconds = cutoffSeconds,
                        limit = MAX_IMAGES_PER_SCAN
                    )
                )
            }

            // 3. MediaStore Files + Downloads for PDFs (strictly WhatsApp paths on Android 10+)
            if (pdfCandidates.size < MAX_PDFS_PER_SCAN) {
                pdfCandidates.addAll(
                    collectMediaStorePdfs(
                        context = context,
                        cutoffSeconds = cutoffSeconds,
                        limit = MAX_PDFS_PER_SCAN
                    )
                )
            }

            // De-duplicate by docKey
            imageCandidates.distinctBy { it.docKey }.take(MAX_IMAGES_PER_SCAN) to
                pdfCandidates.distinctBy { it.docKey }.take(MAX_PDFS_PER_SCAN)
        }

        var imagesScanned = 0
        var pdfsScanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

        for (c in uniqueImages) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey) || !tryClaimDocKey(c.docKey)) continue
            try {
                imagesScanned++
                val summary = AutoDocumentIngestor.ingestImageUri(
                    context = context,
                    uri = c.uri,
                    groupTitle = groupTitle,
                    sourceTag = c.sourceTag,
                    timestampMillis = c.timestampMillis,
                    hintText = cleanFilenameHint(c.displayName)
                )
                if (summary == null) {
                    Log.w(TAG, "Image unreadable, will retry later: ${c.uri}")
                    continue
                }
                if (summary.ocrFailed) {
                    ocrFailures++
                    if (shouldStopRetrying(c.docKey)) {
                        AppPrefs.markDocKeyScanned(context, c.docKey)
                    }
                    continue
                }
                clearRetryCount(c.docKey)
                AppPrefs.markDocKeyScanned(context, c.docKey)
                inserted += summary.inserted
                skipped += summary.skippedDuplicate
            } finally {
                releaseDocKey(c.docKey)
            }
        }

        for (c in uniquePdfs) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey) || !tryClaimDocKey(c.docKey)) continue
            try {
                pdfsScanned++
                val summary = AutoDocumentIngestor.ingestPdfUri(
                    context = context,
                    uri = c.uri,
                    groupTitle = groupTitle,
                    sourceTag = c.sourceTag,
                    timestampMillis = c.timestampMillis,
                    hintText = cleanFilenameHint(c.displayName)
                )
                if (summary == null) {
                    Log.w(TAG, "PDF unreadable, will retry later: ${c.uri}")
                    continue
                }
                if (summary.ocrFailed) {
                    ocrFailures++
                    if (shouldStopRetrying(c.docKey)) {
                        AppPrefs.markDocKeyScanned(context, c.docKey)
                    }
                    continue
                }
                clearRetryCount(c.docKey)
                AppPrefs.markDocKeyScanned(context, c.docKey)
                inserted += summary.inserted
                skipped += summary.skippedDuplicate
            } finally {
                releaseDocKey(c.docKey)
            }
        }

        MediaScanSummary(imagesScanned, pdfsScanned, inserted, skipped, ocrFailures)
    }

    /**
     * Strict connected-chat-only PDF lookup: ONLY scans PDFs inside WhatsApp Documents folders
     * whose exact filename matches one of [expectedFilenames] taken directly from the connected
     * group's notification text/metadata. Never reads PDFs or photos from any other chat.
     */
    suspend fun scanExactPdfsByName(
        context: Context,
        expectedFilenames: Set<String>,
        groupTitle: String,
        windowStartMillis: Long
    ): MediaScanSummary = withContext(Dispatchers.IO) {
        val wantedLower = expectedFilenames
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.endsWith(".pdf") && it.length >= 5 }
            .toSet()
        if (wantedLower.isEmpty()) return@withContext MediaScanSummary(0, 0, 0, 0, 0)

        val candidates = scanMutex.withLock {
            val cutoffMillis = windowStartMillis - 60_000L
            val cutoffSeconds = cutoffMillis / 1000L
            val found = mutableListOf<MediaCandidate>()

            if (hasPdfScanAccess(context)) {
                found.addAll(
                    collectDirectWhatsAppFiles(cutoffMillis, isPdf = true, limit = 50)
                        .filter { it.displayName?.lowercase(Locale.ROOT) in wantedLower }
                )
            }
            // MediaStore / SAF fallback works even when MANAGE_EXTERNAL_STORAGE is unavailable.
            found.addAll(
                collectMediaStorePdfs(context, cutoffSeconds, limit = 50)
                    .filter { it.displayName?.lowercase(Locale.ROOT) in wantedLower }
            )
            found.distinctBy { it.docKey }
        }

        var pdfsScanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

        for (c in candidates) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey) || !tryClaimDocKey(c.docKey)) continue
            try {
                pdfsScanned++
                val summary = AutoDocumentIngestor.ingestPdfUri(
                    context = context,
                    uri = c.uri,
                    groupTitle = groupTitle,
                    sourceTag = c.sourceTag,
                    timestampMillis = c.timestampMillis,
                    hintText = cleanFilenameHint(c.displayName)
                )
                if (summary == null) {
                    Log.w(TAG, "Matched PDF unreadable yet, will retry: ${c.uri}")
                    continue
                }
                if (summary.ocrFailed) {
                    ocrFailures++
                    if (shouldStopRetrying(c.docKey)) {
                        AppPrefs.markDocKeyScanned(context, c.docKey)
                    }
                    continue
                }
                clearRetryCount(c.docKey)
                AppPrefs.markDocKeyScanned(context, c.docKey)
                inserted += summary.inserted
                skipped += summary.skippedDuplicate
            } finally {
                releaseDocKey(c.docKey)
            }
        }
        MediaScanSummary(0, pdfsScanned, inserted, skipped, ocrFailures)
    }

    private fun collectDirectWhatsAppFiles(
        cutoffMillis: Long,
        isPdf: Boolean,
        limit: Int
    ): List<MediaCandidate> {
        val root = Environment.getExternalStorageDirectory() ?: return emptyList()
        val relDirs = if (isPdf) {
            listOf(
                "Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Documents",
                "Android/media/com.whatsapp.w4b/WhatsApp Business/Media/WhatsApp Business Documents",
                "WhatsApp/Media/WhatsApp Documents",
                "WhatsApp Business/Media/WhatsApp Business Documents"
            )
        } else {
            listOf(
                "Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Images",
                "Android/media/com.whatsapp.w4b/WhatsApp Business/Media/WhatsApp Business Images",
                "WhatsApp/Media/WhatsApp Images",
                "WhatsApp Business/Media/WhatsApp Business Images"
            )
        }

        val collected = mutableListOf<File>()
        for (rel in relDirs) {
            val dir = File(root, rel)
            if (!dir.exists() || !dir.isDirectory) continue
            runCatching {
                dir.listFiles()?.forEach { f ->
                    // Skip Sent/ and Private/ subfolders, screenshots, and hidden/temp files
                    if (!f.isFile || f.name.startsWith(".")) return@forEach
                    if (isScreenshotOrExcludedMedia(f.name, dir.absolutePath)) return@forEach
                    if (f.lastModified() < cutoffMillis) return@forEach
                    val lower = f.name.lowercase(Locale.ROOT)
                    if (isPdf) {
                        if (lower.endsWith(".pdf") && f.length() >= MIN_PDF_BYTES) collected.add(f)
                    } else {
                        if ((lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png") || lower.endsWith(".webp")) &&
                            f.length() >= MIN_IMAGE_BYTES
                        ) {
                            collected.add(f)
                        }
                    }
                }
            }
        }

        return collected
            .sortedByDescending { it.lastModified() }
            .take(limit)
            .map { f ->
                val prefix = if (isPdf) "wapdf" else "waimg"
                MediaCandidate(
                    uri = Uri.fromFile(f),
                    timestampMillis = f.lastModified(),
                    docKey = "$prefix:${f.name}:${f.length()}",
                    sourceTag = if (isPdf) "WA_PDF" else "WA_PHOTO",
                    displayName = f.name
                )
            }
    }

    private fun collectMediaStoreImages(
        context: Context,
        cutoffSeconds: Long,
        limit: Int
    ): List<MediaCandidate> {
        val out = mutableListOf<MediaCandidate>()
        val projection = mutableListOf(
            MediaStore.MediaColumns._ID,
            MediaStore.MediaColumns.DATE_MODIFIED,
            MediaStore.MediaColumns.SIZE,
            MediaStore.MediaColumns.DISPLAY_NAME
        ).apply {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                add(MediaStore.MediaColumns.RELATIVE_PATH)
            }
        }.toTypedArray()

        val selection = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            "${MediaStore.MediaColumns.DATE_MODIFIED} >= ? AND ${MediaStore.MediaColumns.SIZE} >= ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?"
        } else {
            "${MediaStore.MediaColumns.DATE_MODIFIED} >= ? AND ${MediaStore.MediaColumns.SIZE} >= ?"
        }
        val args = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            arrayOf(cutoffSeconds.toString(), MIN_IMAGE_BYTES.toString(), "%WhatsApp%")
        } else {
            arrayOf(cutoffSeconds.toString(), MIN_IMAGE_BYTES.toString())
        }

        runCatching {
            context.contentResolver.query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                projection,
                selection,
                args,
                "${MediaStore.MediaColumns.DATE_MODIFIED} DESC"
            )?.use { cursor ->
                val idCol = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns._ID)
                val dateCol = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DATE_MODIFIED)
                val nameCol = cursor.getColumnIndex(MediaStore.MediaColumns.DISPLAY_NAME)
                val sizeCol = cursor.getColumnIndex(MediaStore.MediaColumns.SIZE)
                val relCol = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    cursor.getColumnIndex(MediaStore.MediaColumns.RELATIVE_PATH)
                } else -1

                while (cursor.moveToNext() && out.size < limit) {
                    val rel = if (relCol >= 0) cursor.getString(relCol).orEmpty() else ""
                    val id = cursor.getLong(idCol)
                    val dateSec = cursor.getLong(dateCol)
                    val name = if (nameCol >= 0) cursor.getString(nameCol) else null
                    val size = if (sizeCol >= 0) cursor.getLong(sizeCol) else 0L
                    if (isScreenshotOrExcludedMedia(name, rel)) continue
                    val isWaFolder = rel.contains("WhatsApp", ignoreCase = true)
                    val isWaFileName = Regex("^IMG-\\d{8}-WA", RegexOption.IGNORE_CASE).containsMatchIn(name.orEmpty())
                    if (!isWaFolder && !isWaFileName) continue
                    val uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id)
                    val key = if (!name.isNullOrBlank() && size > 0L) "waimg:$name:$size" else "img:$id:$dateSec"
                    out.add(MediaCandidate(uri, dateSec * 1000L, key, "WA_PHOTO", name))
                }
            }
        }
        return out
    }

    private fun collectMediaStorePdfs(
        context: Context,
        cutoffSeconds: Long,
        limit: Int
    ): List<MediaCandidate> {
        val out = mutableListOf<MediaCandidate>()
        val collections = buildList {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                add(MediaStore.Downloads.EXTERNAL_CONTENT_URI)
            }
            add(MediaStore.Files.getContentUri("external"))
        }

        val projection = mutableListOf(
            MediaStore.MediaColumns._ID,
            MediaStore.MediaColumns.DATE_MODIFIED,
            MediaStore.MediaColumns.SIZE,
            MediaStore.MediaColumns.MIME_TYPE,
            MediaStore.MediaColumns.DISPLAY_NAME
        ).apply {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                add(MediaStore.MediaColumns.RELATIVE_PATH)
            } else {
                @Suppress("DEPRECATION")
                add(MediaStore.MediaColumns.DATA)
            }
        }.toTypedArray()

        val selection = "${MediaStore.MediaColumns.DATE_MODIFIED} >= ? AND ${MediaStore.MediaColumns.SIZE} >= ? AND (${MediaStore.MediaColumns.MIME_TYPE} = ? OR ${MediaStore.MediaColumns.DISPLAY_NAME} LIKE ?)"
        val args = arrayOf(cutoffSeconds.toString(), MIN_PDF_BYTES.toString(), "application/pdf", "%.pdf")

        for (collection in collections) {
            runCatching {
                context.contentResolver.query(
                    collection,
                    projection,
                    selection,
                    args,
                    "${MediaStore.MediaColumns.DATE_MODIFIED} DESC"
                )?.use { cursor ->
                    val idCol = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns._ID)
                    val dateCol = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DATE_MODIFIED)
                    val sizeCol = cursor.getColumnIndex(MediaStore.MediaColumns.SIZE)
                    val nameCol = cursor.getColumnIndex(MediaStore.MediaColumns.DISPLAY_NAME)
                    val relCol = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        cursor.getColumnIndex(MediaStore.MediaColumns.RELATIVE_PATH)
                    } else {
                        @Suppress("DEPRECATION")
                        cursor.getColumnIndex(MediaStore.MediaColumns.DATA)
                    }

                    while (cursor.moveToNext() && out.size < limit * 2) {
                        val rel = if (relCol >= 0) cursor.getString(relCol).orEmpty() else ""
                        val name = if (nameCol >= 0) cursor.getString(nameCol) else null
                        if (isScreenshotOrExcludedMedia(name, rel)) continue
                        // STRICTLY WhatsApp PDF folders only so random downloads/invoices never get auto-ingested!
                        if (!rel.contains("WhatsApp", ignoreCase = true)) continue
                        val id = cursor.getLong(idCol)
                        val dateSec = cursor.getLong(dateCol)
                        val size = if (sizeCol >= 0) cursor.getLong(sizeCol) else 0L
                        val uri = ContentUris.withAppendedId(collection, id)
                        val key = if (!name.isNullOrBlank() && size > 0L) "wapdf:$name:$size" else "pdf:$id:$dateSec"
                        out.add(MediaCandidate(uri, dateSec * 1000L, key, "WA_PDF", name))
                    }
                }
            }
        }
        return out
            .sortedByDescending { it.timestampMillis }
            .distinctBy { it.docKey }
            .take(limit)
    }

    internal fun isScreenshotOrExcludedMedia(name: String?, pathOrRel: String?): Boolean {
        val n = name.orEmpty().lowercase(Locale.ROOT)
        val p = pathOrRel.orEmpty().lowercase(Locale.ROOT)
        val combined = "$p/$n"
        val contentTokens = listOf(
            "screenshot", "screen_shot", "screen-shot", "screencap", "screen_cap",
            "screenrecord", "screen_record", "/sent", "/private",
            "/stickers", "/.statuses", "/statuses", "/thumbnails", "fb_img_"
        )
        if (contentTokens.any { combined.contains(it) }) return true
        // WhatsApp images are often saved under DCIM/WhatsApp Images or Camera/WhatsApp Images.
        // Never let the /dcim or /camera folder tokens block WhatsApp media.
        if (combined.contains("whatsapp")) return false
        val locationTokens = listOf("/dcim", "/camera")
        return locationTokens.any { combined.contains(it) }
    }

    internal fun cleanFilenameHint(name: String?): String? {
        if (name.isNullOrBlank()) return null
        val base = name.substringBeforeLast('.')
        // Ignore generic auto-generated WhatsApp names like IMG-20261228-WA0012 or DOC-20261228-WA0005
        if (Regex("^(IMG|DOC|WA|PHOTO|PIC|SCAN)[- _]?\\d{6,}", RegexOption.IGNORE_CASE).containsMatchIn(base)) {
            return null
        }
        return base.replace(Regex("[_-]+"), " ").trim().takeIf { it.length >= 4 }
    }
}

object WatchedFolderScanner {
    suspend fun scanFolder(
        context: Context,
        folderUri: Uri,
        groupTitle: String,
        maxFiles: Int = 20,
        cutoffMillis: Long = 0L
    ): FolderScanSummary = withContext(Dispatchers.IO) {
        val tree = DocumentFile.fromTreeUri(context, folderUri) ?: return@withContext FolderScanSummary(0, 0, 0)
        // Null-check listFiles(): SAF can return null when a folder is stale/unreadable.
        val files = tree.listFiles().orEmpty()
            .filter { it.isFile }
            // lastModified() <= 0 is unknown, not old: treat as eligible.
            .filter { cutoffMillis <= 0L || it.lastModified() <= 0L || it.lastModified() >= cutoffMillis }
            // Test exclusion tokens against the relative child path / filename ONLY.
            // Never match against the root folder's own URI (e.g. "Documents/Sent Reports").
            .filter { !AutoMediaScanner.isScreenshotOrExcludedMedia(it.name, relativeChildPath(tree.uri, it.uri)) }
            .sortedByDescending { it.lastModified() }
            .take(maxFiles)

        var scanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

        for (doc in files) {
            val name = doc.name.orEmpty()
            val lower = name.lowercase(Locale.ROOT)
            val modified = doc.lastModified().let { if (it > 0L) it else 0L }
            val ingestTs = if (modified > 0L) modified else System.currentTimeMillis()
            val key = "saf:${doc.uri}:${modified}"
            if (AppPrefs.isDocKeyScanned(context, key) || !AutoMediaScanner.tryClaimDocKey(key)) continue
            try {
                val hint = AutoMediaScanner.cleanFilenameHint(name)
                val summary = when {
                    lower.endsWith(".pdf") -> {
                        scanned++
                        AutoDocumentIngestor.ingestPdfUri(context, doc.uri, groupTitle, "FOLDER_PDF", ingestTs, hint)
                    }
                    lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png") || lower.endsWith(".webp") -> {
                        scanned++
                        AutoDocumentIngestor.ingestImageUri(context, doc.uri, groupTitle, "FOLDER_IMG", ingestTs, hint)
                    }
                    else -> null
                }
                if (summary != null) {
                    if (summary.ocrFailed) {
                        ocrFailures++
                        if (AutoMediaScanner.shouldStopRetrying(key)) {
                            AppPrefs.markDocKeyScanned(context, key)
                        }
                    } else {
                        AutoMediaScanner.clearRetryCount(key)
                        AppPrefs.markDocKeyScanned(context, key)
                        inserted += summary.inserted
                        skipped += summary.skippedDuplicate
                    }
                }
            } finally {
                AutoMediaScanner.releaseDocKey(key)
            }
        }
        return@withContext FolderScanSummary(scanned, inserted, skipped, ocrFailures)
    }

    /** Returns the decoded child path relative to the SAF tree root, or null if unavailable. */
    private fun relativeChildPath(rootUri: Uri, childUri: Uri): String? {
        val rootRaw = rootUri.path?.substringAfter("/tree/", "") ?: return null
        val childRaw = childUri.path?.substringAfter("/document/", "") ?: return null
        val root = runCatching { Uri.decode(rootRaw) }.getOrDefault(rootRaw)
        val child = runCatching { Uri.decode(childRaw) }.getOrDefault(childRaw)
        if (!child.startsWith(root)) return null
        return child.removePrefix(root).trimStart('/').takeIf { it.isNotEmpty() }
    }
}

object AutoScanCoordinator {
    private const val DEFAULT_LOOKBACK_MS = 24L * 60L * 60L * 1000L

    suspend fun scanWatchedFolderOnly(
        context: Context,
        lookbackMillis: Long = DEFAULT_LOOKBACK_MS
    ): FolderScanSummary? = withContext(Dispatchers.IO) {
        val groupTitle = AppPrefs.syncClassifierKeyword(context)
        val folderUriRaw = AppPrefs.getWatchedFolderUri(context) ?: return@withContext null
        val cutoffMillis = System.currentTimeMillis() - lookbackMillis
        runCatching {
            WatchedFolderScanner.scanFolder(context, Uri.parse(folderUriRaw), groupTitle, cutoffMillis = cutoffMillis)
        }.getOrNull()
    }

    suspend fun scanAll(context: Context, lookbackMillis: Long = DEFAULT_LOOKBACK_MS): AutoScanSummary =
        withContext(Dispatchers.IO) {
            val groupTitle = AppPrefs.syncClassifierKeyword(context)
            val cutoffMillis = System.currentTimeMillis() - lookbackMillis
            val mediaSummary = AutoMediaScanner.scanRecentMedia(context, groupTitle, lookbackMillis)
            val folderUriRaw = AppPrefs.getWatchedFolderUri(context)
            val folderSummary = folderUriRaw?.let { raw ->
                runCatching {
                    WatchedFolderScanner.scanFolder(context, Uri.parse(raw), groupTitle, cutoffMillis = cutoffMillis)
                }.getOrNull()
            }
            AutoScanSummary(media = mediaSummary, folder = folderSummary)
        }
}
