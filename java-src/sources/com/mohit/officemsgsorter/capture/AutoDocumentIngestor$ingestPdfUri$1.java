package com.mohit.officemsgsorter.capture;

import androidx.compose.material3.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AutoDocumentIngestor.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.capture.AutoDocumentIngestor", f = "AutoDocumentIngestor.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {117, MenuKt.InTransitionDuration}, m = "ingestPdfUri", n = {"this", "context", "groupTitle", "sourceTag", "timestampMillis", "this", "pdfOut"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1"})
/* loaded from: classes4.dex */
final class AutoDocumentIngestor$ingestPdfUri$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoDocumentIngestor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoDocumentIngestor$ingestPdfUri$1(AutoDocumentIngestor autoDocumentIngestor, Continuation<? super AutoDocumentIngestor$ingestPdfUri$1> continuation) {
        super(continuation);
        this.this$0 = autoDocumentIngestor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ingestPdfUri(null, null, null, null, 0L, this);
    }
}
