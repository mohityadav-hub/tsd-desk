package com.mohit.officemsgsorter.storage

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.os.PowerManager
import androidx.core.app.NotificationManagerCompat
import com.mohit.officemsgsorter.rules.ClassificationResult
import com.mohit.officemsgsorter.rules.CustomKeywordRule
import com.mohit.officemsgsorter.rules.DeskHelpers
import com.mohit.officemsgsorter.rules.LearnedRule
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.SkippedMessage
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.rules.SubTypes
import com.mohit.officemsgsorter.rules.TabKeywordEdits
import org.json.JSONArray
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.security.MessageDigest
import java.util.Locale

enum class ThemeMode(val label: String) {
    EMERALD_EXPRESS("Emerald Express"),
    MIDNIGHT_BLAZE("Midnight Blaze"),
    ROYAL_SAFRON("Royal Saffron")
}

object AppPrefs {
    const val DEFAULT_GROUP_KEYWORD = "Control Room TSD/SSB"
    private const val PREFS_NAME = "tsd_desk_prefs"

    private const val KEY_THEME_MODE = "theme_mode"
    private const val KEY_FONT_SCALE = "app_font_scale"
    const val MIN_FONT_SCALE = 0.80f
    const val MAX_FONT_SCALE = 1.40f
    const val FONT_SCALE_STEP = 0.10f
    private const val KEY_PINNED_IDS = "pinned_message_ids"
    private const val KEY_DONE_IDS = "done_message_ids"
    private const val KEY_REMARKS_JSON = "message_remarks_json"
    private const val KEY_CRITICAL_ALERTS = "critical_alerts_enabled"
    private const val KEY_MESSAGE_ALERTS = "message_alerts_enabled"
    private const val KEY_CUSTOM_RULES = "custom_keyword_rules"
    private const val KEY_LAST_SEEN_JSON = "bucket_last_seen_json"
    private const val KEY_WATCHED_FOLDER_URI = "watched_docs_folder_uri"
    private const val KEY_SCANNED_DOC_KEYS = "scanned_doc_keys"
    private const val KEY_AUTO_SCAN_PERMISSION_ASKED = "auto_scan_permission_asked"
    private const val KEY_GROUP_KEYWORD = "target_group_keyword"
    private const val KEY_IGNORED_KEYWORDS = "ignored_noise_keywords"
    private const val KEY_TAB_KEYWORD_EDITS = "tab_keyword_edits_json"
    private const val KEY_LEARNED_RULES = "learned_rules_json"
    private const val KEY_SKIPPED_INBOX = "skipped_inbox_json"
    private const val MAX_SKIPPED_INBOX = 200
    private val prefsLock = Any()

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getThemeMode(context: Context): ThemeMode {
        val raw = prefs(context).getString(KEY_THEME_MODE, ThemeMode.EMERALD_EXPRESS.name)
        return ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.EMERALD_EXPRESS
    }

    fun setThemeMode(context: Context, mode: ThemeMode) {
        prefs(context).edit().putString(KEY_THEME_MODE, mode.name).apply()
    }

    fun getFontScale(context: Context): Float {
        return prefs(context).getFloat(KEY_FONT_SCALE, 1.0f).coerceIn(MIN_FONT_SCALE, MAX_FONT_SCALE)
    }

    fun setFontScale(context: Context, scale: Float) {
        val clamped = (kotlin.math.round(scale * 10f) / 10f).coerceIn(MIN_FONT_SCALE, MAX_FONT_SCALE)
        prefs(context).edit().putFloat(KEY_FONT_SCALE, clamped).apply()
    }

    fun getPinnedIds(context: Context): Set<Long> = readLongSet(context, KEY_PINNED_IDS)

    fun setPinnedIds(context: Context, ids: Set<Long>) = writeLongSet(context, KEY_PINNED_IDS, ids)

    fun togglePinnedId(context: Context, id: Long): Set<Long> = synchronized(prefsLock) {
        val next = getPinnedIds(context).toMutableSet()
        if (!next.add(id)) next.remove(id)
        setPinnedIds(context, next)
        next
    }

    fun markPinnedId(context: Context, id: Long): Set<Long> = synchronized(prefsLock) {
        val next = getPinnedIds(context).toMutableSet()
        if (next.add(id)) setPinnedIds(context, next)
        next
    }

