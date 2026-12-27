package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.MessageDao;
import java.util.Map;
import java.util.Set;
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
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1", f = "TsdDeskScreen.kt", i = {}, l = {1325}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ String $hash;
    final /* synthetic */ long $id;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1(MessageDao messageDao, long j, Context context, String str, MutableState<Set<Long>> mutableState, MutableState<Set<Long>> mutableState2, MutableState<Map<Long, String>> mutableState3, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1> continuation) {
        super(2, continuation);
        this.$dao = messageDao;
        this.$id = j;
        this.$context = context;
        this.$hash = str;
        this.$pinnedIds$delegate = mutableState;
        this.$doneIds$delegate = mutableState2;
        this.$remarksMap$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1(this.$dao, this.$id, this.$context, this.$hash, this.$pinnedIds$delegate, this.$doneIds$delegate, this.$remarksMap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$20$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$dao.deleteById(this.$id, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AppPrefs.INSTANCE.deletePhotoForHash(this.$context, this.$hash);
        AppPrefs.INSTANCE.clearMessageMetadata(this.$context, this.$id);
        this.$pinnedIds$delegate.setValue(AppPrefs.INSTANCE.getPinnedIds(this.$context));
        this.$doneIds$delegate.setValue(AppPrefs.INSTANCE.getDoneIds(this.$context));
        this.$remarksMap$delegate.setValue(AppPrefs.INSTANCE.getRemarks(this.$context));
        return Unit.INSTANCE;
    }
}
