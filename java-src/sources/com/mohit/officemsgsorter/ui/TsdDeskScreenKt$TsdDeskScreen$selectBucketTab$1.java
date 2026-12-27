package com.mohit.officemsgsorter.ui;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.constraintlayout.widget.ConstraintLayout;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1", f = "TsdDeskScreen.kt", i = {}, l = {253, 261}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $animate;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ int $safeIdx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1(PagerState pagerState, int i, boolean z, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$safeIdx = i;
        this.$animate = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1(this.$pagerState, this.$safeIdx, this.$animate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$selectBucketTab$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$pagerState.getCurrentPage() != this.$safeIdx || this.$pagerState.getTargetPage() != this.$safeIdx) {
                    if (this.$animate) {
                        this.label = 1;
                        if (PagerState.animateScrollToPage$default(this.$pagerState, this.$safeIdx, 0.0f, AnimationSpecKt.tween$default(280, 0, EasingKt.getFastOutSlowInEasing(), 2, null), this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.label = 2;
                        if (PagerState.scrollToPage$default(this.$pagerState, this.$safeIdx, 0.0f, this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
