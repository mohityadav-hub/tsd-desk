package com.mohit.officemsgsorter.capture;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WhatsAppNotificationListener.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.WhatsAppNotificationListener$processStatusBarNotification$1", f = "WhatsAppNotificationListener.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {84, 100, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 125, 135, 158, 159}, m = "invokeSuspend", n = {"dao", "body", "result", "entity", "anySaved", "sawMediaHint", "postTime", "dao", "bitmap", "anySaved", "sawMediaHint", "postTime", "dao", "bitmap", "ocrText", "result", "entity", "anySaved", "sawMediaHint", "postTime", "dao", "anySaved", "sawMediaHint", "postTime", "dao", "pdfOut", "ocrText", "result", "entity", "anySaved", "sawMediaHint", "postTime"}, s = {"L$0", "L$2", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$2", "I$0", "I$1", "J$0", "L$0", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "J$0", "L$0", "I$0", "I$1", "J$0", "L$0", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "J$0"})
/* loaded from: classes4.dex */
final class WhatsAppNotificationListener$processStatusBarNotification$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $groupTitle;
    final /* synthetic */ List<Pair<String, Long>> $messageEntries;
    final /* synthetic */ List<Pair<Uri, Long>> $pdfCandidates;
    final /* synthetic */ List<Pair<Bitmap, Long>> $photoCandidates;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ WhatsAppNotificationListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WhatsAppNotificationListener$processStatusBarNotification$1(WhatsAppNotificationListener whatsAppNotificationListener, List<Pair<String, Long>> list, String str, List<Pair<Bitmap, Long>> list2, List<? extends Pair<? extends Uri, Long>> list3, Continuation<? super WhatsAppNotificationListener$processStatusBarNotification$1> continuation) {
        super(2, continuation);
        this.this$0 = whatsAppNotificationListener;
        this.$messageEntries = list;
        this.$groupTitle = str;
        this.$photoCandidates = list2;
        this.$pdfCandidates = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WhatsAppNotificationListener$processStatusBarNotification$1(this.this$0, this.$messageEntries, this.$groupTitle, this.$photoCandidates, this.$pdfCandidates, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WhatsAppNotificationListener$processStatusBarNotification$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a0, code lost:
    
        if (r14 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0747 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x01f1 -> B:84:0x0206). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x060c -> B:16:0x061b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0536 -> B:33:0x04e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x053a -> B:19:0x05a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0410 -> B:60:0x0420). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0241 -> B:81:0x024e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.WhatsAppNotificationListener$processStatusBarNotification$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
