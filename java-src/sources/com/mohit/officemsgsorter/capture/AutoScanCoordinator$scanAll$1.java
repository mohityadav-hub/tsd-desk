package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AutoScanCoordinator.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.AutoScanCoordinator", f = "AutoScanCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {32, 47}, m = "scanAll", n = {"this", "context", "groupTitle", "checked", "saved", "buckets", "lookbackMillis", "checked", "saved", "buckets"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
final class AutoScanCoordinator$scanAll$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoScanCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoScanCoordinator$scanAll$1(AutoScanCoordinator autoScanCoordinator, Continuation<? super AutoScanCoordinator$scanAll$1> continuation) {
        super(continuation);
        this.this$0 = autoScanCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.scanAll(null, 0L, this);
    }
}
