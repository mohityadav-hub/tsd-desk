package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$53 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $manualDateKey$delegate;
    final /* synthetic */ MutableState<Boolean> $showDatePicker$delegate;

    TsdDeskScreenKt$TsdDeskScreen$53(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$manualDateKey$delegate = mutableState;
        this.$showDatePicker$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.runtime.Composer r42, int r43) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$53.invoke(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $manualDateKey$delegate, MutableState $showDatePicker$delegate) {
        $manualDateKey$delegate.setValue("ALL_DATES");
        TsdDeskScreenKt.TsdDeskScreen$lambda$31($showDatePicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $showDatePicker$delegate) {
        TsdDeskScreenKt.TsdDeskScreen$lambda$31($showDatePicker$delegate, false);
        return Unit.INSTANCE;
    }
}
