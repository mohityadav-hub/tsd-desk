package com.mohit.officemsgsorter.helpers

import android.content.Context
import android.net.Uri
import android.util.Log
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.BackupAndExportManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.io.File

object AutoBackupManager {
    private const val TAG = "TSDDesk"
    private const val PREFS = "tsd_desk_prefs"
    private const val KEY_LAST_AUTO_BACKUP = "last_auto_backup_ms"
    private const val INTERVAL_MS = 24L * 60L * 60L * 1000L
    private const val KEEP_BACKUPS = 7
    private const val AUTO_BACKUP_PREFIX = "tsd_desk_auto_backup_"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun maybeSchedule(context: Context) {
        runCatching {
            val app = context.applicationContext
            val sp = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val now = System.currentTimeMillis()
            val last = sp.getLong(KEY_LAST_AUTO_BACKUP, 0L)
            if (last > 0L && now - last < INTERVAL_MS) return
            sp.edit().putLong(KEY_LAST_AUTO_BACKUP, now).apply()

            scope.launch {
                runCatching {
                    val dir = app.getExternalFilesDir("backups") ?: File(app.filesDir, "backups")
                    if (!dir.exists()) dir.mkdirs()
                    val file = File(dir, "$AUTO_BACKUP_PREFIX$now.json")
                    val dao = AppDatabase.get(app).messageDao()
                    BackupAndExportManager.writeJsonBackupToUri(app, Uri.fromFile(file), dao)
                    rotateBackups(dir)
                }.onFailure {
                    fileCleanupFailed(it)
                }
            }
        }.onFailure { Log.w(TAG, "Auto backup schedule failed", it) }
    }

    private fun fileCleanupFailed(t: Throwable) {
        Log.w(TAG, "Auto backup failed", t)
    }

    private fun rotateBackups(dir: File) {
        val backups = dir.listFiles()
            ?.filter { it.name.startsWith(AUTO_BACKUP_PREFIX) }
            ?.sortedBy { it.lastModified() }
            ?: return
        if (backups.size <= KEEP_BACKUPS) return
        backups.take(backups.size - KEEP_BACKUPS).forEach { runCatching { it.delete() } }
    }
}
