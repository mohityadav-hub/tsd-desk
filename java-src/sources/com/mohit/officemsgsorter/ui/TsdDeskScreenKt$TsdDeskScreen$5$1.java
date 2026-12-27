package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$5$1", f = "TsdDeskScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EnumEntries<MainBucket> $buckets;
    final /* synthetic */ Function0<Unit> $onConsumeOpenBucketRequest;
    final /* synthetic */ String $openBucketRequest;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $searchQuery$delegate;
    final /* synthetic */ MutableState<String> $selectedSubChip$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$5$1(String str, Function0<Unit> function0, EnumEntries<MainBucket> enumEntries, MutableState<String> mutableState, PagerState pagerState, CoroutineScope coroutineScope, MutableState<String> mutableState2, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$5$1> continuation) {
        super(2, continuation);
        this.$openBucketRequest = str;
        this.$onConsumeOpenBucketRequest = function0;
        this.$buckets = enumEntries;
        this.$searchQuery$delegate = mutableState;
        this.$pagerState = pagerState;
        this.$scope = coroutineScope;
        this.$selectedSubChip$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$5$1(this.$openBucketRequest, this.$onConsumeOpenBucketRequest, this.$buckets, this.$searchQuery$delegate, this.$pagerState, this.$scope, this.$selectedSubChip$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String target = this.$openBucketRequest;
                if (target == null) {
                    return Unit.INSTANCE;
                }
                this.$onConsumeOpenBucketRequest.invoke();
                List $this$indexOfFirst$iv = this.$buckets;
                int index$iv = 0;
                Iterator it = $this$indexOfFirst$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object item$iv = it.next();
                        MainBucket it2 = (MainBucket) item$iv;
                        if (!Intrinsics.areEqual(it2.name(), target)) {
                            index$iv++;
                        }
                    } else {
                        index$iv = -1;
                    }
                }
                int idx = index$iv;
                if (idx >= 0) {
                    this.$searchQuery$delegate.setValue("");
                    TsdDeskScreenKt.TsdDeskScreen$selectBucketTab(this.$buckets, this.$pagerState, this.$scope, this.$selectedSubChip$delegate, idx, false);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