    fun getDoneIds(context: Context): Set<Long> = readLongSet(context, KEY_DONE_IDS)

    fun setDoneIds(context: Context, ids: Set<Long>) = writeLongSet(context, KEY_DONE_IDS, ids)

    fun toggleDoneId(context: Context, id: Long): Set<Long> = synchronized(prefsLock) {
        val next = getDoneIds(context).toMutableSet()
        if (!next.add(id)) next.remove(id)
        setDoneIds(context, next)
        next
    }

    fun markDoneId(context: Context, id: Long): Set<Long> = synchronized(prefsLock) {
        val next = getDoneIds(context).toMutableSet()
        if (next.add(id)) setDoneIds(context, next)
        next
    }

    private fun readLongSet(context: Context, key: String): Set<Long> {
        return prefs(context).getStringSet(key, emptySet())
            ?.mapNotNull { it.toLongOrNull() }
            ?.toSet()
            ?: emptySet()
    }

    private fun writeLongSet(context: Context, key: String, ids: Set<Long>) {
        prefs(context).edit().putStringSet(key, ids.map { it.toString() }.toSet()).apply()
    }

    fun getRemarks(context: Context): Map<Long, String> {
        val raw = prefs(context).getString(KEY_REMARKS_JSON, null) ?: return emptyMap()
        return runCatching {
            val obj = JSONObject(raw)
            val map = linkedMapOf<Long, String>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val id = k.toLongOrNull() ?: continue
                val value = obj.optString(k).trim()
                if (value.isNotEmpty()) map[id] = value
            }
            map
        }.getOrDefault(emptyMap())
    }

    fun setRemark(context: Context, id: Long, remark: String): Map<Long, String> = synchronized(prefsLock) {
        val next = getRemarks(context).toMutableMap()
        val trimmed = remark.trim()
        if (trimmed.isEmpty()) next.remove(id) else next[id] = trimmed
        setRemarksMap(context, next)
        next
    }

    fun setRemarksMap(context: Context, map: Map<Long, String>) {
        val obj = JSONObject()
        map.forEach { (id, text) ->
            val clean = text.trim()
            if (clean.isNotEmpty()) obj.put(id.toString(), clean)
        }
        prefs(context).edit().putString(KEY_REMARKS_JSON, obj.toString()).apply()
    }

    fun isCriticalAlertsEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_CRITICAL_ALERTS, true)

    fun setCriticalAlertsEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_CRITICAL_ALERTS, enabled).apply()
    }

    fun isMessageAlertsEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_MESSAGE_ALERTS, true)

    fun setMessageAlertsEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_MESSAGE_ALERTS, enabled).apply()
    }

    fun getCustomRules(context: Context): List<CustomKeywordRule> {
        val raw = prefs(context).getString(KEY_CUSTOM_RULES, "")
        return DeskHelpers.parseCustomKeywordRules(raw)
    }

    fun saveCustomRules(context: Context, rules: List<CustomKeywordRule>) {
        val serialized = DeskHelpers.serializeCustomKeywordRules(rules)
        prefs(context).edit().putString(KEY_CUSTOM_RULES, serialized).apply()
        // Use the sanitized persisted form so live classification matches post-restart behavior.
        MessageClassifier.customKeywordRules = getCustomRules(context)
    }

    fun getLastSeenBucketTimes(context: Context): Map<String, Long> {
        val raw = prefs(context).getString(KEY_LAST_SEEN_JSON, null) ?: return emptyMap()
        return runCatching {
            val obj = JSONObject(raw)
            val map = linkedMapOf<String, Long>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                map[k] = obj.optLong(k, 0L)
            }
            map
        }.getOrDefault(emptyMap())
    }

    fun markBucketSeen(context: Context, bucket: MainBucket, timestampMillis: Long = System.currentTimeMillis()): Map<String, Long> = synchronized(prefsLock) {
        val map = getLastSeenBucketTimes(context).toMutableMap()
        val prev = map[bucket.name] ?: 0L
        map[bucket.name] = maxOf(prev, timestampMillis)
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        prefs(context).edit().putString(KEY_LAST_SEEN_JSON, obj.toString()).apply()
        map
    }

    fun getWatchedFolderUri(context: Context): String? =
        prefs(context).getString(KEY_WATCHED_FOLDER_URI, null)?.takeIf { it.isNotBlank() }

    fun setWatchedFolderUri(context: Context, uriString: String?) {
        prefs(context).edit().apply {
            if (uriString.isNullOrBlank()) remove(KEY_WATCHED_FOLDER_URI)
            else putString(KEY_WATCHED_FOLDER_URI, uriString)
        }.apply()
    }

    private const val KEY_SCANNED_DOC_KEYS_ORDERED = "scanned_doc_keys_ordered"

    private fun readOrderedDocKeysLocked(context: Context): MutableList<String> {
        val sp = prefs(context)
        val raw = sp.getString(KEY_SCANNED_DOC_KEYS_ORDERED, null)
        if (!raw.isNullOrBlank()) {
            return runCatching {
                val arr = JSONArray(raw)
                (0 until arr.length()).mapNotNull { arr.optString(it).takeIf(String::isNotBlank) }.toMutableList()
            }.getOrElse { mutableListOf() }
        }
        // One-time fallback to legacy unordered string-set
        return sp.getStringSet(KEY_SCANNED_DOC_KEYS, emptySet())
            ?.filter { it.isNotBlank() }
            ?.toMutableList()
            ?: mutableListOf()
    }

    fun isDocKeyScanned(context: Context, key: String): Boolean = synchronized(prefsLock) {
        readOrderedDocKeysLocked(context).contains(key)
    }

    fun markDocKeyScanned(context: Context, key: String) = synchronized(prefsLock) {
        val current = readOrderedDocKeysLocked(context)
        current.remove(key)
        current.add(key)
        val trimmed = if (current.size > 400) current.takeLast(400) else current
        prefs(context).edit()
            .putString(KEY_SCANNED_DOC_KEYS_ORDERED, JSONArray(trimmed).toString())
            .remove(KEY_SCANNED_DOC_KEYS)
            .apply()
    }

    fun wasAutoScanPermissionAsked(context: Context): Boolean =
        prefs(context).getBoolean(KEY_AUTO_SCAN_PERMISSION_ASKED, false)

    fun markAutoScanPermissionAsked(context: Context) {
        prefs(context).edit().putBoolean(KEY_AUTO_SCAN_PERMISSION_ASKED, true).apply()
    }

    fun clearMessageMetadata(context: Context, id: Long) {
        val pinned = getPinnedIds(context).toMutableSet().apply { remove(id) }
        val done = getDoneIds(context).toMutableSet().apply { remove(id) }
        val remarks = getRemarks(context).toMutableMap().apply { remove(id) }
        setPinnedIds(context, pinned)
        setDoneIds(context, done)
        setRemarksMap(context, remarks)
    }

    fun clearAllMessageMetadata(context: Context) {
        prefs(context).edit()
            .remove(KEY_PINNED_IDS)
            .remove(KEY_DONE_IDS)
            .remove(KEY_REMARKS_JSON)
            .apply()
    }

    fun isBatteryOptimizationIgnored(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return false
        return pm.isIgnoringBatteryOptimizations(context.packageName)
    }

    fun getTargetGroupKeyword(context: Context): String {
        val raw = prefs(context).getString(KEY_GROUP_KEYWORD, DEFAULT_GROUP_KEYWORD)
        return raw?.takeIf { it.isNotBlank() } ?: DEFAULT_GROUP_KEYWORD
    }

    fun setTargetGroupKeyword(context: Context, keyword: String) {
        val clean = keyword.trim().ifEmpty { DEFAULT_GROUP_KEYWORD }
        prefs(context).edit().putString(KEY_GROUP_KEYWORD, clean).apply()
        MessageClassifier.targetGroupKeyword = clean
    }

    fun parseIgnoredKeywords(raw: String): List<String> =
        raw.split(',', '\n', ';')
            .map { it.trim() }
            .filter { it.length >= 2 }
            .distinctBy { it.lowercase(Locale.ROOT) }

    fun getIgnoredKeywords(context: Context): List<String> {
        val raw = prefs(context).getString(KEY_IGNORED_KEYWORDS, "") ?: ""
        return parseIgnoredKeywords(raw)
    }

    fun saveIgnoredKeywords(context: Context, keywords: List<String>) {
        val clean = parseIgnoredKeywords(keywords.joinToString("\n"))
        prefs(context).edit().putString(KEY_IGNORED_KEYWORDS, clean.joinToString("\n")).apply()
        MessageClassifier.ignoredKeywords = clean
    }

    fun getTabKeywordEdits(context: Context): TabKeywordEdits {
        val raw = prefs(context).getString(KEY_TAB_KEYWORD_EDITS, "") ?: return TabKeywordEdits()
        if (raw.isBlank()) return TabKeywordEdits()
        return runCatching {
            val obj = JSONObject(raw)
            fun readMap(key: String): Map<String, List<String>> {
                val sub = obj.optJSONObject(key) ?: return emptyMap()
                return sub.keys().asSequence().associate { bucket ->
                    val arr = sub.optJSONArray(bucket)
                    bucket to (0 until (arr?.length() ?: 0)).mapNotNull { arr?.optString(it) }
                        .map { it.trim() }.filter { it.isNotEmpty() }.distinct()
                }
            }
            TabKeywordEdits(removed = readMap("removed"), added = readMap("added"))
        }.getOrDefault(TabKeywordEdits())
    }

    fun saveTabKeywordEdits(context: Context, edits: TabKeywordEdits) {
        runCatching {
            val root = JSONObject()
            fun writeMap(key: String, map: Map<String, List<String>>) {
                val sub = JSONObject()
                map.filter { it.value.isNotEmpty() }.forEach { (bucket, list) ->
                    sub.put(bucket, JSONArray(list.distinct()))
                }
                root.put(key, sub)
            }
            writeMap("removed", edits.removed)
            writeMap("added", edits.added)
            prefs(context).edit().putString(KEY_TAB_KEYWORD_EDITS, root.toString()).apply()
            MessageClassifier.tabAddedKeywords = edits.added
            MessageClassifier.tabRemovedKeywords = edits.removed
        }
    }

    fun getLearnedRules(context: Context): List<LearnedRule> {
        val raw = prefs(context).getString(KEY_LEARNED_RULES, "") ?: ""
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).mapNotNull { i ->
                val obj = arr.optJSONObject(i) ?: return@mapNotNull null
                val kw = obj.optString("keyword").trim()
                val bucket = MainBucket.entries.firstOrNull { it.name == obj.optString("bucket") }
                // Self-heal: drop boilerplate learned rules saved by older versions.
                if (kw.length < 2 || bucket == null || MessageClassifier.isWeakLearnedKeyword(kw)) null else LearnedRule(
                    keyword = kw,
                    bucket = bucket,
                    hits = obj.optInt("hits", 0),
                    createdAt = obj.optLong("createdAt", 0L)
                )
            }
        }.getOrDefault(emptyList())
    }

    fun saveLearnedRules(context: Context, rules: List<LearnedRule>) {
        runCatching {
            val arr = JSONArray()
            rules.filter { it.keyword.length >= 2 && !MessageClassifier.isWeakLearnedKeyword(it.keyword) }.forEach { r ->
                arr.put(JSONObject().put("keyword", r.keyword).put("bucket", r.bucket.name)
                    .put("hits", r.hits).put("createdAt", r.createdAt))
            }
            prefs(context).edit().putString(KEY_LEARNED_RULES, arr.toString()).apply()
            MessageClassifier.learnedRules = getLearnedRules(context)
        }
    }

    fun getSkippedInbox(context: Context): List<SkippedMessage> {
        val raw = prefs(context).getString(KEY_SKIPPED_INBOX, "") ?: ""
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).mapNotNull { i ->
                val obj = arr.optJSONObject(i) ?: return@mapNotNull null
                val text = obj.optString("text").trim()
                if (text.length < 4) null else SkippedMessage(text, obj.optLong("ts", 0L))
            }
        }.getOrDefault(emptyList())
    }

    private fun saveSkippedInbox(context: Context, items: List<SkippedMessage>) {
        runCatching {
            val arr = JSONArray()
            items.take(MAX_SKIPPED_INBOX).forEach { m ->
                arr.put(JSONObject().put("text", m.text.take(3000)).put("ts", m.timestampMillis))
            }
            prefs(context).edit().putString(KEY_SKIPPED_INBOX, arr.toString()).apply()
        }
    }

    fun recordSkippedMessage(context: Context, text: String, timestampMillis: Long = System.currentTimeMillis()) = synchronized(prefsLock) {
        val clean = text.trim()
        if (clean.length < 4) return
        val existing = getSkippedInbox(context)
        if (existing.any { it.text.equals(clean, ignoreCase = true) }) return
        saveSkippedInbox(context, listOf(SkippedMessage(clean, timestampMillis)) + existing)
    }

    fun recordSkippedMessagesBatch(context: Context, items: List<SkippedMessage>) = synchronized(prefsLock) {
        if (items.isEmpty()) return
        val existing = getSkippedInbox(context)
        val seen = existing.map { it.text.lowercase(Locale.ROOT) }.toMutableSet()
        val fresh = mutableListOf<SkippedMessage>()
        for (item in items.asReversed()) {
            val clean = item.text.trim()
            if (clean.length < 4) continue
            val key = clean.lowercase(Locale.ROOT)
            if (seen.add(key)) fresh.add(SkippedMessage(clean, item.timestampMillis))
        }
        if (fresh.isNotEmpty()) {
            saveSkippedInbox(context, fresh + existing)
        }
    }

    fun removeSkippedMessage(context: Context, text: String) = synchronized(prefsLock) {
        saveSkippedInbox(context, getSkippedInbox(context).filterNot { it.text.equals(text, ignoreCase = true) })
    }

    fun clearSkippedInbox(context: Context) = synchronized(prefsLock) {
        prefs(context).edit().remove(KEY_SKIPPED_INBOX).apply()
    }

    fun syncClassifierKeyword(context: Context): String {
        val kw = getTargetGroupKeyword(context)
        MessageClassifier.targetGroupKeyword = kw
        MessageClassifier.customKeywordRules = getCustomRules(context)
        MessageClassifier.ignoredKeywords = getIgnoredKeywords(context)
        MessageClassifier.learnedRules = getLearnedRules(context)
        val tabEdits = getTabKeywordEdits(context)
        MessageClassifier.tabAddedKeywords = tabEdits.added
        MessageClassifier.tabRemovedKeywords = tabEdits.removed
        return kw
    }

    fun isNotificationAccessEnabled(context: Context): Boolean {
        return runCatching {
            NotificationManagerCompat.getEnabledListenerPackages(context)
                .contains(context.packageName)
        }.getOrDefault(false)
    }

    private fun photoDir(context: Context): File {
        return File(context.filesDir, "captured_photos").apply {
            if (!exists()) mkdirs()
        }
    }

    fun getPhotoFileForHash(context: Context, contentHash: String): File {
        val safe = contentHash.replace(Regex("[^a-zA-Z0-9_-]"), "").take(32)
        return File(photoDir(context), "$safe.jpg")
    }

    fun savePhotoForHash(context: Context, contentHash: String, bitmap: Bitmap): File? {
        return runCatching {
            val file = getPhotoFileForHash(context, contentHash)
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 82, out)
            }
            file
        }.getOrNull()
    }

    fun deletePhotoForHash(context: Context, contentHash: String) {
        runCatching {
            val file = getPhotoFileForHash(context, contentHash)
            if (file.exists()) file.delete()
        }
    }

    fun movePhotoForHash(context: Context, oldHash: String, newHash: String) {
        if (oldHash == newHash || oldHash.isBlank() || newHash.isBlank()) return
        runCatching {
            val oldFile = getPhotoFileForHash(context, oldHash)
            if (!oldFile.exists()) return
            val newFile = getPhotoFileForHash(context, newHash)
            if (!oldFile.renameTo(newFile)) {
                oldFile.copyTo(newFile, overwrite = true)
                oldFile.delete()
            }
        }
    }
}

