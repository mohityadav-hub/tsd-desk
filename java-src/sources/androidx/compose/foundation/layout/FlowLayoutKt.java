package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntList;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.foundation.layout.FlowLayoutOverflow;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: FlowLayout.kt */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001ag\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001ag\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u001b2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010!\u001a5\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010&\u001a\u0095\u0001\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00102\u001a[\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002¢\u0006\u0002\u00106\u001aS\u00107\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0002\u001a\u0090\u0001\u00109\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2#\u0010,\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172#\u0010.\u001a\u001f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0-¢\u0006\u0002\b\u00172\u0006\u00108\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0002\u001a%\u0010:\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010;\u001a5\u0010<\u001a\u00020#2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010=\u001a\\\u0010>\u001a\u00020?*\u00020@2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020J2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020%H\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001a\u001c\u0010M\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010,\u001a\u00020\u000fH\u0000\u001a\u001c\u0010P\u001a\u00020\u000f*\u00020+2\u0006\u0010N\u001a\u00020O2\u0006\u0010.\u001a\u00020\u000fH\u0000\u001a<\u0010Q\u001a\u00020(*\u00020E2\u0006\u0010A\u001a\u00020B2\u0006\u0010I\u001a\u00020R2\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010T\u0012\u0004\u0012\u00020\u00070\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001aT\u0010W\u001a\u00020?*\u00020@2\u0006\u0010I\u001a\u00020J2\u0006\u0010X\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020?0[2\u0006\u0010\\\u001a\u00020B2\u0006\u0010]\u001a\u000204H\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a\u001e\u0010`\u001a\u0004\u0018\u00010E*\b\u0012\u0004\u0012\u00020E0D2\b\u0010a\u001a\u0004\u0018\u00010bH\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c"}, d2 = {"CROSS_AXIS_ALIGNMENT_START", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCROSS_AXIS_ALIGNMENT_START", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "CROSS_AXIS_ALIGNMENT_TOP", "getCROSS_AXIS_ALIGNMENT_TOP", "FlowColumn", "", "modifier", "Landroidx/compose/ui/Modifier;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "maxItemsInEachColumn", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowColumnOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FlowRow", "maxItemsInEachRow", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "Landroidx/compose/foundation/layout/FlowRowScope;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowRowOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "columnMeasurementHelper", "Landroidx/compose/ui/layout/MeasurePolicy;", "maxItemsInMainAxis", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "columnMeasurementMultiContentHelper", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "intrinsicCrossAxisSize", "Landroidx/collection/IntIntPair;", "children", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "mainAxisSize", "Lkotlin/Function3;", "crossAxisSize", "mainAxisAvailable", "mainAxisSpacing", "crossAxisSpacing", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "mainAxisSizes", "", "crossAxisSizes", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "maxIntrinsicMainAxisSize", "crossAxisAvailable", "minIntrinsicMainAxisSize", "rowMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "rowMeasurementMultiContentHelper", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "breakDownItems", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurePolicy", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurablesIterator", "", "Landroidx/compose/ui/layout/Measurable;", "mainAxisSpacingDp", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacingDp", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "breakDownItems-di9J0FM", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/ui/layout/MeasureResult;", "crossAxisMin", "isHorizontal", "", "mainAxisMin", "measureAndCache", "Landroidx/compose/ui/unit/Constraints;", "storePlaceable", "Landroidx/compose/ui/layout/Placeable;", "measureAndCache-rqJ1uqs", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function1;)J", "placeHelper", "mainAxisTotalSize", "crossAxisTotalSize", "items", "Landroidx/compose/runtime/collection/MutableVector;", "measureHelper", "outPosition", "placeHelper-BmaY500", "(Landroidx/compose/ui/layout/MeasureScope;JII[ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;[I)Landroidx/compose/ui/layout/MeasureResult;", "safeNext", "info", "Landroidx/compose/foundation/layout/FlowLineInfo;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class FlowLayoutKt {
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP = CrossAxisAlignment.INSTANCE.vertical$foundation_layout_release(Alignment.INSTANCE.getTop());
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START = CrossAxisAlignment.INSTANCE.horizontal$foundation_layout_release(Alignment.INSTANCE.getStart());

    /* JADX WARN: Removed duplicated region for block: B:78:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowRow(androidx.compose.ui.Modifier r27, androidx.compose.foundation.layout.Arrangement.Horizontal r28, androidx.compose.foundation.layout.Arrangement.Vertical r29, int r30, int r31, androidx.compose.foundation.layout.FlowRowOverflow r32, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.FlowRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, int, int, androidx.compose.foundation.layout.FlowRowOverflow, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowColumn(androidx.compose.ui.Modifier r27, androidx.compose.foundation.layout.Arrangement.Vertical r28, androidx.compose.foundation.layout.Arrangement.Horizontal r29, int r30, int r31, androidx.compose.foundation.layout.FlowColumnOverflow r32, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.FlowColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, int, int, androidx.compose.foundation.layout.FlowColumnOverflow, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r26.changed(r24) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r26.changed(r25) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        r3 = r3 | r4;
        r13 = r26.rememberedValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r3 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        if (r13 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d2, code lost:
    
        r13 = (androidx.compose.ui.layout.MeasurePolicy) r13;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00dd, code lost:
    
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00df, code lost:
    
        androidx.compose.runtime.ComposerKt.traceEventEnd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e5, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        r6 = new androidx.compose.foundation.layout.FlowMeasurePolicy(true, r23, r24, r23.getSpacing(), androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP, r24.getSpacing(), r25, Integer.MAX_VALUE, androidx.compose.foundation.layout.FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout_release(), null);
        r13 = new androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1(r6);
        r26.updateRememberedValue(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if ((r27 & 384) == 256) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (r26.changed(r23) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MeasurePolicy rowMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r23, androidx.compose.foundation.layout.Arrangement.Vertical r24, int r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.rowMeasurementHelper(androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, int, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MeasurePolicy");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r28.changed(r24) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r28.changed(r25) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        if (r28.changed(r26) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r3 = (r3 | r4) | r28.changed(r27);
        r12 = r28.rememberedValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        if (r3 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        if (r12 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00df, code lost:
    
        r12 = (androidx.compose.foundation.layout.FlowMeasurePolicy) r12;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
    
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        androidx.compose.runtime.ComposerKt.traceEventEnd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ef, code lost:
    
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f4, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        r12 = new androidx.compose.foundation.layout.FlowMeasurePolicy(true, r23, r24, r23.getSpacing(), androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP, r24.getSpacing(), r25, r26, r27, null);
        r28.updateRememberedValue(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if ((r29 & 3072) != 2048) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (r28.changed(r23) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MultiContentMeasurePolicy rowMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r23, androidx.compose.foundation.layout.Arrangement.Vertical r24, int r25, int r26, androidx.compose.foundation.layout.FlowLayoutOverflowState r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.rowMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, int, int, androidx.compose.foundation.layout.FlowLayoutOverflowState, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MultiContentMeasurePolicy");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r26.changed(r24) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r26.changed(r25) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        r3 = r3 | r4;
        r13 = r26.rememberedValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r3 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        if (r13 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ce, code lost:
    
        r13 = (androidx.compose.ui.layout.MeasurePolicy) r13;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d9, code lost:
    
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00db, code lost:
    
        androidx.compose.runtime.ComposerKt.traceEventEnd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00de, code lost:
    
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e1, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        r19 = new androidx.compose.foundation.layout.FlowMeasurePolicy(false, r24, r23, r23.getSpacing(), androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START, r24.getSpacing(), r25, Integer.MAX_VALUE, androidx.compose.foundation.layout.FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout_release(), null);
        r13 = new androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1(r19);
        r26.updateRememberedValue(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if ((r27 & 384) == 256) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (r26.changed(r23) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MeasurePolicy columnMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Vertical r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, int r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            r0 = r26
            r1 = r27
            r2 = -2013098357(0xffffffff88028e8b, float:-3.928801E-34)
            java.lang.String r3 = "C(columnMeasurementHelper)P(2)443@15212L856:FlowLayout.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L19
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:442)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r1, r3, r4)
        L19:
            r2 = 1837869538(0x6d8ba9e2, float:5.402974E27)
            java.lang.String r3 = "CC(remember):FlowLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L33
            r2 = r23
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L39
            goto L35
        L33:
            r2 = r23
        L35:
            r6 = r1 & 6
            if (r6 != r3) goto L3b
        L39:
            r3 = r5
            goto L3c
        L3b:
            r3 = r4
        L3c:
            r6 = r1 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            if (r6 <= r7) goto L4d
            r15 = r24
            boolean r6 = r0.changed(r15)
            if (r6 != 0) goto L53
            goto L4f
        L4d:
            r15 = r24
        L4f:
            r6 = r1 & 48
            if (r6 != r7) goto L55
        L53:
            r6 = r5
            goto L56
        L55:
            r6 = r4
        L56:
            r3 = r3 | r6
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 <= r7) goto L68
            r14 = r25
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto L6e
            goto L6a
        L68:
            r14 = r25
        L6a:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L6f
        L6e:
            r4 = r5
        L6f:
            r3 = r3 | r4
            r4 = r26
            r5 = 0
            java.lang.Object r13 = r4.rememberedValue()
            r17 = 0
            if (r3 != 0) goto L88
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
            java.lang.Object r6 = r6.getEmpty()
            if (r13 != r6) goto L85
            goto L88
        L85:
            r22 = r13
            goto Lce
        L88:
            r18 = 0
            float r10 = r23.getSpacing()
            androidx.compose.foundation.layout.CrossAxisAlignment r11 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START
            float r12 = r24.getSpacing()
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r6 = androidx.compose.foundation.layout.FlowRowOverflow.INSTANCE
            androidx.compose.foundation.layout.FlowRowOverflow r6 = r6.getVisible()
            androidx.compose.foundation.layout.FlowLayoutOverflowState r16 = r6.createOverflowState$foundation_layout_release()
            androidx.compose.foundation.layout.FlowMeasurePolicy r19 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r7 = 0
            r20 = 2147483647(0x7fffffff, float:NaN)
            r21 = 0
            r6 = r19
            r8 = r24
            r9 = r23
            r22 = r13
            r13 = r25
            r14 = r20
            r15 = r16
            r16 = r21
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1 r7 = new androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
            r7.<init>()
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            r13 = r7
            r4.updateRememberedValue(r13)
        Lce:
            androidx.compose.ui.layout.MeasurePolicy r13 = (androidx.compose.ui.layout.MeasurePolicy) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lde
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lde:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r26)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.columnMeasurementHelper(androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, int, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MeasurePolicy");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r28.changed(r24) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r28.changed(r25) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        if (r28.changed(r26) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r3 = (r3 | r4) | r28.changed(r27);
        r12 = r28.rememberedValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        if (r3 != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        if (r12 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00df, code lost:
    
        r12 = (androidx.compose.foundation.layout.FlowMeasurePolicy) r12;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
    
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        androidx.compose.runtime.ComposerKt.traceEventEnd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ef, code lost:
    
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f4, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        r12 = new androidx.compose.foundation.layout.FlowMeasurePolicy(false, r24, r23, r23.getSpacing(), androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START, r24.getSpacing(), r25, r26, r27, null);
        r28.updateRememberedValue(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if ((r29 & 3072) != 2048) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (r28.changed(r23) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MultiContentMeasurePolicy columnMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement.Vertical r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, int r25, int r26, androidx.compose.foundation.layout.FlowLayoutOverflowState r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.columnMeasurementMultiContentHelper(androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, int, int, androidx.compose.foundation.layout.FlowLayoutOverflowState, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MultiContentMeasurePolicy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, int crossAxisAvailable, int mainAxisSpacing, int maxItemsInMainAxis) {
        int fixedSpace = 0;
        int currentFixedSpace = 0;
        int lastBreak = 0;
        int size = list.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = list.get(index$iv);
            IntrinsicMeasurable child = (IntrinsicMeasurable) item$iv;
            int index = index$iv;
            int size2 = function3.invoke(child, Integer.valueOf(index), Integer.valueOf(crossAxisAvailable)).intValue() + mainAxisSpacing;
            if ((index + 1) - lastBreak == maxItemsInMainAxis || index + 1 == list.size()) {
                lastBreak = index;
                fixedSpace = Math.max(fixedSpace, (currentFixedSpace + size2) - mainAxisSpacing);
                currentFixedSpace = 0;
            } else {
                currentFixedSpace += size2;
            }
        }
        return fixedSpace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlin.collections.IntIterator] */
    public static final int minIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function32, int crossAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] mainAxisSizes = new int[size];
        for (int i = 0; i < size; i++) {
            mainAxisSizes[i] = 0;
        }
        int size2 = list.size();
        int[] crossAxisSizes = new int[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            crossAxisSizes[i2] = 0;
        }
        int size3 = list.size();
        for (int index = 0; index < size3; index++) {
            IntrinsicMeasurable child = list.get(index);
            int mainAxisItemSize = function3.invoke(child, Integer.valueOf(index), Integer.valueOf(crossAxisAvailable)).intValue();
            mainAxisSizes[index] = mainAxisItemSize;
            crossAxisSizes[index] = function32.invoke(child, Integer.valueOf(index), Integer.valueOf(mainAxisItemSize)).intValue();
        }
        int maxItemsThatCanBeShown = Integer.MAX_VALUE;
        if (maxLines != Integer.MAX_VALUE && maxItemsInMainAxis != Integer.MAX_VALUE) {
            maxItemsThatCanBeShown = maxItemsInMainAxis * maxLines;
        }
        boolean mustHaveEllipsis = (maxItemsThatCanBeShown >= list.size() || !(overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandIndicator || overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) ? maxItemsThatCanBeShown >= list.size() && maxLines >= overflow.getMinLinesToShowCollapse$foundation_layout_release() && overflow.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator : true;
        int maxItemsThatCanBeShown2 = Math.min(maxItemsThatCanBeShown - (mustHaveEllipsis ? 1 : 0), list.size());
        int $this$minIntrinsicMainAxisSize_u24lambda_u249 = ArraysKt.sum(mainAxisSizes);
        int maxMainAxisSize = $this$minIntrinsicMainAxisSize_u24lambda_u249 + ((list.size() - 1) * mainAxisSpacing);
        int mainAxisUsed = maxMainAxisSize;
        if (crossAxisSizes.length == 0) {
            throw new NoSuchElementException();
        }
        int crossAxisUsed = crossAxisSizes[0];
        ?? it = new IntRange(1, ArraysKt.getLastIndex(crossAxisSizes)).iterator();
        while (it.hasNext()) {
            int it2 = crossAxisSizes[it.nextInt()];
            if (crossAxisUsed < it2) {
                crossAxisUsed = it2;
            }
        }
        if (mainAxisSizes.length == 0) {
            throw new NoSuchElementException();
        }
        int low = mainAxisSizes[0];
        ?? it3 = new IntRange(1, ArraysKt.getLastIndex(mainAxisSizes)).iterator();
        while (it3.hasNext()) {
            int it4 = mainAxisSizes[it3.nextInt()];
            if (low < it4) {
                low = it4;
            }
        }
        int low2 = low;
        int crossAxisUsed2 = crossAxisUsed;
        int high = maxMainAxisSize;
        while (low2 <= high) {
            if (crossAxisUsed2 == crossAxisAvailable) {
                return mainAxisUsed;
            }
            int mid = (low2 + high) / 2;
            int high2 = high;
            int low3 = low2;
            int maxItemsThatCanBeShown3 = maxItemsThatCanBeShown2;
            long pair = intrinsicCrossAxisSize(list, mainAxisSizes, crossAxisSizes, mid, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
            crossAxisUsed2 = IntIntPair.m30getFirstimpl(pair);
            int itemShown = IntIntPair.m31getSecondimpl(pair);
            if (crossAxisUsed2 > crossAxisAvailable || itemShown < maxItemsThatCanBeShown3) {
                low2 = mid + 1;
                if (low2 > high2) {
                    return low2;
                }
                high = high2;
                maxItemsThatCanBeShown2 = maxItemsThatCanBeShown3;
                mainAxisUsed = mid;
            } else {
                if (crossAxisUsed2 >= crossAxisAvailable) {
                    return mid;
                }
                high = mid - 1;
                maxItemsThatCanBeShown2 = maxItemsThatCanBeShown3;
                mainAxisUsed = mid;
                low2 = low3;
            }
        }
        return mainAxisUsed;
    }

    private static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, final int[] mainAxisSizes, final int[] crossAxisSizes, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        return intrinsicCrossAxisSize(list, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num, Integer num2) {
                return invoke(intrinsicMeasurable, num.intValue(), num2.intValue());
            }

            public final Integer invoke(IntrinsicMeasurable $this$intrinsicCrossAxisSize, int index, int i) {
                return Integer.valueOf(mainAxisSizes[index]);
            }
        }, new Function3<IntrinsicMeasurable, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$intrinsicCrossAxisSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num, Integer num2) {
                return invoke(intrinsicMeasurable, num.intValue(), num2.intValue());
            }

            public final Integer invoke(IntrinsicMeasurable $this$intrinsicCrossAxisSize, int index, int i) {
                return Integer.valueOf(crossAxisSizes[index]);
            }
        }, mainAxisAvailable, mainAxisSpacing, crossAxisSpacing, maxItemsInMainAxis, maxLines, overflow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function3, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> function32, int mainAxisAvailable, int mainAxisSpacing, int crossAxisSpacing, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        int nextMainAxisSize;
        List<? extends IntrinsicMeasurable> list2 = list;
        if (list.isEmpty()) {
            return IntIntPair.m26constructorimpl(0, 0);
        }
        FlowLayoutBuildingBlocks buildingBlocks = new FlowLayoutBuildingBlocks(maxItemsInMainAxis, overflow, OrientationIndependentConstraints.m650constructorimpl(0, mainAxisAvailable, 0, Integer.MAX_VALUE), maxLines, mainAxisSpacing, crossAxisSpacing, null);
        IntrinsicMeasurable nextChild = (IntrinsicMeasurable) CollectionsKt.getOrNull(list2, 0);
        int nextCrossAxisSize = nextChild != null ? function32.invoke(nextChild, 0, Integer.valueOf(mainAxisAvailable)).intValue() : 0;
        int nextMainAxisSize2 = nextChild != null ? function3.invoke(nextChild, 0, Integer.valueOf(nextCrossAxisSize)).intValue() : 0;
        int remaining = mainAxisAvailable;
        int currentCrossAxisSize = 0;
        int totalCrossAxisSize = 0;
        int lastBreak = 0;
        int lineIndex = 0;
        if (buildingBlocks.m606getWrapInfoOpUlnko(list.size() > 1, 0, IntIntPair.m26constructorimpl(remaining, Integer.MAX_VALUE), nextChild == null ? null : IntIntPair.m23boximpl(IntIntPair.m26constructorimpl(nextMainAxisSize2, nextCrossAxisSize)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            IntIntPair m611ellipsisSizeF35zmw$foundation_layout_release = overflow.m611ellipsisSizeF35zmw$foundation_layout_release(nextChild != null, 0, 0);
            int size = m611ellipsisSizeF35zmw$foundation_layout_release != null ? IntIntPair.m31getSecondimpl(m611ellipsisSizeF35zmw$foundation_layout_release.getPackedValue()) : 0;
            return IntIntPair.m26constructorimpl(size, 0);
        }
        int noOfItemsShown = 0;
        int size2 = list.size();
        int index = 0;
        while (true) {
            if (index >= size2) {
                nextMainAxisSize = noOfItemsShown;
                break;
            }
            int childCrossAxisSize = nextCrossAxisSize;
            int childMainAxisSize = nextMainAxisSize2;
            remaining -= childMainAxisSize;
            noOfItemsShown = index + 1;
            currentCrossAxisSize = Math.max(currentCrossAxisSize, childCrossAxisSize);
            IntrinsicMeasurable nextChild2 = (IntrinsicMeasurable) CollectionsKt.getOrNull(list2, index + 1);
            nextCrossAxisSize = nextChild2 != null ? function32.invoke(nextChild2, Integer.valueOf(index + 1), Integer.valueOf(mainAxisAvailable)).intValue() : 0;
            int nextMainAxisSize3 = nextChild2 != null ? function3.invoke(nextChild2, Integer.valueOf(index + 1), Integer.valueOf(nextCrossAxisSize)).intValue() + mainAxisSpacing : 0;
            FlowLayoutBuildingBlocks.WrapInfo wrapInfo = buildingBlocks.m606getWrapInfoOpUlnko(index + 2 < list.size(), (index + 1) - lastBreak, IntIntPair.m26constructorimpl(remaining, Integer.MAX_VALUE), nextChild2 == null ? null : IntIntPair.m23boximpl(IntIntPair.m26constructorimpl(nextMainAxisSize3, nextCrossAxisSize)), lineIndex, totalCrossAxisSize, currentCrossAxisSize, false, false);
            if (wrapInfo.getIsLastItemInLine()) {
                totalCrossAxisSize += currentCrossAxisSize + crossAxisSpacing;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo ellipsisWrapInfo = buildingBlocks.getWrapEllipsisInfo(wrapInfo, nextChild2 != null, lineIndex, totalCrossAxisSize, remaining, (index + 1) - lastBreak);
                currentCrossAxisSize = 0;
                remaining = mainAxisAvailable;
                lastBreak = index + 1;
                nextMainAxisSize3 -= mainAxisSpacing;
                lineIndex++;
                if (wrapInfo.getIsLastItemInContainer()) {
                    if (ellipsisWrapInfo != null) {
                        long it = ellipsisWrapInfo.getEllipsisSize();
                        if (!ellipsisWrapInfo.getPlaceEllipsisOnLastContentLine()) {
                            totalCrossAxisSize += IntIntPair.m31getSecondimpl(it) + crossAxisSpacing;
                        }
                    }
                    nextMainAxisSize = noOfItemsShown;
                }
            }
            nextMainAxisSize2 = nextMainAxisSize3;
            index++;
            list2 = list;
        }
        return IntIntPair.m26constructorimpl(totalCrossAxisSize - crossAxisSpacing, nextMainAxisSize);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final MeasureResult m608breakDownItemsdi9J0FM(MeasureScope $this$breakDownItems_u2ddi9J0FM, FlowLineMeasurePolicy measurePolicy, Iterator<? extends Measurable> it, float mainAxisSpacingDp, float crossAxisSpacingDp, long constraints, int maxItemsInMainAxis, int maxLines, FlowLayoutOverflowState overflow) {
        long m653copyyUG9Ft0;
        int leftOverCrossAxis;
        int leftOver;
        FlowLineInfo lineInfo;
        FlowLineInfo lineInfo2;
        MutableVector items;
        final Ref.ObjectRef placeableItem;
        IntIntPair intIntPair;
        int mainAxisTotalSize;
        int spacing;
        long measureConstraints;
        FlowLineInfo lineInfo3;
        MutableIntObjectMap placeables;
        List measurables;
        int mainAxisTotalSize2;
        int mainAxisSize;
        int crossAxisSize;
        int crossAxisSpacing;
        List measurables2;
        MutableIntObjectMap placeables2;
        MutableIntList crossAxisSizes;
        int leftOverCrossAxis2;
        long measureConstraints2;
        IntIntPair intIntPair2;
        int leftOverCrossAxis3;
        Measurable measurable;
        IntIntPair m23boximpl;
        Object nextSize;
        Ref.ObjectRef placeableItem2;
        MutableIntList endBreakLineList;
        MutableIntList crossAxisSizes2;
        int mainAxisMax;
        int leftOverCrossAxis4;
        MutableIntList crossAxisSizes3;
        int i;
        int coerceAtLeast;
        FlowLineMeasurePolicy flowLineMeasurePolicy = measurePolicy;
        MutableVector items2 = new MutableVector(new MeasureResult[16], 0);
        int mainAxisMax2 = Constraints.m6255getMaxWidthimpl(constraints);
        int m6257getMinWidthimpl = Constraints.m6257getMinWidthimpl(constraints);
        int m6254getMaxHeightimpl = Constraints.m6254getMaxHeightimpl(constraints);
        MutableIntObjectMap placeables3 = IntObjectMapKt.mutableIntObjectMapOf();
        List measurables3 = new ArrayList();
        int spacing2 = (int) Math.ceil($this$breakDownItems_u2ddi9J0FM.mo375toPx0680j_4(mainAxisSpacingDp));
        int crossAxisSpacing2 = (int) Math.ceil($this$breakDownItems_u2ddi9J0FM.mo375toPx0680j_4(crossAxisSpacingDp));
        long subsetConstraints = OrientationIndependentConstraints.m650constructorimpl(0, mainAxisMax2, 0, m6254getMaxHeightimpl);
        List measurables4 = measurables3;
        m653copyyUG9Ft0 = OrientationIndependentConstraints.m653copyyUG9Ft0(subsetConstraints, (r12 & 1) != 0 ? Constraints.m6257getMinWidthimpl(subsetConstraints) : 0, (r12 & 2) != 0 ? Constraints.m6255getMaxWidthimpl(subsetConstraints) : 0, (r12 & 4) != 0 ? Constraints.m6256getMinHeightimpl(subsetConstraints) : 0, (r12 & 8) != 0 ? Constraints.m6254getMaxHeightimpl(subsetConstraints) : 0);
        long measureConstraints3 = OrientationIndependentConstraints.m665toBoxConstraintsOenEA2s(m653copyyUG9Ft0, measurePolicy.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        Ref.ObjectRef placeableItem3 = new Ref.ObjectRef();
        int lineIndex = 0;
        if (it instanceof ContextualFlowItemIterator) {
            leftOver = mainAxisMax2;
            leftOverCrossAxis = m6254getMaxHeightimpl;
            lineInfo = new FlowLineInfo(0, 0, $this$breakDownItems_u2ddi9J0FM.mo372toDpu2uoSUM(leftOver), $this$breakDownItems_u2ddi9J0FM.mo372toDpu2uoSUM(leftOverCrossAxis), null);
        } else {
            leftOverCrossAxis = m6254getMaxHeightimpl;
            leftOver = mainAxisMax2;
            lineInfo = null;
        }
        boolean $this$breakDownItems_di9J0FM_u24lambda_u2413 = it.hasNext();
        Measurable safeNext = !$this$breakDownItems_di9J0FM_u24lambda_u2413 ? null : safeNext(it, lineInfo);
        if (safeNext == null) {
            lineInfo2 = lineInfo;
            items = items2;
            placeableItem = placeableItem3;
            intIntPair = null;
        } else {
            lineInfo2 = lineInfo;
            items = items2;
            placeableItem = placeableItem3;
            intIntPair = IntIntPair.m23boximpl(m609measureAndCacherqJ1uqs(safeNext, flowLineMeasurePolicy, measureConstraints3, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable placeable) {
                    invoke2(placeable);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Placeable placeable) {
                    placeableItem.element = placeable;
                }
            }));
        }
        IntIntPair intIntPair3 = intIntPair;
        Integer nextMainAxisSize = intIntPair3 != null ? Integer.valueOf(IntIntPair.m30getFirstimpl(intIntPair3.getPackedValue())) : null;
        Integer nextCrossAxisSize = intIntPair3 != null ? Integer.valueOf(IntIntPair.m31getSecondimpl(intIntPair3.getPackedValue())) : null;
        int crossAxisMax = m6254getMaxHeightimpl;
        MutableIntList endBreakLineList2 = new MutableIntList(0, 1, null);
        MutableIntList crossAxisSizes4 = new MutableIntList(0, 1, null);
        FlowLineInfo lineInfo4 = lineInfo2;
        FlowLayoutBuildingBlocks buildingBlocks = new FlowLayoutBuildingBlocks(maxItemsInMainAxis, overflow, constraints, maxLines, spacing2, crossAxisSpacing2, null);
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo = null;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo = buildingBlocks.m606getWrapInfoOpUlnko(it.hasNext(), 0, IntIntPair.m26constructorimpl(leftOver, leftOverCrossAxis), intIntPair3, 0, 0, 0, false, false);
        if (wrapInfo.getIsLastItemInContainer()) {
            wrapEllipsisInfo = buildingBlocks.getWrapEllipsisInfo(wrapInfo, intIntPair3 != null, -1, 0, leftOver, 0);
        }
        int leftOverCrossAxis5 = leftOverCrossAxis;
        int currentLineMainAxisSize = 0;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2 = wrapEllipsisInfo;
        int leftOverCrossAxis6 = 0;
        MutableIntList endBreakLineList3 = endBreakLineList2;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo2 = wrapInfo;
        int currentLineCrossAxisSize = 0;
        int startBreakLineIndex = 0;
        int crossAxisTotalSize = 0;
        int startBreakLineIndex2 = leftOver;
        Measurable measurable2 = safeNext;
        MutableIntList crossAxisSizes5 = crossAxisSizes4;
        int currentLineMainAxisSize2 = m6257getMinWidthimpl;
        Integer nextMainAxisSize2 = nextMainAxisSize;
        while (!wrapInfo2.getIsLastItemInContainer() && measurable2 != null) {
            Intrinsics.checkNotNull(nextMainAxisSize2);
            int itemMainAxisSize = nextMainAxisSize2.intValue();
            Intrinsics.checkNotNull(nextCrossAxisSize);
            int mainAxisMax3 = mainAxisMax2;
            int mainAxisTotalSize3 = currentLineMainAxisSize2;
            int mainAxisTotalSize4 = currentLineMainAxisSize + itemMainAxisSize;
            currentLineCrossAxisSize = Math.max(currentLineCrossAxisSize, nextCrossAxisSize.intValue());
            int itemCrossAxisSize = startBreakLineIndex2 - itemMainAxisSize;
            int currentLineMainAxisSize3 = mainAxisTotalSize4;
            int currentLineMainAxisSize4 = leftOverCrossAxis6 + 1;
            long measureConstraints4 = measureConstraints3;
            overflow.setItemShown$foundation_layout_release(currentLineMainAxisSize4);
            List measurables5 = measurables4;
            measurables5.add(measurable2);
            placeables3.set(leftOverCrossAxis6, placeableItem.element);
            int nextIndexInLine = (leftOverCrossAxis6 + 1) - startBreakLineIndex;
            boolean willFitLine = nextIndexInLine < maxItemsInMainAxis;
            if (lineInfo4 != null) {
                int i2 = willFitLine ? lineIndex : lineIndex + 1;
                int i3 = willFitLine ? nextIndexInLine : 0;
                if (willFitLine) {
                    placeables2 = placeables3;
                    measurables2 = measurables5;
                    i = RangesKt.coerceAtLeast(itemCrossAxisSize - spacing2, 0);
                    crossAxisSizes3 = crossAxisSizes5;
                } else {
                    measurables2 = measurables5;
                    placeables2 = placeables3;
                    crossAxisSizes3 = crossAxisSizes5;
                    i = mainAxisMax3;
                }
                float f = $this$breakDownItems_u2ddi9J0FM.mo372toDpu2uoSUM(i);
                if (willFitLine) {
                    crossAxisSpacing = crossAxisSpacing2;
                    crossAxisSizes = crossAxisSizes3;
                    coerceAtLeast = leftOverCrossAxis5;
                } else {
                    crossAxisSizes = crossAxisSizes3;
                    crossAxisSpacing = crossAxisSpacing2;
                    coerceAtLeast = RangesKt.coerceAtLeast((leftOverCrossAxis5 - currentLineCrossAxisSize) - crossAxisSpacing2, 0);
                }
                lineInfo4.m619update4j6BHR0$foundation_layout_release(i2, i3, f, $this$breakDownItems_u2ddi9J0FM.mo372toDpu2uoSUM(coerceAtLeast));
            } else {
                crossAxisSpacing = crossAxisSpacing2;
                measurables2 = measurables5;
                placeables2 = placeables3;
                crossAxisSizes = crossAxisSizes5;
            }
            boolean $this$breakDownItems_di9J0FM_u24lambda_u2415 = it.hasNext();
            Measurable safeNext2 = !$this$breakDownItems_di9J0FM_u24lambda_u2415 ? null : safeNext(it, lineInfo4);
            placeableItem.element = null;
            if (safeNext2 != null) {
                leftOverCrossAxis2 = leftOverCrossAxis5;
                measureConstraints2 = measureConstraints4;
                intIntPair2 = IntIntPair.m23boximpl(m609measureAndCacherqJ1uqs(safeNext2, flowLineMeasurePolicy, measureConstraints2, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Placeable placeable) {
                        invoke2(placeable);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Placeable placeable) {
                        placeableItem.element = placeable;
                    }
                }));
            } else {
                leftOverCrossAxis2 = leftOverCrossAxis5;
                measureConstraints2 = measureConstraints4;
                intIntPair2 = null;
            }
            Integer nextMainAxisSize3 = intIntPair2 != null ? Integer.valueOf(IntIntPair.m30getFirstimpl(intIntPair2.getPackedValue()) + spacing2) : null;
            nextCrossAxisSize = intIntPair2 != null ? Integer.valueOf(IntIntPair.m31getSecondimpl(intIntPair2.getPackedValue())) : null;
            boolean hasNext = it.hasNext();
            int leftOverCrossAxis7 = leftOverCrossAxis2;
            long m26constructorimpl = IntIntPair.m26constructorimpl(itemCrossAxisSize, leftOverCrossAxis7);
            if (intIntPair2 == null) {
                leftOverCrossAxis3 = leftOverCrossAxis7;
                measurable = safeNext2;
                m23boximpl = null;
            } else {
                Intrinsics.checkNotNull(nextMainAxisSize3);
                leftOverCrossAxis3 = leftOverCrossAxis7;
                int leftOverCrossAxis8 = nextMainAxisSize3.intValue();
                Intrinsics.checkNotNull(nextCrossAxisSize);
                measurable = safeNext2;
                m23boximpl = IntIntPair.m23boximpl(IntIntPair.m26constructorimpl(leftOverCrossAxis8, nextCrossAxisSize.intValue()));
            }
            FlowLayoutBuildingBlocks.WrapInfo wrapInfo3 = buildingBlocks.m606getWrapInfoOpUlnko(hasNext, nextIndexInLine, m26constructorimpl, m23boximpl, lineIndex, crossAxisTotalSize, currentLineCrossAxisSize, false, false);
            if (wrapInfo3.getIsLastItemInLine()) {
                placeableItem2 = placeableItem;
                mainAxisMax = mainAxisMax3;
                int mainAxisTotalSize5 = Math.min(Math.max(mainAxisTotalSize3, currentLineMainAxisSize3), mainAxisMax);
                int crossAxisTotalSize2 = crossAxisTotalSize + currentLineCrossAxisSize;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = buildingBlocks.getWrapEllipsisInfo(wrapInfo3, intIntPair2 != null, lineIndex, crossAxisTotalSize2, itemCrossAxisSize, (leftOverCrossAxis6 + 1) - startBreakLineIndex);
                crossAxisSizes2 = crossAxisSizes;
                crossAxisSizes2.add(currentLineCrossAxisSize);
                leftOverCrossAxis4 = (crossAxisMax - crossAxisTotalSize2) - crossAxisSpacing;
                int startBreakLineIndex3 = leftOverCrossAxis6 + 1;
                int mainAxisTotalSize6 = leftOverCrossAxis6 + 1;
                nextSize = intIntPair2;
                endBreakLineList = endBreakLineList3;
                endBreakLineList.add(mainAxisTotalSize6);
                currentLineCrossAxisSize = 0;
                nextMainAxisSize3 = nextMainAxisSize3 != null ? Integer.valueOf(nextMainAxisSize3.intValue() - spacing2) : null;
                lineIndex++;
                currentLineMainAxisSize3 = 0;
                wrapEllipsisInfo2 = wrapEllipsisInfo3;
                startBreakLineIndex = startBreakLineIndex3;
                currentLineMainAxisSize2 = mainAxisTotalSize5;
                crossAxisTotalSize = crossAxisTotalSize2 + crossAxisSpacing;
                startBreakLineIndex2 = mainAxisMax;
            } else {
                nextSize = intIntPair2;
                placeableItem2 = placeableItem;
                currentLineMainAxisSize2 = mainAxisTotalSize3;
                endBreakLineList = endBreakLineList3;
                crossAxisSizes2 = crossAxisSizes;
                mainAxisMax = mainAxisMax3;
                startBreakLineIndex2 = itemCrossAxisSize;
                leftOverCrossAxis4 = leftOverCrossAxis3;
            }
            leftOverCrossAxis6++;
            endBreakLineList3 = endBreakLineList;
            wrapInfo2 = wrapInfo3;
            crossAxisSizes5 = crossAxisSizes2;
            measureConstraints3 = measureConstraints2;
            mainAxisMax2 = mainAxisMax;
            leftOverCrossAxis5 = leftOverCrossAxis4;
            placeableItem = placeableItem2;
            currentLineMainAxisSize = currentLineMainAxisSize3;
            placeables3 = placeables2;
            measurables4 = measurables2;
            crossAxisSpacing2 = crossAxisSpacing;
            nextMainAxisSize2 = nextMainAxisSize3;
            measurable2 = measurable;
        }
        int crossAxisSpacing3 = crossAxisSpacing2;
        Object measurable3 = measurable2;
        MutableIntObjectMap placeables4 = placeables3;
        Ref.ObjectRef placeableItem4 = placeableItem;
        List measurables6 = measurables4;
        MutableIntList endBreakLineList4 = endBreakLineList3;
        long measureConstraints5 = measureConstraints3;
        int mainAxisMax4 = mainAxisMax2;
        MutableIntList crossAxisSizes6 = crossAxisSizes5;
        if (wrapEllipsisInfo2 != null) {
            FlowLayoutBuildingBlocks.WrapEllipsisInfo it2 = wrapEllipsisInfo2;
            measureConstraints = measureConstraints5;
            measurables = measurables6;
            measurables.add(it2.getEllipsis());
            lineInfo3 = lineInfo4;
            placeables = placeables4;
            placeables.set(measurables.size() - 1, it2.getPlaceable());
            mainAxisTotalSize = currentLineMainAxisSize2;
            int mainAxisTotalSize7 = endBreakLineList4._size;
            int lineIndex2 = mainAxisTotalSize7 - 1;
            if (it2.getPlaceEllipsisOnLastContentLine()) {
                int lastIndex = endBreakLineList4.getSize() - 1;
                int lastLineCrossAxis = crossAxisSizes6.get(lineIndex2);
                spacing = spacing2;
                crossAxisSizes6.set(lineIndex2, Math.max(lastLineCrossAxis, IntIntPair.m31getSecondimpl(it2.getEllipsisSize())));
                endBreakLineList4.set(lastIndex, endBreakLineList4.last() + 1);
            } else {
                spacing = spacing2;
                crossAxisSizes6.add(IntIntPair.m31getSecondimpl(it2.getEllipsisSize()));
                endBreakLineList4.add(endBreakLineList4.last() + 1);
            }
        } else {
            mainAxisTotalSize = currentLineMainAxisSize2;
            spacing = spacing2;
            measureConstraints = measureConstraints5;
            lineInfo3 = lineInfo4;
            placeables = placeables4;
            measurables = measurables6;
        }
        int size = measurables.size();
        Placeable[] placeableArr = new Placeable[size];
        for (int i4 = 0; i4 < size; i4++) {
            placeableArr[i4] = placeables.get(i4);
        }
        long measureConstraints6 = measureConstraints;
        int size2 = endBreakLineList4.getSize();
        int[] crossAxisOffsets = new int[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            crossAxisOffsets[i5] = 0;
        }
        int size3 = endBreakLineList4.getSize();
        int[] crossAxisSizesArray = new int[size3];
        for (int i6 = 0; i6 < size3; i6++) {
            crossAxisSizesArray[i6] = 0;
        }
        MutableIntList this_$iv = endBreakLineList4;
        int[] content$iv = this_$iv.content;
        int mainAxisTotalSize8 = this_$iv._size;
        int crossAxisTotalSize3 = 0;
        int i7 = mainAxisTotalSize;
        int startIndex = 0;
        int startIndex2 = 0;
        int i$iv = i7;
        while (startIndex2 < mainAxisTotalSize8) {
            int endIndex = content$iv[startIndex2];
            int currentLineIndex = startIndex2;
            int crossAxisSize2 = crossAxisSizes6.get(currentLineIndex);
            int i$iv2 = startIndex2;
            int crossAxisSpacing4 = crossAxisSpacing3;
            int mainAxisTotalSize9 = i$iv;
            Object measurable4 = measurable3;
            int i8 = mainAxisTotalSize8;
            int index = leftOverCrossAxis6;
            long measureConstraints7 = measureConstraints6;
            int[] content$iv2 = content$iv;
            MutableIntList crossAxisSizes7 = crossAxisSizes6;
            List measurables7 = measurables;
            MutableIntObjectMap placeables5 = placeables;
            FlowLineInfo lineInfo5 = lineInfo3;
            int crossAxisMax2 = crossAxisMax;
            IntList this_$iv2 = this_$iv;
            int mainAxisMax5 = mainAxisMax4;
            MutableVector items3 = items;
            Ref.ObjectRef placeableItem5 = placeableItem4;
            MeasureResult result = RowColumnMeasurePolicyKt.measure(flowLineMeasurePolicy, i$iv, Constraints.m6256getMinHeightimpl(subsetConstraints), Constraints.m6255getMaxWidthimpl(subsetConstraints), crossAxisSize2, spacing, $this$breakDownItems_u2ddi9J0FM, measurables, placeableArr, startIndex, endIndex, crossAxisOffsets, currentLineIndex);
            if (measurePolicy.isHorizontal()) {
                mainAxisSize = result.getWidth();
                crossAxisSize = result.getHeight();
            } else {
                mainAxisSize = result.getHeight();
                crossAxisSize = result.getWidth();
            }
            crossAxisSizesArray[currentLineIndex] = crossAxisSize;
            crossAxisTotalSize3 += crossAxisSize;
            int mainAxisTotalSize10 = Math.max(mainAxisTotalSize9, mainAxisSize);
            items3.add(result);
            startIndex = endIndex;
            startIndex2 = i$iv2 + 1;
            flowLineMeasurePolicy = measurePolicy;
            i$iv = mainAxisTotalSize10;
            this_$iv = this_$iv2;
            content$iv = content$iv2;
            placeableItem4 = placeableItem5;
            mainAxisTotalSize8 = i8;
            leftOverCrossAxis6 = index;
            measurables = measurables7;
            measureConstraints6 = measureConstraints7;
            measurable3 = measurable4;
            crossAxisSizes6 = crossAxisSizes7;
            placeables = placeables5;
            crossAxisMax = crossAxisMax2;
            lineInfo3 = lineInfo5;
            mainAxisMax4 = mainAxisMax5;
            items = items3;
            crossAxisSpacing3 = crossAxisSpacing4;
        }
        int mainAxisTotalSize11 = i$iv;
        MutableVector items4 = items;
        if (!items4.isEmpty()) {
            mainAxisTotalSize2 = mainAxisTotalSize11;
        } else {
            mainAxisTotalSize2 = 0;
            crossAxisTotalSize3 = 0;
        }
        return m610placeHelperBmaY500($this$breakDownItems_u2ddi9J0FM, constraints, mainAxisTotalSize2, crossAxisTotalSize3, crossAxisSizesArray, items4, measurePolicy, crossAxisOffsets);
    }

    private static final Measurable safeNext(Iterator<? extends Measurable> it, FlowLineInfo info) {
        Measurable next;
        try {
            if (it instanceof ContextualFlowItemIterator) {
                Intrinsics.checkNotNull(info);
                next = ((ContextualFlowItemIterator) it).getNext$foundation_layout_release(info);
            } else {
                next = it.next();
            }
            return next;
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public static final int mainAxisMin(IntrinsicMeasurable $this$mainAxisMin, boolean isHorizontal, int crossAxisSize) {
        if (isHorizontal) {
            return $this$mainAxisMin.minIntrinsicWidth(crossAxisSize);
        }
        return $this$mainAxisMin.minIntrinsicHeight(crossAxisSize);
    }

    public static final int crossAxisMin(IntrinsicMeasurable $this$crossAxisMin, boolean isHorizontal, int mainAxisSize) {
        if (isHorizontal) {
            return $this$crossAxisMin.minIntrinsicHeight(mainAxisSize);
        }
        return $this$crossAxisMin.minIntrinsicWidth(mainAxisSize);
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
        return CROSS_AXIS_ALIGNMENT_TOP;
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
        return CROSS_AXIS_ALIGNMENT_START;
    }

    /* renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m609measureAndCacherqJ1uqs(Measurable $this$measureAndCache_u2drqJ1uqs, FlowLineMeasurePolicy measurePolicy, long constraints, Function1<? super Placeable, Unit> function1) {
        FlowLayoutData flowLayoutData;
        if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData($this$measureAndCache_u2drqJ1uqs)) == 0.0f) {
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData($this$measureAndCache_u2drqJ1uqs);
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                Placeable placeable = $this$measureAndCache_u2drqJ1uqs.mo5178measureBRTryo0(constraints);
                function1.invoke(placeable);
                int mainAxis = measurePolicy.mainAxisSize(placeable);
                int crossAxis = measurePolicy.crossAxisSize(placeable);
                return IntIntPair.m26constructorimpl(mainAxis, crossAxis);
            }
        }
        int mainAxis2 = mainAxisMin($this$measureAndCache_u2drqJ1uqs, measurePolicy.isHorizontal(), Integer.MAX_VALUE);
        int crossAxis2 = crossAxisMin($this$measureAndCache_u2drqJ1uqs, measurePolicy.isHorizontal(), mainAxis2);
        return IntIntPair.m26constructorimpl(mainAxis2, crossAxis2);
    }

    /* renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final MeasureResult m610placeHelperBmaY500(MeasureScope $this$placeHelper_u2dBmaY500, long constraints, int mainAxisTotalSize, int crossAxisTotalSize, int[] crossAxisSizes, final MutableVector<MeasureResult> mutableVector, FlowLineMeasurePolicy measureHelper, int[] outPosition) {
        int totalCrossAxisSize;
        int layoutWidth;
        int layoutHeight;
        boolean isHorizontal = measureHelper.isHorizontal();
        Arrangement.Vertical verticalArrangement = measureHelper.getVerticalArrangement();
        Arrangement.Horizontal horizontalArrangement = measureHelper.getHorizontalArrangement();
        if (isHorizontal) {
            if (verticalArrangement == null) {
                throw new IllegalArgumentException("null verticalArrangement".toString());
            }
            int totalCrossAxisSpacing = $this$placeHelper_u2dBmaY500.mo369roundToPx0680j_4(verticalArrangement.getSpacing()) * (mutableVector.getSize() - 1);
            int totalCrossAxisSize2 = RangesKt.coerceIn(crossAxisTotalSize + totalCrossAxisSpacing, Constraints.m6256getMinHeightimpl(constraints), Constraints.m6254getMaxHeightimpl(constraints));
            verticalArrangement.arrange($this$placeHelper_u2dBmaY500, totalCrossAxisSize2, crossAxisSizes, outPosition);
            totalCrossAxisSize = totalCrossAxisSize2;
        } else {
            if (horizontalArrangement == null) {
                throw new IllegalArgumentException("null horizontalArrangement".toString());
            }
            int totalCrossAxisSpacing2 = $this$placeHelper_u2dBmaY500.mo369roundToPx0680j_4(horizontalArrangement.getSpacing()) * (mutableVector.getSize() - 1);
            totalCrossAxisSize = RangesKt.coerceIn(crossAxisTotalSize + totalCrossAxisSpacing2, Constraints.m6256getMinHeightimpl(constraints), Constraints.m6254getMaxHeightimpl(constraints));
            horizontalArrangement.arrange($this$placeHelper_u2dBmaY500, totalCrossAxisSize, crossAxisSizes, $this$placeHelper_u2dBmaY500.getLayoutDirection(), outPosition);
        }
        int finalMainAxisTotalSize = RangesKt.coerceIn(mainAxisTotalSize, Constraints.m6257getMinWidthimpl(constraints), Constraints.m6255getMaxWidthimpl(constraints));
        if (isHorizontal) {
            int layoutHeight2 = totalCrossAxisSize;
            layoutWidth = finalMainAxisTotalSize;
            layoutHeight = layoutHeight2;
        } else {
            int layoutWidth2 = totalCrossAxisSize;
            layoutWidth = layoutWidth2;
            layoutHeight = finalMainAxisTotalSize;
        }
        return MeasureScope.layout$default($this$placeHelper_u2dBmaY500, layoutWidth, layoutHeight, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$placeHelper$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                MutableVector this_$iv = mutableVector;
                int size$iv = this_$iv.getSize();
                if (size$iv <= 0) {
                    return;
                }
                int i$iv = 0;
                Object[] content$iv = this_$iv.getContent();
                do {
                    MeasureResult measureResult = (MeasureResult) content$iv[i$iv];
                    measureResult.placeChildren();
                    i$iv++;
                } while (i$iv < size$iv);
            }
        }, 4, null);
    }
}
