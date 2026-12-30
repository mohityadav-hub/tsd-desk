package com.mohit.officemsgsorter.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import com.mohit.officemsgsorter.storage.AppPrefs

data class PendingPhotoScan(
    val bitmap: Bitmap,
    val ocrText: String,
    val groupTitle: String
)

object PhotoThumbCache {
    // Byte-based budget (not entry count): camera photos decoded at full size can be 10+ MB each.
    private const val MAX_CACHE_BYTES = 8 * 1024 * 1024 // 8 MB
    private const val MAX_THUMB_DIMENSION = 1024

    private val cache = object : LruCache<String, Bitmap>(MAX_CACHE_BYTES) {
        override fun sizeOf(key: String, value: Bitmap): Int = value.byteCount.coerceAtLeast(1)
    }

    fun get(context: Context, contentHash: String): Bitmap? {
        val file = AppPrefs.getPhotoFileForHash(context, contentHash)
        if (!file.exists()) {
            cache.remove(contentHash)
            return null
        }
        cache.get(contentHash)?.let { return it }
        val bmp = runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(file.absolutePath, bounds)
            val largest = maxOf(bounds.outWidth, bounds.outHeight)
            var sample = 1
            while (largest / sample > MAX_THUMB_DIMENSION) sample *= 2
            val opts = BitmapFactory.Options().apply { inSampleSize = sample }
            BitmapFactory.decodeFile(file.absolutePath, opts)
        }.getOrNull() ?: return null
        if (bmp.byteCount <= MAX_CACHE_BYTES) {
            cache.put(contentHash, bmp)
        }
        return bmp
    }

    fun evict(contentHash: String) {
        cache.remove(contentHash)
    }

    fun clear() {
        cache.evictAll()
    }
}
