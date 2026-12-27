package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* compiled from: ExpressiveNavigationBar.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/material3/CenteredContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
final class CenteredContentMeasurePolicy implements MeasurePolicy {
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo40measure3p2s80s(MeasureScope $this$measure_u2d3p2s80s, List<? extends Measurable> list, long constraints) {
        int calculateCenteredContentHorizontalPadding;
        int itemHeight;
        final List itemsPlaceables;
        List $this$fastForEach$iv;
        int width = Constraints.m6255getMaxWidthimpl(constraints);
        int itemHeight2 = Constraints.m6256getMinHeightimpl(constraints);
        int itemsCount = list.size();
        if (itemsCount < 1) {
            return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, itemHeight2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.CenteredContentMeasurePolicy$measure$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable.PlacementScope $this$layout) {
                }
            }, 4, null);
        }
        final Ref.IntRef barHorizontalPadding = new Ref.IntRef();
        List itemsPlaceables2 = null;
        if (Constraints.m6251getHasBoundedWidthimpl(constraints)) {
            int itemMaxWidth = width / itemsCount;
            calculateCenteredContentHorizontalPadding = ExpressiveNavigationBarKt.calculateCenteredContentHorizontalPadding(itemsCount, width);
            barHorizontalPadding.element = calculateCenteredContentHorizontalPadding;
            int itemMinWidth = (width - (barHorizontalPadding.element * 2)) / itemsCount;
            List $this$fastForEach$iv2 = list;
            int index$iv = 0;
            int size = $this$fastForEach$iv2.size();
            while (index$iv < size) {
                Object item$iv = $this$fastForEach$iv2.get(index$iv);
                int measurableHeight = ((Measurable) item$iv).maxIntrinsicHeight(itemMinWidth);
                if (itemHeight2 >= measurableHeight) {
                    $this$fastForEach$iv = $this$fastForEach$iv2;
                } else {
                    $this$fastForEach$iv = $this$fastForEach$iv2;
                    itemHeight2 = RangesKt.coerceAtMost(measurableHeight, Constraints.m6254getMaxHeightimpl(constraints));
                }
                index$iv++;
                $this$fastForEach$iv2 = $this$fastForEach$iv;
            }
            List $this$fastMap$iv = list;
            int $i$f$fastMap = 0;
            List target$iv = new ArrayList($this$fastMap$iv.size());
            List $this$fastForEach$iv$iv = $this$fastMap$iv;
            int $i$f$fastForEach = 0;
            int index$iv$iv = 0;
            int size2 = $this$fastForEach$iv$iv.size();
            while (index$iv$iv < size2) {
                Object item$iv$iv = $this$fastForEach$iv$iv.get(index$iv$iv);
                List $this$fastMap$iv2 = $this$fastMap$iv;
                List list2 = target$iv;
                int $i$f$fastMap2 = $i$f$fastMap;
                Measurable it = (Measurable) item$iv$iv;
                List $this$fastForEach$iv$iv2 = $this$fastForEach$iv$iv;
                int measurableWidth = it.maxIntrinsicWidth(Constraints.m6256getMinHeightimpl(constraints));
                int $i$f$fastForEach2 = $i$f$fastForEach;
                int currentItemWidth = itemMinWidth;
                if (currentItemWidth < measurableWidth) {
                    int currentItemWidth2 = RangesKt.coerceAtMost(measurableWidth, itemMaxWidth);
                    barHorizontalPadding.element -= (currentItemWidth2 - itemMinWidth) / 2;
                    currentItemWidth = currentItemWidth2;
                }
                list2.add(it.mo5178measureBRTryo0(ConstraintsKt.m6270constrainN9IONVI(constraints, Constraints.INSTANCE.m6265fixedJhjzzOo(currentItemWidth, itemHeight2))));
                index$iv$iv++;
                $this$fastMap$iv = $this$fastMap$iv2;
                $i$f$fastMap = $i$f$fastMap2;
                itemMaxWidth = itemMaxWidth;
                $this$fastForEach$iv$iv = $this$fastForEach$iv$iv2;
                $i$f$fastForEach = $i$f$fastForEach2;
                itemMinWidth = itemMinWidth;
            }
            itemHeight = itemHeight2;
            itemsPlaceables = target$iv;
        } else {
            List $this$fastMap$iv3 = list;
            int $i$f$fastMap3 = 0;
            ArrayList target$iv2 = new ArrayList($this$fastMap$iv3.size());
            List $this$fastForEach$iv$iv3 = $this$fastMap$iv3;
            int $i$f$fastForEach3 = 0;
            int index$iv$iv2 = 0;
            int size3 = $this$fastForEach$iv$iv3.size();
            while (index$iv$iv2 < size3) {
                Object item$iv$iv2 = $this$fastForEach$iv$iv3.get(index$iv$iv2);
                target$iv2.add(((Measurable) item$iv$iv2).mo5178measureBRTryo0(ConstraintsKt.m6270constrainN9IONVI(constraints, Constraints.INSTANCE.m6266fixedHeightOenEA2s(itemHeight2))));
                index$iv$iv2++;
                itemsPlaceables2 = itemsPlaceables2;
                $this$fastMap$iv3 = $this$fastMap$iv3;
                $i$f$fastMap3 = $i$f$fastMap3;
                $this$fastForEach$iv$iv3 = $this$fastForEach$iv$iv3;
                $i$f$fastForEach3 = $i$f$fastForEach3;
            }
            itemHeight = itemHeight2;
            itemsPlaceables = target$iv2;
        }
        return MeasureScope.layout$default($this$measure_u2d3p2s80s, width, itemHeight, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.CenteredContentMeasurePolicy$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope $this$layout) {
                int x = Ref.IntRef.this.element;
                List $this$fastForEach$iv3 = itemsPlaceables;
                int size4 = $this$fastForEach$iv3.size();
                for (int index$iv2 = 0; index$iv2 < size4; index$iv2++) {
                    Object item$iv2 = $this$fastForEach$iv3.get(index$iv2);
                    Placeable item = (Placeable) item$iv2;
                    Placeable.PlacementScope.placeRelative$default($this$layout, item, x, 0, 0.0f, 4, null);
                    x += item.getWidth();
                }
            }
        }, 4, null);
    }
}
