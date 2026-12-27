package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ImportSummary;
import com.mohit.officemsgsorter.rules.WhatsAppChatImporter;
import com.mohit.officemsgsorter.storage.MessageDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mohit/officemsgsorter/rules/ImportSummary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1", f = "TsdDeskScreen.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImportSummary>, Object> {
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ String $rawText;
    final /* synthetic */ long $sinceMillis;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1(String str, long j, MessageDao messageDao, MutableState<String> mutableState, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1> continuation) {
        super(2, continuation);
        this.$rawText = str;
        this.$sinceMillis = j;
        this.$dao = messageDao;
        this.$groupKeyword$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1(this.$rawText, this.$sinceMillis, this.$dao, this.$groupKeyword$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImportSummary> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$runChatImport$1$summary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String TsdDeskScreen$lambda$48;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WhatsAppChatImporter whatsAppChatImporter = WhatsAppChatImporter.INSTANCE;
                String str = this.$rawText;
                TsdDeskScreen$lambda$48 = TsdDeskScreenKt.TsdDeskScreen$lambda$48(this.$groupKeyword$delegate);
                this.label = 1;
                Object importChatText = whatsAppChatImporter.importChatText(str, TsdDeskScreen$lambda$48, this.$sinceMillis, this.$dao, this);
                if (importChatText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return importChatText;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
