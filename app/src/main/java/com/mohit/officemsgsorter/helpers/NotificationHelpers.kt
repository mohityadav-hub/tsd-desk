package com.mohit.officemsgsorter.helpers

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.mohit.officemsgsorter.MainActivity
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.widget.DeskWidgetProvider

object CaptureStatusNotifier {
    private const val CHANNEL_ID = "tsd_capture_status"
    private const val NOTIFICATION_ID = 1999

    /**
     * Permanently removes the legacy ongoing "TSD Desk is monitoring" notification
     * and its channel so the notification bar stays clean until a real message arrives.
     */
    fun hide(context: Context) {
        runCatching {
            NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                manager?.deleteNotificationChannel(CHANNEL_ID)
            }
        }
    }
}

/**
 * Disjoint numeric ranges for notification IDs and PendingIntent request codes.
 *
 * A 64-bit row ID is folded into 27 bits (instead of the old lossy 12-bit mask)
 * and placed in its own 128M-wide band, so normal alerts, critical alerts, and
 * every PendingIntent family can never collide with each other, with
 * [CaptureStatusNotifier] (1999), or with widget request codes (400..403).
 */
object DeskNotificationIds {
    private const val ROW_MASK = 0x07FFFFFF
    private const val BAND_STRIDE = 0x08000000

    fun foldedRowId(rowId: Long): Int = ((rowId xor (rowId ushr 32)) and ROW_MASK.toLong()).toInt()

    private fun inBand(band: Int, rowId: Long): Int = (band * BAND_STRIDE) + foldedRowId(rowId)

    fun normalNotificationId(rowId: Long): Int = inBand(1, rowId)
    fun criticalNotificationId(rowId: Long): Int = inBand(2, rowId)
    fun normalContentRequestCode(rowId: Long): Int = inBand(3, rowId)
    fun criticalContentRequestCode(rowId: Long): Int = inBand(4, rowId)
    fun actionDoneRequestCode(rowId: Long): Int = inBand(5, rowId)
    fun actionPinRequestCode(rowId: Long): Int = inBand(7, rowId)
    fun actionOpenRequestCode(rowId: Long): Int = inBand(8, rowId)
}

object DeskActionHelper {
    const val ACTION_DONE = "com.mohit.officemsgsorter.action.DONE"
    const val ACTION_PIN = "com.mohit.officemsgsorter.action.PIN"
    const val EXTRA_ROW_ID = "extra_row_id"
    const val EXTRA_NOTIFICATION_ID = "extra_notification_id"

    fun addActions(
        builder: NotificationCompat.Builder,
        context: Context,
        rowId: Long,
        bucketName: String? = null,
        notificationId: Int? = null
    ): NotificationCompat.Builder {
        builder.addAction(
            R.drawable.ic_stat_tsd, "Done",
            makeBroadcast(context, rowId, notificationId, DeskNotificationIds.actionDoneRequestCode(rowId), ACTION_DONE)
        )
        builder.addAction(
            R.drawable.ic_stat_tsd, "Pin",
            makeBroadcast(context, rowId, notificationId, DeskNotificationIds.actionPinRequestCode(rowId), ACTION_PIN)
        )
        val open = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            if (!bucketName.isNullOrBlank()) {
                putExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET, bucketName)
            }
        }
        val openIntent = PendingIntent.getActivity(
            context,
            DeskNotificationIds.actionOpenRequestCode(rowId),
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        builder.addAction(R.drawable.ic_stat_tsd, "Open Desk", openIntent)
        return builder
    }

    private fun makeBroadcast(
        context: Context,
        rowId: Long,
        notificationId: Int?,
        requestCode: Int,
        action: String
    ): PendingIntent {
        val intent = Intent(context, DeskActionReceiver::class.java).apply {
            this.action = action
            putExtra(EXTRA_ROW_ID, rowId)
            if (notificationId != null) putExtra(EXTRA_NOTIFICATION_ID, notificationId)
        }
        return PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}

class DeskActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) return
        val action = intent.action ?: return
        val rowId = intent.getLongExtra(DeskActionHelper.EXTRA_ROW_ID, -1L)
        if (rowId < 0L) return

        runCatching {
            when (action) {
                DeskActionHelper.ACTION_DONE -> AppPrefs.markDoneId(context, rowId)
                DeskActionHelper.ACTION_PIN -> AppPrefs.markPinnedId(context, rowId)
                else -> return
            }
            val manager = NotificationManagerCompat.from(context)
            val postedId = if (intent.hasExtra(DeskActionHelper.EXTRA_NOTIFICATION_ID)) {
                intent.getIntExtra(DeskActionHelper.EXTRA_NOTIFICATION_ID, -1)
            } else -1
            if (postedId >= 0) {
                manager.cancel(postedId)
            } else {
                // Legacy action PendingIntent without the posted ID: cancel both known IDs.
                manager.cancel(DeskNotificationIds.normalNotificationId(rowId))
                manager.cancel(DeskNotificationIds.criticalNotificationId(rowId))
            }
            DeskWidgetProvider.requestUpdate(context)
        }.onFailure { Log.w("TSDDesk", "Notification action failed", it) }
    }
}