private val nonSenderPrefixes = setOf(
    "msg", "msg no", "message", "message no", "messagea", "m",
    "from", "to", "dt", "date", "sub", "subject", "ref", "reference", "cc",
    "train", "train no", "t.no", "t no", "truck", "truck no", "rake", "rake no",
    "div", "div/section", "section", "current location", "location", "note", "remark", "remarks",
    "attention", "time", "dep", "arr", "ic", "loco", "spic", "vb", "demu",
    "case", "incident", "detention", "report", "alert", "info", "shunting",
    "shunting program", "shunting programme"
)

private val genericPrimaryIds = setOf(
    "MSG", "VB Position", "DEMU Position", "H2 Position", "FLEET Position",
    SubTypes.TT_WRP, "Incident", "Road Truck", "Scratch Rake", "Rake Swap",
    "Trial Stock", "POH Stock", "Stock Move", "Stock"
)

private val updateOrFinalRegex = Regex(
    "\\b(final|modified|modify|revised|revise|updated|update|amended|amend|corrected|correction|superseded|supersede|instead\\s+of|read\\s+as)\\b",
    RegexOption.IGNORE_CASE
)

/** Shared write lock for DB + metadata mutations (upsert, dedup, reclassify, restore, backup snapshot). */
internal val dbWriteMutex = Mutex()

