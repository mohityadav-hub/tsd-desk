package com.mohit.officemsgsorter.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$RemarkEditDialog$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $input$delegate;
    final /* synthetic */ Function1<String, Unit> $onSave;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$RemarkEditDialog$1(Function1<? super String, Unit> function1, MutableState<String> mutableState) {
        this.$onSave = function1;
        this.$input$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onSave, MutableState $input$delegate) {
        String RemarkEditDialog$lambda$407;
        RemarkEditDialog$lambda$407 = TsdDeskScreenKt.RemarkEditDialog$lambda$407($input$delegate);
        $onSave.invoke(RemarkEditDialog$lambda$407);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C4416@196491L17,4416@196474L52:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1357808941, $changed, -1, "com.mohit.officemsgsorter.ui.RemarkEditDialog.<anonymous> (TsdDeskScreen.kt:4416)");
        }
        $composer.startReplaceGroup(-2056514892);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$onSave) | $composer.changed(this.$input$delegate);
        final Function1<String, Unit> function1 = this.$onSave;
        final MutableState<String> mutableState = this.$input$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$RemarkEditDialog$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$RemarkEditDialog$1.invoke$lambda$1$lambda$0(Function1.this, mutableState);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.Button((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6765getLambda51$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
