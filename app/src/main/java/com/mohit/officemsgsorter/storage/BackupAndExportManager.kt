package com.mohit.officemsgsorter.storage

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.mohit.officemsgsorter.rules.BackupBundle
import com.mohit.officemsgsorter.rules.BackupRecord
import com.mohit.officemsgsorter.rules.DeskHelpers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object BackupAndExportManager {
    fun createAndShareCsv(
        context: Context,
        titleSlug: String,
        messages: List<SavedMessageEntity>,
        pinnedIds: Set<Long>,
        doneIds: Set<Long>,
        remarks: Map<Long, String>
    ): Boolean {
        return runCatching {
            val csv = DeskHelpers.buildCsvExport(messages, pinnedIds, doneIds, remarks)
            val dir = File(context.cacheDir, "exports").apply { if (!exists()) mkdirs() }
            val stamp = SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(Date())
            val safeSlug = titleSlug.replace(Regex("[^A-Za-z0-9_-]"), "_").take(24).ifBlank { "TSD_Desk" }
            val file = File(dir, "${safeSlug}_$stamp.csv")
            file.writeText(csv, Charsets.UTF_8)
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

    suspend fun writeCsvToUri(
        context: Context,
        uri: Uri,
        messages: List<SavedMessageEntity>,
        pinnedIds: Set<Long>,
        doneIds: Set<Long>,
        remarks: Map<Long, String>
    ): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val csv = DeskHelpers.buildCsvExport(messages, pinnedIds, doneIds, remarks)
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
        val all = dao.getAllOnce()
        val pinned = AppPrefs.getPinnedIds(context)
        val done = AppPrefs.getDoneIds(context)
        val remarks = AppPrefs.getRemarks(context)
        val bundle = BackupBundle(
            version = 1,
            exportedAt = System.currentTimeMillis(),
            groupKeywordsRaw = AppPrefs.getTargetGroupKeyword(context),
            customRules = AppPrefs.getCustomRules(context),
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
        val jsonText = context.contentResolver.openInputStream(uri)?.use {
            it.bufferedReader(Charsets.UTF_8).readText()
        }.orEmpty()
        val bundle = DeskHelpers.parseJsonBackup(jsonText)
            ?: return@withContext RestoreSummary(0, 0, 0, 0, 0)

        if (bundle.groupKeywordsRaw.isNotBlank()) {
            AppPrefs.setTargetGroupKeyword(context, bundle.groupKeywordsRaw)
        }
        if (bundle.customRules.isNotEmpty()) {
            AppPrefs.saveCustomRules(context, bundle.customRules)
        }

        val existingByHash = dao.getAllOnce().associateBy { it.contentHash }.toMutableMap()
        val pinned = AppPrefs.getPinnedIds(context).toMutableSet()
        val done = AppPrefs.getDoneIds(context).toMutableSet()
        val remarks = AppPrefs.getRemarks(context).toMutableMap()

        var inserted = 0
        var updated = 0
        var skipped = 0

        for (rec in bundle.records) {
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
                if (rec.isPinned) pinned.add(targetId)
                if (rec.isDone) done.add(targetId)
                if (rec.remark.isNotBlank()) remarks[targetId] = rec.remark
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