/** Deterministic SHA-256 over the bucket and normalized body; must be recomputed on any bucket/body change. */
fun computeContentHash(bucketName: String, rawBody: String): String {
    val normalized = normalizeBodyForDedup(rawBody)
    return MessageDigest.getInstance("SHA-256")
        .digest("$bucketName|$normalized".toByteArray(Charsets.UTF_8))
        .joinToString("") { "%02x".format(it) }
}

fun ClassificationResult.toSavedEntity(
    groupTitle: String,
    rawBody: String,
    timestampMillis: Long = System.currentTimeMillis()
): SavedMessageEntity {
    return SavedMessageEntity(
        id = 0L,
        bucket = bucket.name,
        subType = subType,
        primaryId = primaryId,
        routeOrLocation = routeOrLocation,
        metricOrTime = metricOrTime,
        extraTag = extraTag,
        groupName = groupTitle,
        rawMessage = rawBody.trim(),
        contentHash = computeContentHash(bucket.name, rawBody),
        timestamp = timestampMillis
    )
}

fun stripLeadingSenderPrefix(rawBody: String): String {
    val lines = rawBody.trim().lines()
    if (lines.isEmpty()) return rawBody.trim()
    val first = lines.first()
    val colonIdx = first.indexOf(':')
    if (colonIdx in 1..120) {
        val prefix = first.substring(0, colonIdx).trim().lowercase(Locale.ROOT)
        if (prefix !in nonSenderPrefixes && !prefix.any { it.isDigit() }) {
            val restFirst = first.substring(colonIdx + 1).trim()
            val tail = lines.drop(1)
            return (listOfNotNull(restFirst.takeIf { it.isNotEmpty() }) + tail).joinToString("\n").trim()
        }
    }
    return rawBody.trim()
}

