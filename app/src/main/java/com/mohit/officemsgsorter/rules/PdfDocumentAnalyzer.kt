package com.mohit.officemsgsorter.rules

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt
import kotlin.math.sqrt

object PdfDocumentAnalyzer {
    private const val TAG = "TSDDesk"
    private const val MAX_SCAN_PAGES = 10
    private const val TARGET_RENDER_LONG_EDGE_PX = 1800
    // Bounds ARGB_8888 allocation to ~12 MB per page instead of ~33 MB on large sheets.
    private const val MAX_RENDER_PIXELS = 3_000_000L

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
                        // One bad/render-failing page must not discard OCR from all other pages.
                        val pageOcr = runCatching {
                            renderer.openPage(i).use { page ->
                                val pw = page.width.coerceAtLeast(1)
                                val ph = page.height.coerceAtLeast(1)
                                // Single aspect-preserving scale: PDF dimensions are in 1/72" points,
                                // so allow upscaling up to TARGET_RENDER_LONG_EDGE_PX while bounding
                                // total pixel area to keep memory usage safe.
                                val scale = minOf(
                                    TARGET_RENDER_LONG_EDGE_PX.toFloat() / maxOf(pw, ph),
                                    sqrt(MAX_RENDER_PIXELS.toFloat() / (pw.toFloat() * ph.toFloat()))
                                ).coerceAtLeast(0.05f)
                                val w = (pw * scale).roundToInt().coerceAtLeast(1)
                                val h = (ph * scale).roundToInt().coerceAtLeast(1)
                                val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                                try {
                                    bitmap.eraseColor(Color.WHITE)
                                    // RENDER_MODE_FOR_PRINT produces sharper text edges for OCR than FOR_DISPLAY
                                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_PRINT)
                                    // recognizeBitmap returns only after the ML Kit task settles,
                                    // so recycling here cannot free pixels still in use natively.
                                    PhotoMessageAnalyzer.recognizeBitmap(bitmap)
                                } finally {
                                    bitmap.recycle()
                                }
                            }
                        }.getOrElse { err ->
                            if (err is CancellationException) throw err
                            Log.w(TAG, "PDF page $i failed for $uri: ${err.message}", err)
                            null
                        }

                        if (pageOcr == null || pageOcr.failed) {
                            anyOcrFailed = true
                        } else if (pageOcr.text.isNotBlank()) {
                            if (combined.isNotEmpty()) combined.append("\n\n")
                            combined.append(pageOcr.text)
                        }
                    }

                    PdfScanOutput(
                        text = combined.toString().trim(),
                        pageCount = pageCount,
                        scannedPages = scanLimit,
                        // Flag partial OCR failure while still returning text from good pages.
                        ocrFailed = anyOcrFailed
                    )
                }
            }
        }.onFailure { err ->
            if (err is CancellationException) throw err
            Log.w(TAG, "PDF extraction failed for $uri: ${err.message}", err)
        }.getOrNull()
    }
}
