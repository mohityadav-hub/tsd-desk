package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeskHelpers.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u00020\u000f2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00065"}, d2 = {"Lcom/mohit/officemsgsorter/rules/BackupRecord;", "", "bucket", "", "subType", "primaryId", "routeOrLocation", "metricOrTime", "extraTag", "groupName", "rawMessage", "contentHash", "timestamp", "", "isPinned", "", "isDone", "remark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/lang/String;)V", "getBucket", "()Ljava/lang/String;", "getSubType", "getPrimaryId", "getRouteOrLocation", "getMetricOrTime", "getExtraTag", "getGroupName", "getRawMessage", "getContentHash", "getTimestamp", "()J", "()Z", "getRemark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class BackupRecord {
    public static final int $stable = 0;
    private final String bucket;
    private final String contentHash;
    private final String extraTag;
    private final String groupName;
    private final boolean isDone;
    private final boolean isPinned;
    private final String metricOrTime;
    private final String primaryId;
    private final String rawMessage;
    private final String remark;
    private final String routeOrLocation;
    private final String subType;
    private final long timestamp;

    /* renamed from: component1, reason: from getter */
    public final String getBucket() {
        return this.bucket;
    }

    /* renamed from: component10, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsDone() {
        return this.isDone;
    }

    /* renamed from: component13, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPrimaryId() {
        return this.primaryId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRouteOrLocation() {
        return this.routeOrLocation;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMetricOrTime() {
        return this.metricOrTime;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExtraTag() {
        return this.extraTag;
    }

    /* renamed from: component7, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRawMessage() {
        return this.rawMessage;
    }

    /* renamed from: component9, reason: from getter */
    public final String getContentHash() {
        return this.contentHash;
    }

    public final BackupRecord copy(String bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag, String groupName, String rawMessage, String contentHash, long timestamp, boolean isPinned, boolean isDone, String remark) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(rawMessage, "rawMessage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(remark, "remark");
        return new BackupRecord(bucket, subType, primaryId, routeOrLocation, metricOrTime, extraTag, groupName, rawMessage, contentHash, timestamp, isPinned, isDone, remark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupRecord)) {
            return false;
        }
        BackupRecord backupRecord = (BackupRecord) other;
        return Intrinsics.areEqual(this.bucket, backupRecord.bucket) && Intrinsics.areEqual(this.subType, backupRecord.subType) && Intrinsics.areEqual(this.primaryId, backupRecord.primaryId) && Intrinsics.areEqual(this.routeOrLocation, backupRecord.routeOrLocation) && Intrinsics.areEqual(this.metricOrTime, backupRecord.metricOrTime) && Intrinsics.areEqual(this.extraTag, backupRecord.extraTag) && Intrinsics.areEqual(this.groupName, backupRecord.groupName) && Intrinsics.areEqual(this.rawMessage, backupRecord.rawMessage) && Intrinsics.areEqual(this.contentHash, backupRecord.contentHash) && this.timestamp == backupRecord.timestamp && this.isPinned == backupRecord.isPinned && this.isDone == backupRecord.isDone && Intrinsics.areEqual(this.remark, backupRecord.remark);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.bucket.hashCode() * 31) + this.subType.hashCode()) * 31) + this.primaryId.hashCode()) * 31) + this.routeOrLocation.hashCode()) * 31) + this.metricOrTime.hashCode()) * 31) + this.extraTag.hashCode()) * 31) + this.groupName.hashCode()) * 31) + this.rawMessage.hashCode()) * 31) + this.contentHash.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.isPinned)) * 31) + Boolean.hashCode(this.isDone)) * 31) + this.remark.hashCode();
    }

    public String toString() {
        return "BackupRecord(bucket=" + this.bucket + ", subType=" + this.subType + ", primaryId=" + this.primaryId + ", routeOrLocation=" + this.routeOrLocation + ", metricOrTime=" + this.metricOrTime + ", extraTag=" + this.extraTag + ", groupName=" + this.groupName + ", rawMessage=" + this.rawMessage + ", contentHash=" + this.contentHash + ", timestamp=" + this.timestamp + ", isPinned=" + this.isPinned + ", isDone=" + this.isDone + ", remark=" + this.remark + ")";
    }

    public BackupRecord(String bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag, String groupName, String rawMessage, String contentHash, long timestamp, boolean isPinned, boolean isDone, String remark) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(rawMessage, "rawMessage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(remark, "remark");
        this.bucket = bucket;
        this.subType = subType;
        this.primaryId = primaryId;
        this.routeOrLocation = routeOrLocation;
        this.metricOrTime = metricOrTime;
        this.extraTag = extraTag;
        this.groupName = groupName;
        this.rawMessage = rawMessage;
        this.contentHash = contentHash;
        this.timestamp = timestamp;
        this.isPinned = isPinned;
        this.isDone = isDone;
        this.remark = remark;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final String getPrimaryId() {
        return this.primaryId;
    }

    public final String getRouteOrLocation() {
        return this.routeOrLocation;
    }

    public final String getMetricOrTime() {
        return this.metricOrTime;
    }

    public final String getExtraTag() {
        return this.extraTag;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getRawMessage() {
        return this.rawMessage;
    }

    public final String getContentHash() {
        return this.contentHash;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean isPinned() {
        return this.isPinned;
    }

    public final boolean isDone() {
        return this.isDone;
    }

    public final String getRemark() {
        return this.remark;
    }
}
