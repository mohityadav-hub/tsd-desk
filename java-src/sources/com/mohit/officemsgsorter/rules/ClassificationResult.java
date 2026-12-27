package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClassificationModels.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "", "bucket", "Lcom/mohit/officemsgsorter/rules/MainBucket;", "subType", "", "primaryId", "routeOrLocation", "metricOrTime", "extraTag", "<init>", "(Lcom/mohit/officemsgsorter/rules/MainBucket;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBucket", "()Lcom/mohit/officemsgsorter/rules/MainBucket;", "getSubType", "()Ljava/lang/String;", "getPrimaryId", "getRouteOrLocation", "getMetricOrTime", "getExtraTag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class ClassificationResult {
    public static final int $stable = 0;
    private final MainBucket bucket;
    private final String extraTag;
    private final String metricOrTime;
    private final String primaryId;
    private final String routeOrLocation;
    private final String subType;

    public static /* synthetic */ ClassificationResult copy$default(ClassificationResult classificationResult, MainBucket mainBucket, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            mainBucket = classificationResult.bucket;
        }
        if ((i & 2) != 0) {
            str = classificationResult.subType;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = classificationResult.primaryId;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = classificationResult.routeOrLocation;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = classificationResult.metricOrTime;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = classificationResult.extraTag;
        }
        return classificationResult.copy(mainBucket, str6, str7, str8, str9, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final MainBucket getBucket() {
        return this.bucket;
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

    public final ClassificationResult copy(MainBucket bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        return new ClassificationResult(bucket, subType, primaryId, routeOrLocation, metricOrTime, extraTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassificationResult)) {
            return false;
        }
        ClassificationResult classificationResult = (ClassificationResult) other;
        return this.bucket == classificationResult.bucket && Intrinsics.areEqual(this.subType, classificationResult.subType) && Intrinsics.areEqual(this.primaryId, classificationResult.primaryId) && Intrinsics.areEqual(this.routeOrLocation, classificationResult.routeOrLocation) && Intrinsics.areEqual(this.metricOrTime, classificationResult.metricOrTime) && Intrinsics.areEqual(this.extraTag, classificationResult.extraTag);
    }

    public int hashCode() {
        return (((((((((this.bucket.hashCode() * 31) + this.subType.hashCode()) * 31) + this.primaryId.hashCode()) * 31) + this.routeOrLocation.hashCode()) * 31) + this.metricOrTime.hashCode()) * 31) + this.extraTag.hashCode();
    }

    public String toString() {
        return "ClassificationResult(bucket=" + this.bucket + ", subType=" + this.subType + ", primaryId=" + this.primaryId + ", routeOrLocation=" + this.routeOrLocation + ", metricOrTime=" + this.metricOrTime + ", extraTag=" + this.extraTag + ")";
    }

    public ClassificationResult(MainBucket bucket, String subType, String primaryId, String routeOrLocation, String metricOrTime, String extraTag) {
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(routeOrLocation, "routeOrLocation");
        Intrinsics.checkNotNullParameter(metricOrTime, "metricOrTime");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        this.bucket = bucket;
        this.subType = subType;
        this.primaryId = primaryId;
        this.routeOrLocation = routeOrLocation;
        this.metricOrTime = metricOrTime;
        this.extraTag = extraTag;
    }

    public final MainBucket getBucket() {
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
}
