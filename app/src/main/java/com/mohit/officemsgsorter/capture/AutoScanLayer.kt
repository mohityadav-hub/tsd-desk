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
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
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
    ): AutoIngestSummary {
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
            return AutoIngestSummary(sourceTag, combined.length, 0, 0, 0, ocrFailed = ocrFailed)
        }

        AppPrefs.syncClassifierKeyword(context)
        val results = MessageClassifier.classifyAll(groupTitle, combined)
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
        return AutoIngestSummary(sourceTag, combined.length, results.size, inserted, skipped, ocrFailed = ocrFailed && cleanOcr.isEmpty())
    }

    suspend fun ingestBitmap(
        context: Context,
        bitmap: Bitmap,
        groupTitle: String,
        sourceTag: String = "PHOTO",
        timestampMillis: Long = System.currentTimeMillis(),
        hintText: String? = null
    ): AutoIngestSummary {
        val ocr = PhotoMessageAnalyzer.recognizeBitmap(bitmap)
        return ingestOcrText(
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
    ): AutoIngestSummary? {
        val bitmap = PhotoMessageAnalyzer.decodeScaledBitmap(context, uri, 2000) ?: return null
        return try {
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
    ): AutoIngestSummary? {
        val output = PdfDocumentAnalyzer.extractTextFromPdfUri(context, uri) ?: return null
        return ingestOcrText(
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

    fun hasImagePermission(context: Context): Boolean {
        val perm = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            "android.permission.READ_MEDIA_IMAGES"
        } else {
            "android.permission.READ_EXTERNAL_STORAGE"
        }
        return ContextCompat.checkSelfPermission(context, perm) == PackageManager.PERMISSION_GRANTED
    }

    fun hasPdfScanAccess(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            hasImagePermission(context)
        }
    }

    fun permissionsToRequest(): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf("android.permission.READ_MEDIA_IMAGES")
        } else {
            arrayOf("android.permission.READ_EXTERNAL_STORAGE")
        }
    }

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
    ): MediaScanSummary = scanMutex.withLock {
        val cutoffMillis = System.currentTimeMillis() - lookbackMillis
        val cutoffSeconds = cutoffMillis / 1000L
        var imagesScanned = 0
        var pdfsScanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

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
        val uniqueImages = imageCandidates.distinctBy { it.docKey }.take(MAX_IMAGES_PER_SCAN)
        val uniquePdfs = pdfCandidates.distinctBy { it.docKey }.take(MAX_PDFS_PER_SCAN)

        for (c in uniqueImages) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey)) continue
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
                // Do NOT mark as scanned on transient ML Kit error so it retries next time!
                continue
            }
            AppPrefs.markDocKeyScanned(context, c.docKey)
            inserted += summary.inserted
            skipped += summary.skippedDuplicate
        }

        for (c in uniquePdfs) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey)) continue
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
                continue
            }
            AppPrefs.markDocKeyScanned(context, c.docKey)
            inserted += summary.inserted
            skipped += summary.skippedDuplicate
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
    ): MediaScanSummary = scanMutex.withLock {
        val wantedLower = expectedFilenames
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.endsWith(".pdf") && it.length >= 5 }
            .toSet()
        if (wantedLower.isEmpty()) return@withLock MediaScanSummary(0, 0, 0, 0, 0)

        val cutoffMillis = windowStartMillis - 60_000L
        val cutoffSeconds = cutoffMillis / 1000L
        val candidates = mutableListOf<MediaCandidate>()

        if (hasPdfScanAccess(context)) {
            candidates.addAll(
                collectDirectWhatsAppFiles(cutoffMillis, isPdf = true, limit = 50)
                    .filter { it.displayName?.lowercase(Locale.ROOT) in wantedLower }
            )
        }
        candidates.addAll(
            collectMediaStorePdfs(context, cutoffSeconds, limit = 50)
                .filter { it.displayName?.lowercase(Locale.ROOT) in wantedLower }
        )

        var pdfsScanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

        for (c in candidates.distinctBy { it.docKey }) {
            if (AppPrefs.isDocKeyScanned(context, c.docKey)) continue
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
                continue
            }
            AppPrefs.markDocKeyScanned(context, c.docKey)
            inserted += summary.inserted
            skipped += summary.skippedDuplicate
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
                    } else -1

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
        val blockedTokens = listOf(
            "screenshot", "screen_shot", "screen-shot", "screencap", "screen_cap",
            "screenrecord", "screen_record", "/dcim", "/camera", "/sent", "/private",
            "/stickers", "/.statuses", "/statuses", "/thumbnails", "fb_img_"
        )
        return blockedTokens.any { combined.contains(it) }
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
        maxFiles: Int = 12,
        cutoffMillis: Long = 0L
    ): FolderScanSummary {
        val tree = DocumentFile.fromTreeUri(context, folderUri) ?: return FolderScanSummary(0, 0, 0)
        val files = tree.listFiles()
            .filter { it.isFile }
            .filter { cutoffMillis <= 0L || it.lastModified() >= cutoffMillis }
            .filter { !AutoMediaScanner.isScreenshotOrExcludedMedia(it.name, folderUri.toString()) }
            .sortedByDescending { it.lastModified() }
            .take(maxFiles)

        var scanned = 0
        var inserted = 0
        var skipped = 0
        var ocrFailures = 0

        for (doc in files) {
            val name = doc.name.orEmpty()
            val lower = name.lowercase(Locale.ROOT)
            val key = "saf:${doc.uri}:${doc.lastModified()}"
            if (AppPrefs.isDocKeyScanned(context, key)) continue

            val hint = AutoMediaScanner.cleanFilenameHint(name)
            val summary = when {
                lower.endsWith(".pdf") -> {
                    scanned++
                    AutoDocumentIngestor.ingestPdfUri(context, doc.uri, groupTitle, "FOLDER_PDF", doc.lastModified(), hint)
                }
                lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png") || lower.endsWith(".webp") -> {
                    scanned++
                    AutoDocumentIngestor.ingestImageUri(context, doc.uri, groupTitle, "FOLDER_IMG", doc.lastModified(), hint)
                }
                else -> null
            }
            if (summary != null) {
                if (summary.ocrFailed) {
                    ocrFailures++
                } else {
                    AppPrefs.markDocKeyScanned(context, key)
                    inserted += summary.inserted
                    skipped += summary.skippedDuplicate
                }
            }
        }
        return FolderScanSummary(scanned, inserted, skipped, ocrFailures)
    }
}

