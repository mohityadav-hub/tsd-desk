package com.mohit.officemsgsorter.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$18 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $newLinkedChatInput$delegate;
    final /* synthetic */ MutableState<Boolean> $showAddLinkedChatDialog$delegate;

    TsdDeskScreenKt$TsdDeskScreen$18(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$newLinkedChatInput$delegate = mutableState;
        this.$showAddLinkedChatDialog$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1298@59342L115,1298@59321L192:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1575907468, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous> (TsdDeskScreen.kt:1298)");
        }
        $composer.startReplaceGroup(265707722);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<String> mutableState = this.$newLinkedChatInput$delegate;
        final MutableState<Boolean> mutableState2 = this.$showAddLinkedChatDialog$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$18$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$18.invoke$lambda$1$lambda$0(MutableState.this, mutableState2);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6741getLambda3$app_debug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $newLinkedChatInput$delegate, MutableState $showAddLinkedChatDialog$delegate) {
        $newLinkedChatInput$delegate.setValue("");
        TsdDeskScreenKt.TsdDeskScreen$lambda$79($showAddLinkedChatDialog$delegate, false);
        return Unit.INSTANCE;
    }
}
