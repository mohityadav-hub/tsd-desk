package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AppPrefs.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.storage.AppPrefsKt", f = "AppPrefs.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13}, l = {639, 510, 519, 531, 540, 545, 557, 560, 569, 572, 580, 589, 623, 627}, m = "deduplicateExistingMessages", n = {"dao", "$this$withLock_u24default$iv", "dao", "$this$withLock_u24default$iv", "dao", "$this$withLock_u24default$iv", "migratedAll", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "item", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "item", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "item", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "item", "results", "updated", "i", "dao", "$this$withLock_u24default$iv", "migratedAll", "item", "extraEntity", "i", "dao", "$this$withLock_u24default$iv", "kept", "prev", "winner", "removed", "existingIdx", "dao", "$this$withLock_u24default$iv", "kept", "updated", "removed", "existingIdx"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1"})
/* loaded from: classes3.dex */
final class AppPrefsKt$deduplicateExistingMessages$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    AppPrefsKt$deduplicateExistingMessages$1(Continuation<? super AppPrefsKt$deduplicateExistingMessages$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppPrefsKt.deduplicateExistingMessages(null, this);
    }
}
