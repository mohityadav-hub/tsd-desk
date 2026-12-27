package com.mohit.officemsgsorter.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$20$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<SavedMessageEntity> $pendingDelete$delegate;

    TsdDeskScreenKt$TsdDeskScreen$20$3(MutableState<SavedMessageEntity> mutableState) {
        this.$pendingDelete$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $pendingDelete$delegate) {
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1336@60785L24,1336@60764L65:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-174393183, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous>.<anonymous> (TsdDeskScreen.kt:1336)");
        }
        $composer.startReplaceGroup(-1944048562);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<SavedMessageEntity> mutableState = this.$pendingDelete$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$20$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$20$3.invoke$lambda$1$lambda$0(MutableState.this);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6771getLambda8$app_debug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
