package com.mohit.officemsgsorter.ui;

import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JC\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u000bHÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/mohit/officemsgsorter/ui/PendingPhotoScan;", "", "bitmap", "Landroid/graphics/Bitmap;", "ocrText", "", "detectedList", "", "Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "sourceTag", "pageCount", "", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;I)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getOcrText", "()Ljava/lang/String;", "getDetectedList", "()Ljava/util/List;", "getSourceTag", "getPageCount", "()I", "detected", "getDetected", "()Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
public final /* data */ class PendingPhotoScan {
    public static final int $stable = 8;
    private final Bitmap bitmap;
    private final List<ClassificationResult> detectedList;
    private final String ocrText;
    private final int pageCount;
    private final String sourceTag;

    public static /* synthetic */ PendingPhotoScan copy$default(PendingPhotoScan pendingPhotoScan, Bitmap bitmap, String str, List list, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bitmap = pendingPhotoScan.bitmap;
        }
        if ((i2 & 2) != 0) {
            str = pendingPhotoScan.ocrText;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            list = pendingPhotoScan.detectedList;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            str2 = pendingPhotoScan.sourceTag;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            i = pendingPhotoScan.pageCount;
        }
        return pendingPhotoScan.copy(bitmap, str3, list2, str4, i);
    }

    /* renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOcrText() {
        return this.ocrText;
    }

    public final List<ClassificationResult> component3() {
        return this.detectedList;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSourceTag() {
        return this.sourceTag;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    public final PendingPhotoScan copy(Bitmap bitmap, String ocrText, List<ClassificationResult> detectedList, String sourceTag, int pageCount) {
        Intrinsics.checkNotNullParameter(ocrText, "ocrText");
        Intrinsics.checkNotNullParameter(detectedList, "detectedList");
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        return new PendingPhotoScan(bitmap, ocrText, detectedList, sourceTag, pageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingPhotoScan)) {
            return false;
        }
        PendingPhotoScan pendingPhotoScan = (PendingPhotoScan) other;
        return Intrinsics.areEqual(this.bitmap, pendingPhotoScan.bitmap) && Intrinsics.areEqual(this.ocrText, pendingPhotoScan.ocrText) && Intrinsics.areEqual(this.detectedList, pendingPhotoScan.detectedList) && Intrinsics.areEqual(this.sourceTag, pendingPhotoScan.sourceTag) && this.pageCount == pendingPhotoScan.pageCount;
    }

    public int hashCode() {
        return ((((((((this.bitmap == null ? 0 : this.bitmap.hashCode()) * 31) + this.ocrText.hashCode()) * 31) + this.detectedList.hashCode()) * 31) + this.sourceTag.hashCode()) * 31) + Integer.hashCode(this.pageCount);
    }

    public String toString() {
        return "PendingPhotoScan(bitmap=" + this.bitmap + ", ocrText=" + this.ocrText + ", detectedList=" + this.detectedList + ", sourceTag=" + this.sourceTag + ", pageCount=" + this.pageCount + ")";
    }

    public PendingPhotoScan(Bitmap bitmap, String ocrText, List<ClassificationResult> detectedList, String sourceTag, int pageCount) {
        Intrinsics.checkNotNullParameter(ocrText, "ocrText");
        Intrinsics.checkNotNullParameter(detectedList, "detectedList");
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        this.bitmap = bitmap;
        this.ocrText = ocrText;
        this.detectedList = detectedList;
        this.sourceTag = sourceTag;
        this.pageCount = pageCount;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ PendingPhotoScan(android.graphics.Bitmap r7, java.lang.String r8, java.util.List r9, java.lang.String r10, int r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r6 = this;
            r13 = r12 & 8
            if (r13 == 0) goto L8
            java.lang.String r10 = "PHOTO"
            r4 = r10
            goto L9
        L8:
            r4 = r10
        L9:
            r10 = r12 & 16
            if (r10 == 0) goto L10
            r11 = 1
            r5 = r11
            goto L11
        L10:
            r5 = r11
        L11:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.PendingPhotoScan.<init>(android.graphics.Bitmap, java.lang.String, java.util.List, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final String getOcrText() {
        return this.ocrText;
    }

    public final List<ClassificationResult> getDetectedList() {
        return this.detectedList;
    }

    public final String getSourceTag() {
        return this.sourceTag;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final ClassificationResult getDetected() {
        return (ClassificationResult) CollectionsKt.firstOrNull((List) this.detectedList);
    }
}
