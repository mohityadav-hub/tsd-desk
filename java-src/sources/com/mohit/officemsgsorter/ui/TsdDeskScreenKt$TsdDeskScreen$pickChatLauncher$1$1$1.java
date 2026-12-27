package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ImportSummary;
import com.mohit.officemsgsorter.storage.MessageDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1", f = "TsdDeskScreen.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<ImportSummary> $lastImportSummary$delegate;
    final /* synthetic */ MutableState<String> $lastImportedRawChat$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1(Context context, Uri uri, CoroutineScope coroutineScope, MessageDao messageDao, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<ImportSummary> mutableState3, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$scope = coroutineScope;
        this.$dao = messageDao;
        this.$groupKeyword$delegate = mutableState;
        this.$lastImportedRawChat$delegate = mutableState2;
        this.$lastImportSummary$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1(this.$context, this.$uri, this.$scope, this.$dao, this.$groupKeyword$delegate, this.$lastImportedRawChat$delegate, this.$lastImportSummary$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        long startOfDayMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new TsdDeskScreenKt$TsdDeskScreen$pickChatLauncher$1$1$1$text$1(this.$context, this.$uri, null), this);
                if (withContext != coroutine_suspended) {
                    $result = withContext;
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String text = (String) $result;
        if (!StringsKt.isBlank(text)) {
            CoroutineScope coroutineScope = this.$scope;
            MessageDao messageDao = this.$dao;
            MutableState<String> mutableState = this.$groupKeyword$delegate;
            MutableState<String> mutableState2 = this.$lastImportedRawChat$delegate;
            MutableState<ImportSummary> mutableState3 = this.$lastImportSummary$delegate;
            startOfDayMillis = TsdDeskScreenKt.startOfDayMillis();
            TsdDeskScreenKt.TsdDeskScreen$runChatImport(coroutineScope, messageDao, mutableState, mutableState2, mutableState3, text, startOfDayMillis);
        } else {
            Toast.makeText(this.$context, "Selected file has no readable chat text", 0).show();
        }
        return Unit.INSTANCE;
    }
}
