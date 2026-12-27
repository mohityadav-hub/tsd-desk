package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.AppPrefs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$SettingsAndTesterSheet$1$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $keywordInput$delegate;
    final /* synthetic */ Function1<String, Unit> $onSaveGroupKeyword;
    final /* synthetic */ List<String> $parsedGroups;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$SettingsAndTesterSheet$1$1$4(MutableState<String> mutableState, List<String> list, Function1<? super String, Unit> function1) {
        this.$keywordInput$delegate = mutableState;
        this.$parsedGroups = list;
        this.$onSaveGroupKeyword = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01fe A[LOOP:0: B:26:0x01f8->B:28:0x01fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0435 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.foundation.layout.ColumnScope r60, androidx.compose.runtime.Composer r61, int r62) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsAndTesterSheet$1$1$4.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $keywordInput$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $keywordInput$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$5$lambda$4(Function1 $onSaveGroupKeyword, MutableState $keywordInput$delegate) {
        $keywordInput$delegate.setValue(AppPrefs.DEFAULT_GROUP_KEYWORD);
        $onSaveGroupKeyword.invoke(AppPrefs.DEFAULT_GROUP_KEYWORD);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(Function1 $onSaveGroupKeyword, MutableState $keywordInput$delegate) {
        String SettingsAndTesterSheet$lambda$373;
        SettingsAndTesterSheet$lambda$373 = TsdDeskScreenKt.SettingsAndTesterSheet$lambda$373($keywordInput$delegate);
        $onSaveGroupKeyword.invoke(SettingsAndTesterSheet$lambda$373);
        return Unit.INSTANCE;
    }
}
