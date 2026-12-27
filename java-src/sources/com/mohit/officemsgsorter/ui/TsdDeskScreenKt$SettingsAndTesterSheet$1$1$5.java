package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.CustomKeywordRule;
import com.mohit.officemsgsorter.rules.MainBucket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$SettingsAndTesterSheet$1$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ List<CustomKeywordRule> $customRules;
    final /* synthetic */ MutableState<MainBucket> $newRuleBucket$delegate;
    final /* synthetic */ MutableState<String> $newRuleKeyword$delegate;
    final /* synthetic */ Function1<CustomKeywordRule, Unit> $onAddCustomRule;
    final /* synthetic */ Function1<CustomKeywordRule, Unit> $onDeleteCustomRule;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$SettingsAndTesterSheet$1$1$5(Function1<? super CustomKeywordRule, Unit> function1, List<CustomKeywordRule> list, MutableState<String> mutableState, MutableState<MainBucket> mutableState2, Function1<? super CustomKeywordRule, Unit> function12) {
        this.$onAddCustomRule = function1;
        this.$customRules = list;
        this.$newRuleKeyword$delegate = mutableState;
        this.$newRuleBucket$delegate = mutableState2;
        this.$onDeleteCustomRule = function12;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ec A[EDGE_INSN: B:42:0x02ec->B:43:0x02ec BREAK  A[LOOP:0: B:26:0x023e->B:37:0x029c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x07d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.foundation.layout.ColumnScope r95, androidx.compose.runtime.Composer r96, int r97) {
        /*
            Method dump skipped, instructions count: 2010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsAndTesterSheet$1$1$5.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $newRuleKeyword$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $newRuleKeyword$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(MainBucket $bucket, MutableState $newRuleBucket$delegate) {
        $newRuleBucket$delegate.setValue($bucket);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(Function1 $onAddCustomRule, MutableState $newRuleKeyword$delegate, MutableState $newRuleBucket$delegate) {
        String SettingsAndTesterSheet$lambda$376;
        MainBucket SettingsAndTesterSheet$lambda$379;
        SettingsAndTesterSheet$lambda$376 = TsdDeskScreenKt.SettingsAndTesterSheet$lambda$376($newRuleKeyword$delegate);
        String kw = StringsKt.trim((CharSequence) SettingsAndTesterSheet$lambda$376).toString();
        if (kw.length() >= 2) {
            SettingsAndTesterSheet$lambda$379 = TsdDeskScreenKt.SettingsAndTesterSheet$lambda$379($newRuleBucket$delegate);
            $onAddCustomRule.invoke(new CustomKeywordRule(kw, SettingsAndTesterSheet$lambda$379));
            $newRuleKeyword$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Function1 $onDeleteCustomRule, CustomKeywordRule $rule) {
        $onDeleteCustomRule.invoke($rule);
        return Unit.INSTANCE;
    }
}
