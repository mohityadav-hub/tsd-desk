package com.mohit.officemsgsorter.helpers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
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
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            manager?.deleteNotificationChannel(CHANNEL_ID)
        }
    }
}

object DeskActionHelper {
    const val ACTION_DONE = "com.mohit.officemsgsorter.action.DONE"
    const val ACTION_PENDING = "com.mohit.officemsgsorter.action.PENDING"
    const val ACTION_PIN = "com.mohit.officemsgsorter.action.PIN"
    const val EXTRA_ROW_ID = "extra_row_id"

    fun addActions(
        builder: NotificationCompat.Builder,
        context: Context,
        rowId: Long,
        bucketName: String? = null
    ): NotificationCompat.Builder {
        val base = (rowId.toInt()) and 0xfff
        builder.addAction(R.drawable.tsd_desk_logo, "Done", makeBroadcast(context, rowId, base + 5000, ACTION_DONE))
        builder.addAction(R.drawable.tsd_desk_logo, "Pending", makeBroadcast(context, rowId, base + 6000, ACTION_PENDING))
        builder.addAction(R.drawable.tsd_desk_logo, "Pin", makeBroadcast(context, rowId, base + 7000, ACTION_PIN))
        val open = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            if (!bucketName.isNullOrBlank()) {
                putExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET, bucketName)
            }
        }
        val openIntent = PendingIntent.getActivity(
            context,
            base + 8000,
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        builder.addAction(R.drawable.tsd_desk_logo, "Open Desk", openIntent)
        return builder
    }

    private fun makeBroadcast(context: Context, rowId: Long, requestCode: Int, action: String): PendingIntent {
        val intent = Intent(context, DeskActionReceiver::class.java).apply {
            this.action = action
            putExtra(EXTRA_ROW_ID, rowId)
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
                DeskActionHelper.ACTION_DONE -> {
                    if (rowId !in AppPrefs.getDoneIds(context)) AppPrefs.toggleDoneId(context, rowId)
                }
                DeskActionHelper.ACTION_PENDING -> {
                    if (rowId in AppPrefs.getDoneIds(context)) AppPrefs.toggleDoneId(context, rowId)
                }
                DeskActionHelper.ACTION_PIN -> {
                    if (rowId !in AppPrefs.getPinnedIds(context)) AppPrefs.togglePinnedId(context, rowId)
                }
                else -> return
            }
            NotificationManagerCompat.from(context).cancel((rowId.toInt() and 0xfff) + 2000)
            DeskWidgetProvider.requestUpdate(context)
        }.onFailure { Log.w("TSDDesk", "Notification action failed", it) }
    }
}
