package com.mohit.officemsgsorter.ui;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.AutoMediaScanner;
import com.mohit.officemsgsorter.storage.AppPrefs;
import java.util.Map;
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
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$10$1", f = "TsdDeskScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $autoScanPermissionLauncher;
    final /* synthetic */ Context $context;
    final /* synthetic */ CoroutineScope $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$TsdDeskScreen$10$1(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, CoroutineScope coroutineScope, Continuation<? super TsdDeskScreenKt$TsdDeskScreen$10$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$autoScanPermissionLauncher = managedActivityResultLauncher;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TsdDeskScreenKt$TsdDeskScreen$10$1(this.$context, this.$autoScanPermissionLauncher, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$TsdDeskScreen$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean hasAccess = AutoMediaScanner.INSTANCE.hasImagePermission(this.$context) || AutoMediaScanner.INSTANCE.hasPdfScanAccess(this.$context);
                if (!hasAccess && !AppPrefs.INSTANCE.wasAutoScanPermissionAsked(this.$context)) {
                    AppPrefs.INSTANCE.markAutoScanPermissionAsked(this.$context);
                    this.$autoScanPermissionLauncher.launch(AutoMediaScanner.INSTANCE.permissionsToRequest());
                } else if (hasAccess) {
                    TsdDeskScreenKt.TsdDeskScreen$runBackgroundAutoScan$default(this.$scope, this.$context, false, 4, null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
