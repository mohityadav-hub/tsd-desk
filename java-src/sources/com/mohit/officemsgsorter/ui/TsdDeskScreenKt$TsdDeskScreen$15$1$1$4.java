package com.mohit.officemsgsorter.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$15$1$1$4 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $pendingOnly$delegate;
    final /* synthetic */ MutableState<Boolean> $pinnedOnly$delegate;
    final /* synthetic */ MutableState<String> $searchQuery$delegate;

    TsdDeskScreenKt$TsdDeskScreen$15$1$1$4(MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        this.$searchQuery$delegate = mutableState;
        this.$pendingOnly$delegate = mutableState2;
        this.$pinnedOnly$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        String TsdDeskScreen$lambda$18;
        Object value$iv;
        boolean TsdDeskScreen$lambda$36;
        Object value$iv2;
        boolean TsdDeskScreen$lambda$33;
        Object value$iv3;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C935@39896L20,937@40003L30,939@40117L28,933@39790L373:TsdDeskScreen.kt#k4xko4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-752877532, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TsdDeskScreen.kt:933)");
        }
        TsdDeskScreen$lambda$18 = TsdDeskScreenKt.TsdDeskScreen$lambda$18(this.$searchQuery$delegate);
        $composer.startReplaceGroup(1470043304);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<String> mutableState = this.$searchQuery$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$15$1$1$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$15$1$1$4.invoke$lambda$1$lambda$0(MutableState.this, (String) obj);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        Function1 function1 = (Function1) value$iv;
        $composer.endReplaceGroup();
        TsdDeskScreen$lambda$36 = TsdDeskScreenKt.TsdDeskScreen$lambda$36(this.$pendingOnly$delegate);
        $composer.startReplaceGroup(1470046738);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState2 = this.$pendingOnly$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$15$1$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$3$lambda$2;
                    invoke$lambda$3$lambda$2 = TsdDeskScreenKt$TsdDeskScreen$15$1$1$4.invoke$lambda$3$lambda$2(MutableState.this);
                    return invoke$lambda$3$lambda$2;
                }
            };
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        Function0 function0 = (Function0) value$iv2;
        $composer.endReplaceGroup();
        TsdDeskScreen$lambda$33 = TsdDeskScreenKt.TsdDeskScreen$lambda$33(this.$pinnedOnly$delegate);
        $composer.startReplaceGroup(1470050384);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState3 = this.$pinnedOnly$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$15$1$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$5$lambda$4;
                    invoke$lambda$5$lambda$4 = TsdDeskScreenKt$TsdDeskScreen$15$1$1$4.invoke$lambda$5$lambda$4(MutableState.this);
                    return invoke$lambda$5$lambda$4;
                }
            };
            $composer.updateRememberedValue(value$iv3);
        } else {
            value$iv3 = it$iv3;
        }
        $composer.endReplaceGroup();
        TsdDeskScreenKt.SearchAndFilterStrip(TsdDeskScreen$lambda$18, function1, TsdDeskScreen$lambda$36, function0, TsdDeskScreen$lambda$33, (Function0) value$iv3, $composer, 199728);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $searchQuery$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $pendingOnly$delegate) {
        boolean TsdDeskScreen$lambda$36;
        TsdDeskScreen$lambda$36 = TsdDeskScreenKt.TsdDeskScreen$lambda$36($pendingOnly$delegate);
        TsdDeskScreenKt.TsdDeskScreen$lambda$37($pendingOnly$delegate, !TsdDeskScreen$lambda$36);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState $pinnedOnly$delegate) {
        boolean TsdDeskScreen$lambda$33;
        TsdDeskScreen$lambda$33 = TsdDeskScreenKt.TsdDeskScreen$lambda$33($pinnedOnly$delegate);
        TsdDeskScreenKt.TsdDeskScreen$lambda$34($pinnedOnly$delegate, !TsdDeskScreen$lambda$33);
        return Unit.INSTANCE;
    }
}
