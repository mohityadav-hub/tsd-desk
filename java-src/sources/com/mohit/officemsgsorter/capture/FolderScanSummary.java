package com.mohit.officemsgsorter.capture;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchedFolderScanner.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mohit/officemsgsorter/capture/FolderScanSummary;", "", "checkedFiles", "", "newlySavedCount", "bucketTitles", "", "", "<init>", "(IILjava/util/List;)V", "getCheckedFiles", "()I", "getNewlySavedCount", "getBucketTitles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final /* data */ class FolderScanSummary {
    public static final int $stable = 8;
    private final List<String> bucketTitles;
    private final int checkedFiles;
    private final int newlySavedCount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolderScanSummary copy$default(FolderScanSummary folderScanSummary, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = folderScanSummary.checkedFiles;
        }
        if ((i3 & 2) != 0) {
            i2 = folderScanSummary.newlySavedCount;
        }
        if ((i3 & 4) != 0) {
            list = folderScanSummary.bucketTitles;
        }
        return folderScanSummary.copy(i, i2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCheckedFiles() {
        return this.checkedFiles;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNewlySavedCount() {
        return this.newlySavedCount;
    }

    public final List<String> component3() {
        return this.bucketTitles;
    }

    public final FolderScanSummary copy(int checkedFiles, int newlySavedCount, List<String> bucketTitles) {
        Intrinsics.checkNotNullParameter(bucketTitles, "bucketTitles");
        return new FolderScanSummary(checkedFiles, newlySavedCount, bucketTitles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderScanSummary)) {
            return false;
        }
        FolderScanSummary folderScanSummary = (FolderScanSummary) other;
        return this.checkedFiles == folderScanSummary.checkedFiles && this.newlySavedCount == folderScanSummary.newlySavedCount && Intrinsics.areEqual(this.bucketTitles, folderScanSummary.bucketTitles);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.checkedFiles) * 31) + Integer.hashCode(this.newlySavedCount)) * 31) + this.bucketTitles.hashCode();
    }

    public String toString() {
        return "FolderScanSummary(checkedFiles=" + this.checkedFiles + ", newlySavedCount=" + this.newlySavedCount + ", bucketTitles=" + this.bucketTitles + ")";
    }

    public FolderScanSummary(int checkedFiles, int newlySavedCount, List<String> bucketTitles) {
        Intrinsics.checkNotNullParameter(bucketTitles, "bucketTitles");
        this.checkedFiles = checkedFiles;
        this.newlySavedCount = newlySavedCount;
        this.bucketTitles = bucketTitles;
    }

    public /* synthetic */ FolderScanSummary(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final int getCheckedFiles() {
        return this.checkedFiles;
    }

    public final int getNewlySavedCount() {
        return this.newlySavedCount;
    }

    public final List<String> getBucketTitles() {
        return this.bucketTitles;
    }
}
