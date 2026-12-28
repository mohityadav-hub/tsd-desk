package com.mohit.officemsgsorter.rules

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object PdfDocumentAnalyzer {
    private const val TAG = "TSDDesk"
    private const val MAX_SCAN_PAGES = 10
    private const val TARGET_RENDER_LONG_EDGE_PX = 1800

    suspend fun extractTextFromPdfUri(context: Context, uri: Uri): PdfScanOutput? = withContext(Dispatchers.IO) {
        runCatching {
            context.contentResolver.openFileDescriptor(uri, "r")?.use { pfd ->
                PdfRenderer(pfd).use { renderer ->
                    val pageCount = renderer.pageCount
                    if (pageCount <= 0) return@runCatching null
                    val scanLimit = minOf(pageCount, MAX_SCAN_PAGES)
                    val combined = StringBuilder()
                    var anyOcrFailed = false

                    for (i in 0 until scanLimit) {
                        renderer.openPage(i).use { page ->
                            val pw = page.width.coerceAtLeast(1)
                            val ph = page.height.coerceAtLeast(1)
                            // Scale nicely for both portrait and landscape dense railway tables
                            val scale = if (pw >= ph) {
                                TARGET_RENDER_LONG_EDGE_PX.toFloat() / pw
                            } else {
                                (1650f / pw).coerceAtMost(2600f / ph)
                            }.coerceIn(1.0f, 4.0f)

                            val w = (pw * scale).toInt().coerceIn(300, 2600)
                            val h = (ph * scale).toInt().coerceIn(300, 3200)
                            val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                            try {
                                bitmap.eraseColor(Color.WHITE)
                                // RENDER_MODE_FOR_PRINT produces sharper text edges for OCR than FOR_DISPLAY
                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_PRINT)
                                val ocr = PhotoMessageAnalyzer.recognizeBitmap(bitmap)
                                if (ocr.failed) {
                                    anyOcrFailed = true
                                } else if (ocr.text.isNotBlank()) {
                                    if (combined.isNotEmpty()) combined.append("\n\n")
                                    combined.append(ocr.text)
                                }
                            } finally {
                                bitmap.recycle()
                            }
                        }
                    }

                    PdfScanOutput(
                        text = combined.toString().trim(),
                        pageCount = pageCount,
                        scannedPages = scanLimit,
                        ocrFailed = anyOcrFailed && combined.isEmpty()
                    )
                }
            }
        }.onFailure { err ->
            Log.w(TAG, "PDF extraction failed for $uri: ${err.message}", err)
        }.getOrNull()
    }
}
