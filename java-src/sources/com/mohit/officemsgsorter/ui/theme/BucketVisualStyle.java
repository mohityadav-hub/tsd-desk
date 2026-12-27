package com.mohit.officemsgsorter.ui.theme;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdTheme.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/mohit/officemsgsorter/ui/theme/BucketVisualStyle;", "", "accent", "Landroidx/compose/ui/graphics/Color;", "badgeBg", "badgeFg", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(JJJLandroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAccent-0d7_KjU", "()J", "J", "getBadgeBg-0d7_KjU", "getBadgeFg-0d7_KjU", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "copy", "copy-qwTeutE", "(JJJLandroidx/compose/ui/graphics/vector/ImageVector;)Lcom/mohit/officemsgsorter/ui/theme/BucketVisualStyle;", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final /* data */ class BucketVisualStyle {
    public static final int $stable = 0;
    private final long accent;
    private final long badgeBg;
    private final long badgeFg;
    private final ImageVector icon;

    public /* synthetic */ BucketVisualStyle(long j, long j2, long j3, ImageVector imageVector, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, imageVector);
    }

    /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getBadgeBg() {
        return this.badgeBg;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBadgeFg() {
        return this.badgeFg;
    }

    /* renamed from: component4, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* renamed from: copy-qwTeutE, reason: not valid java name */
    public final BucketVisualStyle m6855copyqwTeutE(long accent, long badgeBg, long badgeFg, ImageVector icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new BucketVisualStyle(accent, badgeBg, badgeFg, icon, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BucketVisualStyle)) {
            return false;
        }
        BucketVisualStyle bucketVisualStyle = (BucketVisualStyle) other;
        return Color.m3843equalsimpl0(this.accent, bucketVisualStyle.accent) && Color.m3843equalsimpl0(this.badgeBg, bucketVisualStyle.badgeBg) && Color.m3843equalsimpl0(this.badgeFg, bucketVisualStyle.badgeFg) && Intrinsics.areEqual(this.icon, bucketVisualStyle.icon);
    }

    public int hashCode() {
        return (((((Color.m3849hashCodeimpl(this.accent) * 31) + Color.m3849hashCodeimpl(this.badgeBg)) * 31) + Color.m3849hashCodeimpl(this.badgeFg)) * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "BucketVisualStyle(accent=" + Color.m3850toStringimpl(this.accent) + ", badgeBg=" + Color.m3850toStringimpl(this.badgeBg) + ", badgeFg=" + Color.m3850toStringimpl(this.badgeFg) + ", icon=" + this.icon + ")";
    }

    private BucketVisualStyle(long accent, long badgeBg, long badgeFg, ImageVector icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.accent = accent;
        this.badgeBg = badgeBg;
        this.badgeFg = badgeFg;
        this.icon = icon;
    }

    /* renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m6856getAccent0d7_KjU() {
        return this.accent;
    }

    /* renamed from: getBadgeBg-0d7_KjU, reason: not valid java name */
    public final long m6857getBadgeBg0d7_KjU() {
        return this.badgeBg;
    }

    /* renamed from: getBadgeFg-0d7_KjU, reason: not valid java name */
    public final long m6858getBadgeFg0d7_KjU() {
        return this.badgeFg;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }
}
