package com.mohit.officemsgsorter.rules

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.util.Log
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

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

    suspend fun recognizeBitmap(bitmap: Bitmap): OcrResult {
        val image = InputImage.fromBitmap(bitmap, 0)
        return suspendCancellableCoroutine { cont ->
            recognizer.process(image)
                .addOnSuccessListener { result ->
                    if (cont.isActive) {
                        cont.resume(OcrResult(text = result.text.trim(), failed = false))
                    }
                }
                .addOnFailureListener { err ->
                    Log.w(TAG, "ML Kit OCR failed: ${err.message}", err)
                    if (cont.isActive) {
                        cont.resume(
                            OcrResult(
                                text = "",
                                failed = true,
                                errorMessage = err.message ?: "OCR unavailable"
                            )
                        )
                    }
                }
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

            val rotation = readExifRotationDegrees(context, uri)
            if (rotation == 0f) {
                decoded
            } else {
                val matrix = Matrix().apply { postRotate(rotation) }
                val rotated = Bitmap.createBitmap(decoded, 0, 0, decoded.width, decoded.height, matrix, true)
                if (rotated !== decoded) decoded.recycle()
                rotated
            }
        }.onFailure { err ->
            Log.w(TAG, "decodeScaledBitmap failed for $uri: ${err.message}")
        }.getOrNull()
    }

    private fun readExifRotationDegrees(context: Context, uri: Uri): Float {
        return runCatching {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                val exif = ExifInterface(stream)
                when (exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                    ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                    ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                    else -> 0f
                }
            } ?: 0f
        }.getOrDefault(0f)
    }
}
