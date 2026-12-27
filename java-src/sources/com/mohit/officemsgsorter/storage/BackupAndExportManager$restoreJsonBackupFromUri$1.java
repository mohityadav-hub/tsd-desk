package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BackupAndExportManager.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.storage.BackupAndExportManager", f = "BackupAndExportManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {137}, m = "restoreJsonBackupFromUri", n = {"context", "dao", "bundle", "currentPinned", "currentDone", "currentRemarks", "rec", "restored"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0"})
/* loaded from: classes3.dex */
final class BackupAndExportManager$restoreJsonBackupFromUri$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackupAndExportManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupAndExportManager$restoreJsonBackupFromUri$1(BackupAndExportManager backupAndExportManager, Continuation<? super BackupAndExportManager$restoreJsonBackupFromUri$1> continuation) {
        super(continuation);
        this.this$0 = backupAndExportManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.restoreJsonBackupFromUri(null, null, null, this);
    }
}
