package com.mohit.officemsgsorter.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerState;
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
final class TsdDeskScreenKt$TsdDeskScreen$52 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ DatePickerState $datePickerState;
    final /* synthetic */ MutableState<String> $manualDateKey$delegate;
    final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;

    TsdDeskScreenKt$TsdDeskScreen$52(DatePickerState datePickerState, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$datePickerState = datePickerState;
        this.$manualDateKey$delegate = mutableState;
        this.$showDatePicker$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1606@73486L228,1606@73465L305:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1906424120, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous> (TsdDeskScreen.kt:1606)");
        }
        $composer.startReplaceGroup(266160443);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$datePickerState);
        final DatePickerState datePickerState = this.$datePickerState;
        final MutableState<String> mutableState = this.$manualDateKey$delegate;
        final MutableState<Boolean> mutableState2 = this.$showDatePicker$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$52$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$2$lambda$1;
                    invoke$lambda$2$lambda$1 = TsdDeskScreenKt$TsdDeskScreen$52.invoke$lambda$2$lambda$1(DatePickerState.this, mutableState, mutableState2);
                    return invoke$lambda$2$lambda$1;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6723getLambda13$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(DatePickerState $datePickerState, MutableState $manualDateKey$delegate, MutableState $showDatePicker$delegate) {
        String utcMillisToDayKey;
        Long selectedDateMillis = $datePickerState.getSelectedDateMillis();
        if (selectedDateMillis != null) {
            long utcMillis = selectedDateMillis.longValue();
            utcMillisToDayKey = TsdDeskScreenKt.utcMillisToDayKey(utcMillis);
            $manualDateKey$delegate.setValue(utcMillisToDayKey);
        }
        TsdDeskScreenKt.TsdDeskScreen$lambda$31($showDatePicker$delegate, false);
        return Unit.INSTANCE;
    }
}
