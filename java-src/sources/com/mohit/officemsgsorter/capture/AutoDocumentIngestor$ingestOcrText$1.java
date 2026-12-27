package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AutoDocumentIngestor.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.AutoDocumentIngestor", f = "AutoDocumentIngestor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {53}, m = "ingestOcrText", n = {"context", "groupTitle", "sourceTag", "previewBitmap", "cleanText", "results", "dao", "savedBuckets", "result", "entity", "timestampMillis", "savedCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "J$0", "I$0"})
/* loaded from: classes4.dex */
final class AutoDocumentIngestor$ingestOcrText$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoDocumentIngestor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoDocumentIngestor$ingestOcrText$1(AutoDocumentIngestor autoDocumentIngestor, Continuation<? super AutoDocumentIngestor$ingestOcrText$1> continuation) {
        super(continuation);
        this.this$0 = autoDocumentIngestor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ingestOcrText(null, null, null, null, 0L, null, this);
    }
}
