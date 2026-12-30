package com.mohit.officemsgsorter.rules

import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.SavedMessageEntity
import com.mohit.officemsgsorter.storage.computeContentHash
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

    /**
     * Shift assignment uses the same [timeZone] and hour boundaries (08-15 / 16-23 / 00-07)
     * as [shiftLabelForTimestamp] and the Shift column of [buildCsvExport].
     * Callers that compare filter labels with exported CSV rows should pass the same zone.
     */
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

    /**
     * Builds CSV using [timeZone] consistently for both the DateTime column and the
     * human-readable Shift label (matching [matchesShift] / [shiftLabelForTimestamp]).
     */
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
        // Neutralize spreadsheet formula injection (e.g. =HYPERLINK, +cmd, -1+1, @SUM)
        // before CSV quoting by prefixing a single apostrophe.
        val safe = if (value.isNotEmpty() && value.first() in "=+-@\t\r") "'$value" else value
        val needsQuote = safe.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
        if (!needsQuote) return safe
        return "\"${safe.replace("\"", "\"\"")}\""
    }

    fun buildJsonBackup(bundle: BackupBundle): String {
        val root = JSONObject()
        root.put("version", bundle.version)
        root.put("exportedAt", bundle.exportedAt)
        root.put("groupKeywordsRaw", bundle.groupKeywordsRaw)
        // Always written for new backups; legacy backups lacked this field.
        root.put("ignoredKeywordsRaw", bundle.ignoredKeywordsRaw ?: "")

        val rulesArr = JSONArray()
        for (rule in bundle.customRules) {
            rulesArr.put(
                JSONObject()
                    .put("keyword", rule.keyword)
                    .put("bucket", rule.bucket.name)
            )
        }
        root.put("customRules", rulesArr)

        bundle.learnedRules?.let { learned ->
            val learnedArr = JSONArray()
            for (r in learned) {
                learnedArr.put(
                    JSONObject()
                        .put("keyword", r.keyword)
                        .put("bucket", r.bucket.name)
                        .put("hits", r.hits)
                        .put("createdAt", r.createdAt)
                )
            }
            root.put("learnedRules", learnedArr)
        }

        bundle.tabKeywordEdits?.let { edits ->
            val editsObj = JSONObject()
            val remObj = JSONObject()
            edits.removed.filter { it.value.isNotEmpty() }.forEach { (k, v) -> remObj.put(k, JSONArray(v.distinct())) }
            val addObj = JSONObject()
            edits.added.filter { it.value.isNotEmpty() }.forEach { (k, v) -> addObj.put(k, JSONArray(v.distinct())) }
            editsObj.put("removed", remObj)
            editsObj.put("added", addObj)
            root.put("tabKeywordEdits", editsObj)
        }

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
            // Require explicit backup structure so an arbitrary JSON like {} never wipes rules.
            if (!root.has("records") && !root.has("version")) return@runCatching null
            val recordsArrCheck = root.optJSONArray("records")
            if (root.has("records") && recordsArrCheck == null) return@runCatching null

            val version = root.optInt("version", 1)
            val exportedAt = root.optLong("exportedAt", System.currentTimeMillis())
            val groupKeywordsRaw = root.optString("groupKeywordsRaw", "")
            val ignoredKeywordsRaw = if (root.has("ignoredKeywordsRaw") && !root.isNull("ignoredKeywordsRaw")) {
                root.optString("ignoredKeywordsRaw", "")
            } else {
                null
            }

            val customRules = mutableListOf<CustomKeywordRule>()
            val rulesArr = root.optJSONArray("customRules")
            if (rulesArr != null) {
                for (i in 0 until rulesArr.length()) {
                    val obj = rulesArr.optJSONObject(i) ?: continue
                    val kw = obj.optString("keyword").trim()
                    val bucketName = obj.optString("bucket").trim()
                    val bucket = MainBucket.entries.firstOrNull { it.name == bucketName }
                    if (kw.length >= 2 && bucket != null) {
                        customRules.add(CustomKeywordRule(kw, bucket))
                    }
                }
            }

            val learnedRules: List<LearnedRule>? = if (root.has("learnedRules") && !root.isNull("learnedRules")) {
                val arr = root.optJSONArray("learnedRules")
                if (arr != null) {
                    (0 until arr.length()).mapNotNull { i ->
                        val obj = arr.optJSONObject(i) ?: return@mapNotNull null
                        val kw = obj.optString("keyword").trim()
                        val bucket = MainBucket.entries.firstOrNull { it.name == obj.optString("bucket") }
                        if (kw.length >= 2 && bucket != null && !MessageClassifier.isWeakLearnedKeyword(kw)) {
                            LearnedRule(kw, bucket, obj.optInt("hits", 0), obj.optLong("createdAt", 0L))
                        } else null
                    }
                } else null
            } else null

            val tabKeywordEdits: TabKeywordEdits? = if (root.has("tabKeywordEdits") && !root.isNull("tabKeywordEdits")) {
                val editsObj = root.optJSONObject("tabKeywordEdits")
                if (editsObj != null) {
                    fun readMap(key: String): Map<String, List<String>> {
                        val sub = editsObj.optJSONObject(key) ?: return emptyMap()
                        return sub.keys().asSequence().associate { b ->
                            val a = sub.optJSONArray(b)
                            b to (0 until (a?.length() ?: 0)).mapNotNull { a?.optString(it)?.trim() }
                                .filter { it.isNotEmpty() }.distinct()
                        }
                    }
                    TabKeywordEdits(removed = readMap("removed"), added = readMap("added"))
                } else null
            } else null

            val records = mutableListOf<BackupRecord>()
            val recordsArr = root.optJSONArray("records")
            if (recordsArr != null) {
                for (i in 0 until recordsArr.length()) {
                    val obj = recordsArr.optJSONObject(i) ?: continue
                    val rawBucket = obj.optString("bucket", MainBucket.MSG_NO_FROM_TO.name)
                    val matchedBucket = MainBucket.entries.firstOrNull { it.name == rawBucket }
                    val bucket = matchedBucket?.name ?: MainBucket.MSG_NO_FROM_TO.name
                    val rawMessage = obj.optString("rawMessage", "")
                    val ts = obj.optLong("timestamp", -1L)
                    if (ts <= 0L) continue
                    val rawHash = obj.optString("contentHash", "").trim()
                    val effectiveHash = if (rawHash.isBlank() || matchedBucket == null) {
                        computeContentHash(bucket, rawMessage)
                    } else rawHash
                    records.add(
                        BackupRecord(
                            bucket = bucket,
                            subType = obj.optString("subType", SubTypes.MSG_GENERAL),
                            primaryId = obj.optString("primaryId", ""),
                            routeOrLocation = obj.optString("routeOrLocation", ""),
                            metricOrTime = obj.optString("metricOrTime", ""),
                            extraTag = obj.optString("extraTag", ""),
                            groupName = obj.optString("groupName", ""),
                            rawMessage = rawMessage,
                            contentHash = effectiveHash,
                            timestamp = ts,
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
                records = records,
                ignoredKeywordsRaw = ignoredKeywordsRaw,
                learnedRules = learnedRules,
                tabKeywordEdits = tabKeywordEdits
            )
        }.getOrNull()
    }
}
