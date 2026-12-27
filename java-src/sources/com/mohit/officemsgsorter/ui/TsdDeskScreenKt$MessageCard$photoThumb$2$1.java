package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TsdDeskScreen.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$MessageCard$photoThumb$2$1", f = "TsdDeskScreen.kt", i = {}, l = {2783}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$MessageCard$photoThumb$2$1 extends SuspendLambda implements Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ SavedMessageEntity $item;
    final /* synthetic */ File $photoFile;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TsdDeskScreenKt$MessageCard$photoThumb$2$1(File file, SavedMessageEntity savedMessageEntity, Continuation<? super TsdDeskScreenKt$MessageCard$photoThumb$2$1> continuation) {
        super(2, continuation);
        this.$photoFile = file;
        this.$item = savedMessageEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TsdDeskScreenKt$MessageCard$photoThumb$2$1 tsdDeskScreenKt$MessageCard$photoThumb$2$1 = new TsdDeskScreenKt$MessageCard$photoThumb$2$1(this.$photoFile, this.$item, continuation);
        tsdDeskScreenKt$MessageCard$photoThumb$2$1.L$0 = obj;
        return tsdDeskScreenKt$MessageCard$photoThumb$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<ImageBitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((TsdDeskScreenKt$MessageCard$photoThumb$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        Object $result2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$produceState = (ProduceStateScope) this.L$0;
                File file = this.$photoFile;
                if ($this$produceState.getValue() == 0 && file != null) {
                    this.L$0 = $this$produceState;
                    this.label = 1;
                    Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(file, this.$item, null), this);
                    if (withContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $result = withContext;
                    $this$produceState.setValue($result);
                }
                return Unit.INSTANCE;
            case 1:
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$produceState = produceStateScope;
                $result2 = $result;
                $this$produceState.setValue($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: TsdDeskScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/ImageBitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.mohit.officemsgsorter.ui.TsdDeskScreenKt$MessageCard$photoThumb$2$1$1", f = "TsdDeskScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$MessageCard$photoThumb$2$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object> {
        final /* synthetic */ File $file;
        final /* synthetic */ SavedMessageEntity $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, SavedMessageEntity savedMessageEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$file = file;
            this.$item = savedMessageEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$file, this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageBitmap> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    PhotoThumbCache photoThumbCache = PhotoThumbCache.INSTANCE;
                    String absolutePath = this.$file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return photoThumbCache.load(absolutePath, this.$item.getContentHash());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
