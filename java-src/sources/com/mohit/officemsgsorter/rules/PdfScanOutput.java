package com.mohit.officemsgsorter.rules;

import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PdfDocumentAnalyzer.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mohit/officemsgsorter/rules/PdfScanOutput;", "", "extractedText", "", "pageCount", "", "firstPagePreview", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;ILandroid/graphics/Bitmap;)V", "getExtractedText", "()Ljava/lang/String;", "getPageCount", "()I", "getFirstPagePreview", "()Landroid/graphics/Bitmap;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class PdfScanOutput {
    public static final int $stable = 8;
    private final String extractedText;
    private final Bitmap firstPagePreview;
    private final int pageCount;

    public static /* synthetic */ PdfScanOutput copy$default(PdfScanOutput pdfScanOutput, String str, int i, Bitmap bitmap, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pdfScanOutput.extractedText;
        }
        if ((i2 & 2) != 0) {
            i = pdfScanOutput.pageCount;
        }
        if ((i2 & 4) != 0) {
            bitmap = pdfScanOutput.firstPagePreview;
        }
        return pdfScanOutput.copy(str, i, bitmap);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExtractedText() {
        return this.extractedText;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* renamed from: component3, reason: from getter */
    public final Bitmap getFirstPagePreview() {
        return this.firstPagePreview;
    }

    public final PdfScanOutput copy(String extractedText, int pageCount, Bitmap firstPagePreview) {
        Intrinsics.checkNotNullParameter(extractedText, "extractedText");
        return new PdfScanOutput(extractedText, pageCount, firstPagePreview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfScanOutput)) {
            return false;
        }
        PdfScanOutput pdfScanOutput = (PdfScanOutput) other;
        return Intrinsics.areEqual(this.extractedText, pdfScanOutput.extractedText) && this.pageCount == pdfScanOutput.pageCount && Intrinsics.areEqual(this.firstPagePreview, pdfScanOutput.firstPagePreview);
    }

    public int hashCode() {
        return (((this.extractedText.hashCode() * 31) + Integer.hashCode(this.pageCount)) * 31) + (this.firstPagePreview == null ? 0 : this.firstPagePreview.hashCode());
    }

    public String toString() {
        return "PdfScanOutput(extractedText=" + this.extractedText + ", pageCount=" + this.pageCount + ", firstPagePreview=" + this.firstPagePreview + ")";
    }

    public PdfScanOutput(String extractedText, int pageCount, Bitmap firstPagePreview) {
        Intrinsics.checkNotNullParameter(extractedText, "extractedText");
        this.extractedText = extractedText;
        this.pageCount = pageCount;
        this.firstPagePreview = firstPagePreview;
    }

    public final String getExtractedText() {
        return this.extractedText;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final Bitmap getFirstPagePreview() {
        return this.firstPagePreview;
    }
}
