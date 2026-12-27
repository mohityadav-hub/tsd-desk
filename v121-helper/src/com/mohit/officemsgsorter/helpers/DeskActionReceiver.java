package com.mohit.officemsgsorter.helpers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.widget.DeskWidgetProvider;

public final class DeskActionReceiver extends BroadcastReceiver {
    private static final String TAG = "TSDDeskPro";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        long rowId = intent.getLongExtra("extra_row_id", -1L);
        if (rowId < 0L) {
            return;
        }
        try {
            AppPrefs prefs = AppPrefs.INSTANCE;
            Long boxed = Long.valueOf(rowId);
            if ("com.mohit.officemsgsorter.action.DONE".equals(action)) {
                if (!prefs.getDoneIds(context).contains(boxed)) {
                    prefs.toggleDoneId(context, rowId);
                }
            } else if ("com.mohit.officemsgsorter.action.PENDING".equals(action)) {
                if (prefs.getDoneIds(context).contains(boxed)) {
                    prefs.toggleDoneId(context, rowId);
                }
            } else if ("com.mohit.officemsgsorter.action.PIN".equals(action)) {
                if (!prefs.getPinnedIds(context).contains(boxed)) {
                    prefs.togglePinnedId(context, rowId);
                }
            } else {
                return;
            }
            NotificationManagerCompat.from(context).cancel((((int) rowId) & 0xfff) + 2000);
            DeskWidgetProvider.Companion.requestUpdate(context);
        } catch (Throwable t) {
            Log.w(TAG, "Notification action failed", t);
        }
    }
}
