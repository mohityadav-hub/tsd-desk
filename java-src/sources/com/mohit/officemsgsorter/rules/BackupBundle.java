package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeskHelpers.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006#"}, d2 = {"Lcom/mohit/officemsgsorter/rules/BackupBundle;", "", "version", "", "exportedAt", "", "groupKeywordsRaw", "", "customRules", "", "Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "records", "Lcom/mohit/officemsgsorter/rules/BackupRecord;", "<init>", "(IJLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getVersion", "()I", "getExportedAt", "()J", "getGroupKeywordsRaw", "()Ljava/lang/String;", "getCustomRules", "()Ljava/util/List;", "getRecords", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class BackupBundle {
    public static final int $stable = 8;
    private final List<CustomKeywordRule> customRules;
    private final long exportedAt;
    private final String groupKeywordsRaw;
    private final List<BackupRecord> records;
    private final int version;

    public static /* synthetic */ BackupBundle copy$default(BackupBundle backupBundle, int i, long j, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = backupBundle.version;
        }
        if ((i2 & 2) != 0) {
            j = backupBundle.exportedAt;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            str = backupBundle.groupKeywordsRaw;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            list = backupBundle.customRules;
        }
        List list3 = list;
        if ((i2 & 16) != 0) {
            list2 = backupBundle.records;
        }
        return backupBundle.copy(i, j2, str2, list3, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final long getExportedAt() {
        return this.exportedAt;
    }

    /* renamed from: component3, reason: from getter */
    public final String getGroupKeywordsRaw() {
        return this.groupKeywordsRaw;
    }

    public final List<CustomKeywordRule> component4() {
        return this.customRules;
    }

    public final List<BackupRecord> component5() {
        return this.records;
    }

    public final BackupBundle copy(int version, long exportedAt, String groupKeywordsRaw, List<CustomKeywordRule> customRules, List<BackupRecord> records) {
        Intrinsics.checkNotNullParameter(groupKeywordsRaw, "groupKeywordsRaw");
        Intrinsics.checkNotNullParameter(customRules, "customRules");
        Intrinsics.checkNotNullParameter(records, "records");
        return new BackupBundle(version, exportedAt, groupKeywordsRaw, customRules, records);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupBundle)) {
            return false;
        }
        BackupBundle backupBundle = (BackupBundle) other;
        return this.version == backupBundle.version && this.exportedAt == backupBundle.exportedAt && Intrinsics.areEqual(this.groupKeywordsRaw, backupBundle.groupKeywordsRaw) && Intrinsics.areEqual(this.customRules, backupBundle.customRules) && Intrinsics.areEqual(this.records, backupBundle.records);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.version) * 31) + Long.hashCode(this.exportedAt)) * 31) + this.groupKeywordsRaw.hashCode()) * 31) + this.customRules.hashCode()) * 31) + this.records.hashCode();
    }

    public String toString() {
        return "BackupBundle(version=" + this.version + ", exportedAt=" + this.exportedAt + ", groupKeywordsRaw=" + this.groupKeywordsRaw + ", customRules=" + this.customRules + ", records=" + this.records + ")";
    }

    public BackupBundle(int version, long exportedAt, String groupKeywordsRaw, List<CustomKeywordRule> customRules, List<BackupRecord> records) {
        Intrinsics.checkNotNullParameter(groupKeywordsRaw, "groupKeywordsRaw");
        Intrinsics.checkNotNullParameter(customRules, "customRules");
        Intrinsics.checkNotNullParameter(records, "records");
        this.version = version;
        this.exportedAt = exportedAt;
        this.groupKeywordsRaw = groupKeywordsRaw;
        this.customRules = customRules;
        this.records = records;
    }

    public final int getVersion() {
        return this.version;
    }

    public final long getExportedAt() {
        return this.exportedAt;
    }

    public final String getGroupKeywordsRaw() {
        return this.groupKeywordsRaw;
    }

    public final List<CustomKeywordRule> getCustomRules() {
        return this.customRules;
    }

    public final List<BackupRecord> getRecords() {
        return this.records;
    }
}
