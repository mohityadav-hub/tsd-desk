package com.mohit.officemsgsorter.capture;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: WatchedFolderScanner.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mohit/officemsgsorter/capture/WatchedFolderScanner;", "", "<init>", "()V", "scanMutex", "Lkotlinx/coroutines/sync/Mutex;", "scanRecentDocuments", "Lcom/mohit/officemsgsorter/capture/FolderScanSummary;", "context", "Landroid/content/Context;", "groupTitle", "", "lookbackMillis", "", "(Landroid/content/Context;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class WatchedFolderScanner {
    public static final WatchedFolderScanner INSTANCE = new WatchedFolderScanner();
    private static final Mutex scanMutex = MutexKt.Mutex$default(false, 1, null);
    public static final int $stable = 8;

    private WatchedFolderScanner() {
    }

    public static /* synthetic */ Object scanRecentDocuments$default(WatchedFolderScanner watchedFolderScanner, Context context, String str, long j, Continuation continuation, int i, Object obj) {
        long j2;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 600000;
        }
        return watchedFolderScanner.scanRecentDocuments(context, str, j2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:40|(1:41)|42|43|44|45|(8:47|48|49|50|51|52|53|(1:55)(14:56|57|17|18|19|20|(6:22|23|24|25|26|27)(1:103)|28|(1:30)|31|(3:33|(1:35)(1:95)|36)(1:96)|37|38|(4:83|84|85|86)(0)))(3:72|73|(1:75)(15:76|15|16|17|18|19|20|(0)(0)|28|(0)|31|(0)(0)|37|38|(0)(0)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|338|6|7|8|(2:(0)|(1:225))) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:47|48|49|50|51|52|53|(1:55)(14:56|57|17|18|19|20|(6:22|23|24|25|26|27)(1:103)|28|(1:30)|31|(3:33|(1:35)(1:95)|36)(1:96)|37|38|(4:83|84|85|86)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x00b3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0613, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0614, code lost:
    
        r3 = r45;
        r19 = r5;
        r20 = r6;
        r21 = r9;
        r5 = r0;
        r6 = r0;
        r2 = r46;
        r1 = r47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x05ae, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x05af, code lost:
    
        r19 = r5;
        r20 = r6;
        r21 = r9;
        r5 = r0;
        r6 = r0;
        r2 = r46;
        r1 = r47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0623, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0624, code lost:
    
        r19 = r5;
        r20 = r6;
        r21 = r9;
        r5 = r0;
        r6 = r0;
        r2 = r2;
        r1 = r47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0115 A[Catch: all -> 0x012d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x012d, blocks: (B:120:0x0115, B:131:0x0158), top: B:118:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cc A[Catch: all -> 0x07b6, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x07b6, blocks: (B:139:0x019b, B:142:0x01a2, B:144:0x01cc, B:321:0x0191), top: B:320:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02e2 A[Catch: all -> 0x0313, TRY_ENTER, TryCatch #23 {all -> 0x0313, blocks: (B:247:0x02b3, B:184:0x02e2, B:186:0x02f9, B:188:0x0301, B:213:0x038b), top: B:246:0x02b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0320 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0337 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0458 A[Catch: all -> 0x07a7, TryCatch #2 {all -> 0x07a7, blocks: (B:274:0x0452, B:276:0x0458, B:277:0x0474, B:279:0x047b, B:280:0x049b, B:281:0x04bb, B:283:0x04c1, B:285:0x04c9, B:287:0x04cc, B:290:0x04eb, B:301:0x0448), top: B:300:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x047b A[Catch: all -> 0x07a7, TryCatch #2 {all -> 0x07a7, blocks: (B:274:0x0452, B:276:0x0458, B:277:0x0474, B:279:0x047b, B:280:0x049b, B:281:0x04bb, B:283:0x04c1, B:285:0x04c9, B:287:0x04cc, B:290:0x04eb, B:301:0x0448), top: B:300:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x049b A[Catch: all -> 0x07a7, TryCatch #2 {all -> 0x07a7, blocks: (B:274:0x0452, B:276:0x0458, B:277:0x0474, B:279:0x047b, B:280:0x049b, B:281:0x04bb, B:283:0x04c1, B:285:0x04c9, B:287:0x04cc, B:290:0x04eb, B:301:0x0448), top: B:300:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x06b9 A[Catch: all -> 0x0748, TryCatch #17 {all -> 0x0748, blocks: (B:27:0x066f, B:28:0x06a7, B:31:0x06af, B:33:0x06b9, B:35:0x06d1), top: B:26:0x066f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x052b A[Catch: all -> 0x079b, TRY_LEAVE, TryCatch #29 {all -> 0x079b, blocks: (B:38:0x0525, B:40:0x052b), top: B:37:0x0525 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /* JADX WARN: Type inference failed for: r0v149, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20, types: [int] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0658 -> B:19:0x065f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x05f3 -> B:15:0x0603). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object scanRecentDocuments(android.content.Context r45, java.lang.String r46, long r47, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.FolderScanSummary> r49) {
        /*
            Method dump skipped, instructions count: 2020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.WatchedFolderScanner.scanRecentDocuments(android.content.Context, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
