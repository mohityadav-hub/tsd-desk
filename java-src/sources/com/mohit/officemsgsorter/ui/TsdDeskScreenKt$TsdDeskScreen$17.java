package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$17 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<String> $newLinkedChatInput$delegate;
    final /* synthetic */ MutableState<Boolean> $showAddLinkedChatDialog$delegate;

    TsdDeskScreenKt$TsdDeskScreen$17(Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
        this.$context = context;
        this.$newLinkedChatInput$delegate = mutableState;
        this.$groupKeyword$delegate = mutableState2;
        this.$showAddLinkedChatDialog$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        String TsdDeskScreen$lambda$81;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1288@58998L185,1286@58887L372:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1195297206, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous> (TsdDeskScreen.kt:1286)");
            }
            TsdDeskScreen$lambda$81 = TsdDeskScreenKt.TsdDeskScreen$lambda$81(this.$newLinkedChatInput$delegate);
            boolean z = StringsKt.trim((CharSequence) TsdDeskScreen$lambda$81).toString().length() >= 2;
            $composer.startReplaceGroup(265696784);
            ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final MutableState<String> mutableState = this.$newLinkedChatInput$delegate;
            final Context context = this.$context;
            final MutableState<String> mutableState2 = this.$groupKeyword$delegate;
            final MutableState<Boolean> mutableState3 = this.$showAddLinkedChatDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$17$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invoke$lambda$1$lambda$0;
                        invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$17.invoke$lambda$1$lambda$0(MutableState.this, context, mutableState2, mutableState3);
                        return invoke$lambda$1$lambda$0;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, z, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6730getLambda2$app_debug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $newLinkedChatInput$delegate, Context $context, MutableState $groupKeyword$delegate, MutableState $showAddLinkedChatDialog$delegate) {
        String TsdDeskScreen$lambda$81;
        TsdDeskScreen$lambda$81 = TsdDeskScreenKt.TsdDeskScreen$lambda$81($newLinkedChatInput$delegate);
        TsdDeskScreenKt.TsdDeskScreen$addLinkedChat($context, $groupKeyword$delegate, TsdDeskScreen$lambda$81);
        $newLinkedChatInput$delegate.setValue("");
        TsdDeskScreenKt.TsdDeskScreen$lambda$79($showAddLinkedChatDialog$delegate, false);
        return Unit.INSTANCE;
    }
}