fun normalizeBodyForDedup(rawBody: String): String {
    return Regex("\\s+").replace(stripLeadingSenderPrefix(rawBody).lowercase(Locale.ROOT), " ").trim()
}

private fun tokenSimilarity(a: String, b: String): Double {
    val ta = a.split(' ').filter { it.length >= 2 }.toSet()
    val tb = b.split(' ').filter { it.length >= 2 }.toSet()
    if (ta.isEmpty() || tb.isEmpty()) return 0.0
    val inter = ta.intersect(tb).size.toDouble()
    val union = ta.union(tb).size.toDouble()
    return inter / union
}

private fun hasConcretePrimaryId(id: String): Boolean {
    return id.isNotBlank() && id !in genericPrimaryIds
}

/**
 * True only when [incoming] is an explicit correction/revision of [existing],
 * not merely a similar official message. Two distinct concrete primary IDs are
 * never treated as the same message.
 */
private fun isExplicitCorrectionOf(
    existing: SavedMessageEntity,
    incoming: SavedMessageEntity,
    similarity: Double
): Boolean {
    if (!updateOrFinalRegex.containsMatchIn(incoming.rawMessage) || similarity < 0.65) return false
    val existingConcrete = hasConcretePrimaryId(existing.primaryId)
    val incomingConcrete = hasConcretePrimaryId(incoming.primaryId)
    if (existingConcrete && incomingConcrete &&
        !existing.primaryId.equals(incoming.primaryId, ignoreCase = true)
    ) {
        return false
    }
    val sameConcreteId = existingConcrete && incomingConcrete &&
        existing.primaryId.equals(incoming.primaryId, ignoreCase = true)
    return similarity >= 0.82 || sameConcreteId
}

