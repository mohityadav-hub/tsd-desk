package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: StorageLayer.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\nH'J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH§@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u0010H'J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u0010H'J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u001b\u001a\u00020\bH§@¢\u0006\u0002\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mohit/officemsgsorter/storage/MessageDao;", "", "insertIfNew", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "(Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "observeAll", "Lkotlinx/coroutines/flow/Flow;", "", "getAllOnce", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByBucketOnce", "bucket", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeByBucket", "searchAll", SearchIntents.EXTRA_QUERY, "deleteById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOlderThan", "", "cutoffMillis", "deleteAll", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public interface MessageDao {
    Object deleteAll(Continuation<? super Unit> continuation);

    Object deleteById(long j, Continuation<? super Unit> continuation);

    Object deleteOlderThan(long j, Continuation<? super Integer> continuation);

    Object getAllOnce(Continuation<? super List<SavedMessageEntity>> continuation);

    Object getByBucketOnce(String str, Continuation<? super List<SavedMessageEntity>> continuation);

    Object insertIfNew(SavedMessageEntity savedMessageEntity, Continuation<? super Long> continuation);

    Flow<List<SavedMessageEntity>> observeAll();

    Flow<List<SavedMessageEntity>> observeByBucket(String bucket);

    Flow<List<SavedMessageEntity>> searchAll(String query);

    Object update(SavedMessageEntity savedMessageEntity, Continuation<? super Unit> continuation);
}
