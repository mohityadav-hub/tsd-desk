package com.mohit.officemsgsorter.rules

import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.SavedMessageEntity
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object DeskHelpers {
    private val markdownCleanRegex = Regex("[*_~`]")
    private val whitespaceRegex = Regex("\\s+")
    private val rakeRegex = Regex("(?i)\\bRake(?:\\s*No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9][A-Z0-9/\\-\\s]{1,17}?)(?=[,\\n.;)]|$)")
    private val icFallbackRegex = Regex("(?i)\\b(IC[\\s\\-]?\\d{4})\\b")
    private val dtcRegex = Regex("(?i)\\bDTC(?:\\s*No\\.?)?\\s*[:\\-]?\\s*(\\d{5,7}(?:/\\d{2,6})?)")
    private val coachRegex = Regex("(?i)\\bCoach(?:\\s*No\\.?)?\\s*[:\\-]?\\s*((?:[A-Z]{1,3}\\-?\\d{1,4}|\\d{5,7})(?:\\s*/\\s*(?:[A-Z]{1,3}\\-?\\d{1,4}|\\d{5,7}))?)")
    private val phoneRegex = Regex("(?i)(?:(?:\\+?91[\\s\\-]?)?\\b([6-9]\\d{9})\\b|\\b(?:Mob|Ph|Phone|Contact|CUG)\\.?\\s*[:\\-]?\\s*(?:\\+?91[\\s\\-]?)?([6-9]\\d{9})\\b)")

    fun parseGroupKeywords(raw: String?, fallback: String = AppPrefs.DEFAULT_GROUP_KEYWORD): List<String> {
        val tokens = (raw ?: "")
            .split(',', '\n', ';')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinctBy { it.lowercase(Locale.ROOT) }
        return tokens.ifEmpty { listOf(fallback) }
    }

    fun matchesShift(
        timestampMillis: Long,
        shift: DutyShift,
        timeZone: TimeZone = TimeZone.getDefault()
    ): Boolean {
        if (shift == DutyShift.ALL) return true
        val hour = Calendar.getInstance(timeZone).apply {
            timeInMillis = timestampMillis
        }.get(Calendar.HOUR_OF_DAY)
        return when (shift) {
            DutyShift.ALL -> true
            DutyShift.MORNING -> hour in 8..15
            DutyShift.EVENING -> hour in 16..23
            DutyShift.NIGHT -> hour in 0..7
        }
    }

    fun shiftLabelForTimestamp(
        timestampMillis: Long,
        timeZone: TimeZone = TimeZone.getDefault()
    ): String {
        val hour = Calendar.getInstance(timeZone).apply {
            timeInMillis = timestampMillis
        }.get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 8..15 -> "Morning (08-16)"
            in 16..23 -> "Evening (16-24)"
            else -> "Night (00-08)"
        }
    }

    fun parseCustomKeywordRules(raw: String?): List<CustomKeywordRule> {
        if (raw.isNullOrBlank()) return emptyList()
        return raw.lineSequence()
            .map { it.trim() }
            .filter { it.contains('|') }
            .mapNotNull { line ->
                val idx = line.lastIndexOf('|')
                val kw = line.substring(0, idx).trim()
                val bucketName = line.substring(idx + 1).trim()
                val bucket = MainBucket.entries.firstOrNull { it.name == bucketName }
                if (bucket != null && kw.length >= 2) CustomKeywordRule(kw, bucket) else null
            }
            .distinctBy { it.keyword.lowercase(Locale.ROOT) to it.bucket }
            .toList()
    }

    fun serializeCustomKeywordRules(rules: List<CustomKeywordRule>): String {
        return rules
            .distinctBy { it.keyword.lowercase(Locale.ROOT) to it.bucket }
            .joinToString("\n") {
                "${it.keyword.replace("|", " ").trim()}|${it.bucket.name}"
            }
    }

    fun extractMessageHighlights(rawMessage: String): ExtractedMessageHighlights {
        val clean = markdownCleanRegex.replace(rawMessage, "")
        val rake = rakeRegex.findAll(clean)
            .mapNotNull { m ->
                val candidate = whitespaceRegex.replace(m.groupValues[1].trim(), " ")
                if (candidate.any { it.isDigit() }) candidate.uppercase(Locale.ROOT) else null
            }
            .firstOrNull()
            ?: icFallbackRegex.find(clean)?.groupValues?.getOrNull(1)
                ?.uppercase(Locale.ROOT)?.replace(" ", "")

        val dtc = dtcRegex.find(clean)?.groupValues?.getOrNull(1)?.trim()

        val coaches = coachRegex.findAll(clean)
            .flatMap { m -> m.groupValues[1].split('/').map { it.trim().uppercase(Locale.ROOT) } }
            .filter { it.isNotEmpty() }
            .distinct()
            .toList()

        val phones = extractPhoneNumbers(clean)
        return ExtractedMessageHighlights(
            rake = rake,
            dtc = dtc,
            coaches = coaches,
            phoneNumbers = phones
        )
    }

    fun extractPhoneNumbers(text: String): List<String> {
        return phoneRegex.findAll(text)
            .mapNotNull { match ->
                val p1 = match.groupValues.getOrNull(1).orEmpty()
                val p2 = match.groupValues.getOrNull(2).orEmpty()
                p1.ifEmpty { p2 }.takeIf { it.length == 10 }
            }
            .distinct()
            .toList()
    }

    fun buildCsvExport(
        messages: List<SavedMessageEntity>,
        pinnedIds: Set<Long>,
        doneIds: Set<Long>,
        remarks: Map<Long, String>,
        timeZone: TimeZone = TimeZone.getDefault()
    ): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).apply {
            this.timeZone = timeZone
        }
        val sorted = messages.sortedWith(compareByDescending<SavedMessageEntity> { it.timestamp }.thenByDescending { it.id })
        val sb = StringBuilder()
        sb.appendLine("ID,DateTime,Shift,Bucket,SubType,PrimaryID,RouteOrLocation,MetricOrTime,ExtraTag,Group,Pinned,Done,Remark,RawMessage")
        for (msg in sorted) {
            val fields = listOf(
                msg.id.toString(),
                sdf.format(Date(msg.timestamp)),
                shiftLabelForTimestamp(msg.timestamp, timeZone),
                msg.bucket,
                msg.subType,
                msg.primaryId,
                msg.routeOrLocation,
                msg.metricOrTime,
                msg.extraTag,
                msg.groupName,
                if (pinnedIds.contains(msg.id)) "Yes" else "No",
                if (doneIds.contains(msg.id)) "Yes" else "No",
                remarks[msg.id].orEmpty(),
                msg.rawMessage
            )
            sb.appendLine(fields.joinToString(",") { escapeCsv(it) })
        }
        return sb.toString()
    }

    private fun escapeCsv(value: String): String {
        val needsQuote = value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
        if (!needsQuote) return value
        return "\"${value.replace("\"", "\"\"")}\""
    }

    fun buildJsonBackup(bundle: BackupBundle): String {
        val root = JSONObject()
        root.put("version", bundle.version)
        root.put("exportedAt", bundle.exportedAt)
        root.put("groupKeywordsRaw", bundle.groupKeywordsRaw)

        val rulesArr = JSONArray()
        for (rule in bundle.customRules) {
            rulesArr.put(
                JSONObject()
                    .put("keyword", rule.keyword)
                    .put("bucket", rule.bucket.name)
            )
        }
        root.put("customRules", rulesArr)

        val recordsArr = JSONArray()
        for (rec in bundle.records) {
            recordsArr.put(
                JSONObject()
                    .put("bucket", rec.bucket)
                    .put("subType", rec.subType)
                    .put("primaryId", rec.primaryId)
                    .put("routeOrLocation", rec.routeOrLocation)
                    .put("metricOrTime", rec.metricOrTime)
                    .put("extraTag", rec.extraTag)
                    .put("groupName", rec.groupName)
                    .put("rawMessage", rec.rawMessage)
                    .put("contentHash", rec.contentHash)
                    .put("timestamp", rec.timestamp)
                    .put("isPinned", rec.isPinned)
                    .put("isDone", rec.isDone)
                    .put("remark", rec.remark)
            )
        }
        root.put("records", recordsArr)
        return root.toString(2)
    }

    fun parseJsonBackup(jsonText: String): BackupBundle? {
        return runCatching {
            val root = JSONObject(jsonText)
            val version = root.optInt("version", 1)
            val exportedAt = root.optLong("exportedAt", System.currentTimeMillis())
            val groupKeywordsRaw = root.optString("groupKeywordsRaw", "")

            val customRules = mutableListOf<CustomKeywordRule>()
            val rulesArr = root.optJSONArray("customRules")
            if (rulesArr != null) {
                for (i in 0 until rulesArr.length()) {
                    val obj = rulesArr.optJSONObject(i) ?: continue
                    val kw = obj.optString("keyword").trim()
                    val bucketName = obj.optString("bucket").trim()
                    val bucket = MainBucket.entries.firstOrNull { it.name == bucketName }
                    if (kw.isNotEmpty() && bucket != null) {
                        customRules.add(CustomKeywordRule(kw, bucket))
                    }
                }
            }

            val records = mutableListOf<BackupRecord>()
            val recordsArr = root.optJSONArray("records")
            if (recordsArr != null) {
                for (i in 0 until recordsArr.length()) {
                    val obj = recordsArr.optJSONObject(i) ?: continue
                    records.add(
                        BackupRecord(
                            bucket = obj.optString("bucket", MainBucket.MSG_NO_FROM_TO.name),
                            subType = obj.optString("subType", SubTypes.MSG_GENERAL),
                            primaryId = obj.optString("primaryId", ""),
                            routeOrLocation = obj.optString("routeOrLocation", ""),
                            metricOrTime = obj.optString("metricOrTime", ""),
                            extraTag = obj.optString("extraTag", ""),
                            groupName = obj.optString("groupName", ""),
                            rawMessage = obj.optString("rawMessage", ""),
                            contentHash = obj.optString("contentHash", ""),
                            timestamp = obj.optLong("timestamp", System.currentTimeMillis()),
                            isPinned = obj.optBoolean("isPinned", false),
                            isDone = obj.optBoolean("isDone", false),
                            remark = obj.optString("remark", "")
                        )
                    )
                }
            }

            BackupBundle(
                version = version,
                exportedAt = exportedAt,
                groupKeywordsRaw = groupKeywordsRaw,
                customRules = customRules,
                records = records
            )
        }.getOrNull()
    }
}
