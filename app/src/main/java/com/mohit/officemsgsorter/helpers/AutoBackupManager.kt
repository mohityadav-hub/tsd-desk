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
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File

object AutoBackupManager {
    private const val TAG = "TSDDesk"
    private const val PREFS = "tsd_desk_prefs"
    private const val KEY_LAST_AUTO_BACKUP = "last_auto_backup_ms"
    private const val INTERVAL_MS = 24L * 60L * 60L * 1000L
    private const val KEEP_BACKUPS = 7
    private const val AUTO_BACKUP_PREFIX = "tsd_desk_auto_backup_"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val backupMutex = Mutex()

    fun maybeSchedule(context: Context) {
        runCatching {
            val app = context.applicationContext
            val sp = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val now = System.currentTimeMillis()
            val last = sp.getLong(KEY_LAST_AUTO_BACKUP, 0L)
            if (last > 0L && now - last < INTERVAL_MS) return

            scope.launch {
                // Serialize concurrent backup triggers (e.g. multiple Activity onCreate calls).
                backupMutex.withLock {
                    val currentLast = sp.getLong(KEY_LAST_AUTO_BACKUP, 0L)
                    if (currentLast > 0L && System.currentTimeMillis() - currentLast < INTERVAL_MS) return@withLock
                    runCatching {
                        val dir = app.getExternalFilesDir("backups") ?: File(app.filesDir, "backups")
                        if (!dir.exists() && !dir.mkdirs()) error("Cannot create backup directory")
                        val file = uniqueBackupFile(dir, System.currentTimeMillis())
                        val tmpFile = File(dir, "${file.name}.tmp")
                        val dao = AppDatabase.get(app).messageDao()
                        try {
                            BackupAndExportManager.writeJsonBackupToUri(app, Uri.fromFile(tmpFile), dao)
                            if (!tmpFile.renameTo(file)) {
                                tmpFile.copyTo(file, overwrite = true)
                                tmpFile.delete()
                            }
                        } catch (t: Throwable) {
                            runCatching { tmpFile.delete() }
                            throw t
                        }
                        rotateBackups(dir)
                        // Write the timestamp ONLY after the backup actually succeeded so a
                        // failed backup does not suppress retries for 24h.
                        sp.edit().putLong(KEY_LAST_AUTO_BACKUP, System.currentTimeMillis()).apply()
                    }.onFailure {
                        fileCleanupFailed(it)
                    }
                }
            }
        }.onFailure { Log.w(TAG, "Auto backup schedule failed", it) }
    }

    private fun uniqueBackupFile(dir: File, now: Long): File {
        var candidate = File(dir, "$AUTO_BACKUP_PREFIX$now.json")
        var suffix = 1
        while (candidate.exists()) {
            candidate = File(dir, "$AUTO_BACKUP_PREFIX${now}_$suffix.json")
            suffix++
        }
        return candidate
    }

    private fun fileCleanupFailed(t: Throwable) {
        Log.w(TAG, "Auto backup failed", t)
    }

    private fun rotateBackups(dir: File) {
        val backups = dir.listFiles()
            ?.filter { it.name.startsWith(AUTO_BACKUP_PREFIX) && it.name.endsWith(".json") }
            ?.sortedBy { parseBackupTimestamp(it.name) }
            ?: return
        if (backups.size <= KEEP_BACKUPS) return
        backups.take(backups.size - KEEP_BACKUPS).forEach { runCatching { it.delete() } }
    }

    /** Sort by the timestamp encoded in the filename, not by the filesystem's lastModified(). */
    private fun parseBackupTimestamp(name: String): Long {
        val afterPrefix = name.removePrefix(AUTO_BACKUP_PREFIX).substringBefore('.')
        val base = afterPrefix.substringBefore('_')
        return base.toLongOrNull() ?: 0L
    }
}
