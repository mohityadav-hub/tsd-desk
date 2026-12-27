package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AutoMediaScanner.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.AutoMediaScanner", f = "AutoMediaScanner.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {266, 106, 129}, m = "scanRecentMedia", n = {"context", "groupTitle", "$this$withLock_u24default$iv", "lookbackMillis", "context", "groupTitle", "$this$withLock_u24default$iv", "buckets", "candidate", "cutoffSeconds", "checked", "saved", "context", "groupTitle", "$this$withLock_u24default$iv", "buckets", "candidate", "checked", "saved"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1"})
/* loaded from: classes4.dex */
final class AutoMediaScanner$scanRecentMedia$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoMediaScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoMediaScanner$scanRecentMedia$1(AutoMediaScanner autoMediaScanner, Continuation<? super AutoMediaScanner$scanRecentMedia$1> continuation) {
        super(continuation);
        this.this$0 = autoMediaScanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.scanRecentMedia(null, null, 0L, this);
    }
}
