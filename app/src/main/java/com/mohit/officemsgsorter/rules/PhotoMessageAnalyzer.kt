package com.mohit.officemsgsorter.rules

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.util.Log
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit

data class OcrResult(
    val text: String,
    val failed: Boolean = false,
    val errorMessage: String? = null
)

object PhotoMessageAnalyzer {
    private const val TAG = "TSDDesk"

    private val recognizer by lazy {
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    }

    /**
     * Runs ML Kit on IO via Tasks.await instead of a cancellable callback bridge: cancelling
     * the coroutine must not abandon a native recognition task while callers still hold the
     * bitmap. Tasks.await blocks until the native task settles, so every caller's
     * `finally { bitmap.recycle() }` runs only after ML Kit is done with the pixels.
     */
    suspend fun recognizeBitmap(bitmap: Bitmap): OcrResult = withContext(Dispatchers.IO) {
        runCatching {
            val image = InputImage.fromBitmap(bitmap, 0)
            val result = Tasks.await(recognizer.process(image), 25L, TimeUnit.SECONDS)
            OcrResult(text = result.text.trim(), failed = false)
        }.getOrElse { err ->
            if (err is CancellationException) throw err
            Log.w(TAG, "ML Kit OCR failed: ${err.message}", err)
            OcrResult(
                text = "",
                failed = true,
                errorMessage = err.message ?: "OCR unavailable"
            )
        }
    }

    suspend fun extractTextFromBitmap(bitmap: Bitmap): String {
        return recognizeBitmap(bitmap).text
    }

    suspend fun extractTextFromUri(context: Context, uri: Uri): String {
        val bitmap = decodeScaledBitmap(context, uri, 2000) ?: return ""
        return try {
            recognizeBitmap(bitmap).text
        } finally {
            bitmap.recycle()
        }
    }

    fun decodeScaledBitmap(context: Context, uri: Uri, maxDimPx: Int = 2000): Bitmap? {
        return runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, bounds)
            }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@runCatching null

            var sample = 1
            while (bounds.outWidth / sample > maxDimPx || bounds.outHeight / sample > maxDimPx) {
                sample *= 2
            }
            val opts = BitmapFactory.Options().apply {
                inSampleSize = sample
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val decoded = context.contentResolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, opts)
            } ?: return@runCatching null

            val orientation = readExifOrientation(context, uri)
            val matrix = exifCorrectionMatrix(orientation, decoded.width, decoded.height)
            if (matrix == null) {
                decoded
            } else {
                val rotated = Bitmap.createBitmap(
                    decoded, 0, 0, decoded.width, decoded.height, matrix, true
                )
                if (rotated !== decoded) decoded.recycle()
                rotated
            }
        }.onFailure { err ->
            Log.w(TAG, "decodeScaledBitmap failed for $uri: ${err.message}")
        }.getOrNull()
    }

    private fun readExifOrientation(context: Context, uri: Uri): Int {
        return runCatching {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                ExifInterface(stream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL
                )
            } ?: ExifInterface.ORIENTATION_NORMAL
        }.getOrDefault(ExifInterface.ORIENTATION_NORMAL)
    }

    /** Returns the inverse EXIF transform, including FLIP / TRANSPOSE / TRANSVERSE, or null for normal. */
    private fun exifCorrectionMatrix(orientation: Int, width: Int, height: Int): Matrix? {
        val cx = width / 2f
        val cy = height / 2f
        // Matrix.post* multiplies on the left: the FIRST post* call executes first,
        // and the LAST post* call executes last.
        return when (orientation) {
            ExifInterface.ORIENTATION_NORMAL, ExifInterface.ORIENTATION_UNDEFINED -> null
            ExifInterface.ORIENTATION_ROTATE_90 -> Matrix().apply { postRotate(90f, cx, cy) }
            ExifInterface.ORIENTATION_ROTATE_180 -> Matrix().apply { postRotate(180f, cx, cy) }
            ExifInterface.ORIENTATION_ROTATE_270 -> Matrix().apply { postRotate(270f, cx, cy) }
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> Matrix().apply { postScale(-1f, 1f, cx, cy) }
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> Matrix().apply { postScale(1f, -1f, cx, cy) }
            ExifInterface.ORIENTATION_TRANSPOSE -> Matrix().apply {
                postScale(1f, -1f, cx, cy)
                postRotate(90f, cx, cy)
            }
            ExifInterface.ORIENTATION_TRANSVERSE -> Matrix().apply {
                postScale(-1f, 1f, cx, cy)
                postRotate(90f, cx, cy)
            }
            else -> null
        }
    }
}
