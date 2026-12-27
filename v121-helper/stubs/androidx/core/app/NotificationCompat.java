package androidx.core.app;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
public class NotificationCompat {
    public static class Builder {
        public Builder(Context context, String channelId) {}
        public Builder setSmallIcon(int icon) { return this; }
        public Builder setContentTitle(CharSequence title) { return this; }
        public Builder setContentText(CharSequence text) { return this; }
        public Builder setContentIntent(PendingIntent intent) { return this; }
        public Builder setPriority(int pri) { return this; }
        public Builder setCategory(String category) { return this; }
        public Builder setOngoing(boolean ongoing) { return this; }
        public Builder setSilent(boolean silent) { return this; }
        public Builder setShowWhen(boolean show) { return this; }
        public Builder addAction(int icon, CharSequence title, PendingIntent intent) { return this; }
        public Notification build() { return null; }
    }
}
