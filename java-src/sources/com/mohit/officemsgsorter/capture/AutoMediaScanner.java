package com.mohit.officemsgsorter.capture;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: AutoMediaScanner.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0011\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mohit/officemsgsorter/capture/AutoMediaScanner;", "", "<init>", "()V", "TAG", "", "DEFAULT_LOOKBACK_MS", "", "MAX_IMAGES_PER_SCAN", "", "MAX_PDFS_PER_SCAN", "MIN_IMAGE_BYTES", "MIN_PDF_BYTES", "scanMutex", "Lkotlinx/coroutines/sync/Mutex;", "hasImagePermission", "", "context", "Landroid/content/Context;", "hasPdfScanAccess", "permissionsToRequest", "", "()[Ljava/lang/String;", "scanRecentMedia", "Lcom/mohit/officemsgsorter/capture/MediaScanSummary;", "groupTitle", "lookbackMillis", "(Landroid/content/Context;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectImageCandidates", "", "Lcom/mohit/officemsgsorter/capture/AutoMediaScanner$MediaCandidate;", "cutoffSeconds", "collectPdfCandidates", "MediaCandidate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class AutoMediaScanner {
    private static final long DEFAULT_LOOKBACK_MS = 86400000;
    private static final int MAX_IMAGES_PER_SCAN = 4;
    private static final int MAX_PDFS_PER_SCAN = 3;
    private static final long MIN_IMAGE_BYTES = 8000;
    private static final long MIN_PDF_BYTES = 1000;
    private static final String TAG = "TSDSSBSorter";
    public static final AutoMediaScanner INSTANCE = new AutoMediaScanner();
    private static final Mutex scanMutex = MutexKt.Mutex$default(false, 1, null);
    public static final int $stable = 8;

    private AutoMediaScanner() {
    }

    /* compiled from: AutoMediaScanner.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/mohit/officemsgsorter/capture/AutoMediaScanner$MediaCandidate;", "", "uri", "Landroid/net/Uri;", "timestampMillis", "", "docKey", "", "sourceTag", "<init>", "(Landroid/net/Uri;JLjava/lang/String;Ljava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getTimestampMillis", "()J", "getDocKey", "()Ljava/lang/String;", "getSourceTag", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final /* data */ class MediaCandidate {
        private final String docKey;
        private final String sourceTag;
        private final long timestampMillis;
        private final Uri uri;

        public static /* synthetic */ MediaCandidate copy$default(MediaCandidate mediaCandidate, Uri uri, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = mediaCandidate.uri;
            }
            if ((i & 2) != 0) {
                j = mediaCandidate.timestampMillis;
            }
            long j2 = j;
            if ((i & 4) != 0) {
                str = mediaCandidate.docKey;
            }
            String str3 = str;
            if ((i & 8) != 0) {
                str2 = mediaCandidate.sourceTag;
            }
            return mediaCandidate.copy(uri, j2, str3, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDocKey() {
            return this.docKey;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSourceTag() {
            return this.sourceTag;
        }

        public final MediaCandidate copy(Uri uri, long timestampMillis, String docKey, String sourceTag) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(docKey, "docKey");
            Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
            return new MediaCandidate(uri, timestampMillis, docKey, sourceTag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaCandidate)) {
                return false;
            }
            MediaCandidate mediaCandidate = (MediaCandidate) other;
            return Intrinsics.areEqual(this.uri, mediaCandidate.uri) && this.timestampMillis == mediaCandidate.timestampMillis && Intrinsics.areEqual(this.docKey, mediaCandidate.docKey) && Intrinsics.areEqual(this.sourceTag, mediaCandidate.sourceTag);
        }

        public int hashCode() {
            return (((((this.uri.hashCode() * 31) + Long.hashCode(this.timestampMillis)) * 31) + this.docKey.hashCode()) * 31) + this.sourceTag.hashCode();
        }

        public String toString() {
            return "MediaCandidate(uri=" + this.uri + ", timestampMillis=" + this.timestampMillis + ", docKey=" + this.docKey + ", sourceTag=" + this.sourceTag + ")";
        }

        public MediaCandidate(Uri uri, long timestampMillis, String docKey, String sourceTag) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(docKey, "docKey");
            Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
            this.uri = uri;
            this.timestampMillis = timestampMillis;
            this.docKey = docKey;
            this.sourceTag = sourceTag;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        public final String getDocKey() {
            return this.docKey;
        }

        public final String getSourceTag() {
            return this.sourceTag;
        }
    }

    public final boolean hasImagePermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 33) {
            return ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
        }
        boolean fullAccess = ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") == 0;
        boolean selectedAccess = Build.VERSION.SDK_INT >= 34 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
        return fullAccess || selectedAccess;
    }

    public final boolean hasPdfScanAccess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    public final String[] permissionsToRequest() {
        if (Build.VERSION.SDK_INT >= 34) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static /* synthetic */ Object scanRecentMedia$default(AutoMediaScanner autoMediaScanner, Context context, String str, long j, Continuation continuation, int i, Object obj) {
        long j2;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 86400000;
        }
        return autoMediaScanner.scanRecentMedia(context, str, j2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:125|126|127|128|129|130|131|132|133|134|(1:136)(14:137|100|101|102|103|104|(9:106|107|108|109|110|111|112|113|114)(1:176)|115|(1:117)|118|(2:120|121)(1:166)|122|123|(4:153|154|155|(0)(0))(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:40|41|42|43|44|45|46|(1:48)(14:49|15|16|17|18|19|(9:21|22|23|24|25|26|27|28|29)(1:87)|30|(1:32)|33|(2:35|36)(1:77)|37|38|(7:64|65|66|(1:68)|69|70|71)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01cb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01cc, code lost:
    
        r8 = r32;
        r13 = r0;
        r14 = r18;
        r10 = r19;
        r9 = r20;
        r18 = r22;
        r15 = r23;
        r11 = r24;
        r19 = r1;
        r1 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01e0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01e1, code lost:
    
        r22 = r8;
        r17 = r9;
        r23 = r10;
        r19 = r13;
        r8 = r32;
        r13 = r0;
        r10 = r19;
        r9 = r15;
        r18 = r22;
        r15 = r23;
        r19 = r1;
        r1 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01ff, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0200, code lost:
    
        r22 = r8;
        r17 = r9;
        r23 = r10;
        r19 = r13;
        r8 = r2;
        r13 = r0;
        r10 = r19;
        r9 = r15;
        r18 = r22;
        r15 = r23;
        r19 = r1;
        r1 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x03b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x03b2, code lost:
    
        r8 = r2;
        r9 = r16;
        r15 = r17;
        r16 = r18;
        r13 = r19;
        r10 = r20;
        r12 = r0;
        r17 = r23;
        r14 = r24;
        r11 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x03c6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x03c7, code lost:
    
        r23 = r10;
        r24 = r12;
        r25 = r13;
        r20 = r15;
        r8 = r2;
        r9 = r16;
        r15 = r17;
        r16 = r11;
        r13 = r14;
        r10 = r20;
        r12 = r0;
        r17 = r23;
        r14 = r24;
        r11 = r25;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0290 A[Catch: all -> 0x02cc, TRY_LEAVE, TryCatch #18 {all -> 0x02cc, blocks: (B:114:0x0252, B:115:0x0283, B:118:0x028b, B:120:0x0290), top: B:113:0x0252 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013f A[Catch: all -> 0x0516, TRY_LEAVE, TryCatch #22 {all -> 0x0516, blocks: (B:123:0x0139, B:125:0x013f), top: B:122:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0312 A[Catch: all -> 0x0512, TRY_LEAVE, TryCatch #20 {all -> 0x0512, blocks: (B:155:0x030a, B:157:0x0312), top: B:154:0x030a }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0457 A[Catch: all -> 0x0487, TRY_LEAVE, TryCatch #16 {all -> 0x0487, blocks: (B:29:0x0417, B:30:0x044a, B:33:0x0452, B:35:0x0457), top: B:28:0x0417 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0333 A[Catch: all -> 0x04be, TRY_LEAVE, TryCatch #12 {all -> 0x04be, blocks: (B:38:0x032d, B:40:0x0333), top: B:37:0x032d }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04d5 A[Catch: all -> 0x0510, TryCatch #19 {all -> 0x0510, blocks: (B:66:0x04cb, B:68:0x04d5, B:69:0x04ff), top: B:65:0x04cb }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x0196 -> B:100:0x01ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x022b -> B:103:0x023b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x037f -> B:15:0x0396). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x03f2 -> B:18:0x0400). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object scanRecentMedia(android.content.Context r30, java.lang.String r31, long r32, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.MediaScanSummary> r34) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoMediaScanner.scanRecentMedia(android.content.Context, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.mohit.officemsgsorter.capture.AutoMediaScanner.MediaCandidate> collectImageCandidates(android.content.Context r36, long r37) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoMediaScanner.collectImageCandidates(android.content.Context, long):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.mohit.officemsgsorter.capture.AutoMediaScanner.MediaCandidate> collectPdfCandidates(android.content.Context r38, long r39) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoMediaScanner.collectPdfCandidates(android.content.Context, long):java.util.List");
    }
}
