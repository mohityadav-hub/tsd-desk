package com.mohit.officemsgsorter.capture;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: AutoScanCoordinator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mohit/officemsgsorter/capture/AutoScanCoordinator;", "", "<init>", "()V", "TAG", "", "DEFAULT_LOOKBACK_MS", "", "scanAll", "Lcom/mohit/officemsgsorter/capture/AutoScanSummary;", "context", "Landroid/content/Context;", "lookbackMillis", "(Landroid/content/Context;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class AutoScanCoordinator {
    public static final int $stable = 0;
    private static final long DEFAULT_LOOKBACK_MS = 86400000;
    public static final AutoScanCoordinator INSTANCE = new AutoScanCoordinator();
    private static final String TAG = "TSDSSBSorter";

    private AutoScanCoordinator() {
    }

    public static /* synthetic */ Object scanAll$default(AutoScanCoordinator autoScanCoordinator, Context context, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 86400000;
        }
        return autoScanCoordinator.scanAll(context, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object scanAll(android.content.Context r22, long r23, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.AutoScanSummary> r25) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoScanCoordinator.scanAll(android.content.Context, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