object AutoScanCoordinator {
    private const val DEFAULT_LOOKBACK_MS = 24L * 60L * 60L * 1000L

    suspend fun scanWatchedFolderOnly(
        context: Context,
        lookbackMillis: Long = DEFAULT_LOOKBACK_MS
    ): FolderScanSummary? {
        val groupTitle = AppPrefs.syncClassifierKeyword(context)
        val folderUriRaw = AppPrefs.getWatchedFolderUri(context) ?: return null
        val cutoffMillis = System.currentTimeMillis() - lookbackMillis
        return runCatching {
            WatchedFolderScanner.scanFolder(context, Uri.parse(folderUriRaw), groupTitle, cutoffMillis = cutoffMillis)
        }.getOrNull()
    }

    suspend fun scanAll(context: Context, lookbackMillis: Long = DEFAULT_LOOKBACK_MS): AutoScanSummary {
        val groupTitle = AppPrefs.syncClassifierKeyword(context)
        val cutoffMillis = System.currentTimeMillis() - lookbackMillis
        val mediaSummary = AutoMediaScanner.scanRecentMedia(context, groupTitle, lookbackMillis)
        val folderUriRaw = AppPrefs.getWatchedFolderUri(context)
        val folderSummary = folderUriRaw?.let { raw ->
            runCatching {
                WatchedFolderScanner.scanFolder(context, Uri.parse(raw), groupTitle, cutoffMillis = cutoffMillis)
            }.getOrNull()
        }
        return AutoScanSummary(media = mediaSummary, folder = folderSummary)
    }
}
