package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.CustomKeywordRule;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.RestoreSummary;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1", f = "TsdDeskScreen.kt", i = {}, l = {610}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<CustomKeywordRule>> $customRules$delegate;
    final /* synthetic */ MessageDao $dao;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1(Context context, Uri uri, MessageDao messageDao, MutableState<String> mutableState, MutableState<List<CustomKeywordRule>> mutableState2, MutableState<Set<Long>> mutableState3, MutableState<Set<Long>> mutableState4, MutableState<Map<Long, String>> mutableState5, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$dao = messageDao;
        this.$groupKeyword$delegate = mutableState;
        this.$customRules$delegate = mutableState2;
        this.$pinnedIds$delegate = mutableState3;
        this.$doneIds$delegate = mutableState4;
        this.$remarksMap$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1(this.$context, this.$uri, this.$dao, this.$groupKeyword$delegate, this.$customRules$delegate, this.$pinnedIds$delegate, this.$doneIds$delegate, this.$remarksMap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new TsdDeskScreenKt$TsdDeskScreen$restoreJsonLauncher$1$1$1$summary$1(this.$context, this.$uri, this.$dao, null), this);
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
        RestoreSummary summary = (RestoreSummary) $result;
        if (summary == null) {
            Toast.makeText(this.$context, "Invalid or empty backup file", 0).show();
        } else {
            this.$groupKeyword$delegate.setValue(AppPrefs.INSTANCE.syncClassifierKeyword(this.$context));
            this.$customRules$delegate.setValue(AppPrefs.INSTANCE.getCustomRules(this.$context));
            this.$pinnedIds$delegate.setValue(AppPrefs.INSTANCE.getPinnedIds(this.$context));
            this.$doneIds$delegate.setValue(AppPrefs.INSTANCE.getDoneIds(this.$context));
            this.$remarksMap$delegate.setValue(AppPrefs.INSTANCE.getRemarks(this.$context));
            Toast.makeText(this.$context, "Restored " + summary.getRestoredCount() + "/" + summary.getTotalInBackup() + " messages", 1).show();
        }
        return Unit.INSTANCE;
    }
}
