package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: BackupAndExportManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mohit/officemsgsorter/storage/RestoreSummary;", "", "totalInBackup", "", "restoredCount", "rulesRestored", "<init>", "(III)V", "getTotalInBackup", "()I", "getRestoredCount", "getRulesRestored", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final /* data */ class RestoreSummary {
    public static final int $stable = 0;
    private final int restoredCount;
    private final int rulesRestored;
    private final int totalInBackup;

    public static /* synthetic */ RestoreSummary copy$default(RestoreSummary restoreSummary, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = restoreSummary.totalInBackup;
        }
        if ((i4 & 2) != 0) {
            i2 = restoreSummary.restoredCount;
        }
        if ((i4 & 4) != 0) {
            i3 = restoreSummary.rulesRestored;
        }
        return restoreSummary.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalInBackup() {
        return this.totalInBackup;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRestoredCount() {
        return this.restoredCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRulesRestored() {
        return this.rulesRestored;
    }

    public final RestoreSummary copy(int totalInBackup, int restoredCount, int rulesRestored) {
        return new RestoreSummary(totalInBackup, restoredCount, rulesRestored);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoreSummary)) {
            return false;
        }
        RestoreSummary restoreSummary = (RestoreSummary) other;
        return this.totalInBackup == restoreSummary.totalInBackup && this.restoredCount == restoreSummary.restoredCount && this.rulesRestored == restoreSummary.rulesRestored;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.totalInBackup) * 31) + Integer.hashCode(this.restoredCount)) * 31) + Integer.hashCode(this.rulesRestored);
    }

    public String toString() {
        return "RestoreSummary(totalInBackup=" + this.totalInBackup + ", restoredCount=" + this.restoredCount + ", rulesRestored=" + this.rulesRestored + ")";
    }

    public RestoreSummary(int totalInBackup, int restoredCount, int rulesRestored) {
        this.totalInBackup = totalInBackup;
        this.restoredCount = restoredCount;
        this.rulesRestored = rulesRestored;
    }

    public final int getTotalInBackup() {
        return this.totalInBackup;
    }

    public final int getRestoredCount() {
        return this.restoredCount;
    }

    public final int getRulesRestored() {
        return this.rulesRestored;
    }
}
