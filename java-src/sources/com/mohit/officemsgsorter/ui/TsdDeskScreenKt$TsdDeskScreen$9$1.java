package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.IncomingChatPayload;
import com.mohit.officemsgsorter.rules.ImportSummary;
import com.mohit.officemsgsorter.storage.MessageDao;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$9$1", f = "TsdDeskScreen.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ IncomingChatPayload $incomingImport;
    final /* synthetic */ MutableState<Boolean> $isScanningDocument$delegate;
    final /* synthetic */ MutableState<ImportSummary> $lastImportSummary$delegate;
    final /* synthetic */ MutableState<String> $lastImportedRawChat$delegate;
    final /* synthetic */ Function0<Unit> $onConsumeIncomingImport;
    final /* synthetic */ CoroutineScope $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$9$1(IncomingChatPayload incomingChatPayload, Function0<Unit> function0, Context context, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MessageDao messageDao, MutableState<String> mutableState3, MutableState<ImportSummary> mutableState4, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$9$1> continuation) {
        super(2, continuation);
        this.$incomingImport = incomingChatPayload;
        this.$onConsumeIncomingImport = function0;
        this.$context = context;
        this.$scope = coroutineScope;
        this.$isScanningDocument$delegate = mutableState;
        this.$groupKeyword$delegate = mutableState2;
        this.$dao = messageDao;
        this.$lastImportedRawChat$delegate = mutableState3;
        this.$lastImportSummary$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$9$1(this.$incomingImport, this.$onConsumeIncomingImport, this.$context, this.$scope, this.$isScanningDocument$delegate, this.$groupKeyword$delegate, this.$dao, this.$lastImportedRawChat$delegate, this.$lastImportSummary$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$9$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0084  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$9$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
