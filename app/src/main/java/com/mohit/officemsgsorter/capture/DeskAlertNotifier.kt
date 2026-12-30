package com.mohit.officemsgsorter.capture

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.mohit.officemsgsorter.MainActivity
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.helpers.DeskActionHelper
import com.mohit.officemsgsorter.helpers.DeskNotificationIds
import com.mohit.officemsgsorter.helpers.NotificationCenter
import com.mohit.officemsgsorter.rules.ClassificationResult
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.SubTypes
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.ui.theme.formatSubTypeLabel
import java.util.Locale

object DeskAlertNotifier {
    const val CHANNEL_ID = "tsd_critical_alerts"
    const val NEW_MESSAGE_CHANNEL_ID = "tsd_new_messages"
    const val EXTRA_OPEN_BUCKET = "extra_open_bucket"

    private const val PREFS = "tsd_desk_prefs"
    private const val KEY_ALERTED_HASHES = "notified_content_hashes"
    private const val KEY_BELL_HASHES = "bell_critical_hashes"
    private const val MAX_TRACKED_HASHES = 120
    private val hashLock = Any()

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        if (manager.getNotificationChannel(CHANNEL_ID) == null) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Critical Detention Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Priority alerts for Stone Pelting, CRO, and MRO incidents"
                enableVibration(true)
            }
            manager.createNotificationChannel(channel)
        }
        if (manager.getNotificationChannel(NEW_MESSAGE_CHANNEL_ID) == null) {
            val msgChannel = NotificationChannel(
                NEW_MESSAGE_CHANNEL_ID,
                "New Message Alerts",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Shows when a new Arrival/Dep, Movement, Shunting, or other message is captured"
                setShowBadge(true)
            }
            manager.createNotificationChannel(msgChannel)
        }
    }

    fun hasPostPermission(context: Context): Boolean {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") ==
            PackageManager.PERMISSION_GRANTED
    }

    fun isCriticalIncident(result: ClassificationResult, rawBody: String): Boolean {
        if (result.bucket != MainBucket.DETENTION) return false
        if (result.subType == SubTypes.STONE_PELTING || result.subType == SubTypes.CRO_MRO) return true
        val lower = rawBody.lowercase(Locale.ROOT)
        return lower.contains("stone pelting") ||
            lower.contains("cattle run over") ||
            lower.contains("man run over")
    }

    /**
     * Posts a notification whenever a genuinely new message is captured and saved.
     * Critical incidents go to the high-priority Detention Alert channel; all other
     * captured messages (Arr/Dep, Movement, Shunting, Position, etc.) go to the
     * dismissible New Message Alerts channel showing the exact tab and details.
     */
    fun notifyCapturedMessage(
        context: Context,
        result: ClassificationResult,
        contentHash: String,
        rawBody: String,
        rowId: Long
    ) {
        if (isCriticalIncident(result, rawBody)) {
            maybeNotifyCritical(context, result, contentHash, rawBody, rowId)
            return
        }
        notifyNormalMessage(context, result, contentHash, rawBody, rowId)
    }

    private fun notifyNormalMessage(
        context: Context,
        result: ClassificationResult,
        contentHash: String,
        rawBody: String,
        rowId: Long
    ) {
        if (!AppPrefs.isMessageAlertsEnabled(context)) return
        // Permission must be checked BEFORE marking the hash so granting permission later
        // still allows this message to notify.
        if (!hasPostPermission(context)) return
        if (!markHashNotified(context, KEY_ALERTED_HASHES, contentHash)) return
        ensureChannel(context)

        val notificationId = DeskNotificationIds.normalNotificationId(rowId)
        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_OPEN_BUCKET, result.bucket.name)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            DeskNotificationIds.normalContentRequestCode(rowId),
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val idOrType = result.primaryId.ifBlank { formatSubTypeLabel(result.subType) }
        val meta = listOf(
            formatSubTypeLabel(result.subType),
            result.routeOrLocation,
            result.metricOrTime
        ).filter { it.isNotBlank() }.joinToString(" • ")
        val summary = rawBody.lineSequence().firstOrNull { it.isNotBlank() }?.take(140) ?: meta
        val title = "${result.bucket.title}: $idOrType"
        val bigText = if (meta.isNotBlank() && !summary.equals(meta, ignoreCase = true)) {
            "$meta\n$summary"
        } else {
            summary.ifBlank { meta }
        }

        val builder = NotificationCompat.Builder(context, NEW_MESSAGE_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_tsd)
            .setContentTitle(title)
            .setContentText(meta.ifBlank { summary })
            .setStyle(NotificationCompat.BigTextStyle().bigText(bigText))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        DeskActionHelper.addActions(builder, context, rowId, result.bucket.name, notificationId)

        runCatching {
            NotificationManagerCompat.from(context).notify(notificationId, builder.build())
        }
    }

    fun maybeNotifyCritical(
        context: Context,
        result: ClassificationResult,
        contentHash: String,
        rawBody: String,
        rowId: Long
    ) {
        if (!isCriticalIncident(result, rawBody)) return
        if (!AppPrefs.isCriticalAlertsEnabled(context)) {
            // Critical alerts turned off: fall back to the normal message alert path
            // when message alerts are enabled.
            notifyNormalMessage(context, result, contentHash, rawBody, rowId)
            return
        }

        // Always record in the in-app Notification Center bell (even without post permission).
        if (markHashNotified(context, KEY_BELL_HASHES, contentHash)) {
            NotificationCenter.recordCriticalAlert(context, result, rawBody)
        }

        // Check permission before marking the post hash so a later grant still notifies.
        if (!hasPostPermission(context)) return
        if (!markHashNotified(context, KEY_ALERTED_HASHES, contentHash)) return
        ensureChannel(context)

        val notificationId = DeskNotificationIds.criticalNotificationId(rowId)
        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_OPEN_BUCKET, MainBucket.DETENTION.name)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            DeskNotificationIds.criticalContentRequestCode(rowId),
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val idTitle = result.primaryId.ifBlank { formatSubTypeLabel(result.subType) }
        val meta = listOf(
            formatSubTypeLabel(result.subType),
            result.routeOrLocation,
            result.metricOrTime
        ).filter { it.isNotBlank() }.joinToString(" • ")
        val summary = rawBody.lineSequence().firstOrNull { it.isNotBlank() }?.take(140) ?: meta

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_tsd)
            .setContentTitle("TSD Alert: $idTitle")
            .setContentText(meta.ifBlank { summary })
            .setStyle(NotificationCompat.BigTextStyle().bigText("$meta\n$summary".trim()))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        // Attach quick actions (Done, Pin, Open Desk)
        DeskActionHelper.addActions(builder, context, rowId, MainBucket.DETENTION.name, notificationId)

        runCatching {
            NotificationManagerCompat.from(context).notify(notificationId, builder.build())
        }
    }

    /**
     * Persisted, bounded dedup sets so process death does not re-alert or duplicate bell items.
     */
    private fun markHashNotified(context: Context, prefKey: String, contentHash: String): Boolean {
        if (contentHash.isBlank()) return false
        synchronized(hashLock) {
            val sp = prefs(context)
            val current = LinkedHashSet(sp.getString(prefKey, "")?.split('\n')?.filter { it.isNotBlank() } ?: emptyList())
            if (!current.add(contentHash)) return false
            while (current.size > MAX_TRACKED_HASHES) {
                val oldest = current.iterator().next()
                current.remove(oldest)
            }
            sp.edit().putString(prefKey, current.joinToString("\n")).apply()
            return true
        }
    }

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
}
