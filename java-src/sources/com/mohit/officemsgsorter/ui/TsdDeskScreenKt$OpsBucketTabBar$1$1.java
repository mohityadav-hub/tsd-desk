package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$1$1", f = "TsdDeskScreen.kt", i = {}, l = {2647}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$OpsBucketTabBar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<MainBucket> $buckets;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ int $selectedTab;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$OpsBucketTabBar$1$1(List<? extends MainBucket> list, LazyListState lazyListState, int i, Continuation<? super TsdDeskScreenKt$OpsBucketTabBar$1$1> continuation) {
        super(2, continuation);
        this.$buckets = list;
        this.$listState = lazyListState;
        this.$selectedTab = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$OpsBucketTabBar$1$1(this.$buckets, this.$listState, this.$selectedTab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$OpsBucketTabBar$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            switch(r1) {
                case 0: goto L16;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L11:
            kotlin.ResultKt.throwOnFailure(r14)
            goto La2
        L16:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.List<com.mohit.officemsgsorter.rules.MainBucket> r1 = r13.$buckets
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L24
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            androidx.compose.foundation.lazy.LazyListState r1 = r13.$listState
            androidx.compose.foundation.lazy.LazyListLayoutInfo r1 = r1.getLayoutInfo()
            java.util.List r1 = r1.getVisibleItemsInfo()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            int r2 = r13.$selectedTab
            r3 = 0
            java.util.Iterator r4 = r1.iterator()
        L37:
            boolean r1 = r4.hasNext()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L53
            java.lang.Object r1 = r4.next()
            r7 = r1
            androidx.compose.foundation.lazy.LazyListItemInfo r7 = (androidx.compose.foundation.lazy.LazyListItemInfo) r7
            r8 = 0
            int r9 = r7.getIndex()
            if (r9 != r2) goto L4f
            r7 = r6
            goto L50
        L4f:
            r7 = r5
        L50:
            if (r7 == 0) goto L37
            goto L54
        L53:
            r1 = 0
        L54:
            androidx.compose.foundation.lazy.LazyListItemInfo r1 = (androidx.compose.foundation.lazy.LazyListItemInfo) r1
            androidx.compose.foundation.lazy.LazyListState r2 = r13.$listState
            androidx.compose.foundation.lazy.LazyListLayoutInfo r2 = r2.getLayoutInfo()
            int r2 = r2.getViewportStartOffset()
            androidx.compose.foundation.lazy.LazyListState r3 = r13.$listState
            androidx.compose.foundation.lazy.LazyListLayoutInfo r3 = r3.getLayoutInfo()
            int r3 = r3.getViewportEndOffset()
            if (r1 == 0) goto L7f
            int r4 = r1.getOffset()
            if (r4 < r2) goto L7f
            int r2 = r1.getOffset()
            int r4 = r1.getSize()
            int r2 = r2 + r4
            if (r2 > r3) goto L7f
            r1 = r6
            goto L80
        L7f:
            r1 = r5
        L80:
            if (r1 != 0) goto La3
            int r1 = r13.$selectedTab
            int r1 = r1 - r6
            java.util.List<com.mohit.officemsgsorter.rules.MainBucket> r2 = r13.$buckets
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r5, r2)
            androidx.compose.foundation.lazy.LazyListState r7 = r13.$listState
            r10 = r13
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r13.label = r6
            r9 = 0
            r11 = 2
            r12 = 0
            r8 = r1
            java.lang.Object r1 = androidx.compose.foundation.lazy.LazyListState.animateScrollToItem$default(r7, r8, r9, r10, r11, r12)
            if (r1 != r0) goto La2
            return r0
        La2:
        La3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$OpsBucketTabBar$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