private fun isSameOrEditedMessage(existing: SavedMessageEntity, incoming: SavedMessageEntity): Boolean {
    if (existing.contentHash == incoming.contentHash) return true
    if (existing.bucket != incoming.bucket) return false
    val diffMs = kotlin.math.abs(existing.timestamp - incoming.timestamp)
    if (diffMs > 18L * 60L * 60L * 1000L) return false
    val na = normalizeBodyForDedup(existing.rawMessage)
    val nb = normalizeBodyForDedup(incoming.rawMessage)
    if (na == nb) return true
    return isExplicitCorrectionOf(existing, incoming, tokenSimilarity(na, nb))
}

suspend fun upsertSmart(dao: MessageDao, entity: SavedMessageEntity): Long = dbWriteMutex.withLock {
    val windowMs = 18L * 60L * 60L * 1000L
    val candidates = dao.getByBucketInWindow(
        entity.bucket,
        (entity.timestamp - windowMs).coerceAtLeast(0L),
        entity.timestamp + windowMs
    )
    val match = candidates.firstOrNull { isSameOrEditedMessage(it, entity) }
        ?: dao.getByContentHash(entity.contentHash)
    if (match != null) {
        // Only an explicit correction marker (never raw length alone) may overwrite a match.
        val hasCorrectionMarker = updateOrFinalRegex.containsMatchIn(entity.rawMessage)
        val existingHashOwner = dao.getByContentHash(entity.contentHash)
        val hashTakenByOther = existingHashOwner != null && existingHashOwner.id != match.id
        if (hasCorrectionMarker && entity.rawMessage != match.rawMessage && !hashTakenByOther) {
            dao.update(
                match.copy(
                    subType = entity.subType,
                    primaryId = entity.primaryId,
                    routeOrLocation = entity.routeOrLocation,
                    metricOrTime = entity.metricOrTime,
                    extraTag = entity.extraTag,
                    rawMessage = entity.rawMessage,
                    contentHash = entity.contentHash,
                    timestamp = maxOf(match.timestamp, entity.timestamp)
                )
            )
        }
        return@withLock -1L
    }
    dao.insertIfNew(entity)
}

