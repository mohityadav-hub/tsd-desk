package com.mohit.officemsgsorter.helpers;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.mohit.officemsgsorter.MainActivity;
import com.mohit.officemsgsorter.R;
import com.mohit.officemsgsorter.capture.DeskAlertNotifier;

public final class CaptureStatusNotifier {
    private static final String TAG = "TSDDeskPro";
    private static final String CHANNEL_ID = "tsd_capture_status";
    private static final int NOTIFICATION_ID = 1999;

    private CaptureStatusNotifier() {
    }

    public static void show(Context context) {
        try {
            if (context == null || !DeskAlertNotifier.INSTANCE.hasPostPermission(context)) {
                return;
            }
            Object service = context.getSystemService("notification");
            if (!(service instanceof NotificationManager)) {
                return;
            }
            NotificationManager manager = (NotificationManager) service;
            if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                NotificationChannel channel = new NotificationChannel(CHANNEL_ID, (CharSequence) "Capture Service Status", 2);
                channel.setDescription("Shows while TSD Desk Pro is listening for linked chat messages");
                channel.setShowBadge(false);
                manager.createNotificationChannel(channel);
            }
            Intent open = new Intent(context, MainActivity.class);
            open.setFlags(0x34000000);
            PendingIntent openIntent = PendingIntent.getActivity(context, 103, open, 0x0c000000);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID);
            builder.setSmallIcon(R.drawable.tsd_desk_logo);
            builder.setContentTitle((CharSequence) "TSD Desk Pro is monitoring");
            builder.setContentText((CharSequence) "Listening for linked chat messages");
            builder.setOngoing(true);
            builder.setSilent(true);
            builder.setShowWhen(false);
            builder.setPriority(-1);
            builder.setCategory("service");
            builder.setContentIntent(openIntent);
            builder.addAction(R.drawable.tsd_desk_logo, (CharSequence) "Open Desk", openIntent);
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, builder.build());
        } catch (Throwable t) {
            Log.w(TAG, "Capture status notification failed", t);
        }
    }

    public static void hide(Context context) {
        try {
            if (context != null) {
                NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID);
            }
        } catch (Throwable ignore) {
        }
    }
}
