package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.BackupAndExportManager;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.RestoreSummary;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mohit/officemsgsorter/storage/RestoreSummary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1", f = "TsdDeskScreen.kt", i = {}, l = {611}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RestoreSummary>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1(Context context, Uri uri, MessageDao messageDao, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$dao = messageDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1(this.$context, this.$uri, this.$dao, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RestoreSummary> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object restoreJsonBackupFromUri = BackupAndExportManager.INSTANCE.restoreJsonBackupFromUri(this.$context, this.$uri, this.$dao, this);
                if (restoreJsonBackupFromUri == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return restoreJsonBackupFromUri;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
