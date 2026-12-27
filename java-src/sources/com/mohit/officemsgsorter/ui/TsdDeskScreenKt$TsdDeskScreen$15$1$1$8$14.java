package com.mohit.officemsgsorter.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.ui.theme.TsdThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$14 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ LazyListState $activeListState;
    final /* synthetic */ CoroutineScope $scope;

    TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$14(CoroutineScope coroutineScope, LazyListState lazyListState) {
        this.$scope = coroutineScope;
        this.$activeListState = lazyListState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        long m3840copywmQWz5c;
        Object value$iv;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C1175@53241L309,1168@52853L1703:TsdDeskScreen.kt#k4xko4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1565677526, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TsdDeskScreen.kt:1168)");
        }
        RoundedCornerShape m966RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(24));
        long opsNavyDeep = TsdThemeKt.getOpsNavyDeep();
        float m6302constructorimpl = Dp.m6302constructorimpl(6);
        float m6302constructorimpl2 = Dp.m6302constructorimpl(1);
        m3840copywmQWz5c = Color.m3840copywmQWz5c(r16, (r12 & 1) != 0 ? Color.m3844getAlphaimpl(r16) : 0.8f, (r12 & 2) != 0 ? Color.m3848getRedimpl(r16) : 0.0f, (r12 & 4) != 0 ? Color.m3847getGreenimpl(r16) : 0.0f, (r12 & 8) != 0 ? Color.m3845getBlueimpl(TsdThemeKt.getVbSaffron()) : 0.0f);
        BorderStroke m265BorderStrokecXLIe8U = BorderStrokeKt.m265BorderStrokecXLIe8U(m6302constructorimpl2, m3840copywmQWz5c);
        Modifier clip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(24)));
        $composer.startReplaceGroup(-139387416);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$activeListState);
        final CoroutineScope coroutineScope = this.$scope;
        final LazyListState lazyListState = this.$activeListState;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$14$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$14.invoke$lambda$1$lambda$0(CoroutineScope.this, lazyListState);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        SurfaceKt.m2225SurfaceT9BRK9s(ClickableKt.m271clickableXHw0xAI$default(clip, false, null, null, (Function0) value$iv, 7, null), m966RoundedCornerShape0680j_4, opsNavyDeep, 0L, 0.0f, m6302constructorimpl, m265BorderStrokecXLIe8U, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6719getLambda1$app_debug(), $composer, 12779520, 24);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, LazyListState $activeListState) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$14$1$1$1($activeListState, null), 3, null);
        return Unit.INSTANCE;
    }
}