/** Legacy overload; callers able to pass [context] should use the Context overload to clear metadata. */
suspend fun deduplicateExistingMessages(dao: MessageDao): Int =
    deduplicateExistingMessagesInternal(dao, null, null)

/** Deletes duplicates, migrates metadata/photos to keepers, and removes orphaned photos. */
suspend fun deduplicateExistingMessages(
    dao: MessageDao,
    context: Context,
    onEvictPhoto: ((String) -> Unit)? = null
): Int = deduplicateExistingMessagesInternal(dao, context, onEvictPhoto)

private suspend fun deduplicateExistingMessagesInternal(
    dao: MessageDao,
    context: Context?,
    onEvictPhoto: ((String) -> Unit)?
): Int = dbWriteMutex.withLock {
    val all = dao.getAllOnce().sortedByDescending { it.timestamp }
    val kept = mutableListOf<SavedMessageEntity>()
    val toDelete = mutableListOf<Pair<SavedMessageEntity, SavedMessageEntity>>() // duplicate -> keeper
    for (msg in all) {
        val keeper = kept.firstOrNull { isSameOrEditedMessage(it, msg) }
        if (keeper != null) {
            toDelete.add(msg to keeper)
        } else {
            kept.add(msg)
        }
    }
    if (context != null && toDelete.isNotEmpty()) {
        val pinned = AppPrefs.getPinnedIds(context).toMutableSet()
        val done = AppPrefs.getDoneIds(context).toMutableSet()
        val remarks = AppPrefs.getRemarks(context).toMutableMap()
        val keptHashes = kept.map { it.contentHash }.toSet()
        for ((dup, keeper) in toDelete) {
            if (pinned.remove(dup.id)) pinned.add(keeper.id)
            if (done.remove(dup.id)) done.add(keeper.id)
            val dupRemark = remarks.remove(dup.id)
            if (!dupRemark.isNullOrBlank() && remarks[keeper.id].isNullOrBlank()) {
                remarks[keeper.id] = dupRemark
            }
            if (dup.contentHash != keeper.contentHash && dup.contentHash !in keptHashes) {
                val keeperPhoto = AppPrefs.getPhotoFileForHash(context, keeper.contentHash)
                if (!keeperPhoto.exists() && AppPrefs.getPhotoFileForHash(context, dup.contentHash).exists()) {
                    AppPrefs.movePhotoForHash(context, dup.contentHash, keeper.contentHash)
                } else {
                    AppPrefs.deletePhotoForHash(context, dup.contentHash)
                }
                onEvictPhoto?.invoke(dup.contentHash)
            }
        }
        AppPrefs.setPinnedIds(context, pinned)
        AppPrefs.setDoneIds(context, done)
        AppPrefs.setRemarksMap(context, remarks)
    }
    for ((dup, _) in toDelete) {
        dao.deleteById(dup.id)
    }
    toDelete.size
}

