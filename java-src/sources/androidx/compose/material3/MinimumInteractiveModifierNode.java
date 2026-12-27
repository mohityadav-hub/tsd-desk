package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: InteractiveComponentSize.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/MinimumInteractiveModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    public static final int $stable = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo93measure3p2s80s(androidx.compose.ui.layout.MeasureScope r15, androidx.compose.ui.layout.Measurable r16, long r17) {
        /*
            r14 = this;
            r0 = r14
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6316unboximpl()
            r1 = 0
            r2 = 0
            float r3 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r3)
            r2 = 0
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            float r0 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r3)
            androidx.compose.ui.layout.Placeable r1 = r16.mo5178measureBRTryo0(r17)
            boolean r2 = r14.getIsAttached()
            r3 = 0
            if (r2 == 0) goto L47
            r2 = r0
            r4 = 0
            boolean r5 = java.lang.Float.isNaN(r2)
            if (r5 != 0) goto L47
            r2 = 0
            r4 = 0
            float r5 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r5)
            int r2 = androidx.compose.ui.unit.Dp.m6301compareTo0680j_4(r0, r2)
            if (r2 <= 0) goto L47
            r2 = 1
            goto L48
        L47:
            r2 = r3
        L48:
            r4 = r0
            r5 = 0
            boolean r6 = java.lang.Float.isNaN(r4)
            if (r6 != 0) goto L56
            r4 = r15
            int r3 = r15.mo369roundToPx0680j_4(r0)
            goto L57
        L56:
            r4 = r15
        L57:
            if (r2 == 0) goto L62
            int r5 = r1.getWidth()
            int r5 = java.lang.Math.max(r5, r3)
            goto L66
        L62:
            int r5 = r1.getWidth()
        L66:
            if (r2 == 0) goto L73
            int r6 = r1.getHeight()
            int r6 = java.lang.Math.max(r6, r3)
            goto L77
        L73:
            int r6 = r1.getHeight()
        L77:
            androidx.compose.material3.MinimumInteractiveModifierNode$measure$1 r7 = new androidx.compose.material3.MinimumInteractiveModifierNode$measure$1
            r7.<init>()
            r11 = r7
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = 4
            r13 = 0
            r10 = 0
            r7 = r15
            r8 = r5
            r9 = r6
            androidx.compose.ui.layout.MeasureResult r7 = androidx.compose.ui.layout.MeasureScope.layout$default(r7, r8, r9, r10, r11, r12, r13)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MinimumInteractiveModifierNode.mo93measure3p2s80s(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }
}
