package com.mohit.officemsgsorter.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.RemoteViews
import com.mohit.officemsgsorter.MainActivity
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicBoolean

class DeskWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                runCatching {
                    updateWidgets(context.applicationContext, appWidgetManager, appWidgetIds)
                }.onFailure { Log.w(TAG, "Widget onUpdate failed", it) }
            } finally {
                pendingResult.finish()
            }
        }
    }

    companion object {
        private const val TAG = "TSDDesk"
        private const val MIN_UPDATE_INTERVAL_MS = 800L

        private val exceptionHandler = CoroutineExceptionHandler { _, t ->
            Log.w(TAG, "Widget update failed", t)
        }
        private val widgetScope = CoroutineScope(SupervisorJob() + Dispatchers.IO + exceptionHandler)
        private val updateMutex = Mutex()
        private val dirty = AtomicBoolean(false)
        private var lastUpdateAtMs = 0L
        private var activeJob: Job? = null

        /**
         * Coalesces bursts of update requests (e.g. one per inserted OCR result) into at
         * most one widget refresh per [MIN_UPDATE_INTERVAL_MS]. Safe to call from any thread.
         */
        fun requestUpdate(context: Context) {
            dirty.set(true)
            val app = context.applicationContext
            widgetScope.launch {
                if (!updateMutex.tryLock()) return@launch
                val job = currentCoroutineContext()[Job]
                synchronized(this@Companion) { activeJob = job }
                try {
                    while (dirty.getAndSet(false)) {
                        val remaining = MIN_UPDATE_INTERVAL_MS - (System.currentTimeMillis() - lastUpdateAtMs)
                        if (remaining > 0) delay(remaining)
                        val mgr = AppWidgetManager.getInstance(app)
                        val ids = mgr.getAppWidgetIds(ComponentName(app, DeskWidgetProvider::class.java))
                        if (ids.isNotEmpty()) {
                            runCatching { updateWidgets(app, mgr, ids) }
                                .onFailure { Log.w(TAG, "Widget refresh failed", it) }
                        }
                        lastUpdateAtMs = System.currentTimeMillis()
                    }
                } finally {
                    synchronized(this@Companion) { activeJob = null }
                    updateMutex.unlock()
                    // Close the race where a request arrived just before unlock and
                    // failed tryLock: re-dispatch if another update is now needed.
                    if (dirty.get()) requestUpdate(app)
                }
            }
        }

        /** Cancels any in-flight coalesced refresh without killing the shared scope. */
        fun cancel() {
            dirty.set(false)
            synchronized(this@Companion) {
                activeJob?.cancel()
                activeJob = null
            }
        }

        private suspend fun updateWidgets(
            context: Context,
            manager: AppWidgetManager,
            ids: IntArray
        ) {
            val dao = AppDatabase.get(context).messageDao()
            val doneIds = AppPrefs.getDoneIds(context)

            val startOfDay = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val todayCount = dao.countSince(startOfDay)
            val alertCount = dao.getIdsByBucket(MainBucket.DETENTION.name).count { it !in doneIds }
            val latest = dao.getLatestOnce()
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
                    setTextViewText(R.id.widget_alert_count, alertCount.toString())
                    setTextViewText(R.id.widget_latest_line, latestLine)
                    setTextViewText(R.id.widget_updated, updated)
                    setOnClickPendingIntent(R.id.widget_root, openPendingIntent(400))
                    setOnClickPendingIntent(R.id.widget_tile_today, openPendingIntent(401))
                    setOnClickPendingIntent(R.id.widget_tile_alerts, openPendingIntent(403, MainBucket.DETENTION.name))
                }
                manager.updateAppWidget(id, views)
            }
        }
    }
}
