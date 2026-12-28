package com.mohit.officemsgsorter.storage

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.os.PowerManager
import androidx.core.app.NotificationManagerCompat
import com.mohit.officemsgsorter.rules.ClassificationResult
import com.mohit.officemsgsorter.rules.CustomKeywordRule
import com.mohit.officemsgsorter.rules.DeskHelpers
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.rules.SubTypes
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.security.MessageDigest
import java.util.Locale

enum class ThemeMode(val label: String) {
    SYSTEM("Auto"),
    LIGHT("Light"),
    DARK("Dark"),
    MIDNIGHT("Midnight"),
    OCEAN("Ocean"),
    SUNSET("Sunset"),
    FOREST("Forest"),
    ROYAL("Royal")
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

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getThemeMode(context: Context): ThemeMode {
        val raw = prefs(context).getString(KEY_THEME_MODE, ThemeMode.SYSTEM.name)
        return ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.SYSTEM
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

    fun togglePinnedId(context: Context, id: Long): Set<Long> {
        val next = getPinnedIds(context).toMutableSet()
        if (!next.add(id)) next.remove(id)
        setPinnedIds(context, next)
        return next
    }

    fun getDoneIds(context: Context): Set<Long> = readLongSet(context, KEY_DONE_IDS)

    fun setDoneIds(context: Context, ids: Set<Long>) = writeLongSet(context, KEY_DONE_IDS, ids)

    fun toggleDoneId(context: Context, id: Long): Set<Long> {
        val next = getDoneIds(context).toMutableSet()
        if (!next.add(id)) next.remove(id)
        setDoneIds(context, next)
        return next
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

    fun setRemark(context: Context, id: Long, remark: String): Map<Long, String> {
        val next = getRemarks(context).toMutableMap()
        val trimmed = remark.trim()
        if (trimmed.isEmpty()) next.remove(id) else next[id] = trimmed
        setRemarksMap(context, next)
        return next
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
        MessageClassifier.customKeywordRules = rules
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

    fun markBucketSeen(context: Context, bucket: MainBucket, timestampMillis: Long = System.currentTimeMillis()): Map<String, Long> {
        val map = getLastSeenBucketTimes(context).toMutableMap()
        val prev = map[bucket.name] ?: 0L
        map[bucket.name] = maxOf(prev, timestampMillis)
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        prefs(context).edit().putString(KEY_LAST_SEEN_JSON, obj.toString()).apply()
        return map
    }

    fun getWatchedFolderUri(context: Context): String? =
        prefs(context).getString(KEY_WATCHED_FOLDER_URI, null)?.takeIf { it.isNotBlank() }

    fun setWatchedFolderUri(context: Context, uriString: String?) {
        prefs(context).edit().apply {
            if (uriString.isNullOrBlank()) remove(KEY_WATCHED_FOLDER_URI)
            else putString(KEY_WATCHED_FOLDER_URI, uriString)
        }.apply()
    }

    fun isDocKeyScanned(context: Context, key: String): Boolean {
        return prefs(context).getStringSet(KEY_SCANNED_DOC_KEYS, emptySet())?.contains(key) == true
    }

    fun markDocKeyScanned(context: Context, key: String) {
        val current = prefs(context).getStringSet(KEY_SCANNED_DOC_KEYS, emptySet())?.toMutableList() ?: mutableListOf()
        if (!current.contains(key)) {
            current.add(key)
            val trimmed = if (current.size > 400) current.takeLast(400) else current
            prefs(context).edit().putStringSet(KEY_SCANNED_DOC_KEYS, trimmed.toSet()).apply()
        }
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

    fun getIgnoredKeywords(context: Context): List<String> {
        val raw = prefs(context).getString(KEY_IGNORED_KEYWORDS, "") ?: ""
        return raw.split(',', '\n', ';')
            .map { it.trim() }
            .filter { it.length >= 2 }
            .distinctBy { it.lowercase(Locale.ROOT) }
    }

    fun saveIgnoredKeywords(context: Context, keywords: List<String>) {
        val clean = keywords.map { it.trim() }
            .filter { it.length >= 2 }
            .distinctBy { it.lowercase(Locale.ROOT) }
        prefs(context).edit().putString(KEY_IGNORED_KEYWORDS, clean.joinToString("\n")).apply()
        MessageClassifier.ignoredKeywords = clean
    }

    fun syncClassifierKeyword(context: Context): String {
        val kw = getTargetGroupKeyword(context)
        MessageClassifier.targetGroupKeyword = kw
        MessageClassifier.customKeywordRules = getCustomRules(context)
        MessageClassifier.ignoredKeywords = getIgnoredKeywords(context)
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

private val dbWriteMutex = Mutex()

fun ClassificationResult.toSavedEntity(
    groupTitle: String,
    rawBody: String,
    timestampMillis: Long = System.currentTimeMillis()
): SavedMessageEntity {
    val normalized = normalizeBodyForDedup(rawBody)
    val digest = MessageDigest.getInstance("SHA-256")
        .digest("$bucket|$normalized".toByteArray(Charsets.UTF_8))
        .joinToString("") { "%02x".format(it) }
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
        contentHash = digest,
        timestamp = timestampMillis
    )
}

fun stripLeadingSenderPrefix(rawBody: String): String {
    val lines = rawBody.trim().lines()
    if (lines.isEmpty()) return rawBody.trim()
    val first = lines.first()
    val colonIdx = first.indexOf(':')
    if (colonIdx in 1..40) {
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

private fun isSameOrEditedMessage(existing: SavedMessageEntity, incoming: SavedMessageEntity): Boolean {
    if (existing.contentHash == incoming.contentHash) return true
    if (existing.bucket != incoming.bucket) return false
    val diffMs = kotlin.math.abs(existing.timestamp - incoming.timestamp)
    if (diffMs > 18L * 60L * 60L * 1000L) return false
    val na = normalizeBodyForDedup(existing.rawMessage)
    val nb = normalizeBodyForDedup(incoming.rawMessage)
    if (na == nb) return true
    val sim = tokenSimilarity(na, nb)
    if (sim >= 0.88) return true
    if (hasConcretePrimaryId(incoming.primaryId) &&
        incoming.primaryId.equals(existing.primaryId, ignoreCase = true) &&
        (updateOrFinalRegex.containsMatchIn(incoming.rawMessage) || sim >= 0.65)
    ) {
        return true
    }
    return false
}

suspend fun upsertSmart(dao: MessageDao, entity: SavedMessageEntity): Long = dbWriteMutex.withLock {
    val candidates = dao.getByBucketOnce(entity.bucket)
    val match = candidates.firstOrNull { isSameOrEditedMessage(it, entity) }
    if (match != null) {
        val incomingLooksUpdated =
            updateOrFinalRegex.containsMatchIn(entity.rawMessage) ||
                entity.rawMessage.length > match.rawMessage.length + 12
        if (incomingLooksUpdated && entity.rawMessage != match.rawMessage) {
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

suspend fun deduplicateExistingMessages(dao: MessageDao): Int = dbWriteMutex.withLock {
    val all = dao.getAllOnce().sortedByDescending { it.timestamp }
    val kept = mutableListOf<SavedMessageEntity>()
    val toDelete = mutableListOf<Long>()
    for (msg in all) {
        if (kept.any { isSameOrEditedMessage(it, msg) }) {
            toDelete.add(msg.id)
        } else {
            kept.add(msg)
        }
    }
    for (id in toDelete) dao.deleteById(id)
    toDelete.size
}

/**
 * Re-runs the current MessageClassifier (including custom & ignored keywords)
 * on all saved messages while preserving IDs, pins, done flags, remarks, photos,
 * and contentHash uniqueness.
 *
 * Returns Pair(movedCount, skippedByNoiseCount).
 */
suspend fun reclassifyAllExistingMessages(dao: MessageDao): Pair<Int, Int> = dbWriteMutex.withLock {
    val all = dao.getAllOnce()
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
            dao.update(
                msg.copy(
                    bucket = best.bucket.name,
                    subType = best.subType,
                    primaryId = best.primaryId.ifBlank { msg.primaryId },
                    routeOrLocation = best.routeOrLocation.ifBlank { msg.routeOrLocation },
                    metricOrTime = best.metricOrTime.ifBlank { msg.metricOrTime },
                    extraTag = best.extraTag.ifBlank { msg.extraTag }
                )
            )
            updated++
        }
    }
    updated to ignoredMatches
}
