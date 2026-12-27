package com.mohit.officemsgsorter.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import com.mohit.officemsgsorter.storage.AppPrefsKt;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$SettingsAndTesterSheet$1$1$7 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $currentGroupKeyword;
    final /* synthetic */ Function1<SavedMessageEntity, Unit> $onSaveTestedMessage;
    final /* synthetic */ List<ClassificationResult> $previewResults;
    final /* synthetic */ MutableState<String> $sampleBody$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$SettingsAndTesterSheet$1$1$7(List<ClassificationResult> list, Function1<? super SavedMessageEntity, Unit> function1, String str, Context context, MutableState<String> mutableState) {
        this.$previewResults = list;
        this.$onSaveTestedMessage = function1;
        this.$currentGroupKeyword = str;
        this.$context = context;
        this.$sampleBody$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x042e A[LOOP:0: B:53:0x0428->B:55:0x042e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.foundation.layout.ColumnScope r53, androidx.compose.runtime.Composer r54, int r55) {
        /*
            Method dump skipped, instructions count: 1445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsAndTesterSheet$1$1$7.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Context $context, MutableState $sampleBody$delegate) {
        ClipData.Item itemAt;
        CharSequence coerceToText;
        Object systemService = $context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager cm = (ClipboardManager) systemService;
        ClipData primaryClip = cm.getPrimaryClip();
        String clipText = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (coerceToText = itemAt.coerceToText($context)) == null) ? null : coerceToText.toString();
        if (clipText == null) {
            clipText = "";
        }
        if (StringsKt.isBlank(clipText)) {
            Toast.makeText($context, "Clipboard is empty", 0).show();
        } else {
            $sampleBody$delegate.setValue(clipText);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $sampleBody$delegate) {
        $sampleBody$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(MutableState $sampleBody$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $sampleBody$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(Function1 $onSaveTestedMessage, List $previewResults, String $currentGroupKeyword, MutableState $sampleBody$delegate) {
        String SettingsAndTesterSheet$lambda$382;
        ClassificationResult classificationResult = (ClassificationResult) CollectionsKt.first($previewResults);
        SettingsAndTesterSheet$lambda$382 = TsdDeskScreenKt.SettingsAndTesterSheet$lambda$382($sampleBody$delegate);
        $onSaveTestedMessage.invoke(AppPrefsKt.toSavedEntity$default(classificationResult, $currentGroupKeyword, StringsKt.trim((CharSequence) SettingsAndTesterSheet$lambda$382).toString(), 0L, 4, null));
        $sampleBody$delegate.setValue("");
        return Unit.INSTANCE;
    }
}
