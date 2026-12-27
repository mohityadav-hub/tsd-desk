package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.AutoIngestSummary;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1", f = "TsdDeskScreen.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<Boolean> $isScanningDocument$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1(Context context, MutableState<Boolean> mutableState, Uri uri, MutableState<String> mutableState2, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$isScanningDocument$delegate = mutableState;
        this.$uri = uri;
        this.$groupKeyword$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1(this.$context, this.$isScanningDocument$delegate, this.$uri, this.$groupKeyword$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                TsdDeskScreenKt.TsdDeskScreen$lambda$67(this.$isScanningDocument$delegate, true);
                this.label = 1;
                Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new TsdDeskScreenKt$TsdDeskScreen$autoIngestPhotoUri$1$summary$1(this.$context, this.$uri, this.$groupKeyword$delegate, null), this);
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
        AutoIngestSummary summary = (AutoIngestSummary) $result;
        TsdDeskScreenKt.TsdDeskScreen$lambda$67(this.$isScanningDocument$delegate, false);
        if (summary == null) {
            Toast.makeText(this.$context, "Could not open selected image", 0).show();
        } else if (summary.getSavedCount() > 0) {
            String labels = CollectionsKt.joinToString$default(summary.getBucketTitles(), " + ", null, null, 0, null, null, 62, null);
            Toast.makeText(this.$context, "Auto-saved → " + labels, 0).show();
        } else {
            Toast.makeText(this.$context, "Photo me railway letter content detect nahi hua", 0).show();
        }
        return Unit.INSTANCE;
    }
}
