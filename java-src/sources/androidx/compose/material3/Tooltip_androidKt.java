package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.RichTooltipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: Tooltip.android.kt */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ao\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0093\u0001\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010¢\u0006\u0002\b\u00112\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\u001c\u001a\u00020\u001d*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010&H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"PlainTooltip", "", "Landroidx/compose/material3/TooltipScope;", "modifier", "Landroidx/compose/ui/Modifier;", "caretSize", "Landroidx/compose/ui/unit/DpSize;", "shape", "Landroidx/compose/ui/graphics/Shape;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "containerColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "PlainTooltip-7QI4Sbk", "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "RichTooltip", "title", "action", "colors", "Landroidx/compose/material3/RichTooltipColors;", "text", "RichTooltip-yDvdmqw", "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "drawCaretWithPath", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "caretType", "Landroidx/compose/material3/CaretType;", "density", "Landroidx/compose/ui/unit/Density;", "configuration", "Landroid/content/res/Configuration;", "anchorLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "drawCaretWithPath-JKu-mZY", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class Tooltip_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:105:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c8  */
    /* renamed from: PlainTooltip-7QI4Sbk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2526PlainTooltip7QI4Sbk(final androidx.compose.material3.TooltipScope r32, androidx.compose.ui.Modifier r33, long r34, androidx.compose.ui.graphics.Shape r36, long r37, long r39, float r41, float r42, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.Composer r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.Tooltip_androidKt.m2526PlainTooltip7QI4Sbk(androidx.compose.material3.TooltipScope, androidx.compose.ui.Modifier, long, androidx.compose.ui.graphics.Shape, long, long, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: RichTooltip-yDvdmqw, reason: not valid java name */
    public static final void m2527RichTooltipyDvdmqw(final TooltipScope $this$RichTooltip_u2dyDvdmqw, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, long caretSize, Shape shape, RichTooltipColors colors, float tonalElevation, float shadowElevation, final Function2<? super Composer, ? super Integer, Unit> function23, Composer $composer, final int $changed, final int i) {
        Function2 function24;
        long j;
        Shape shape2;
        Modifier.Companion modifier2;
        Function2 title;
        Function2 action;
        long caretSize2;
        final RichTooltipColors colors2;
        float tonalElevation2;
        float shadowElevation2;
        float shadowElevation3;
        Function2 action2;
        float tonalElevation3;
        Function2 title2;
        final long elevatedColor;
        Shape shape3;
        Modifier drawCaretModifier;
        Modifier modifier3;
        Shape shape4;
        float shadowElevation4;
        float tonalElevation4;
        Function2 title3;
        long caretSize3;
        Function2 action3;
        RichTooltipColors colors3;
        Object value$iv;
        int i2;
        int i3;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(1867454921);
        ComposerKt.sourceInformation($composer2, "C(RichTooltip)P(3,7!1,1:c#ui.unit.DpSize,5!1,8:c#ui.unit.Dp,4:c#ui.unit.Dp)255@9959L25,257@10034L19,*148@5873L7,150@5944L11,150@5956L61,178@6991L1595,167@6622L1964:Tooltip.android.kt#uh7d8r");
        int $dirty = $changed;
        if ((Integer.MIN_VALUE & i) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed($this$RichTooltip_u2dyDvdmqw) : $composer2.changedInstance($this$RichTooltip_u2dyDvdmqw) ? 4 : 2;
        }
        int i5 = i & 1;
        if (i5 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        int i6 = i & 2;
        if (i6 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int i7 = i & 4;
        if (i7 != 0) {
            $dirty |= 3072;
            function24 = function22;
        } else if (($changed & 3072) == 0) {
            function24 = function22;
            $dirty |= $composer2.changedInstance(function24) ? 2048 : 1024;
        } else {
            function24 = function22;
        }
        if (($changed & 24576) == 0) {
            if ((i & 8) == 0) {
                j = caretSize;
                if ($composer2.changed(j)) {
                    i4 = 16384;
                    $dirty |= i4;
                }
            } else {
                j = caretSize;
            }
            i4 = 8192;
            $dirty |= i4;
        } else {
            j = caretSize;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 16) == 0) {
                shape2 = shape;
                if ($composer2.changed(shape2)) {
                    i3 = 131072;
                    $dirty |= i3;
                }
            } else {
                shape2 = shape;
            }
            i3 = 65536;
            $dirty |= i3;
        } else {
            shape2 = shape;
        }
        if (($changed & 1572864) == 0) {
            if ((i & 32) == 0 && $composer2.changed(colors)) {
                i2 = 1048576;
                $dirty |= i2;
            }
            i2 = 524288;
            $dirty |= i2;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changed(tonalElevation) ? 8388608 : 4194304;
        }
        int i9 = i & 128;
        if (i9 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changed(shadowElevation) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((i & 256) != 0) {
            $dirty |= 805306368;
        } else if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function23) ? 536870912 : 268435456;
        }
        if ((306783379 & $dirty) == 306783378 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier;
            title3 = function2;
            colors3 = colors;
            tonalElevation4 = tonalElevation;
            shadowElevation4 = shadowElevation;
            action3 = function24;
            shape4 = shape2;
            caretSize3 = j;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier2 = i5 != 0 ? Modifier.INSTANCE : modifier;
                title = i6 != 0 ? null : function2;
                action = i7 != 0 ? null : function24;
                if ((i & 8) != 0) {
                    caretSize2 = DpSize.INSTANCE.m6409getUnspecifiedMYxV2XQ();
                    $dirty &= -57345;
                } else {
                    caretSize2 = j;
                }
                if ((i & 16) != 0) {
                    shape2 = TooltipDefaults.INSTANCE.getRichTooltipContainerShape($composer2, 6);
                    $dirty &= -458753;
                }
                if ((i & 32) != 0) {
                    colors2 = TooltipDefaults.INSTANCE.richTooltipColors($composer2, 6);
                    $dirty &= -3670017;
                } else {
                    colors2 = colors;
                }
                tonalElevation2 = i8 != 0 ? ElevationTokens.INSTANCE.m2855getLevel0D9Ej5fM() : tonalElevation;
                shadowElevation2 = i9 != 0 ? RichTooltipTokens.INSTANCE.m3153getContainerElevationD9Ej5fM() : shadowElevation;
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -57345;
                }
                if ((i & 16) != 0) {
                    $dirty &= -458753;
                }
                if ((i & 32) != 0) {
                    modifier2 = modifier;
                    title = function2;
                    $dirty = (-3670017) & $dirty;
                    action = function24;
                    caretSize2 = j;
                    colors2 = colors;
                    tonalElevation2 = tonalElevation;
                    shadowElevation2 = shadowElevation;
                } else {
                    modifier2 = modifier;
                    title = function2;
                    shadowElevation2 = shadowElevation;
                    action = function24;
                    caretSize2 = j;
                    colors2 = colors;
                    tonalElevation2 = tonalElevation;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867454921, $dirty, -1, "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)");
            }
            ProvidableCompositionLocal<Dp> localAbsoluteTonalElevation = SurfaceKt.getLocalAbsoluteTonalElevation();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object consume = $composer2.consume(localAbsoluteTonalElevation);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            float arg0$iv = ((Dp) consume).m6316unboximpl();
            long elevatedColor2 = ColorSchemeKt.m1609applyTonalElevationRFCenO8(MaterialTheme.INSTANCE.getColorScheme($composer2, 6), colors2.getContainerColor(), Dp.m6302constructorimpl(arg0$iv + tonalElevation2), $composer2, 0);
            $composer2.startReplaceGroup(1472746423);
            ComposerKt.sourceInformation($composer2, "153@6122L7,154@6181L7,155@6220L341");
            long $this$isSpecified$iv = caretSize2;
            if ($this$isSpecified$iv != InlineClassHelperKt.UnspecifiedPackedFloats) {
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object consume2 = $composer2.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final Density density = (Density) consume2;
                ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                shadowElevation3 = shadowElevation2;
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object consume3 = $composer2.consume(localConfiguration);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final Configuration configuration = (Configuration) consume3;
                Modifier.Companion companion = Modifier.INSTANCE;
                tonalElevation3 = tonalElevation2;
                ComposerKt.sourceInformationMarkerStart($composer2, 1472751513, "CC(remember):Tooltip.android.kt#9igjgp");
                Function2 title4 = title;
                action2 = action;
                elevatedColor = elevatedColor2;
                title2 = title4;
                shape3 = shape2;
                boolean invalid$iv = (((($dirty & 57344) ^ 24576) > 16384 && $composer2.changed(caretSize2)) || ($dirty & 24576) == 16384) | $composer2.changed(density) | $composer2.changedInstance(configuration) | $composer2.changed(elevatedColor);
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv && it$iv != Composer.INSTANCE.getEmpty()) {
                    value$iv = it$iv;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    drawCaretModifier = $this$RichTooltip_u2dyDvdmqw.drawCaret(companion, (Function2) value$iv).then(modifier2);
                }
                final long j2 = caretSize2;
                value$iv = (Function2) new Function2<CacheDrawScope, LayoutCoordinates, DrawResult>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final DrawResult invoke(CacheDrawScope $this$drawCaret, LayoutCoordinates anchorLayoutCoordinates) {
                        DrawResult m2529drawCaretWithPathJKumZY;
                        m2529drawCaretWithPathJKumZY = Tooltip_androidKt.m2529drawCaretWithPathJKumZY($this$drawCaret, CaretType.Rich, Density.this, configuration, elevatedColor, j2, anchorLayoutCoordinates);
                        return m2529drawCaretWithPathJKumZY;
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                drawCaretModifier = $this$RichTooltip_u2dyDvdmqw.drawCaret(companion, (Function2) value$iv).then(modifier2);
            } else {
                shadowElevation3 = shadowElevation2;
                action2 = action;
                tonalElevation3 = tonalElevation2;
                title2 = title;
                elevatedColor = elevatedColor2;
                shape3 = shape2;
                drawCaretModifier = modifier2;
            }
            $composer2.endReplaceGroup();
            final Function2 title5 = title2;
            final Function2 action4 = action2;
            modifier3 = modifier2;
            SurfaceKt.m2225SurfaceT9BRK9s(SizeKt.m732sizeInqDBjuR0$default(drawCaretModifier, TooltipKt.getTooltipMinWidth(), TooltipKt.getTooltipMinHeight(), TooltipKt.getRichTooltipMaxWidth(), 0.0f, 8, null), shape3, colors2.getContainerColor(), 0L, tonalElevation3, shadowElevation3, null, ComposableLambdaKt.rememberComposableLambda(317290958, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x018c  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0306  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x030c  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0369  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0375  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x0462  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x05e7  */
                /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0466  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x037b  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x030f  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x0309  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x019a  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(androidx.compose.runtime.Composer r69, int r70) {
                    /*
                        Method dump skipped, instructions count: 1515
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.Tooltip_androidKt$RichTooltip$1.invoke(androidx.compose.runtime.Composer, int):void");
                }
            }, $composer2, 54), $composer2, (($dirty >> 12) & 112) | 12582912 | (($dirty >> 9) & 57344) | (($dirty >> 9) & 458752), 72);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            shape4 = shape3;
            shadowElevation4 = shadowElevation3;
            tonalElevation4 = tonalElevation3;
            title3 = title5;
            caretSize3 = caretSize2;
            action3 = action4;
            colors3 = colors2;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final Function2 function25 = title3;
            final Function2 function26 = action3;
            final long j3 = caretSize3;
            final Shape shape5 = shape4;
            final RichTooltipColors richTooltipColors = colors3;
            final float f = tonalElevation4;
            final float f2 = shadowElevation4;
            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i10) {
                    Tooltip_androidKt.m2527RichTooltipyDvdmqw(TooltipScope.this, modifier4, function25, function26, j3, shape5, richTooltipColors, f, f2, function23, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drawCaretWithPath-JKu-mZY, reason: not valid java name */
    public static final DrawResult m2529drawCaretWithPathJKumZY(CacheDrawScope $this$drawCaretWithPath_u2dJKu_u2dmZY, CaretType caretType, Density density, Configuration configuration, final long containerColor, long caretSize, final LayoutCoordinates anchorLayoutCoordinates) {
        float f;
        float anchorMidFromRightScreenEdge;
        long position;
        final Path path = AndroidPath_androidKt.Path();
        if (anchorLayoutCoordinates != null) {
            int caretHeightPx = density.mo369roundToPx0680j_4(DpSize.m6398getHeightD9Ej5fM(caretSize));
            int caretWidthPx = density.mo369roundToPx0680j_4(DpSize.m6400getWidthD9Ej5fM(caretSize));
            int $this$dp$iv = configuration.screenWidthDp;
            int screenWidthPx = density.mo369roundToPx0680j_4(Dp.m6302constructorimpl($this$dp$iv));
            int tooltipAnchorSpacing = density.mo369roundToPx0680j_4(TooltipKt.getSpacingBetweenTooltipAndAnchor());
            Rect anchorBounds = LayoutCoordinatesKt.boundsInWindow(anchorLayoutCoordinates);
            float anchorLeft = anchorBounds.getLeft();
            float anchorRight = anchorBounds.getRight();
            float anchorTop = anchorBounds.getTop();
            float f2 = 2;
            float anchorMid = (anchorRight + anchorLeft) / f2;
            float anchorWidth = anchorRight - anchorLeft;
            float tooltipWidth = Size.m3670getWidthimpl($this$drawCaretWithPath_u2dJKu_u2dmZY.m3491getSizeNHjbRc());
            float tooltipHeight = Size.m3667getHeightimpl($this$drawCaretWithPath_u2dJKu_u2dmZY.m3491getSizeNHjbRc());
            boolean isCaretTop = (anchorTop - tooltipHeight) - ((float) tooltipAnchorSpacing) < 0.0f;
            if (isCaretTop) {
                f = 0.0f;
            } else {
                f = tooltipHeight;
            }
            float caretY = f;
            if (caretType != CaretType.Plain) {
                anchorMidFromRightScreenEdge = caretY;
                long preferredPosition = OffsetKt.Offset(anchorMid - anchorLeft, anchorMidFromRightScreenEdge);
                if (anchorLeft + tooltipWidth > screenWidthPx) {
                    preferredPosition = OffsetKt.Offset(anchorMid - (anchorRight - tooltipWidth), anchorMidFromRightScreenEdge);
                    if (anchorRight - tooltipWidth < 0.0f) {
                        if ((anchorLeft - (tooltipWidth / f2)) + (anchorWidth / f2) <= 0.0f) {
                            preferredPosition = OffsetKt.Offset(anchorMid, anchorMidFromRightScreenEdge);
                        } else if (((tooltipWidth / f2) + anchorRight) - (anchorWidth / f2) >= screenWidthPx) {
                            float caretX = tooltipWidth - (screenWidthPx - anchorMid);
                            preferredPosition = OffsetKt.Offset(caretX, anchorMidFromRightScreenEdge);
                        } else {
                            preferredPosition = OffsetKt.Offset(tooltipWidth / f2, anchorMidFromRightScreenEdge);
                        }
                    }
                }
                position = preferredPosition;
            } else if ((tooltipWidth / f2) + anchorMid > screenWidthPx) {
                float caretX2 = tooltipWidth - (screenWidthPx - anchorMid);
                position = OffsetKt.Offset(caretX2, caretY);
                anchorMidFromRightScreenEdge = caretY;
            } else {
                anchorMidFromRightScreenEdge = caretY;
                float tooltipLeft = anchorLeft - ((Size.m3670getWidthimpl($this$drawCaretWithPath_u2dJKu_u2dmZY.m3491getSizeNHjbRc()) / f2) - (anchorWidth / f2));
                float caretX3 = anchorMid - Math.max(tooltipLeft, 0.0f);
                position = OffsetKt.Offset(caretX3, anchorMidFromRightScreenEdge);
            }
            if (isCaretTop) {
                path.moveTo(Offset.m3601getXimpl(position), Offset.m3602getYimpl(position));
                path.lineTo(Offset.m3601getXimpl(position) + (caretWidthPx / 2), Offset.m3602getYimpl(position));
                path.lineTo(Offset.m3601getXimpl(position), Offset.m3602getYimpl(position) - caretHeightPx);
                path.lineTo(Offset.m3601getXimpl(position) - (caretWidthPx / 2), Offset.m3602getYimpl(position));
                path.close();
            } else {
                path.moveTo(Offset.m3601getXimpl(position), Offset.m3602getYimpl(position));
                path.lineTo(Offset.m3601getXimpl(position) + (caretWidthPx / 2), Offset.m3602getYimpl(position));
                path.lineTo(Offset.m3601getXimpl(position), Offset.m3602getYimpl(position) + caretHeightPx);
                path.lineTo(Offset.m3601getXimpl(position) - (caretWidthPx / 2), Offset.m3602getYimpl(position));
                path.close();
            }
        }
        return $this$drawCaretWithPath_u2dJKu_u2dmZY.onDrawWithContent(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContentDrawScope $this$onDrawWithContent) {
                if (LayoutCoordinates.this != null) {
                    $this$onDrawWithContent.drawContent();
                    DrawScope.m4388drawPathLG529CI$default($this$onDrawWithContent, path, containerColor, 0.0f, null, null, 0, 60, null);
                }
            }
        });
    }
}
