package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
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
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$44$1$1", f = "TsdDeskScreen.kt", i = {}, l = {1498}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$44$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<SavedMessageEntity>> $allMessages$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$TsdDeskScreen$44$1$1(Context context, MessageDao messageDao, State<? extends List<SavedMessageEntity>> state, MutableState<Set<Long>> mutableState, MutableState<Set<Long>> mutableState2, MutableState<Map<Long, String>> mutableState3, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$44$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$dao = messageDao;
        this.$allMessages$delegate = state;
        this.$pinnedIds$delegate = mutableState;
        this.$doneIds$delegate = mutableState2;
        this.$remarksMap$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$44$1$1(this.$context, this.$dao, this.$allMessages$delegate, this.$pinnedIds$delegate, this.$doneIds$delegate, this.$remarksMap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$44$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: TsdDeskScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$44$1$1$1", f = "TsdDeskScreen.kt", i = {}, l = {1501}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$44$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ State<List<SavedMessageEntity>> $allMessages$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MessageDao $dao;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Context context, MessageDao messageDao, State<? extends List<SavedMessageEntity>> state, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$dao = messageDao;
            this.$allMessages$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$dao, this.$allMessages$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Iterable TsdDeskScreen$lambda$6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    TsdDeskScreen$lambda$6 = TsdDeskScreenKt.TsdDeskScreen$lambda$6(this.$allMessages$delegate);
                    Iterable $this$forEach$iv = TsdDeskScreen$lambda$6;
                    Context context = this.$context;
                    for (Object element$iv : $this$forEach$iv) {
                        SavedMessageEntity it = (SavedMessageEntity) element$iv;
                        AppPrefs.INSTANCE.deletePhotoForHash(context, it.getContentHash());
                    }
                    AppPrefs.INSTANCE.clearAllMessageMetadata(this.$context);
                    this.label = 1;
                    if (this.$dao.deleteAll(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$dao, this.$allMessages$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$pinnedIds$delegate.setValue(SetsKt.emptySet());
        this.$doneIds$delegate.setValue(SetsKt.emptySet());
        this.$remarksMap$delegate.setValue(MapsKt.emptyMap());
        Toast.makeText(this.$context, "All desk messages cleared", 0).show();
        return Unit.INSTANCE;
    }
}
