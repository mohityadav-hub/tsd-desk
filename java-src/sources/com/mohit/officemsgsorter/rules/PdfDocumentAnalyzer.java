package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: PdfDocumentAnalyzer.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mohit/officemsgsorter/rules/PdfDocumentAnalyzer;", "", "<init>", "()V", "MAX_SCAN_PAGES", "", "TARGET_RENDER_WIDTH_PX", "extractTextFromPdfUri", "Lcom/mohit/officemsgsorter/rules/PdfScanOutput;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class PdfDocumentAnalyzer {
    public static final int $stable = 0;
    public static final PdfDocumentAnalyzer INSTANCE = new PdfDocumentAnalyzer();
    private static final int MAX_SCAN_PAGES = 6;
    private static final int TARGET_RENDER_WIDTH_PX = 1400;

    private PdfDocumentAnalyzer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ad A[Catch: all -> 0x01d1, TryCatch #11 {all -> 0x01d1, blocks: (B:16:0x01a1, B:18:0x01ad, B:20:0x01ba, B:91:0x01bd), top: B:15:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ba A[Catch: all -> 0x01d1, TryCatch #11 {all -> 0x01d1, blocks: (B:16:0x01a1, B:18:0x01ad, B:20:0x01ba, B:91:0x01bd), top: B:15:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0202 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #12 {all -> 0x0253, blocks: (B:52:0x0177, B:77:0x01f2, B:78:0x01f5, B:23:0x0202, B:73:0x01ef), top: B:51:0x0177, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bd A[Catch: all -> 0x01d1, TRY_LEAVE, TryCatch #11 {all -> 0x01d1, blocks: (B:16:0x01a1, B:18:0x01ad, B:20:0x01ba, B:91:0x01bd), top: B:15:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x006e  */
    /* JADX WARN: Type inference failed for: r10v18, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0199 -> B:15:0x01a1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object extractTextFromPdfUri(android.content.Context r27, android.net.Uri r28, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.rules.PdfScanOutput> r29) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.PdfDocumentAnalyzer.extractTextFromPdfUri(android.content.Context, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
