package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$6$1", f = "TsdDeskScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<SavedMessageEntity>> $allMessages$delegate;
    final /* synthetic */ EnumEntries<MainBucket> $buckets;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Map<String, Long>> $lastSeenByBucket$delegate;
    final /* synthetic */ MutableState<String> $searchQuery$delegate;
    final /* synthetic */ MutableIntState $selectedTab$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$TsdDeskScreen$6$1(EnumEntries<MainBucket> enumEntries, Context context, MutableState<String> mutableState, MutableIntState mutableIntState, State<? extends List<SavedMessageEntity>> state, MutableState<Map<String, Long>> mutableState2, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$6$1> continuation) {
        super(2, continuation);
        this.$buckets = enumEntries;
        this.$context = context;
        this.$searchQuery$delegate = mutableState;
        this.$selectedTab$delegate = mutableIntState;
        this.$allMessages$delegate = state;
        this.$lastSeenByBucket$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$6$1(this.$buckets, this.$context, this.$searchQuery$delegate, this.$selectedTab$delegate, this.$allMessages$delegate, this.$lastSeenByBucket$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String TsdDeskScreen$lambda$18;
        int TsdDeskScreen$lambda$8;
        Iterable TsdDeskScreen$lambda$6;
        Long l;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                TsdDeskScreen$lambda$18 = TsdDeskScreenKt.TsdDeskScreen$lambda$18(this.$searchQuery$delegate);
                if (StringsKt.isBlank(TsdDeskScreen$lambda$18)) {
                    EnumEntries<MainBucket> enumEntries = this.$buckets;
                    TsdDeskScreen$lambda$8 = TsdDeskScreenKt.TsdDeskScreen$lambda$8(this.$selectedTab$delegate);
                    MainBucket b = (MainBucket) enumEntries.get(TsdDeskScreen$lambda$8);
                    TsdDeskScreen$lambda$6 = TsdDeskScreenKt.TsdDeskScreen$lambda$6(this.$allMessages$delegate);
                    Iterable $this$filterTo$iv$iv = TsdDeskScreen$lambda$6;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        SavedMessageEntity it = (SavedMessageEntity) element$iv$iv;
                        if (Intrinsics.areEqual(it.getBucket(), b.name())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterator it2 = ((List) destination$iv$iv).iterator();
                    if (it2.hasNext()) {
                        SavedMessageEntity it3 = (SavedMessageEntity) it2.next();
                        Long boxLong = Boxing.boxLong(it3.getTimestamp());
                        while (it2.hasNext()) {
                            SavedMessageEntity it4 = (SavedMessageEntity) it2.next();
                            Long boxLong2 = Boxing.boxLong(it4.getTimestamp());
                            if (boxLong.compareTo(boxLong2) < 0) {
                                boxLong = boxLong2;
                            }
                        }
                        l = boxLong;
                    } else {
                        l = null;
                    }
                    Long l2 = l;
                    long latestTs = l2 != null ? l2.longValue() : 0L;
                    this.$lastSeenByBucket$delegate.setValue(AppPrefs.INSTANCE.markBucketSeen(this.$context, b, Math.max(System.currentTimeMillis(), latestTs)));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
