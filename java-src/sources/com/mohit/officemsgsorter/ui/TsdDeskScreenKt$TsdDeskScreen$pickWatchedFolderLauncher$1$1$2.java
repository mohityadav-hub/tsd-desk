package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.AutoScanSummary;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2", f = "TsdDeskScreen.kt", i = {}, l = {555}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2(Context context, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new TsdDeskScreenKt$TsdDeskScreen$pickWatchedFolderLauncher$1$1$2$res$1(this.$context, null), this);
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
        AutoScanSummary res = (AutoScanSummary) $result;
        String it = CollectionsKt.joinToString$default(res.getMatchedBuckets(), " + ", null, null, 0, null, null, 62, null);
        Toast.makeText(this.$context, "Folder linked • checked " + res.getCheckedFiles() + ", saved " + res.getNewlySavedCount() + (StringsKt.isBlank(it) ? "" : " → " + it), 1).show();
        return Unit.INSTANCE;
    }
}
