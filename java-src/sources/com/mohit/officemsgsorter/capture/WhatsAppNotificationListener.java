package com.mohit.officemsgsorter.capture;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.mohit.officemsgsorter.rules.MessageClassifier;
import com.mohit.officemsgsorter.storage.AppPrefs;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: WhatsAppNotificationListener.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J*\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J*\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J*\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mohit/officemsgsorter/capture/WhatsAppNotificationListener;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onListenerConnected", "", "onNotificationPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "processStatusBarNotification", "extractMessageEntries", "", "Lkotlin/Pair;", "", "", "extras", "Landroid/os/Bundle;", "fallbackTime", "extractPhotoCandidates", "Landroid/graphics/Bitmap;", "extractLargeIconBitmap", "extractPdfCandidates", "Landroid/net/Uri;", "looksLikePhotoPlaceholder", "", "text", "looksLikeDocumentPlaceholder", "onDestroy", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class WhatsAppNotificationListener extends NotificationListenerService {
    public static final int $stable = 8;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
        Unit unit;
        super.onListenerConnected();
        AppPrefs appPrefs = AppPrefs.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        appPrefs.syncClassifierKeyword(applicationContext);
        try {
            Result.Companion companion = Result.INSTANCE;
            WhatsAppNotificationListener $this$onListenerConnected_u24lambda_u241 = this;
            StatusBarNotification[] activeNotifications = $this$onListenerConnected_u24lambda_u241.getActiveNotifications();
            if (activeNotifications == null) {
                unit = null;
            } else {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    Intrinsics.checkNotNull(statusBarNotification);
                    $this$onListenerConnected_u24lambda_u241.processStatusBarNotification(statusBarNotification);
                }
                unit = Unit.INSTANCE;
            }
            Result.m6865constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        processStatusBarNotification(sbn);
    }

    private final void processStatusBarNotification(StatusBarNotification sbn) {
        Notification notification;
        String pkg = sbn.getPackageName();
        if ((Intrinsics.areEqual(pkg, "com.whatsapp") || Intrinsics.areEqual(pkg, "com.whatsapp.w4b")) && (notification = sbn.getNotification()) != null && (notification.flags & 512) == 0) {
            AppPrefs appPrefs = AppPrefs.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            appPrefs.syncClassifierKeyword(applicationContext);
            Bundle extras = notification.extras;
            if (extras == null) {
                return;
            }
            CharSequence charSequence = extras.getCharSequence(NotificationCompat.EXTRA_TITLE);
            Object obj = null;
            String obj2 = charSequence != null ? charSequence.toString() : null;
            if (obj2 == null) {
                obj2 = "";
            }
            String title = obj2;
            CharSequence charSequence2 = extras.getCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE);
            String obj3 = charSequence2 != null ? charSequence2.toString() : null;
            String conversationTitle = obj3 != null ? obj3 : "";
            Iterable $this$firstOrNull$iv = CollectionsKt.listOf((Object[]) new String[]{conversationTitle, title});
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (MessageClassifier.INSTANCE.matchesTargetGroup(it2)) {
                    obj = element$iv;
                    break;
                }
            }
            String str = (String) obj;
            if (str == null) {
                str = title;
            }
            String groupTitle = str;
            if (MessageClassifier.INSTANCE.matchesTargetGroup(groupTitle)) {
                List messageEntries = extractMessageEntries(extras, sbn.getPostTime());
                List photoCandidates = extractPhotoCandidates(extras, sbn.getPostTime());
                List pdfCandidates = extractPdfCandidates(extras, sbn.getPostTime());
                if (messageEntries.isEmpty() && photoCandidates.isEmpty() && pdfCandidates.isEmpty()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new WhatsAppNotificationListener$processStatusBarNotification$1(this, messageEntries, groupTitle, photoCandidates, pdfCandidates, null), 3, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d9 A[LOOP:2: B:99:0x01d3->B:101:0x01d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<kotlin.Pair<java.lang.String, java.lang.Long>> extractMessageEntries(android.os.Bundle r29, long r30) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.WhatsAppNotificationListener.extractMessageEntries(android.os.Bundle, long):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<kotlin.Pair<android.graphics.Bitmap, java.lang.Long>> extractPhotoCandidates(android.os.Bundle r23, long r24) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.WhatsAppNotificationListener.extractPhotoCandidates(android.os.Bundle, long):java.util.List");
    }

    private final Bitmap extractLargeIconBitmap(Bundle extras) {
        Object m6865constructorimpl;
        Object raw = extras.get(NotificationCompat.EXTRA_LARGE_ICON);
        if (raw instanceof Bitmap) {
            return (Bitmap) raw;
        }
        if (raw instanceof Icon) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WhatsAppNotificationListener $this$extractLargeIconBitmap_u24lambda_u248 = this;
                m6865constructorimpl = Result.m6865constructorimpl(((Icon) raw).loadDrawable($this$extractLargeIconBitmap_u24lambda_u248.getApplicationContext()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6871isFailureimpl(m6865constructorimpl)) {
                m6865constructorimpl = null;
            }
            Drawable drawable = (Drawable) m6865constructorimpl;
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<kotlin.Pair<android.net.Uri, java.lang.Long>> extractPdfCandidates(android.os.Bundle r23, long r24) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.WhatsAppNotificationListener.extractPdfCandidates(android.os.Bundle, long):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean looksLikePhotoPlaceholder(String text) {
        String lower = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) text, (CharSequence) "📷", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "sent a photo", false, 2, (Object) null) || Intrinsics.areEqual(lower, "photo") || StringsKt.endsWith$default(lower, "photo", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean looksLikeDocumentPlaceholder(String text) {
        String lower = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) text, (CharSequence) "📄", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) ".pdf", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "sent a document", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "document", false, 2, (Object) null);
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }
}
