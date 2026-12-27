package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AutoDocumentIngestor.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.AutoDocumentIngestor", f = "AutoDocumentIngestor.kt", i = {0, 0, 0, 0, 0, 0}, l = {89, 90}, m = "ingestBitmap", n = {"this", "context", "bitmap", "groupTitle", "sourceTag", "timestampMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes4.dex */
final class AutoDocumentIngestor$ingestBitmap$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoDocumentIngestor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoDocumentIngestor$ingestBitmap$1(AutoDocumentIngestor autoDocumentIngestor, Continuation<? super AutoDocumentIngestor$ingestBitmap$1> continuation) {
        super(continuation);
        this.this$0 = autoDocumentIngestor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ingestBitmap(null, null, null, null, 0L, this);
    }
}
