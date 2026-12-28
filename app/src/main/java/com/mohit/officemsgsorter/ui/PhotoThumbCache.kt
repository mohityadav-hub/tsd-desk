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
    private val cache = object : LruCache<String, Bitmap>(24) {}

    fun get(context: Context, contentHash: String): Bitmap? {
        cache.get(contentHash)?.let { return it }
        val file = AppPrefs.getPhotoFileForHash(context, contentHash)
        if (!file.exists()) return null
        val bmp = runCatching {
            val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
            BitmapFactory.decodeFile(file.absolutePath, opts)
        }.getOrNull() ?: return null
        cache.put(contentHash, bmp)
        return bmp
    }

    fun clear() {
        cache.evictAll()
    }
}
