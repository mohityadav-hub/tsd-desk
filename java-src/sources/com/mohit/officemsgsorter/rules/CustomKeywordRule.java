package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeskHelpers.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "", "keyword", "", "bucket", "Lcom/mohit/officemsgsorter/rules/MainBucket;", "<init>", "(Ljava/lang/String;Lcom/mohit/officemsgsorter/rules/MainBucket;)V", "getKeyword", "()Ljava/lang/String;", "getBucket", "()Lcom/mohit/officemsgsorter/rules/MainBucket;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class CustomKeywordRule {
    public static final int $stable = 0;
    private final MainBucket bucket;
    private final String keyword;

    public static /* synthetic */ CustomKeywordRule copy$default(CustomKeywordRule customKeywordRule, String str, MainBucket mainBucket, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customKeywordRule.keyword;
        }
        if ((i & 2) != 0) {
            mainBucket = customKeywordRule.bucket;
        }
        return customKeywordRule.copy(str, mainBucket);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKeyword() {
        return this.keyword;
    }

    /* renamed from: component2, reason: from getter */
    public final MainBucket getBucket() {
        return this.bucket;
    }

    public final CustomKeywordRule copy(String keyword, MainBucket bucket) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        return new CustomKeywordRule(keyword, bucket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomKeywordRule)) {
            return false;
        }
        CustomKeywordRule customKeywordRule = (CustomKeywordRule) other;
        return Intrinsics.areEqual(this.keyword, customKeywordRule.keyword) && this.bucket == customKeywordRule.bucket;
    }

    public int hashCode() {
        return (this.keyword.hashCode() * 31) + this.bucket.hashCode();
    }

    public String toString() {
        return "CustomKeywordRule(keyword=" + this.keyword + ", bucket=" + this.bucket + ")";
    }

    public CustomKeywordRule(String keyword, MainBucket bucket) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        this.keyword = keyword;
        this.bucket = bucket;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final MainBucket getBucket() {
        return this.bucket;
    }
}
