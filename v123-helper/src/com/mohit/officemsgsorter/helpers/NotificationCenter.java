package com.mohit.officemsgsorter.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Persistent notification history for the top-bar notification bell.
 *
 * Incoming linked-chat messages (from WhatsAppNotificationListener) and critical
 * alerts (from DeskAlertNotifier) are stored as small JSON entries in the app's
 * existing tsd_desk_prefs SharedPreferences file.  The bell view registers a
 * callback so the badge updates immediately while the activity is alive; after
 * process restarts everything is restored from prefs.
 */
public final class NotificationCenter {
    private static final String TAG = "TSDDeskPro";
    private static final String PREFS = "tsd_desk_prefs";
    private static final String KEY_ITEMS = "bell_items_json";
    private static final String KEY_UNREAD = "bell_unread_count";
    private static final int MAX_ITEMS = 30;
    private static final int MAX_UNREAD = 999;

    private static final Object LOCK = new Object();
    private static final CopyOnWriteArrayList<Callback> CALLBACKS = new CopyOnWriteArrayList<Callback>();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    public interface Callback {
        void onBellDataChanged();
    }

    public static final class Item {
        public final long id;
        public final String title;
        public final String body;
        public final String kind;
        public final long time;

        Item(long id, String title, String body, String kind, long time) {
            this.id = id;
            this.title = title == null ? "" : title;
            this.body = body == null ? "" : body;
            this.kind = kind == null ? "message" : kind;
            this.time = time;
        }
    }

    private NotificationCenter() {
    }

