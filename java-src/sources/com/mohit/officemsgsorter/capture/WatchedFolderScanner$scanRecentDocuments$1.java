package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WatchedFolderScanner.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.WatchedFolderScanner", f = "WatchedFolderScanner.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {138, 93, MlKitException.NOT_ENOUGH_SPACE}, m = "scanRecentDocuments", n = {"context", "groupTitle", "$this$withLock_u24default$iv", "lookbackMillis", "context", "groupTitle", "$this$withLock_u24default$iv", "buckets", "selected", "docKey", "sourceTag", "saved", "context", "groupTitle", "$this$withLock_u24default$iv", "buckets", "selected", "docKey", "sourceTag", "saved"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0"})
/* loaded from: classes4.dex */
final class WatchedFolderScanner$scanRecentDocuments$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WatchedFolderScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WatchedFolderScanner$scanRecentDocuments$1(WatchedFolderScanner watchedFolderScanner, Continuation<? super WatchedFolderScanner$scanRecentDocuments$1> continuation) {
        super(continuation);
        this.this$0 = watchedFolderScanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.scanRecentDocuments(null, null, 0L, this);
    }
}
