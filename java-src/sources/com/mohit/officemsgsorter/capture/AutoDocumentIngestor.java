package com.mohit.officemsgsorter.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: AutoDocumentIngestor.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0011J:\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0014J<\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0018J<\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mohit/officemsgsorter/capture/AutoDocumentIngestor;", "", "<init>", "()V", "TAG", "", "ingestOcrText", "Lcom/mohit/officemsgsorter/capture/AutoIngestSummary;", "context", "Landroid/content/Context;", "ocrText", "groupTitle", "sourceTag", "timestampMillis", "", "previewBitmap", "Landroid/graphics/Bitmap;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLandroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ingestBitmap", "bitmap", "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ingestImageUri", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ingestPdfUri", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class AutoDocumentIngestor {
    public static final int $stable = 0;
    public static final AutoDocumentIngestor INSTANCE = new AutoDocumentIngestor();
    private static final String TAG = "TSDSSBSorter";

    private AutoDocumentIngestor() {
    }

    public static /* synthetic */ Object ingestOcrText$default(AutoDocumentIngestor autoDocumentIngestor, Context context, String str, String str2, String str3, long j, Bitmap bitmap, Continuation continuation, int i, Object obj) {
        long j2;
        Bitmap bitmap2;
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = System.currentTimeMillis();
        }
        if ((i & 32) == 0) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = null;
        }
        return autoDocumentIngestor.ingestOcrText(context, str, str2, str3, j2, bitmap2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x013a -> B:12:0x014d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ingestOcrText(android.content.Context r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, long r32, android.graphics.Bitmap r34, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.AutoIngestSummary> r35) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoDocumentIngestor.ingestOcrText(android.content.Context, java.lang.String, java.lang.String, java.lang.String, long, android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object ingestBitmap$default(AutoDocumentIngestor autoDocumentIngestor, Context context, Bitmap bitmap, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        String str3;
        long j2;
        if ((i & 8) == 0) {
            str3 = str2;
        } else {
            str3 = "PHOTO";
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = System.currentTimeMillis();
        }
        return autoDocumentIngestor.ingestBitmap(context, bitmap, str, str3, j2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|8|17|18|(1:20)|21|(1:23)(1:24)))|32|6|7|8|17|18|(0)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        r10 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m6865constructorimpl(kotlin.ResultKt.createFailure(r0));
        r3 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ingestBitmap(android.content.Context r23, android.graphics.Bitmap r24, java.lang.String r25, java.lang.String r26, long r27, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.AutoIngestSummary> r29) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoDocumentIngestor.ingestBitmap(android.content.Context, android.graphics.Bitmap, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object ingestImageUri$default(AutoDocumentIngestor autoDocumentIngestor, Context context, Uri uri, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        String str3;
        long j2;
        if ((i & 8) == 0) {
            str3 = str2;
        } else {
            str3 = "PHOTO";
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = System.currentTimeMillis();
        }
        return autoDocumentIngestor.ingestImageUri(context, uri, str, str3, j2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ingestImageUri(android.content.Context r22, android.net.Uri r23, java.lang.String r24, java.lang.String r25, long r26, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.AutoIngestSummary> r28) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoDocumentIngestor.ingestImageUri(android.content.Context, android.net.Uri, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object ingestPdfUri$default(AutoDocumentIngestor autoDocumentIngestor, Context context, Uri uri, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        String str3;
        long j2;
        if ((i & 8) == 0) {
            str3 = str2;
        } else {
            str3 = "PDF";
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = System.currentTimeMillis();
        }
        return autoDocumentIngestor.ingestPdfUri(context, uri, str, str3, j2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|72|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0093, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0094, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m6865constructorimpl(kotlin.ResultKt.createFailure(r0));
        r3 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ea A[Catch: all -> 0x00f4, TryCatch #3 {all -> 0x00f4, blocks: (B:18:0x00de, B:20:0x00ea, B:21:0x00f0), top: B:17:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011a A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:30:0x0111, B:32:0x011a, B:33:0x0120), top: B:29:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ingestPdfUri(android.content.Context r19, android.net.Uri r20, java.lang.String r21, java.lang.String r22, long r23, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.capture.AutoIngestSummary> r25) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.capture.AutoDocumentIngestor.ingestPdfUri(android.content.Context, android.net.Uri, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