    private static SharedPreferences prefs(Context context) {
        Context app = context.getApplicationContext();
        if (app == null) {
            app = context;
        }
        return app.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static void register(Callback callback) {
        if (callback == null) {
            return;
        }
        if (!CALLBACKS.contains(callback)) {
            CALLBACKS.add(callback);
        }
    }

    public static void unregister(Callback callback) {
        if (callback != null) {
            CALLBACKS.remove(callback);
        }
    }

    private static void dispatchChanged() {
        MAIN.post(new Runnable() {
            @Override
            public void run() {
                for (Callback callback : CALLBACKS) {
                    try {
                        callback.onBellDataChanged();
                    } catch (Throwable ignored) {
                    }
                }
            }
        });
    }

    public static int getUnreadCount(Context context) {
        try {
            return prefs(context).getInt(KEY_UNREAD, 0);
        } catch (Throwable t) {
            return 0;
        }
    }

    public static List<Item> getNotifications(Context context) {
        ArrayList<Item> out = new ArrayList<Item>();
        try {
            synchronized (LOCK) {
                loadLocked(prefs(context), out);
            }
        } catch (Throwable t) {
            Log.w(TAG, "bell load failed", t);
        }
        return out;
    }

    public static void markAllRead(Context context) {
        try {
            boolean changed = false;
            synchronized (LOCK) {
                SharedPreferences sp = prefs(context);
                if (sp.getInt(KEY_UNREAD, 0) != 0) {
                    sp.edit().putInt(KEY_UNREAD, 0).apply();
                    changed = true;
                }
            }
            if (changed) {
                dispatchChanged();
            }
        } catch (Throwable t) {
            Log.w(TAG, "bell mark read failed", t);
        }
    }

    public static void clearAll(Context context) {
        try {
            synchronized (LOCK) {
                SharedPreferences sp = prefs(context);
                sp.edit().putString(KEY_ITEMS, "[]").putInt(KEY_UNREAD, 0).apply();
            }
            dispatchChanged();
        } catch (Throwable t) {
            Log.w(TAG, "bell clear failed", t);
        }
    }

    /**
     * Records one incoming linked-chat notification. Called from
     * WhatsAppNotificationListener.processStatusBarNotification before the
     * capture coroutine is launched.
     */
    public static void recordWhatsApp(Context context, String group, List entries,
                                      int photoCount, int pdfCount, long postTime) {
        if (context == null) {
            return;
        }
        try {
            String title = clean(group, 60);
            if (title.length() == 0) {
                title = "WhatsApp message";
            }
            String preview = null;
            int msgCount = 0;
            if (entries != null) {
                for (Object entry : entries) {
                    String text = pairFirst(entry);
                    if (text == null || text.trim().length() == 0) {
                        continue;
                    }
                    if (preview == null) {
                        preview = clean(text, 170);
                    }
                    msgCount++;
                }
            }
            String body;
            if (preview != null) {
                body = preview;
                if (msgCount > 1) {
                    body = body + "  (+" + (msgCount - 1) + " more)";
                }
            } else if (photoCount > 0 && pdfCount > 0) {
                body = "Photo + PDF document";
            } else if (photoCount > 0) {
                body = photoCount > 1 ? (photoCount + " photos") : "Photo";
            } else if (pdfCount > 0) {
                body = pdfCount > 1 ? (pdfCount + " PDF documents") : "PDF document";
            } else {
                body = "New message";
            }
            long time = postTime > 0 ? postTime : System.currentTimeMillis();
            addItem(context, title, body, "message", time);
        } catch (Throwable t) {
            Log.w(TAG, "bell record message failed", t);
        }
    }

    /**
     * Records a posted critical alert. Called from DeskAlertNotifier after the
     * alert notification has been accepted.  Uses reflection for the app's
     * result object so this helper dex has no compile-time app dependency.
     */
    public static void recordCriticalAlert(Context context, Object result, String rawBody) {
        if (context == null) {
            return;
        }
        try {
            String subtype = reflectString(result, "getSubType");
            String label = formatSubType(subtype);
            String primary = reflectString(result, "getPrimaryId");
            String route = reflectString(result, "getRouteOrLocation");
            String metric = reflectString(result, "getMetricOrTime");

            String title = label.length() == 0 ? "Critical Alert" : label;
            if (primary.length() > 0) {
                title = title + " \u2022 " + primary;
            } else if (route.length() > 0) {
                title = title + " \u2022 " + route;
            }

            String body = firstNonBlankLine(rawBody);
            if (body.length() == 0) {
                StringBuilder sb = new StringBuilder();
                if (label.length() > 0) {
                    sb.append(label);
                }
                if (route.length() > 0) {
                    if (sb.length() > 0) {
                        sb.append(" \u2022 ");
                    }
                    sb.append(route);
                }
                if (metric.length() > 0) {
                    if (sb.length() > 0) {
                        sb.append(" \u2022 ");
                    }
                    sb.append(metric);
                }
                body = sb.toString();
            }
            if (body.length() == 0) {
                body = "Critical incident detected";
            }
            addItem(context, clean(title, 70), clean(body, 170), "alert", System.currentTimeMillis());
        } catch (Throwable t) {
            Log.w(TAG, "bell record alert failed", t);
        }
    }

    private static void addItem(Context context, String title, String body, String kind, long time) {
        try {
            synchronized (LOCK) {
                SharedPreferences sp = prefs(context);
                ArrayList<Item> items = new ArrayList<Item>();
                loadLocked(sp, items);

                // Same status-bar notification can be re-delivered on listener
                // reconnect; skip exact duplicates (same time + title + body).
                for (Item existing : items) {
                    if (existing.time == time
                            && existing.kind.equals(kind)
                            && existing.title.equals(title)
                            && existing.body.equals(body)) {
                        return;
                    }
                }

                items.add(0, new Item(time, title, body, kind, time));
                while (items.size() > MAX_ITEMS) {
                    items.remove(items.size() - 1);
                }

                int unread = sp.getInt(KEY_UNREAD, 0) + 1;
                if (unread > MAX_UNREAD) {
                    unread = MAX_UNREAD;
                }
                sp.edit().putString(KEY_ITEMS, serialize(items)).putInt(KEY_UNREAD, unread).apply();
            }
            dispatchChanged();
        } catch (Throwable t) {
            Log.w(TAG, "bell add failed", t);
        }
    }

    private static void loadLocked(SharedPreferences sp, List<Item> out) {
        String raw = sp.getString(KEY_ITEMS, "[]");
        if (raw == null || raw.length() == 0) {
            return;
        }
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o == null) {
                    continue;
                }
                out.add(new Item(
                        o.optLong("id", 0L),
                        o.optString("title", ""),
                        o.optString("body", ""),
                        o.optString("kind", "message"),
                        o.optLong("time", 0L)));
            }
        } catch (Throwable t) {
            Log.w(TAG, "bell parse failed", t);
        }
    }

    private static String serialize(List<Item> items) {
        JSONArray arr = new JSONArray();
        try {
            for (Item item : items) {
                JSONObject o = new JSONObject();
                o.put("id", item.id);
                o.put("title", item.title);
                o.put("body", item.body);
                o.put("kind", item.kind);
                o.put("time", item.time);
                arr.put(o);
            }
            return arr.toString();
        } catch (Throwable t) {
            return "[]";
        }
    }

    private static String pairFirst(Object entry) {
        if (entry == null) {
            return null;
        }
        try {
            if (entry instanceof kotlin.Pair) {
                Object first = ((kotlin.Pair) entry).getFirst();
                return first instanceof String ? (String) first : null;
            }
        } catch (Throwable ignored) {
        }
        try {
            Method m = entry.getClass().getMethod("getFirst");
            Object first = m.invoke(entry);
            return first instanceof String ? (String) first : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String reflectString(Object target, String methodName) {
        if (target == null) {
            return "";
        }
        try {
            Method m = target.getClass().getMethod(methodName);
            Object value = m.invoke(target);
            return value instanceof String ? (String) value : "";
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static String formatSubType(String subtype) {
        if (subtype == null || subtype.length() == 0) {
            return "";
        }
        try {
            Class<?> cls = Class.forName("com.mohit.officemsgsorter.ui.theme.TsdThemeKt");
            Method m = cls.getMethod("formatSubTypeLabel", String.class);
            Object value = m.invoke(null, subtype);
            if (value instanceof String) {
                return (String) value;
            }
        } catch (Throwable ignored) {
        }
        String lower = subtype.toLowerCase(Locale.US).replace('_', ' ');
        if (lower.length() > 0) {
            return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
        }
        return "";
    }

    private static String firstNonBlankLine(String text) {
        if (text == null) {
            return "";
        }
        String[] lines = text.split("\\r?\\n");
        for (String line : lines) {
            if (line != null && line.trim().length() > 0) {
                return line.trim();
            }
        }
        return "";
    }

    private static String clean(String text, int maxLen) {
        if (text == null) {
            return "";
        }
        String s = text.replace('\r', ' ').replace('\n', ' ').replace('\t', ' ');
        StringBuilder sb = new StringBuilder();
        boolean lastSpace = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                if (!lastSpace) {
                    sb.append(c);
                }
                lastSpace = true;
            } else {
                sb.append(c);
                lastSpace = false;
            }
        }
        String trimmed = sb.toString().trim();
        if (trimmed.length() > maxLen) {
            trimmed = trimmed.substring(0, Math.max(0, maxLen - 1)).trim() + "\u2026";
        }
        return trimmed;
    }
}
