package com.mohit.officemsgsorter.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.mohit.officemsgsorter.MainActivity
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DeskWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                updateWidgets(context, appWidgetManager, appWidgetIds)
            } finally {
                pendingResult.finish()
            }
        }
    }

    companion object {
        fun requestUpdate(context: Context) {
            val mgr = AppWidgetManager.getInstance(context)
            val ids = mgr.getAppWidgetIds(ComponentName(context, DeskWidgetProvider::class.java))
            if (ids.isEmpty()) return
            CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                updateWidgets(context, mgr, ids)
            }
        }

        private suspend fun updateWidgets(
            context: Context,
            manager: AppWidgetManager,
            ids: IntArray
        ) {
            val all = AppDatabase.get(context).messageDao().getAllOnce()
            val doneIds = AppPrefs.getDoneIds(context)

            val startOfDay = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val todayCount = all.count { it.timestamp >= startOfDay }
            val pendingCount = all.count { it.id !in doneIds }
            val alertCount = all.count { it.bucket == MainBucket.DETENTION.name && it.id !in doneIds }
            val latest = all.maxByOrNull { it.timestamp }
            val latestLine = latest?.let {
                val id = it.primaryId.ifBlank { it.subType }
                val route = it.routeOrLocation.takeIf { r -> r.isNotBlank() }?.let { r -> " • $r" }.orEmpty()
                "$id$route"
            } ?: "Tap to open TSD Desk"
            val updated = SimpleDateFormat("HH:mm", Locale.US).format(Date())

            fun openPendingIntent(reqCode: Int, bucket: String? = null): PendingIntent {
                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    if (bucket != null) putExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET, bucket)
                }
                return PendingIntent.getActivity(
                    context,
                    reqCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
            }

            for (id in ids) {
                val views = RemoteViews(context.packageName, R.layout.widget_tsd_desk).apply {
                    setTextViewText(R.id.widget_today_count, todayCount.toString())
                    setTextViewText(R.id.widget_pending_count, pendingCount.toString())
                    setTextViewText(R.id.widget_alert_count, alertCount.toString())
                    setTextViewText(R.id.widget_latest_line, latestLine)
                    setTextViewText(R.id.widget_updated, updated)
                    setOnClickPendingIntent(R.id.widget_root, openPendingIntent(400))
                    setOnClickPendingIntent(R.id.widget_tile_today, openPendingIntent(401))
                    setOnClickPendingIntent(R.id.widget_tile_pending, openPendingIntent(402))
                    setOnClickPendingIntent(R.id.widget_tile_alerts, openPendingIntent(403, MainBucket.DETENTION.name))
                }
                manager.updateAppWidget(id, views)
            }
        }
    }
}
