package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StorageLayer.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00060"}, d2 = {"Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "", "id", "", "bucket", "", "subType", "primaryId", "routeOrLocation", "metricOrTime", "extraTag", "groupName", "rawMessage", "contentHash", "timestamp", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()J", "getBucket", "()Ljava/lang/String;", "getSubType", "getPrimaryId", "getRouteOrLocation", "getMetricOrTime", "getExtraTag", "getGroupName", "getRawMessage", "getContentHash", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final /* data */ class SavedMessageEntity {
    public static final int $stable = 0;
    private final String bucket;
    private final String contentHash;
    private final String extraTag;
    private final String groupName;
    private final long id;
    private final String metricOrTime;
    private final String primaryId;
    private final String rawMessage;
    private final String routeOrLocation;
    private final String subType;
    private final long timestamp;

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getContentHash() {
        return this.contentHash;
    }

    /* renamed from: component11, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBucket() {
        return this.bucket;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPrimaryId() {
        return this.primaryId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRouteOrLocation() {
        return this.routeOrLocation;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMetricOrTime() {
        return this.metricOrTime;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExtraTag() {
        return this.extraTag;
    }

    /* renamed from: component8, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getRawMessage() {
        return this.rawMessage;
    }

    public final SavedMessageEntity copy(long id, String bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag, String groupName, String rawMessage, String contentHash, long timestamp) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(rawMessage, "rawMessage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        return new SavedMessageEntity(id, bucket, subType, primaryId, routeOrLocation, metricOrTime, extraTag, groupName, rawMessage, contentHash, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedMessageEntity)) {
            return false;
        }
        SavedMessageEntity savedMessageEntity = (SavedMessageEntity) other;
        return this.id == savedMessageEntity.id && Intrinsics.areEqual(this.bucket, savedMessageEntity.bucket) && Intrinsics.areEqual(this.subType, savedMessageEntity.subType) && Intrinsics.areEqual(this.primaryId, savedMessageEntity.primaryId) && Intrinsics.areEqual(this.routeOrLocation, savedMessageEntity.routeOrLocation) && Intrinsics.areEqual(this.metricOrTime, savedMessageEntity.metricOrTime) && Intrinsics.areEqual(this.extraTag, savedMessageEntity.extraTag) && Intrinsics.areEqual(this.groupName, savedMessageEntity.groupName) && Intrinsics.areEqual(this.rawMessage, savedMessageEntity.rawMessage) && Intrinsics.areEqual(this.contentHash, savedMessageEntity.contentHash) && this.timestamp == savedMessageEntity.timestamp;
    }

    public int hashCode() {
        return (((((((((((((((((((Long.hashCode(this.id) * 31) + this.bucket.hashCode()) * 31) + this.subType.hashCode()) * 31) + this.primaryId.hashCode()) * 31) + this.routeOrLocation.hashCode()) * 31) + this.metricOrTime.hashCode()) * 31) + this.extraTag.hashCode()) * 31) + this.groupName.hashCode()) * 31) + this.rawMessage.hashCode()) * 31) + this.contentHash.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "SavedMessageEntity(id=" + this.id + ", bucket=" + this.bucket + ", subType=" + this.subType + ", primaryId=" + this.primaryId + ", routeOrLocation=" + this.routeOrLocation + ", metricOrTime=" + this.metricOrTime + ", extraTag=" + this.extraTag + ", groupName=" + this.groupName + ", rawMessage=" + this.rawMessage + ", contentHash=" + this.contentHash + ", timestamp=" + this.timestamp + ")";
    }

    public SavedMessageEntity(long id, String bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag, String groupName, String rawMessage, String contentHash, long timestamp) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(rawMessage, "rawMessage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        this.id = id;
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
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SavedMessageEntity(long r18, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, long r29, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
        /*
            r17 = this;
            r0 = r31
            r1 = r0 & 1
            if (r1 == 0) goto La
            r1 = 0
            r4 = r1
            goto Lc
        La:
            r4 = r18
        Lc:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L16
            long r0 = java.lang.System.currentTimeMillis()
            r15 = r0
            goto L18
        L16:
            r15 = r29
        L18:
            r3 = r17
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            r3.<init>(r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.SavedMessageEntity.<init>(long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final long getId() {
        return this.id;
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
}
