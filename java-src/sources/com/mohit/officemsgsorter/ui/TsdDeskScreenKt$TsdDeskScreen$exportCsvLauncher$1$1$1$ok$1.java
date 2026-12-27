package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.BackupAndExportManager;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1", f = "TsdDeskScreen.kt", i = {}, l = {743}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    final /* synthetic */ List<SavedMessageEntity> $targetList;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1(Context context, Uri uri, List<SavedMessageEntity> list, MutableState<Set<Long>> mutableState, MutableState<Set<Long>> mutableState2, MutableState<Map<Long, String>> mutableState3, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$targetList = list;
        this.$pinnedIds$delegate = mutableState;
        this.$doneIds$delegate = mutableState2;
        this.$remarksMap$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1(this.$context, this.$uri, this.$targetList, this.$pinnedIds$delegate, this.$doneIds$delegate, this.$remarksMap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$exportCsvLauncher$1$1$1$ok$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Set<Long> TsdDeskScreen$lambda$39;
        Set<Long> TsdDeskScreen$lambda$42;
        Map<Long, String> TsdDeskScreen$lambda$45;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BackupAndExportManager backupAndExportManager = BackupAndExportManager.INSTANCE;
                Context context = this.$context;
                Uri uri = this.$uri;
                List<SavedMessageEntity> list = this.$targetList;
                TsdDeskScreen$lambda$39 = TsdDeskScreenKt.TsdDeskScreen$lambda$39(this.$pinnedIds$delegate);
                TsdDeskScreen$lambda$42 = TsdDeskScreenKt.TsdDeskScreen$lambda$42(this.$doneIds$delegate);
                TsdDeskScreen$lambda$45 = TsdDeskScreenKt.TsdDeskScreen$lambda$45(this.$remarksMap$delegate);
                this.label = 1;
                Object writeCsvToUri = backupAndExportManager.writeCsvToUri(context, uri, list, TsdDeskScreen$lambda$39, TsdDeskScreen$lambda$42, TsdDeskScreen$lambda$45, this);
                if (writeCsvToUri == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return writeCsvToUri;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
