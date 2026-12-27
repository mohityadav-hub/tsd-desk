package com.mohit.officemsgsorter.storage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.WhatsAppNotificationListener;
import com.mohit.officemsgsorter.rules.CustomKeywordRule;
import com.mohit.officemsgsorter.rules.DeskHelpers;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.rules.MessageClassifier;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: AppPrefs.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0013J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bJ\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010\u0014\u001a\u00020\u0015J*\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0005J\u001c\u0010$\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u001c\u0010&\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\"\u0010'\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00050!J\u000e\u0010)\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010+\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010,\u001a\u00020*J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u00100\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020/0.J\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0!2\u0006\u0010\u0014\u001a\u00020\u0015J,\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u001bJ$\u00107\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0!H\u0002J\u0010\u00108\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u00109\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010:\u001a\u0004\u0018\u00010\u0005J\u0016\u0010;\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u0005J\u0016\u0010=\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u0005J\u000e\u0010>\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010?\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010@\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bJ\u000e\u0010A\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010B\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010C\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010D\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u0005J\u000e\u0010F\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010G\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010H\u001a\u00020I2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u0005J\u0016\u0010L\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u0005J \u0010M\u001a\u0004\u0018\u00010I2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00052\u0006\u0010N\u001a\u00020OR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/mohit/officemsgsorter/storage/AppPrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_GROUP_KEYWORD", "KEY_PINNED_IDS", "KEY_DONE_IDS", "KEY_REMARKS_JSON", "KEY_THEME_MODE", "KEY_CUSTOM_RULES", "KEY_CRITICAL_ALERTS", "KEY_LAST_SEEN_JSON", "KEY_WATCHED_FOLDER_URI", "KEY_SCANNED_DOC_KEYS", "KEY_AUTO_SCAN_PERMISSION_ASKED", "DEFAULT_GROUP_KEYWORD", "getThemeMode", "Lcom/mohit/officemsgsorter/storage/ThemeMode;", "context", "Landroid/content/Context;", "setThemeMode", "", "mode", "getPinnedIds", "", "", "togglePinnedId", "id", "getDoneIds", "toggleDoneId", "getRemarks", "", "setRemark", "remark", "setPinnedIds", "ids", "setDoneIds", "setRemarksMap", "map", "isCriticalAlertsEnabled", "", "setCriticalAlertsEnabled", "enabled", "getCustomRules", "", "Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "saveCustomRules", "rules", "getLastSeenBucketTimes", "markBucketSeen", "bucket", "Lcom/mohit/officemsgsorter/rules/MainBucket;", "timestampMillis", "saveLastSeenMap", "getWatchedFolderUri", "setWatchedFolderUri", "uriString", "isDocKeyScanned", "key", "markDocKeyScanned", "wasAutoScanPermissionAsked", "markAutoScanPermissionAsked", "clearMessageMetadata", "clearAllMessageMetadata", "isBatteryOptimizationIgnored", "getTargetGroupKeyword", "setTargetGroupKeyword", "keyword", "syncClassifierKeyword", "isNotificationAccessEnabled", "photoDir", "Ljava/io/File;", "getPhotoFileForHash", "contentHash", "deletePhotoForHash", "savePhotoForHash", "bitmap", "Landroid/graphics/Bitmap;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class AppPrefs {
    public static final int $stable = 0;
    public static final String DEFAULT_GROUP_KEYWORD = "Control Room TSD/SSB";
    public static final AppPrefs INSTANCE = new AppPrefs();
    private static final String KEY_AUTO_SCAN_PERMISSION_ASKED = "auto_scan_permission_asked";
    private static final String KEY_CRITICAL_ALERTS = "critical_alerts_enabled";
    private static final String KEY_CUSTOM_RULES = "custom_keyword_rules";
    private static final String KEY_DONE_IDS = "done_message_ids";
    private static final String KEY_GROUP_KEYWORD = "target_group_keyword";
    private static final String KEY_LAST_SEEN_JSON = "bucket_last_seen_json";
    private static final String KEY_PINNED_IDS = "pinned_message_ids";
    private static final String KEY_REMARKS_JSON = "message_remarks_json";
    private static final String KEY_SCANNED_DOC_KEYS = "scanned_doc_keys";
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String KEY_WATCHED_FOLDER_URI = "watched_docs_folder_uri";
    private static final String PREFS_NAME = "tsd_desk_prefs";

    private AppPrefs() {
    }

    public final ThemeMode getThemeMode(Context context) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        String name = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_THEME_MODE, "SYSTEM");
        Iterable $this$firstOrNull$iv = ThemeMode.getEntries();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                ThemeMode it2 = (ThemeMode) element$iv;
                if (Intrinsics.areEqual(it2.name(), name)) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        ThemeMode themeMode = (ThemeMode) element$iv;
        return themeMode == null ? ThemeMode.SYSTEM : themeMode;
    }

    public final void setThemeMode(Context context, ThemeMode mode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_THEME_MODE, mode.name()).apply();
    }

    public final Set<Long> getPinnedIds(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable raw = context.getSharedPreferences(PREFS_NAME, 0).getStringSet(KEY_PINNED_IDS, SetsKt.emptySet());
        if (raw == null) {
            raw = SetsKt.emptySet();
        }
        Iterable $this$mapNotNull$iv = raw;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Intrinsics.checkNotNull(it);
            Long longOrNull = StringsKt.toLongOrNull(it);
            if (longOrNull != null) {
                destination$iv$iv.add(longOrNull);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public final Set<Long> togglePinnedId(Context context, long id) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        Set current = CollectionsKt.toMutableSet(getPinnedIds(context));
        if (!current.add(Long.valueOf(id))) {
            current.remove(Long.valueOf(id));
        }
        SharedPreferences.Editor edit = prefs.edit();
        Set $this$map$iv = current;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Number) item$iv$iv).longValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        edit.putStringSet(KEY_PINNED_IDS, CollectionsKt.toSet((List) destination$iv$iv)).apply();
        return current;
    }

    public final Set<Long> getDoneIds(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable raw = context.getSharedPreferences(PREFS_NAME, 0).getStringSet(KEY_DONE_IDS, SetsKt.emptySet());
        if (raw == null) {
            raw = SetsKt.emptySet();
        }
        Iterable $this$mapNotNull$iv = raw;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Intrinsics.checkNotNull(it);
            Long longOrNull = StringsKt.toLongOrNull(it);
            if (longOrNull != null) {
                destination$iv$iv.add(longOrNull);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public final Set<Long> toggleDoneId(Context context, long id) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        Set current = CollectionsKt.toMutableSet(getDoneIds(context));
        if (!current.add(Long.valueOf(id))) {
            current.remove(Long.valueOf(id));
        }
        SharedPreferences.Editor edit = prefs.edit();
        Set $this$map$iv = current;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Number) item$iv$iv).longValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        edit.putStringSet(KEY_DONE_IDS, CollectionsKt.toSet((List) destination$iv$iv)).apply();
        return current;
    }

    public final Map<Long, String> getRemarks(Context context) {
        Object m6865constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        String raw = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_REMARKS_JSON, null);
        if (raw == null) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppPrefs appPrefs = this;
            JSONObject json = new JSONObject(raw);
            Map map = new LinkedHashMap();
            Iterator keys = json.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Intrinsics.checkNotNull(key);
                Long longOrNull = StringsKt.toLongOrNull(key);
                if (longOrNull != null) {
                    long id = longOrNull.longValue();
                    String optString = json.optString(key, "");
                    Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                    String value = StringsKt.trim((CharSequence) optString).toString();
                    if (value.length() > 0) {
                        map.put(Long.valueOf(id), value);
                    }
                }
            }
            m6865constructorimpl = Result.m6865constructorimpl(map);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        Map emptyMap = MapsKt.emptyMap();
        if (Result.m6871isFailureimpl(m6865constructorimpl)) {
            m6865constructorimpl = emptyMap;
        }
        return (Map) m6865constructorimpl;
    }

    public final Map<Long, String> setRemark(Context context, long id, String remark) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remark, "remark");
        Map updated = MapsKt.toMutableMap(getRemarks(context));
        String clean = StringsKt.trim((CharSequence) remark).toString();
        if (clean.length() == 0) {
            updated.remove(Long.valueOf(id));
        } else {
            updated.put(Long.valueOf(id), clean);
        }
        JSONObject json = new JSONObject();
        for (Map.Entry element$iv : updated.entrySet()) {
            long k = element$iv.getKey().longValue();
            String v = element$iv.getValue();
            json.put(String.valueOf(k), v);
        }
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_REMARKS_JSON, json.toString()).apply();
        return updated;
    }

    public final void setPinnedIds(Context context, Set<Long> ids) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ids, "ids");
        SharedPreferences.Editor edit = context.getSharedPreferences(PREFS_NAME, 0).edit();
        Set<Long> $this$map$iv = ids;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Number) item$iv$iv).longValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        edit.putStringSet(KEY_PINNED_IDS, CollectionsKt.toSet((List) destination$iv$iv)).apply();
    }

    public final void setDoneIds(Context context, Set<Long> ids) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ids, "ids");
        SharedPreferences.Editor edit = context.getSharedPreferences(PREFS_NAME, 0).edit();
        Set<Long> $this$map$iv = ids;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Number) item$iv$iv).longValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        edit.putStringSet(KEY_DONE_IDS, CollectionsKt.toSet((List) destination$iv$iv)).apply();
    }

    public final void setRemarksMap(Context context, Map<Long, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject json = new JSONObject();
        for (Map.Entry element$iv : map.entrySet()) {
            long k = element$iv.getKey().longValue();
            String v = element$iv.getValue();
            if (!StringsKt.isBlank(v)) {
                json.put(String.valueOf(k), StringsKt.trim((CharSequence) v).toString());
            }
        }
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_REMARKS_JSON, json.toString()).apply();
    }

    public final boolean isCriticalAlertsEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getBoolean(KEY_CRITICAL_ALERTS, true);
    }

    public final void setCriticalAlertsEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putBoolean(KEY_CRITICAL_ALERTS, enabled).apply();
    }

    public final List<CustomKeywordRule> getCustomRules(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String raw = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_CUSTOM_RULES, "");
        return DeskHelpers.INSTANCE.parseCustomKeywordRules(raw);
    }

    public final void saveCustomRules(Context context, List<CustomKeywordRule> rules) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rules, "rules");
        List<CustomKeywordRule> $this$distinctBy$iv = rules;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            CustomKeywordRule it = (CustomKeywordRule) e$iv;
            String lowerCase = StringsKt.trim((CharSequence) it.getKeyword()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set$iv.add(TuplesKt.to(lowerCase, it.getBucket()))) {
                list$iv.add(e$iv);
            }
        }
        ArrayList clean = list$iv;
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_CUSTOM_RULES, DeskHelpers.INSTANCE.serializeCustomKeywordRules(clean)).apply();
        MessageClassifier.INSTANCE.setCustomKeywordRules(clean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Long> getLastSeenBucketTimes(Context context) {
        Object m6865constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        String raw = prefs.getString(KEY_LAST_SEEN_JSON, null);
        if (raw == null) {
            long now = System.currentTimeMillis();
            Iterable $this$associate$iv = MainBucket.getEntries();
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associate$iv) {
                MainBucket it = (MainBucket) element$iv$iv;
                Iterable $this$associate$iv2 = $this$associate$iv;
                Pair pair = TuplesKt.to(it.name(), Long.valueOf(now));
                destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                $this$associate$iv = $this$associate$iv2;
                prefs = prefs;
            }
            saveLastSeenMap(context, destination$iv$iv);
            return destination$iv$iv;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppPrefs appPrefs = this;
            JSONObject json = new JSONObject(raw);
            Map map = new LinkedHashMap();
            for (MainBucket bucket : MainBucket.getEntries()) {
                map.put(bucket.name(), Long.valueOf(json.optLong(bucket.name(), 0L)));
            }
            m6865constructorimpl = Result.m6865constructorimpl(map);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m6868exceptionOrNullimpl = Result.m6868exceptionOrNullimpl(m6865constructorimpl);
        if (m6868exceptionOrNullimpl != null) {
            Throwable it2 = m6868exceptionOrNullimpl;
            Iterable $this$associate$iv3 = MainBucket.getEntries();
            int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv3, 10)), 16);
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
            for (Object element$iv$iv2 : $this$associate$iv3) {
                MainBucket it3 = (MainBucket) element$iv$iv2;
                Throwable it4 = it2;
                Pair pair2 = TuplesKt.to(it3.name(), 0L);
                destination$iv$iv2.put(pair2.getFirst(), pair2.getSecond());
                it2 = it4;
            }
            m6865constructorimpl = destination$iv$iv2;
        }
        return (Map) m6865constructorimpl;
    }

    public static /* synthetic */ Map markBucketSeen$default(AppPrefs appPrefs, Context context, MainBucket mainBucket, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return appPrefs.markBucketSeen(context, mainBucket, j);
    }

    public final Map<String, Long> markBucketSeen(Context context, MainBucket bucket, long timestampMillis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Map updated = MapsKt.toMutableMap(getLastSeenBucketTimes(context));
        Long l = updated.get(bucket.name());
        long prev = l != null ? l.longValue() : 0L;
        if (timestampMillis > prev) {
            updated.put(bucket.name(), Long.valueOf(timestampMillis));
            saveLastSeenMap(context, updated);
        }
        return updated;
    }

    private final void saveLastSeenMap(Context context, Map<String, Long> map) {
        JSONObject json = new JSONObject();
        for (Map.Entry element$iv : map.entrySet()) {
            String k = element$iv.getKey();
            long v = element$iv.getValue().longValue();
            json.put(k, v);
        }
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_LAST_SEEN_JSON, json.toString()).apply();
    }

    public final String getWatchedFolderUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String it = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_WATCHED_FOLDER_URI, null);
        if (it == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    public final void setWatchedFolderUri(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor $this$setWatchedFolderUri_u24lambda_u2417 = context.getSharedPreferences(PREFS_NAME, 0).edit();
        String str = uriString;
        if (str == null || StringsKt.isBlank(str)) {
            $this$setWatchedFolderUri_u24lambda_u2417.remove(KEY_WATCHED_FOLDER_URI);
        } else {
            $this$setWatchedFolderUri_u24lambda_u2417.putString(KEY_WATCHED_FOLDER_URI, StringsKt.trim((CharSequence) uriString).toString());
        }
        $this$setWatchedFolderUri_u24lambda_u2417.apply();
    }

    public final boolean isDocKeyScanned(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Set set = context.getSharedPreferences(PREFS_NAME, 0).getStringSet(KEY_SCANNED_DOC_KEYS, SetsKt.emptySet());
        if (set == null) {
            set = SetsKt.emptySet();
        }
        return set.contains(key);
    }

    public final void markDocKeyScanned(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        Set<String> stringSet = prefs.getStringSet(KEY_SCANNED_DOC_KEYS, SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt.emptySet();
        }
        List current = CollectionsKt.toMutableList((Collection) stringSet);
        if (!current.contains(key)) {
            current.add(key);
            List trimmed = current.size() > 500 ? CollectionsKt.takeLast(current, 500) : current;
            prefs.edit().putStringSet(KEY_SCANNED_DOC_KEYS, CollectionsKt.toSet(trimmed)).apply();
        }
    }

    public final boolean wasAutoScanPermissionAsked(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getBoolean(KEY_AUTO_SCAN_PERMISSION_ASKED, false);
    }

    public final void markAutoScanPermissionAsked(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putBoolean(KEY_AUTO_SCAN_PERMISSION_ASKED, true).apply();
    }

    public final void clearMessageMetadata(Context context, long id) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        Set $this$clearMessageMetadata_u24lambda_u2418 = CollectionsKt.toMutableSet(getPinnedIds(context));
        $this$clearMessageMetadata_u24lambda_u2418.remove(Long.valueOf(id));
        Set $this$clearMessageMetadata_u24lambda_u2419 = CollectionsKt.toMutableSet(getDoneIds(context));
        $this$clearMessageMetadata_u24lambda_u2419.remove(Long.valueOf(id));
        Map $this$clearMessageMetadata_u24lambda_u2420 = MapsKt.toMutableMap(getRemarks(context));
        $this$clearMessageMetadata_u24lambda_u2420.remove(Long.valueOf(id));
        JSONObject json = new JSONObject();
        for (Map.Entry element$iv : $this$clearMessageMetadata_u24lambda_u2420.entrySet()) {
            long k = ((Number) element$iv.getKey()).longValue();
            String v = (String) element$iv.getValue();
            json.put(String.valueOf(k), v);
        }
        SharedPreferences.Editor edit = prefs.edit();
        Set $this$map$iv = $this$clearMessageMetadata_u24lambda_u2418;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Number) item$iv$iv).longValue();
            destination$iv$iv.add(String.valueOf(it));
        }
        SharedPreferences.Editor putStringSet = edit.putStringSet(KEY_PINNED_IDS, CollectionsKt.toSet((List) destination$iv$iv));
        Set $this$map$iv2 = $this$clearMessageMetadata_u24lambda_u2419;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            long it2 = ((Number) item$iv$iv2).longValue();
            destination$iv$iv2.add(String.valueOf(it2));
        }
        putStringSet.putStringSet(KEY_DONE_IDS, CollectionsKt.toSet((List) destination$iv$iv2)).putString(KEY_REMARKS_JSON, json.toString()).apply();
    }

    public final void clearAllMessageMetadata(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().remove(KEY_PINNED_IDS).remove(KEY_DONE_IDS).remove(KEY_REMARKS_JSON).apply();
    }

    public final boolean isBatteryOptimizationIgnored(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        PowerManager pm = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (pm == null) {
            return false;
        }
        return pm.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final String getTargetGroupKeyword(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        String it = prefs.getString(KEY_GROUP_KEYWORD, DEFAULT_GROUP_KEYWORD);
        if (it == null) {
            return DEFAULT_GROUP_KEYWORD;
        }
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        return it != null ? it : DEFAULT_GROUP_KEYWORD;
    }

    public final void setTargetGroupKeyword(Context context, String keyword) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        String obj = StringsKt.trim((CharSequence) keyword).toString();
        if (obj.length() == 0) {
            obj = DEFAULT_GROUP_KEYWORD;
        }
        String clean = obj;
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_GROUP_KEYWORD, clean).apply();
        MessageClassifier.INSTANCE.setTargetGroupKeyword(clean);
    }

    public final String syncClassifierKeyword(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String keyword = getTargetGroupKeyword(context);
        MessageClassifier.INSTANCE.setTargetGroupKeyword(keyword);
        MessageClassifier.INSTANCE.setCustomKeywordRules(getCustomRules(context));
        return keyword;
    }

    public final boolean isNotificationAccessEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String enabled = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (enabled == null) {
            enabled = "";
        }
        String expected = new ComponentName(context, (Class<?>) WhatsAppNotificationListener.class).flattenToString();
        Intrinsics.checkNotNullExpressionValue(expected, "flattenToString(...)");
        String shortExpected = new ComponentName(context, (Class<?>) WhatsAppNotificationListener.class).flattenToShortString();
        Intrinsics.checkNotNullExpressionValue(shortExpected, "flattenToShortString(...)");
        Iterable $this$any$iv = StringsKt.split$default((CharSequence) enabled, new char[]{':'}, false, 0, 6, (Object) null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (((Intrinsics.areEqual(it, expected) || Intrinsics.areEqual(it, shortExpected)) ? 1 : null) != null) {
                return true;
            }
        }
        return false;
    }

    private final File photoDir(Context context) {
        File $this$photoDir_u24lambda_u2427 = new File(context.getFilesDir(), "msg_photos");
        if (!$this$photoDir_u24lambda_u2427.exists()) {
            $this$photoDir_u24lambda_u2427.mkdirs();
        }
        return $this$photoDir_u24lambda_u2427;
    }

    public final File getPhotoFileForHash(Context context, String contentHash) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        if (StringsKt.isBlank(contentHash)) {
            return null;
        }
        File file = new File(photoDir(context), contentHash + ".jpg");
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    public final void deletePhotoForHash(Context context, String contentHash) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        if (StringsKt.isBlank(contentHash)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppPrefs $this$deletePhotoForHash_u24lambda_u2428 = this;
            Result.m6865constructorimpl(Boolean.valueOf(new File($this$deletePhotoForHash_u24lambda_u2428.photoDir(context), contentHash + ".jpg").delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(2:2|3)|(12:7|8|9|10|11|12|(1:14)|15|16|(1:18)|19|20)|35|8|9|10|11|12|(0)|15|16|(0)|19|20|(2:(0)|(1:27))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        r5 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m6865constructorimpl(kotlin.ResultKt.createFailure(r0));
        r4 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0089 A[Catch: all -> 0x009c, TryCatch #2 {all -> 0x009c, blocks: (B:12:0x0084, B:14:0x0089, B:15:0x008c, B:30:0x0098, B:31:0x009b, B:10:0x0075, B:26:0x0095), top: B:9:0x0075, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b1  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File savePhotoForHash(android.content.Context r17, java.lang.String r18, android.graphics.Bitmap r19) {
        /*
            r16 = this;
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "contentHash"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9e
            r0 = r16
            com.mohit.officemsgsorter.storage.AppPrefs r0 = (com.mohit.officemsgsorter.storage.AppPrefs) r0     // Catch: java.lang.Throwable -> L9e
            r5 = r0
            r6 = 0
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L9e
            java.io.File r7 = r5.photoDir(r1)     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            r8.<init>()     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r8 = r8.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r9 = ".jpg"
            java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L9e
            r0.<init>(r7, r8)     // Catch: java.lang.Throwable -> L9e
            r7 = r0
            r8 = 1400(0x578, float:1.962E-42)
            int r0 = r19.getWidth()     // Catch: java.lang.Throwable -> L9e
            r9 = r0
            int r0 = r19.getHeight()     // Catch: java.lang.Throwable -> L9e
            r10 = r0
            if (r9 > r8) goto L4d
            if (r10 <= r8) goto L4b
            goto L4d
        L4b:
            r11 = r3
            goto L6a
        L4d:
            float r0 = (float) r8     // Catch: java.lang.Throwable -> L9e
            float r11 = (float) r9     // Catch: java.lang.Throwable -> L9e
            float r0 = r0 / r11
            float r11 = (float) r8     // Catch: java.lang.Throwable -> L9e
            float r12 = (float) r10     // Catch: java.lang.Throwable -> L9e
            float r11 = r11 / r12
            float r0 = java.lang.Math.min(r0, r11)     // Catch: java.lang.Throwable -> L9e
            float r11 = (float) r9     // Catch: java.lang.Throwable -> L9e
            float r11 = r11 * r0
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L9e
            r12 = 1
            int r11 = kotlin.ranges.RangesKt.coerceAtLeast(r11, r12)     // Catch: java.lang.Throwable -> L9e
            float r13 = (float) r10     // Catch: java.lang.Throwable -> L9e
            float r13 = r13 * r0
            int r13 = (int) r13     // Catch: java.lang.Throwable -> L9e
            int r13 = kotlin.ranges.RangesKt.coerceAtLeast(r13, r12)     // Catch: java.lang.Throwable -> L9e
            android.graphics.Bitmap r11 = android.graphics.Bitmap.createScaledBitmap(r3, r11, r13, r12)     // Catch: java.lang.Throwable -> L9e
        L6a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)     // Catch: java.lang.Throwable -> L9e
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L9e
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L9e
            r12 = r0
            java.io.Closeable r12 = (java.io.Closeable) r12     // Catch: java.lang.Throwable -> L9e
            r0 = r12
            java.io.FileOutputStream r0 = (java.io.FileOutputStream) r0     // Catch: java.lang.Throwable -> L92
            r13 = 0
            android.graphics.Bitmap$CompressFormat r14 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L92
            r15 = r0
            java.io.OutputStream r15 = (java.io.OutputStream) r15     // Catch: java.lang.Throwable -> L92
            r4 = 85
            r11.compress(r14, r4, r15)     // Catch: java.lang.Throwable -> L92
            r4 = 0
            kotlin.io.CloseableKt.closeFinally(r12, r4)     // Catch: java.lang.Throwable -> L9c
            if (r11 == r3) goto L8c
            r11.recycle()     // Catch: java.lang.Throwable -> L9c
        L8c:
            java.lang.Object r0 = kotlin.Result.m6865constructorimpl(r7)     // Catch: java.lang.Throwable -> L9c
            goto Laa
        L92:
            r0 = move-exception
            r4 = 0
            r13 = r0
            throw r13     // Catch: java.lang.Throwable -> L96
        L96:
            r0 = move-exception
            r14 = r0
            kotlin.io.CloseableKt.closeFinally(r12, r13)     // Catch: java.lang.Throwable -> L9c
            throw r14     // Catch: java.lang.Throwable -> L9c
        L9c:
            r0 = move-exception
            goto La0
        L9e:
            r0 = move-exception
            r4 = 0
        La0:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6865constructorimpl(r0)
        Laa:
            boolean r5 = kotlin.Result.m6871isFailureimpl(r0)
            if (r5 == 0) goto Lb1
            goto Lb2
        Lb1:
            r4 = r0
        Lb2:
            java.io.File r4 = (java.io.File) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.AppPrefs.savePhotoForHash(android.content.Context, java.lang.String, android.graphics.Bitmap):java.io.File");
    }
}
