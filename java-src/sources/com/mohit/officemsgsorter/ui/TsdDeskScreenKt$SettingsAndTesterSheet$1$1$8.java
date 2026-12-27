package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$SettingsAndTesterSheet$1$1$8 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $confirmClearAll$delegate;
    final /* synthetic */ Function0<Unit> $onBackupJson;
    final /* synthetic */ Function0<Unit> $onClearOlderThan7Days;
    final /* synthetic */ Function0<Unit> $onRestoreJson;
    final /* synthetic */ Function0<Unit> $onResyncAndClean;
    final /* synthetic */ Function0<Unit> $onSaveCsvFile;
    final /* synthetic */ Function0<Unit> $onShareCsv;

    TsdDeskScreenKt$SettingsAndTesterSheet$1$1$8(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, MutableState<Boolean> mutableState) {
        this.$onResyncAndClean = function0;
        this.$onShareCsv = function02;
        this.$onSaveCsvFile = function03;
        this.$onBackupJson = function04;
        this.$onRestoreJson = function05;
        this.$onClearOlderThan7Days = function06;
        this.$confirmClearAll$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x046a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.foundation.layout.ColumnScope r62, androidx.compose.runtime.Composer r63, int r64) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsAndTesterSheet$1$1$8.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $confirmClearAll$delegate) {
        TsdDeskScreenKt.SettingsAndTesterSheet$lambda$386($confirmClearAll$delegate, true);
        return Unit.INSTANCE;
    }
}
