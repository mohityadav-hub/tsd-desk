package com.mohit.officemsgsorter.rules;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.io.InputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMessageAnalyzer.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mohit/officemsgsorter/rules/PhotoMessageAnalyzer;", "", "<init>", "()V", "recognizer", "Lcom/google/mlkit/vision/text/TextRecognizer;", "getRecognizer", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "recognizer$delegate", "Lkotlin/Lazy;", "noisePhrases", "", "", "railwaySignals", "recognizeText", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeSampledBitmap", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "maxDim", "", "classifyPhotoText", "Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "ocrText", "groupTitle", "classifyDocumentTextAll", "sourceTag", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class PhotoMessageAnalyzer {
    public static final PhotoMessageAnalyzer INSTANCE = new PhotoMessageAnalyzer();

    /* renamed from: recognizer$delegate, reason: from kotlin metadata */
    private static final Lazy recognizer = LazyKt.lazy(new Function0() { // from class: com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TextRecognizer recognizer_delegate$lambda$0;
            recognizer_delegate$lambda$0 = PhotoMessageAnalyzer.recognizer_delegate$lambda$0();
            return recognizer_delegate$lambda$0;
        }
    });
    private static final List<String> noisePhrases = CollectionsKt.listOf((Object[]) new String[]{"happy birthday", "hrms id", "attendance performa", "cold drink", "good morning", "good night"});
    private static final List<String> railwaySignals = CollectionsKt.listOf((Object[]) new String[]{"tsd", "ssb", "ndls", "dli", "tdl", "cprc", "ctc", "chg", "cym", "sse", "sr.de", "sr de", "dee", "dme", "control", "rake", "vande bharat", "v.b", "demu", "rail car", "spic", "detention", "detained", "trial", "shunting", "poh", "interchange", "wrp", "tandem", "copy to", "arranged", "maintenance", "coaching", "division", "railway", "shed", "northern railway", "office order", "circular", "submitted", "necessary action", "kindly"});
    public static final int $stable = 8;

    private PhotoMessageAnalyzer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextRecognizer getRecognizer() {
        return (TextRecognizer) recognizer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextRecognizer recognizer_delegate$lambda$0() {
        return TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object recognizeText(final android.graphics.Bitmap r12, kotlin.coroutines.Continuation<? super java.lang.String> r13) {
        /*
            r11 = this;
            int r0 = r12.getWidth()
            r1 = 700(0x2bc, float:9.81E-43)
            r2 = 0
            r3 = 1
            if (r3 > r0) goto Le
            if (r0 >= r1) goto Le
            r0 = r3
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 != 0) goto L21
            int r0 = r12.getHeight()
            if (r3 > r0) goto L1b
            if (r0 >= r1) goto L1b
            r0 = r3
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L1f
            goto L21
        L1f:
            r0 = r12
            goto L31
        L21:
            int r0 = r12.getWidth()
            int r0 = r0 * 2
            int r1 = r12.getHeight()
            int r1 = r1 * 2
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createScaledBitmap(r12, r0, r1, r3)
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.google.mlkit.vision.common.InputImage r1 = com.google.mlkit.vision.common.InputImage.fromBitmap(r0, r2)
            java.lang.String r2 = "fromBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r2 = 0
            r4 = r13
            r5 = 0
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)
            r6.<init>(r7, r3)
            r3 = r6
            r3.initCancellability()
            r6 = r3
            kotlinx.coroutines.CancellableContinuation r6 = (kotlinx.coroutines.CancellableContinuation) r6
            r7 = 0
            com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer r8 = com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer.INSTANCE
            com.google.mlkit.vision.text.TextRecognizer r8 = access$getRecognizer(r8)
            com.google.android.gms.tasks.Task r8 = r8.process(r1)
            com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$recognizeText$2$1 r9 = new com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$recognizeText$2$1
            r9.<init>()
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$sam$com_google_android_gms_tasks_OnSuccessListener$0 r10 = new com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$sam$com_google_android_gms_tasks_OnSuccessListener$0
            r10.<init>(r9)
            com.google.android.gms.tasks.OnSuccessListener r10 = (com.google.android.gms.tasks.OnSuccessListener) r10
            com.google.android.gms.tasks.Task r8 = r8.addOnSuccessListener(r10)
            com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$recognizeText$2$2 r9 = new com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer$recognizeText$2$2
            r9.<init>()
            com.google.android.gms.tasks.OnFailureListener r9 = (com.google.android.gms.tasks.OnFailureListener) r9
            r8.addOnFailureListener(r9)
            java.lang.Object r3 = r3.getResult()
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L86
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r13)
        L86:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer.recognizeText(android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Bitmap decodeSampledBitmap$default(PhotoMessageAnalyzer photoMessageAnalyzer, Context context, Uri uri, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1600;
        }
        return photoMessageAnalyzer.decodeSampledBitmap(context, uri, i);
    }

    public final Bitmap decodeSampledBitmap(Context context, Uri uri, int maxDim) {
        Object m6865constructorimpl;
        ContentResolver resolver;
        int w;
        int h;
        Bitmap bitmap;
        InputStream inputStream;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            PhotoMessageAnalyzer photoMessageAnalyzer = this;
            resolver = context.getContentResolver();
            BitmapFactory.Options $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u242 = new BitmapFactory.Options();
            $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u242.inJustDecodeBounds = true;
            InputStream openInputStream = resolver.openInputStream(uri);
            if (openInputStream != null) {
                inputStream = openInputStream;
                try {
                    InputStream it = inputStream;
                    BitmapFactory.decodeStream(it, null, $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u242);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                }
            }
            w = $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u242.outWidth;
            h = $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u242.outHeight;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (w > 0 && h > 0) {
            int sampleSize = 1;
            while (true) {
                if (w / sampleSize <= maxDim && h / sampleSize <= maxDim) {
                    break;
                }
                sampleSize *= 2;
            }
            BitmapFactory.Options $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u244 = new BitmapFactory.Options();
            $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u244.inSampleSize = sampleSize;
            InputStream openInputStream2 = resolver.openInputStream(uri);
            if (openInputStream2 != null) {
                inputStream = openInputStream2;
                try {
                    InputStream it2 = inputStream;
                    bitmap = BitmapFactory.decodeStream(it2, null, $this$decodeSampledBitmap_u24lambda_u246_u24lambda_u244);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } else {
                bitmap = null;
            }
            m6865constructorimpl = Result.m6865constructorimpl(bitmap);
            return (Bitmap) (Result.m6871isFailureimpl(m6865constructorimpl) ? null : m6865constructorimpl);
        }
        return null;
    }

    public final ClassificationResult classifyPhotoText(String ocrText, String groupTitle) {
        Intrinsics.checkNotNullParameter(ocrText, "ocrText");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        return (ClassificationResult) CollectionsKt.firstOrNull((List) classifyDocumentTextAll(ocrText, groupTitle, "PHOTO"));
    }

    public static /* synthetic */ List classifyDocumentTextAll$default(PhotoMessageAnalyzer photoMessageAnalyzer, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "PHOTO";
        }
        return photoMessageAnalyzer.classifyDocumentTextAll(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x034f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.mohit.officemsgsorter.rules.ClassificationResult> classifyDocumentTextAll(java.lang.String r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer.classifyDocumentTextAll(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }
}