/**
 * Safely moves a single message to [nextBucket] under [dbWriteMutex], recomputing its
 * SHA-256 contentHash, guarding the unique index, and renaming any attached photo.
 */
suspend fun moveMessageToBucket(
    dao: MessageDao,
    context: Context,
    msg: SavedMessageEntity,
    nextBucket: MainBucket,
    onEvictPhoto: ((String) -> Unit)? = null
): Boolean = dbWriteMutex.withLock {
    if (msg.bucket == nextBucket.name) return@withLock true
    val newHash = computeContentHash(nextBucket.name, msg.rawMessage)
    val collided = dao.getByContentHash(newHash)
    if (collided != null && collided.id != msg.id) {
        return@withLock false
    }
    dao.update(msg.copy(bucket = nextBucket.name, contentHash = newHash))
    if (newHash != msg.contentHash) {
        AppPrefs.movePhotoForHash(context, msg.contentHash, newHash)
        onEvictPhoto?.invoke(msg.contentHash)
    }
    true
}

/**
 * Re-runs the current MessageClassifier (including custom & ignored keywords)
 * on all saved messages while preserving IDs, pins, done flags, remarks, photos,
 * and contentHash uniqueness. Recomputes SHA-256 for the new bucket so dedup and
 * backup matching stay valid; conflicting hashes are skipped instead of crashing
 * the unique index.
 *
 * Returns Pair(movedCount, skippedByNoiseCount).
 */
suspend fun reclassifyAllExistingMessages(
    dao: MessageDao,
    context: Context? = null,
    onEvictPhoto: ((String) -> Unit)? = null
): Pair<Int, Int> = dbWriteMutex.withLock {
    val all = dao.getAllOnce()
    val hashOwner = all.associateBy({ it.contentHash }, { it.id }).toMutableMap()
    var updated = 0
    var ignoredMatches = 0
    for (msg in all) {
        val report = MessageClassifier.explainClassification(msg.rawMessage)
        if (report.ignoredByKeyword != null) {
            ignoredMatches++
            continue
        }
        val best = report.matches.firstOrNull()?.result ?: continue
        if (best.bucket.name != msg.bucket || best.subType != msg.subType) {
            val newHash = computeContentHash(best.bucket.name, msg.rawMessage)
            val collidedWith = hashOwner[newHash]
            if (collidedWith != null && collidedWith != msg.id) {
                // Another row already owns this hash; skip this move to protect the unique index.
                continue
            }
            if (hashOwner[msg.contentHash] == msg.id) hashOwner.remove(msg.contentHash)
            hashOwner[newHash] = msg.id
            dao.update(
                msg.copy(
                    bucket = best.bucket.name,
                    subType = best.subType,
                    primaryId = best.primaryId.ifBlank { msg.primaryId },
                    routeOrLocation = best.routeOrLocation.ifBlank { msg.routeOrLocation },
                    metricOrTime = best.metricOrTime.ifBlank { msg.metricOrTime },
                    extraTag = best.extraTag.ifBlank { msg.extraTag },
                    contentHash = newHash
                )
            )
            if (context != null && newHash != msg.contentHash) {
                AppPrefs.movePhotoForHash(context, msg.contentHash, newHash)
                onEvictPhoto?.invoke(msg.contentHash)
            }
            updated++
        }
    }
    updated to ignoredMatches
}
