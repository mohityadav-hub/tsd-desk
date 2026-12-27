package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.AutoMediaScanner;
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
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1", f = "TsdDeskScreen.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $showEmptyToast;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1(Context context, boolean z, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$showEmptyToast = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1(this.$context, this.$showEmptyToast, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                boolean hasAccess = AutoMediaScanner.INSTANCE.hasImagePermission(this.$context) || AutoMediaScanner.INSTANCE.hasPdfScanAccess(this.$context);
                if (!hasAccess) {
                    if (this.$showEmptyToast) {
                        Toast.makeText(this.$context, "Photo permission do to auto-scan chalu ho", 0).show();
                    }
                    return Unit.INSTANCE;
                }
                this.label = 1;
                Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new TsdDeskScreenKt$TsdDeskScreen$runBackgroundAutoScan$1$summary$1(this.$context, null), this);
                if (withContext != coroutine_suspended) {
                    $result = withContext;
                    break;
                } else {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AutoScanSummary summary = (AutoScanSummary) $result;
        if (summary.getNewlySavedCount() > 0) {
            String joinToString$default = CollectionsKt.joinToString$default(summary.getMatchedBuckets(), " + ", null, null, 0, null, null, 62, null);
            if (StringsKt.isBlank(joinToString$default)) {
                joinToString$default = "TSD Desk";
            }
            String labels = joinToString$default;
            Toast.makeText(this.$context, "Auto-saved " + summary.getNewlySavedCount() + " letter(s) → " + labels, 1).show();
        } else if (this.$showEmptyToast) {
            String msg = summary.getCheckedFiles() == 0 ? "Koi naya photo/PDF nahi mila" : "Checked " + summary.getCheckedFiles() + " files • koi naya letter nahi mila";
            Toast.makeText(this.$context, msg, 0).show();
        }
        return Unit.INSTANCE;
    }
}
