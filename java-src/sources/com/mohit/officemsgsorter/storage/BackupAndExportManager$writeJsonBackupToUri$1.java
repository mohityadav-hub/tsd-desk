package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BackupAndExportManager.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.storage.BackupAndExportManager", f = "BackupAndExportManager.kt", i = {0, 0}, l = {67}, m = "writeJsonBackupToUri", n = {"context", "uri"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class BackupAndExportManager$writeJsonBackupToUri$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackupAndExportManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupAndExportManager$writeJsonBackupToUri$1(BackupAndExportManager backupAndExportManager, Continuation<? super BackupAndExportManager$writeJsonBackupToUri$1> continuation) {
        super(continuation);
        this.this$0 = backupAndExportManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.writeJsonBackupToUri(null, null, null, this);
    }
}
