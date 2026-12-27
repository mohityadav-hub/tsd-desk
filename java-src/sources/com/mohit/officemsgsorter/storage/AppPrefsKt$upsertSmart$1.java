package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AppPrefs.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.storage.AppPrefsKt", f = "AppPrefs.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 3, 3, 4}, l = {639, 472, 485, 503, 506}, m = "upsertSmart", n = {"dao", "entity", "$this$withLock_u24default$iv", "dao", "entity", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "match", "$this$withLock_u24default$iv", "match", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes3.dex */
final class AppPrefsKt$upsertSmart$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    AppPrefsKt$upsertSmart$1(Continuation<? super AppPrefsKt$upsertSmart$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppPrefsKt.upsertSmart(null, null, this);
    }
}
