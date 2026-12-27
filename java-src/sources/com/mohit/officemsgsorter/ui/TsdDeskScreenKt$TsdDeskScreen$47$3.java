package com.mohit.officemsgsorter.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ImportSummary;
import com.mohit.officemsgsorter.storage.MessageDao;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$47$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<ImportSummary> $lastImportSummary$delegate;
    final /* synthetic */ MutableState<String> $lastImportedRawChat$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ ImportSummary $summary;

    TsdDeskScreenKt$TsdDeskScreen$47$3(ImportSummary importSummary, CoroutineScope coroutineScope, MessageDao messageDao, MutableState<String> mutableState, MutableState<ImportSummary> mutableState2, MutableState<String> mutableState3) {
        this.$summary = importSummary;
        this.$scope = coroutineScope;
        this.$dao = messageDao;
        this.$lastImportedRawChat$delegate = mutableState;
        this.$lastImportSummary$delegate = mutableState2;
        this.$groupKeyword$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        final String raw;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1553@71661L119,1553@71640L214:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-164564, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous>.<anonymous> (TsdDeskScreen.kt:1551)");
        }
        raw = TsdDeskScreenKt.TsdDeskScreen$lambda$90(this.$lastImportedRawChat$delegate);
        if (raw != null && this.$summary.getParsedMessages() > this.$summary.getSinceCutoffCount()) {
            $composer.startReplaceGroup(-1943700435);
            ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$dao) | $composer.changed(raw);
            final MutableState<ImportSummary> mutableState = this.$lastImportSummary$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final MessageDao messageDao = this.$dao;
            final MutableState<String> mutableState2 = this.$groupKeyword$delegate;
            final MutableState<String> mutableState3 = this.$lastImportedRawChat$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$47$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invoke$lambda$1$lambda$0;
                        invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$47$3.invoke$lambda$1$lambda$0(raw, mutableState, coroutineScope, messageDao, mutableState2, mutableState3);
                        return invoke$lambda$1$lambda$0;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6721getLambda11$app_debug(), $composer, 805306368, 510);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String $raw, MutableState $lastImportSummary$delegate, CoroutineScope $scope, MessageDao $dao, MutableState $groupKeyword$delegate, MutableState $lastImportedRawChat$delegate) {
        $lastImportSummary$delegate.setValue(null);
        TsdDeskScreenKt.TsdDeskScreen$runChatImport($scope, $dao, $groupKeyword$delegate, $lastImportedRawChat$delegate, $lastImportSummary$delegate, $raw, 0L);
        return Unit.INSTANCE;
    }
}
