package com.mohit.officemsgsorter.capture;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.mohit.officemsgsorter.MainActivity;
import com.mohit.officemsgsorter.R;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.rules.SubTypes;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.ui.theme.TsdThemeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* compiled from: DeskAlertNotifier.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J.\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mohit/officemsgsorter/capture/DeskAlertNotifier;", "", "<init>", "()V", "CHANNEL_ID", "", "EXTRA_OPEN_BUCKET", "recentlyAlertedHashes", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "ensureChannel", "", "context", "Landroid/content/Context;", "hasPostPermission", "", "isCriticalIncident", "result", "Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "rawBody", "maybeNotifyCritical", "contentHash", "rowId", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class DeskAlertNotifier {
    public static final String CHANNEL_ID = "tsd_critical_alerts";
    public static final String EXTRA_OPEN_BUCKET = "extra_open_bucket";
    public static final DeskAlertNotifier INSTANCE = new DeskAlertNotifier();
    private static final LinkedHashSet<String> recentlyAlertedHashes = new LinkedHashSet<>();
    public static final int $stable = 8;

    private DeskAlertNotifier() {
    }

    public final void ensureChannel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        NotificationManager manager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (manager != null && manager.getNotificationChannel(CHANNEL_ID) == null) {
            NotificationChannel $this$ensureChannel_u24lambda_u240 = new NotificationChannel(CHANNEL_ID, "Critical Detention Alerts", 4);
            $this$ensureChannel_u24lambda_u240.setDescription("Priority alerts for Stone Pelting, CRO, and MRO incidents");
            $this$ensureChannel_u24lambda_u240.enableVibration(true);
            manager.createNotificationChannel($this$ensureChannel_u24lambda_u240);
        }
    }

    public final boolean hasPostPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final boolean isCriticalIncident(ClassificationResult result, String rawBody) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        if (result.getBucket() != MainBucket.DETENTION) {
            return false;
        }
        if (Intrinsics.areEqual(result.getSubType(), SubTypes.STONE_PELTING) || Intrinsics.areEqual(result.getSubType(), SubTypes.CRO_MRO)) {
            return true;
        }
        String lower = rawBody.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lower, (CharSequence) "stone pelting", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "cattle run over", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "man run over", false, 2, (Object) null);
    }

    public final void maybeNotifyCritical(Context context, ClassificationResult result, String contentHash, String rawBody, long rowId) {
        Object element$iv;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        if (AppPrefs.INSTANCE.isCriticalAlertsEnabled(context) && isCriticalIncident(result, rawBody) && hasPostPermission(context)) {
            synchronized (recentlyAlertedHashes) {
                if (recentlyAlertedHashes.add(contentHash)) {
                    if (recentlyAlertedHashes.size() > 100) {
                        Iterator iter = recentlyAlertedHashes.iterator();
                        Intrinsics.checkNotNullExpressionValue(iter, "iterator(...)");
                        if (iter.hasNext()) {
                            iter.next();
                            iter.remove();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    ensureChannel(context);
                    Intent $this$maybeNotifyCritical_u24lambda_u242 = new Intent(context, (Class<?>) MainActivity.class);
                    $this$maybeNotifyCritical_u24lambda_u242.setFlags(872415232);
                    $this$maybeNotifyCritical_u24lambda_u242.putExtra(EXTRA_OPEN_BUCKET, SubTypes.DETENTION_CASE);
                    PendingIntent pendingIntent = PendingIntent.getActivity(context, (int) rowId, $this$maybeNotifyCritical_u24lambda_u242, 201326592);
                    String primaryId = result.getPrimaryId();
                    if (StringsKt.isBlank(primaryId)) {
                        primaryId = TsdThemeKt.formatSubTypeLabel(result.getSubType());
                    }
                    String idTitle = primaryId;
                    Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{TsdThemeKt.formatSubTypeLabel(result.getSubType()), result.getRouteOrLocation(), result.getMetricOrTime()});
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it = (String) element$iv$iv;
                        if (!StringsKt.isBlank(it)) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    String meta = CollectionsKt.joinToString$default((List) destination$iv$iv, " • ", null, null, 0, null, null, 62, null);
                    Sequence $this$firstOrNull$iv = StringsKt.lineSequence(rawBody);
                    Iterator<String> it2 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            String it3 = (String) element$iv;
                            if (!StringsKt.isBlank(it3)) {
                                break;
                            }
                        } else {
                            element$iv = null;
                            break;
                        }
                    }
                    String str2 = (String) element$iv;
                    if (str2 == null || (str = StringsKt.take(str2, 140)) == null) {
                        str = meta;
                    }
                    String summary = str;
                    NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(context, CHANNEL_ID).setSmallIcon(R.drawable.tsd_desk_logo).setContentTitle("TSD Alert: " + idTitle);
                    String str3 = meta;
                    if (StringsKt.isBlank(str3)) {
                        str3 = summary;
                    }
                    Notification notification = contentTitle.setContentText(str3).setStyle(new NotificationCompat.BigTextStyle().bigText(StringsKt.trim((CharSequence) (meta + "\n" + summary)).toString())).setPriority(1).setCategory(NotificationCompat.CATEGORY_ALARM).setAutoCancel(true).setContentIntent(pendingIntent).build();
                    Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DeskAlertNotifier deskAlertNotifier = this;
                        NotificationManagerCompat.from(context).notify((((int) rowId) & 4095) + 2000, notification);
                        Result.m6865constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m6865constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }
}
