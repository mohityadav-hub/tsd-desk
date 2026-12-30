package com.mohit.officemsgsorter.helpers

import android.content.Context
import android.content.SharedPreferences
import com.mohit.officemsgsorter.rules.ClassificationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

data class BellNotificationItem(
    val id: Long,
    val title: String,
    val body: String,
    val kind: String, // "message" or "alert"
    val time: Long
)

object NotificationCenter {
    private const val PREFS = "tsd_desk_prefs"
    private const val KEY_ITEMS = "bell_items_json"
    private const val KEY_UNREAD = "bell_unread_count"
    private const val KEY_LAST_ID = "bell_last_id"
    private const val MAX_ITEMS = 40
    private const val MAX_UNREAD = 999

    private val lock = Any()
    private val _items = MutableStateFlow<List<BellNotificationItem>>(emptyList())
    val items: StateFlow<List<BellNotificationItem>> = _items.asStateFlow()

    private val _unreadCount = MutableStateFlow(0)
    val unreadCount: StateFlow<Int> = _unreadCount.asStateFlow()

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun refresh(context: Context) {
        synchronized(lock) {
            val sp = prefs(context)
            val loaded = loadLocked(sp)
            _items.value = loaded
            // Reconcile a stale persisted unread count with the actual number of items.
            _unreadCount.value = sp.getInt(KEY_UNREAD, 0)
                .coerceIn(0, loaded.size.coerceAtMost(MAX_UNREAD))
        }
    }

    fun markAllRead(context: Context) {
        synchronized(lock) {
            prefs(context).edit().putInt(KEY_UNREAD, 0).apply()
            _unreadCount.value = 0
        }
    }

    fun clearAll(context: Context) {
        synchronized(lock) {
            prefs(context).edit().putString(KEY_ITEMS, "[]").putInt(KEY_UNREAD, 0).apply()
            _items.value = emptyList()
            _unreadCount.value = 0
        }
    }

    fun recordWhatsApp(
        context: Context,
        group: String,
        messages: List<String>,
        photoCount: Int,
        pdfCount: Int,
        postTime: Long
    ) {
        val title = group.trim().take(60).ifEmpty { "WhatsApp message" }
        val nonBlank = messages.map { it.trim() }.filter { it.isNotEmpty() }
        val body = when {
            nonBlank.isNotEmpty() -> {
                val preview = nonBlank.first().replace(Regex("\\s+"), " ").take(170)
                if (nonBlank.size > 1) "$preview  (+${nonBlank.size - 1} more)" else preview
            }
            photoCount > 0 && pdfCount > 0 -> "Photo + PDF document"
            photoCount > 0 -> if (photoCount > 1) "$photoCount photos" else "Photo"
            pdfCount > 0 -> if (pdfCount > 1) "$pdfCount PDF documents" else "PDF document"
            else -> "New message"
        }
        addItem(context, title, body, "message", if (postTime > 0) postTime else System.currentTimeMillis())
    }

    fun recordCriticalAlert(context: Context, result: ClassificationResult, rawBody: String) {
        val titleParts = listOfNotNull(
            result.subType.takeIf { it.isNotBlank() } ?: "Critical Alert",
            result.primaryId.takeIf { it.isNotBlank() } ?: result.routeOrLocation.takeIf { it.isNotBlank() }
        )
        val title = titleParts.joinToString(" • ").take(70)
        val firstLine = rawBody.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()
        val body = firstLine.ifEmpty {
            listOf(result.subType, result.routeOrLocation, result.metricOrTime)
                .filter { it.isNotBlank() }
                .joinToString(" • ")
        }.ifEmpty { "Critical incident detected" }.take(170)

        addItem(context, title, body, "alert", System.currentTimeMillis())
    }

    private fun addItem(context: Context, title: String, body: String, kind: String, time: Long) {
        synchronized(lock) {
            val sp = prefs(context)
            val current = loadLocked(sp).toMutableList()
            val nextId = maxOf(
                sp.getLong(KEY_LAST_ID, 0L),
                current.maxOfOrNull { it.id } ?: 0L
            ) + 1L
            val newItem = BellNotificationItem(
                id = nextId,
                title = title,
                body = body,
                kind = kind,
                time = time
            )
            current.add(0, newItem)
            val trimmed = if (current.size > MAX_ITEMS) current.take(MAX_ITEMS) else current
            val nextUnread = (sp.getInt(KEY_UNREAD, 0) + 1)
                .coerceIn(0, trimmed.size.coerceAtMost(MAX_UNREAD))

            val arr = JSONArray()
            for (item in trimmed) {
                arr.put(
                    JSONObject()
                        .put("id", item.id)
                        .put("title", item.title)
                        .put("body", item.body)
                        .put("kind", item.kind)
                        .put("time", item.time)
                )
            }
            sp.edit()
                .putString(KEY_ITEMS, arr.toString())
                .putInt(KEY_UNREAD, nextUnread)
                .putLong(KEY_LAST_ID, nextId)
                .apply()
            _items.value = trimmed
            _unreadCount.value = nextUnread
        }
    }

    private fun loadLocked(sp: SharedPreferences): List<BellNotificationItem> {
        val raw = sp.getString(KEY_ITEMS, "[]") ?: "[]"
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    add(
                        BellNotificationItem(
                            id = o.optLong("id", i.toLong()),
                            title = o.optString("title", ""),
                            body = o.optString("body", ""),
                            kind = o.optString("kind", "message"),
                            time = o.optLong("time", 0L)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }
}
