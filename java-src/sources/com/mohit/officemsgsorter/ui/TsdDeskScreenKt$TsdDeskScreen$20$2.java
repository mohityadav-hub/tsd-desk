package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$20$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ MutableState<SavedMessageEntity> $pendingDelete$delegate;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ SavedMessageEntity $target;

    TsdDeskScreenKt$TsdDeskScreen$20$2(SavedMessageEntity savedMessageEntity, CoroutineScope coroutineScope, MessageDao messageDao, Context context, MutableState<SavedMessageEntity> mutableState, MutableState<Set<Long>> mutableState2, MutableState<Set<Long>> mutableState3, MutableState<Map<Long, String>> mutableState4) {
        this.$target = savedMessageEntity;
        this.$scope = coroutineScope;
        this.$dao = messageDao;
        this.$context = context;
        this.$pendingDelete$delegate = mutableState;
        this.$pinnedIds$delegate = mutableState2;
        this.$doneIds$delegate = mutableState3;
        this.$remarksMap$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C1319@60026L579,1319@60005L697:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-527049697, $changed, -1, "com.mohit.officemsgsorter.ui.TsdDeskScreen.<anonymous>.<anonymous> (TsdDeskScreen.kt:1319)");
        }
        $composer.startReplaceGroup(-1944072295);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$target) | $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$dao) | $composer.changedInstance(this.$context);
        final SavedMessageEntity savedMessageEntity = this.$target;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<SavedMessageEntity> mutableState = this.$pendingDelete$delegate;
        final MessageDao messageDao = this.$dao;
        final Context context = this.$context;
        final MutableState<Set<Long>> mutableState2 = this.$pinnedIds$delegate;
        final MutableState<Set<Long>> mutableState3 = this.$doneIds$delegate;
        final MutableState<Map<Long, String>> mutableState4 = this.$remarksMap$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$20$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$TsdDeskScreen$20$2.invoke$lambda$1$lambda$0(SavedMessageEntity.this, coroutineScope, mutableState, messageDao, context, mutableState2, mutableState3, mutableState4);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$TsdDeskScreenKt.INSTANCE.m6770getLambda7$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SavedMessageEntity $target, CoroutineScope $scope, MutableState $pendingDelete$delegate, MessageDao $dao, Context $context, MutableState $pinnedIds$delegate, MutableState $doneIds$delegate, MutableState $remarksMap$delegate) {
        long id = $target.getId();
        String hash = $target.getContentHash();
        $pendingDelete$delegate.setValue(null);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1($dao, id, $context, hash, $pinnedIds$delegate, $doneIds$delegate, $remarksMap$delegate, null), 3, null);
        return Unit.INSTANCE;
    }
}
