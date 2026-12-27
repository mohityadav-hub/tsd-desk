package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.AutoDocumentIngestor;
import com.mohit.officemsgsorter.capture.AutoIngestSummary;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mohit/officemsgsorter/capture/AutoIngestSummary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1", f = "TsdDeskScreen.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AutoIngestSummary>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1(Context context, Uri uri, MutableState<String> mutableState, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$groupKeyword$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1(this.$context, this.$uri, this.$groupKeyword$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AutoIngestSummary> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String TsdDeskScreen$lambda$48;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AutoDocumentIngestor autoDocumentIngestor = AutoDocumentIngestor.INSTANCE;
                Context context = this.$context;
                Uri uri = this.$uri;
                TsdDeskScreen$lambda$48 = TsdDeskScreenKt.TsdDeskScreen$lambda$48(this.$groupKeyword$delegate);
                this.label = 1;
                Object ingestImageUri$default = AutoDocumentIngestor.ingestImageUri$default(autoDocumentIngestor, context, uri, TsdDeskScreen$lambda$48, "PHOTO", 0L, this, 16, null);
                if (ingestImageUri$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return ingestImageUri$default;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
