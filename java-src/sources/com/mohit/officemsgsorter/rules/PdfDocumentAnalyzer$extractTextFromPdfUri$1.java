package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PdfDocumentAnalyzer.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.rules.PdfDocumentAnalyzer", f = "PdfDocumentAnalyzer.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE}, m = "extractTextFromPdfUri", n = {"pageTexts", "totalPages", "previewBmp", "pdf", "bmp", "scanLimit", "i"}, s = {"L$0", "L$1", "L$2", "L$4", "L$6", "I$0", "I$1"})
/* loaded from: classes6.dex */
final class PdfDocumentAnalyzer$extractTextFromPdfUri$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PdfDocumentAnalyzer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PdfDocumentAnalyzer$extractTextFromPdfUri$1(PdfDocumentAnalyzer pdfDocumentAnalyzer, Continuation<? super PdfDocumentAnalyzer$extractTextFromPdfUri$1> continuation) {
        super(continuation);
        this.this$0 = pdfDocumentAnalyzer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.extractTextFromPdfUri(null, null, this);
    }
}
