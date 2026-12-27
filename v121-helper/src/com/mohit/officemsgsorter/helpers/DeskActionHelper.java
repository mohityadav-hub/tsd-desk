package com.mohit.officemsgsorter.helpers;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.mohit.officemsgsorter.MainActivity;
import com.mohit.officemsgsorter.R;

public final class DeskActionHelper {
    private static final String ACTION_PREFIX = "com.mohit.officemsgsorter.action.";

    private DeskActionHelper() {
    }

    public static NotificationCompat.Builder addActions(NotificationCompat.Builder builder, Context context, long rowId) {
        int base = ((int) rowId) & 0xfff;
        builder.addAction(R.drawable.tsd_desk_logo, (CharSequence) "Done", makeBroadcast(context, rowId, base + 5000, ACTION_PREFIX + "DONE"));
        builder.addAction(R.drawable.tsd_desk_logo, (CharSequence) "Pending", makeBroadcast(context, rowId, base + 6000, ACTION_PREFIX + "PENDING"));
        builder.addAction(R.drawable.tsd_desk_logo, (CharSequence) "Pin", makeBroadcast(context, rowId, base + 7000, ACTION_PREFIX + "PIN"));
        Intent open = new Intent(context, MainActivity.class);
        open.setFlags(0x34000000);
        PendingIntent openIntent = PendingIntent.getActivity(context, base + 8000, open, 0x0c000000);
        builder.addAction(R.drawable.tsd_desk_logo, (CharSequence) "Open Desk", openIntent);
        return builder;
    }

    private static PendingIntent makeBroadcast(Context context, long rowId, int requestCode, String action) {
        Intent intent = new Intent(context, DeskActionReceiver.class);
        intent.setAction(action);
        intent.putExtra("extra_row_id", rowId);
        return PendingIntent.getBroadcast(context, requestCode, intent, 0x0c000000);
    }
}
