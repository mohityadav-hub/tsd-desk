package androidx.compose.material3;

import androidx.autofill.HintConstants;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: ListItem.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u00042,\u0010\n\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u000eH\u0002JV\u0010\u000f\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u00042,\u0010\n\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u000eH\u0002J(\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J(\u0010\u0012\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J2\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J(\u0010\u001c\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/ListItemMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "()V", "calculateIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "intrinsicMeasure", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "Lkotlin/ExtensionFunctionType;", "calculateIntrinsicWidth", "height", "maxIntrinsicHeight", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
final class ListItemMeasurePolicy implements MultiContentMeasurePolicy {
    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo631measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends List<? extends Measurable>> list, long constraints) {
        long looseConstraints;
        int intrinsicSupportingWidthConstraint;
        boolean intrinsicIsSupportingMultiline;
        float arg0$iv;
        long looseConstraints2;
        Placeable leadingPlaceable;
        int intrinsicVerticalPadding;
        boolean intrinsicIsSupportingMultiline2;
        int intrinsicSupportingHeight;
        Placeable trailingPlaceable;
        int intrinsicSupportingHeight2;
        Placeable headlinePlaceable;
        int intrinsicSupportingWidthConstraint2;
        Placeable placeable;
        int currentTotalWidth;
        float topPadding;
        int width;
        int height;
        MeasureResult place;
        List headlineMeasurable = list.get(0);
        List overlineMeasurable = list.get(1);
        List supportingMeasurable = list.get(2);
        List leadingMeasurable = list.get(3);
        List trailingMeasurable = list.get(4);
        looseConstraints = Constraints.m6245copyZbe2FdA(constraints, (r12 & 1) != 0 ? Constraints.m6257getMinWidthimpl(constraints) : 0, (r12 & 2) != 0 ? Constraints.m6255getMaxWidthimpl(constraints) : 0, (r12 & 4) != 0 ? Constraints.m6256getMinHeightimpl(constraints) : 0, (r12 & 8) != 0 ? Constraints.m6254getMaxHeightimpl(constraints) : 0);
        float startPadding = ListItemKt.getListItemStartPadding();
        float endPadding = ListItemKt.getListItemEndPadding();
        int horizontalPadding = $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(Dp.m6302constructorimpl(startPadding + endPadding));
        Measurable measurable = (Measurable) CollectionsKt.firstOrNull(leadingMeasurable);
        int intrinsicLeadingWidth = measurable != null ? measurable.minIntrinsicWidth(Constraints.m6254getMaxHeightimpl(constraints)) : 0;
        Measurable measurable2 = (Measurable) CollectionsKt.firstOrNull(trailingMeasurable);
        int intrinsicTrailingWidth = measurable2 != null ? measurable2.minIntrinsicWidth(Constraints.m6254getMaxHeightimpl(constraints)) : 0;
        intrinsicSupportingWidthConstraint = ListItemKt.subtractConstraintSafely(Constraints.m6255getMaxWidthimpl(looseConstraints), intrinsicLeadingWidth + intrinsicTrailingWidth + horizontalPadding);
        Measurable measurable3 = (Measurable) CollectionsKt.firstOrNull(supportingMeasurable);
        int intrinsicSupportingHeight3 = measurable3 != null ? measurable3.minIntrinsicHeight(intrinsicSupportingWidthConstraint) : 0;
        intrinsicIsSupportingMultiline = ListItemKt.isSupportingMultilineHeuristic($this$measure_u2d3p2s80s, intrinsicSupportingHeight3);
        int intrinsicListItemType = ListItemType.INSTANCE.m1898invokeZLSjz4$material3_release(CollectionsKt.firstOrNull(overlineMeasurable) != null, CollectionsKt.firstOrNull(supportingMeasurable) != null, intrinsicIsSupportingMultiline);
        arg0$iv = ListItemKt.m1885verticalPaddingyh95HIg(intrinsicListItemType);
        int intrinsicVerticalPadding2 = $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(Dp.m6302constructorimpl(2 * arg0$iv));
        long paddedLooseConstraints = ConstraintsKt.m6274offsetNN6EwU(looseConstraints, -horizontalPadding, -intrinsicVerticalPadding2);
        Measurable measurable4 = (Measurable) CollectionsKt.firstOrNull(leadingMeasurable);
        Placeable placeable2 = null;
        if (measurable4 != null) {
            looseConstraints2 = paddedLooseConstraints;
            leadingPlaceable = measurable4.mo5178measureBRTryo0(looseConstraints2);
        } else {
            looseConstraints2 = paddedLooseConstraints;
            leadingPlaceable = null;
        }
        int currentTotalWidth2 = 0 + TextFieldImplKt.widthOrZero(leadingPlaceable);
        Measurable measurable5 = (Measurable) CollectionsKt.firstOrNull(trailingMeasurable);
        if (measurable5 == null) {
            intrinsicVerticalPadding = intrinsicVerticalPadding2;
            intrinsicIsSupportingMultiline2 = intrinsicIsSupportingMultiline;
            intrinsicSupportingHeight = intrinsicSupportingHeight3;
            trailingPlaceable = null;
        } else {
            intrinsicVerticalPadding = intrinsicVerticalPadding2;
            intrinsicIsSupportingMultiline2 = intrinsicIsSupportingMultiline;
            intrinsicSupportingHeight = intrinsicSupportingHeight3;
            trailingPlaceable = measurable5.mo5178measureBRTryo0(ConstraintsKt.m6275offsetNN6EwU$default(looseConstraints2, -currentTotalWidth2, 0, 2, null));
        }
        int currentTotalWidth3 = currentTotalWidth2 + TextFieldImplKt.widthOrZero(trailingPlaceable);
        Measurable measurable6 = (Measurable) CollectionsKt.firstOrNull(headlineMeasurable);
        if (measurable6 != null) {
            intrinsicSupportingHeight2 = intrinsicSupportingHeight;
            headlinePlaceable = measurable6.mo5178measureBRTryo0(ConstraintsKt.m6275offsetNN6EwU$default(looseConstraints2, -currentTotalWidth3, 0, 2, null));
        } else {
            intrinsicSupportingHeight2 = intrinsicSupportingHeight;
            headlinePlaceable = null;
        }
        int currentTotalHeight = 0 + TextFieldImplKt.heightOrZero(headlinePlaceable);
        Measurable measurable7 = (Measurable) CollectionsKt.firstOrNull(supportingMeasurable);
        if (measurable7 == null) {
            intrinsicSupportingWidthConstraint2 = intrinsicSupportingWidthConstraint;
            placeable = null;
        } else {
            intrinsicSupportingWidthConstraint2 = intrinsicSupportingWidthConstraint;
            placeable = measurable7.mo5178measureBRTryo0(ConstraintsKt.m6274offsetNN6EwU(looseConstraints2, -currentTotalWidth3, -currentTotalHeight));
        }
        Placeable supportingPlaceable = placeable;
        int currentTotalHeight2 = currentTotalHeight + TextFieldImplKt.heightOrZero(supportingPlaceable);
        boolean isSupportingMultiline = (supportingPlaceable == null || supportingPlaceable.get(AlignmentLineKt.getFirstBaseline()) == supportingPlaceable.get(AlignmentLineKt.getLastBaseline())) ? false : true;
        Measurable measurable8 = (Measurable) CollectionsKt.firstOrNull(overlineMeasurable);
        if (measurable8 != null) {
            currentTotalWidth = currentTotalWidth3;
            placeable2 = measurable8.mo5178measureBRTryo0(ConstraintsKt.m6274offsetNN6EwU(looseConstraints2, -currentTotalWidth3, -currentTotalHeight2));
        } else {
            currentTotalWidth = currentTotalWidth3;
        }
        Placeable overlinePlaceable = placeable2;
        int listItemType = ListItemType.INSTANCE.m1898invokeZLSjz4$material3_release(overlinePlaceable != null, supportingPlaceable != null, isSupportingMultiline);
        topPadding = ListItemKt.m1885verticalPaddingyh95HIg(listItemType);
        float m6302constructorimpl = Dp.m6302constructorimpl(2 * topPadding);
        width = ListItemKt.m1884calculateWidthyeHjK3Y($this$measure_u2d3p2s80s, TextFieldImplKt.widthOrZero(leadingPlaceable), TextFieldImplKt.widthOrZero(trailingPlaceable), TextFieldImplKt.widthOrZero(headlinePlaceable), TextFieldImplKt.widthOrZero(overlinePlaceable), TextFieldImplKt.widthOrZero(supportingPlaceable), horizontalPadding, constraints);
        height = ListItemKt.m1883calculateHeightN4Jib3Y($this$measure_u2d3p2s80s, TextFieldImplKt.heightOrZero(leadingPlaceable), TextFieldImplKt.heightOrZero(trailingPlaceable), TextFieldImplKt.heightOrZero(headlinePlaceable), TextFieldImplKt.heightOrZero(overlinePlaceable), TextFieldImplKt.heightOrZero(supportingPlaceable), listItemType, $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(m6302constructorimpl), constraints);
        place = ListItemKt.place($this$measure_u2d3p2s80s, width, height, leadingPlaceable, trailingPlaceable, headlinePlaceable, overlinePlaceable, supportingPlaceable, ListItemType.m1890equalsimpl0(listItemType, ListItemType.INSTANCE.m1896getThreeLineAlXitO8()), $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(startPadding), $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(endPadding), $this$measure_u2d3p2s80s.mo369roundToPx0680j_4(topPadding));
        return place;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope $this$maxIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
        return calculateIntrinsicHeight($this$maxIntrinsicHeight, list, width, ListItemMeasurePolicy$maxIntrinsicHeight$1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope $this$maxIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
        return calculateIntrinsicWidth($this$maxIntrinsicWidth, list, height, ListItemMeasurePolicy$maxIntrinsicWidth$1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope $this$minIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width) {
        return calculateIntrinsicHeight($this$minIntrinsicHeight, list, width, ListItemMeasurePolicy$minIntrinsicHeight$1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope $this$minIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height) {
        return calculateIntrinsicWidth($this$minIntrinsicWidth, list, height, ListItemMeasurePolicy$minIntrinsicWidth$1.INSTANCE);
    }

    private final int calculateIntrinsicWidth(IntrinsicMeasureScope $this$calculateIntrinsicWidth, List<? extends List<? extends IntrinsicMeasurable>> list, int height, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        int m1884calculateWidthyeHjK3Y;
        List headlineMeasurable = list.get(0);
        List overlineMeasurable = list.get(1);
        List supportingMeasurable = list.get(2);
        List leadingMeasurable = list.get(3);
        List trailingMeasurable = list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt.firstOrNull(leadingMeasurable);
        int intValue = intrinsicMeasurable != null ? function2.invoke(intrinsicMeasurable, Integer.valueOf(height)).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(trailingMeasurable);
        int intValue2 = intrinsicMeasurable2 != null ? function2.invoke(intrinsicMeasurable2, Integer.valueOf(height)).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(headlineMeasurable);
        int intValue3 = intrinsicMeasurable3 != null ? function2.invoke(intrinsicMeasurable3, Integer.valueOf(height)).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(overlineMeasurable);
        int intValue4 = intrinsicMeasurable4 != null ? function2.invoke(intrinsicMeasurable4, Integer.valueOf(height)).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(supportingMeasurable);
        int intValue5 = intrinsicMeasurable5 != null ? function2.invoke(intrinsicMeasurable5, Integer.valueOf(height)).intValue() : 0;
        float arg0$iv = ListItemKt.getListItemStartPadding();
        float other$iv = ListItemKt.getListItemEndPadding();
        m1884calculateWidthyeHjK3Y = ListItemKt.m1884calculateWidthyeHjK3Y($this$calculateIntrinsicWidth, intValue, intValue2, intValue3, intValue4, intValue5, $this$calculateIntrinsicWidth.mo369roundToPx0680j_4(Dp.m6302constructorimpl(arg0$iv + other$iv)), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
        return m1884calculateWidthyeHjK3Y;
    }

    private final int calculateIntrinsicHeight(IntrinsicMeasureScope $this$calculateIntrinsicHeight, List<? extends List<? extends IntrinsicMeasurable>> list, int width, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        int remainingWidth;
        int remainingWidth2;
        int remainingWidth3;
        int remainingWidth4;
        int remainingWidth5;
        boolean isSupportingMultiline;
        float arg0$iv;
        int m1883calculateHeightN4Jib3Y;
        int remainingWidth6;
        int remainingWidth7;
        List headlineMeasurable = list.get(0);
        List overlineMeasurable = list.get(1);
        List supportingMeasurable = list.get(2);
        List leadingMeasurable = list.get(3);
        List trailingMeasurable = list.get(4);
        float arg0$iv2 = ListItemKt.getListItemStartPadding();
        float other$iv = ListItemKt.getListItemEndPadding();
        remainingWidth = ListItemKt.subtractConstraintSafely(width, $this$calculateIntrinsicHeight.mo369roundToPx0680j_4(Dp.m6302constructorimpl(arg0$iv2 + other$iv)));
        IntrinsicMeasurable it = (IntrinsicMeasurable) CollectionsKt.firstOrNull(leadingMeasurable);
        if (it != null) {
            int intValue = function2.invoke(it, Integer.valueOf(remainingWidth)).intValue();
            remainingWidth7 = ListItemKt.subtractConstraintSafely(remainingWidth, it.maxIntrinsicWidth(Integer.MAX_VALUE));
            remainingWidth2 = remainingWidth7;
            remainingWidth3 = intValue;
        } else {
            remainingWidth2 = remainingWidth;
            remainingWidth3 = 0;
        }
        IntrinsicMeasurable it2 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(trailingMeasurable);
        if (it2 != null) {
            int intValue2 = function2.invoke(it2, Integer.valueOf(remainingWidth2)).intValue();
            remainingWidth6 = ListItemKt.subtractConstraintSafely(remainingWidth2, it2.maxIntrinsicWidth(Integer.MAX_VALUE));
            remainingWidth4 = remainingWidth6;
            remainingWidth5 = intValue2;
        } else {
            remainingWidth4 = remainingWidth2;
            remainingWidth5 = 0;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt.firstOrNull(overlineMeasurable);
        int overlineHeight = intrinsicMeasurable != null ? function2.invoke(intrinsicMeasurable, Integer.valueOf(remainingWidth4)).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(supportingMeasurable);
        int supportingHeight = intrinsicMeasurable2 != null ? function2.invoke(intrinsicMeasurable2, Integer.valueOf(remainingWidth4)).intValue() : 0;
        isSupportingMultiline = ListItemKt.isSupportingMultilineHeuristic($this$calculateIntrinsicHeight, supportingHeight);
        int listItemType = ListItemType.INSTANCE.m1898invokeZLSjz4$material3_release(overlineHeight > 0, supportingHeight > 0, isSupportingMultiline);
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) CollectionsKt.firstOrNull(headlineMeasurable);
        int intValue3 = intrinsicMeasurable3 != null ? function2.invoke(intrinsicMeasurable3, Integer.valueOf(width)).intValue() : 0;
        arg0$iv = ListItemKt.m1885verticalPaddingyh95HIg(listItemType);
        m1883calculateHeightN4Jib3Y = ListItemKt.m1883calculateHeightN4Jib3Y($this$calculateIntrinsicHeight, remainingWidth3, remainingWidth5, intValue3, overlineHeight, supportingHeight, listItemType, $this$calculateIntrinsicHeight.mo369roundToPx0680j_4(Dp.m6302constructorimpl(2 * arg0$iv)), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
        return m1883calculateHeightN4Jib3Y;
    }
}
