package com.mohit.officemsgsorter.storage

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.mohit.officemsgsorter.rules.BackupBundle
import com.mohit.officemsgsorter.rules.BackupRecord
import com.mohit.officemsgsorter.rules.CustomKeywordRule
import com.mohit.officemsgsorter.rules.DeskHelpers
import com.mohit.officemsgsorter.rules.LearnedRule
import com.mohit.officemsgsorter.rules.TabKeywordEdits
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object BackupAndExportManager {
    private const val MAX_CACHED_CSV_EXPORTS = 3

    private data class BackupSnapshot(
        val rows: List<SavedMessageEntity>,
        val pinned: Set<Long>,
        val done: Set<Long>,
        val remarks: Map<Long, String>,
        val groupKeywordsRaw: String,
        val customRules: List<CustomKeywordRule>,
        val ignoredKeywordsRaw: String,
        val learnedRules: List<LearnedRule>,
        val tabKeywordEdits: TabKeywordEdits
    )

    /**
     * [timeZone] is used consistently by [DeskHelpers.buildCsvExport] for both the
     * DateTime column and the Shift label. Defaults to the device zone.
     */
    fun createAndShareCsv(
        context: Context,
        titleSlug: String,
        messages: List<SavedMessageEntity>,
        pinnedIds: Set<Long>,
        doneIds: Set<Long>,
        remarks: Map<Long, String>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Boolean {
        return runCatching {
            val csv = DeskHelpers.buildCsvExport(messages, pinnedIds, doneIds, remarks, timeZone)
            val dir = File(context.cacheDir, "exports").apply { if (!exists()) mkdirs() }
            val stamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
            val safeSlug = titleSlug.replace(Regex("[^A-Za-z0-9_-]"), "_").take(24).ifBlank { "TSD_Desk" }
            val file = File(dir, "${safeSlug}_$stamp.csv")
            file.writeText(csv, Charsets.UTF_8)
            // Rotate old share-cache CSVs so repeated exports don't fill the cache directory.
            rotateCsvCache(dir)
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/csv"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "TSD Desk Export ($stamp)")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Share CSV Report"))
            true
        }.getOrDefault(false)
    }

    private fun rotateCsvCache(dir: File) {
        runCatching {
            dir.listFiles { f -> f.isFile && f.name.endsWith(".csv", ignoreCase = true) }
                ?.sortedByDescending { it.lastModified() }
                ?.drop(MAX_CACHED_CSV_EXPORTS)
                ?.forEach { runCatching { it.delete() } }
        }
    }

    /** Uses the same [timeZone] for the exported DateTime and Shift columns. */
    suspend fun writeCsvToUri(
        context: Context,
        uri: Uri,
        messages: List<SavedMessageEntity>,
        pinnedIds: Set<Long>,
        doneIds: Set<Long>,
        remarks: Map<Long, String>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val csv = DeskHelpers.buildCsvExport(messages, pinnedIds, doneIds, remarks, timeZone)
            context.contentResolver.openOutputStream(uri)?.use { out ->
                out.write(csv.toByteArray(Charsets.UTF_8))
                true
            } ?: false
        }.getOrDefault(false)
    }

    suspend fun writeJsonBackupToUri(
        context: Context,
        uri: Uri,
        dao: MessageDao
    ): Int = withContext(Dispatchers.IO) {
        // Snapshot DB rows and metadata under the shared write lock for a consistent backup.
        val snapshot = dbWriteMutex.withLock {
            BackupSnapshot(
                rows = dao.getAllOnce(),
                pinned = AppPrefs.getPinnedIds(context),
                done = AppPrefs.getDoneIds(context),
                remarks = AppPrefs.getRemarks(context),
                groupKeywordsRaw = AppPrefs.getTargetGroupKeyword(context),
                customRules = AppPrefs.getCustomRules(context),
                ignoredKeywordsRaw = AppPrefs.getIgnoredKeywords(context).joinToString("\n"),
                learnedRules = AppPrefs.getLearnedRules(context),
                tabKeywordEdits = AppPrefs.getTabKeywordEdits(context)
            )
        }
        val all = snapshot.rows
        val pinned = snapshot.pinned
        val done = snapshot.done
        val remarks = snapshot.remarks
        val bundle = BackupBundle(
            version = 2,
            exportedAt = System.currentTimeMillis(),
            groupKeywordsRaw = snapshot.groupKeywordsRaw,
            customRules = snapshot.customRules,
            ignoredKeywordsRaw = snapshot.ignoredKeywordsRaw,
            learnedRules = snapshot.learnedRules,
            tabKeywordEdits = snapshot.tabKeywordEdits,
            records = all.map { m ->
                BackupRecord(
                    bucket = m.bucket,
                    subType = m.subType,
                    primaryId = m.primaryId,
                    routeOrLocation = m.routeOrLocation,
                    metricOrTime = m.metricOrTime,
                    extraTag = m.extraTag,
                    groupName = m.groupName,
                    rawMessage = m.rawMessage,
                    contentHash = m.contentHash,
                    timestamp = m.timestamp,
                    isPinned = pinned.contains(m.id),
                    isDone = done.contains(m.id),
                    remark = remarks[m.id].orEmpty()
                )
            }
        )
        val json = DeskHelpers.buildJsonBackup(bundle)
        context.contentResolver.openOutputStream(uri)?.use { out ->
            out.write(json.toByteArray(Charsets.UTF_8))
        } ?: error("Cannot open output stream for backup")
        all.size
    }

    suspend fun restoreJsonBackupFromUri(
        context: Context,
        uri: Uri,
        dao: MessageDao
    ): RestoreSummary = withContext(Dispatchers.IO) {
        // Hold the same lock used by upsertSmart / dedup / reclassify so restore cannot
        // interleave with other DB + metadata mutations.
        dbWriteMutex.withLock {
            val jsonText = context.contentResolver.openInputStream(uri)?.use {
                it.bufferedReader(Charsets.UTF_8).readText()
            }.orEmpty()
            val bundle = DeskHelpers.parseJsonBackup(jsonText)
                ?: return@withLock RestoreSummary(0, 0, 0, 0, 0)

            if (bundle.groupKeywordsRaw.isNotBlank()) {
                AppPrefs.setTargetGroupKeyword(context, bundle.groupKeywordsRaw)
            }
            // Restore is authoritative for custom rules: replace wholesale (including
            // clearing them when the backup has none) so repeated restores converge.
            AppPrefs.saveCustomRules(context, bundle.customRules)
            // Legacy backups lack ignoredKeywordsRaw; only overwrite existing noise
            // keywords when the field is explicitly present in the JSON.
            bundle.ignoredKeywordsRaw?.let { raw ->
                AppPrefs.saveIgnoredKeywords(context, AppPrefs.parseIgnoredKeywords(raw))
            }
            bundle.learnedRules?.let { rules ->
                AppPrefs.saveLearnedRules(context, rules)
            }
            bundle.tabKeywordEdits?.let { edits ->
                AppPrefs.saveTabKeywordEdits(context, edits)
            }
            AppPrefs.syncClassifierKeyword(context)

            val existingByHash = dao.getAllOnce().associateBy { it.contentHash }.toMutableMap()
            val pinned = AppPrefs.getPinnedIds(context).toMutableSet()
            val done = AppPrefs.getDoneIds(context).toMutableSet()
            val remarks = AppPrefs.getRemarks(context).toMutableMap()

            var inserted = 0
            var updated = 0
            var skipped = 0

            // Deduplicate backup records by contentHash, preferring the latest timestamp.
            val dedupedRecords = bundle.records
                .groupBy { it.contentHash }
                .values
                .map { group -> group.maxByOrNull { it.timestamp } ?: group.first() }
            for (rec in dedupedRecords) {
                val entity = SavedMessageEntity(
                    id = 0L,
                    bucket = rec.bucket,
                    subType = rec.subType,
                    primaryId = rec.primaryId,
                    routeOrLocation = rec.routeOrLocation,
                    metricOrTime = rec.metricOrTime,
                    extraTag = rec.extraTag,
                    groupName = rec.groupName,
                    rawMessage = rec.rawMessage,
                    contentHash = rec.contentHash,
                    timestamp = rec.timestamp
                )
                val existing = existingByHash[rec.contentHash]
                val targetId = if (existing != null) {
                    val updatedEntity = entity.copy(id = existing.id)
                    dao.update(updatedEntity)
                    existingByHash[rec.contentHash] = updatedEntity
                    updated++
                    existing.id
                } else {
                    val newId = dao.insertIfNew(entity)
                    if (newId > 0L) {
                        inserted++
                        existingByHash[rec.contentHash] = entity.copy(id = newId)
                        newId
                    } else {
                        skipped++
                        -1L
                    }
                }
                if (targetId > 0L) {
                    // Reconcile flags for restored IDs: a backup entry that is unpinned,
                    // undone or has a cleared remark removes the stale local flag.
                    // Metadata for IDs not present in the backup stays untouched.
                    if (rec.isPinned) pinned.add(targetId) else pinned.remove(targetId)
                    if (rec.isDone) done.add(targetId) else done.remove(targetId)
                    if (rec.remark.isNotBlank()) remarks[targetId] = rec.remark else remarks.remove(targetId)
                }
            }

            AppPrefs.setPinnedIds(context, pinned)
            AppPrefs.setDoneIds(context, done)
            AppPrefs.setRemarksMap(context, remarks)

            RestoreSummary(
                totalRecords = bundle.records.size,
                inserted = inserted,
                updated = updated,
                skipped = skipped,
                customRulesRestored = bundle.customRules.size
            )
        }
    }
}
