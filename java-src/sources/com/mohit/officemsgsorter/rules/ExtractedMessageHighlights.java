package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeskHelpers.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/mohit/officemsgsorter/rules/ExtractedMessageHighlights;", "", "rake", "", "dtc", "coaches", "", "phoneNumbers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRake", "()Ljava/lang/String;", "getDtc", "getCoaches", "()Ljava/util/List;", "getPhoneNumbers", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class ExtractedMessageHighlights {
    public static final int $stable = 8;
    private final List<String> coaches;
    private final String dtc;
    private final List<String> phoneNumbers;
    private final String rake;

    public ExtractedMessageHighlights() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtractedMessageHighlights copy$default(ExtractedMessageHighlights extractedMessageHighlights, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extractedMessageHighlights.rake;
        }
        if ((i & 2) != 0) {
            str2 = extractedMessageHighlights.dtc;
        }
        if ((i & 4) != 0) {
            list = extractedMessageHighlights.coaches;
        }
        if ((i & 8) != 0) {
            list2 = extractedMessageHighlights.phoneNumbers;
        }
        return extractedMessageHighlights.copy(str, str2, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRake() {
        return this.rake;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDtc() {
        return this.dtc;
    }

    public final List<String> component3() {
        return this.coaches;
    }

    public final List<String> component4() {
        return this.phoneNumbers;
    }

    public final ExtractedMessageHighlights copy(String rake, String dtc, List<String> coaches, List<String> phoneNumbers) {
        Intrinsics.checkNotNullParameter(coaches, "coaches");
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        return new ExtractedMessageHighlights(rake, dtc, coaches, phoneNumbers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractedMessageHighlights)) {
            return false;
        }
        ExtractedMessageHighlights extractedMessageHighlights = (ExtractedMessageHighlights) other;
        return Intrinsics.areEqual(this.rake, extractedMessageHighlights.rake) && Intrinsics.areEqual(this.dtc, extractedMessageHighlights.dtc) && Intrinsics.areEqual(this.coaches, extractedMessageHighlights.coaches) && Intrinsics.areEqual(this.phoneNumbers, extractedMessageHighlights.phoneNumbers);
    }

    public int hashCode() {
        return ((((((this.rake == null ? 0 : this.rake.hashCode()) * 31) + (this.dtc != null ? this.dtc.hashCode() : 0)) * 31) + this.coaches.hashCode()) * 31) + this.phoneNumbers.hashCode();
    }

    public String toString() {
        return "ExtractedMessageHighlights(rake=" + this.rake + ", dtc=" + this.dtc + ", coaches=" + this.coaches + ", phoneNumbers=" + this.phoneNumbers + ")";
    }

    public ExtractedMessageHighlights(String rake, String dtc, List<String> coaches, List<String> phoneNumbers) {
        Intrinsics.checkNotNullParameter(coaches, "coaches");
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        this.rake = rake;
        this.dtc = dtc;
        this.coaches = coaches;
        this.phoneNumbers = phoneNumbers;
    }

    public /* synthetic */ ExtractedMessageHighlights(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getRake() {
        return this.rake;
    }

    public final String getDtc() {
        return this.dtc;
    }

    public final List<String> getCoaches() {
        return this.coaches;
    }

    public final List<String> getPhoneNumbers() {
        return this.phoneNumbers;
    }
}
