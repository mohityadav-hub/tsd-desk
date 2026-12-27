package com.mohit.officemsgsorter.storage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import com.mohit.officemsgsorter.rules.DeskHelpers;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: BackupAndExportManager.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u0012J\\\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u0012H\u0086@¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/mohit/officemsgsorter/storage/BackupAndExportManager;", "", "<init>", "()V", "createAndShareCsv", "", "context", "Landroid/content/Context;", "titleSlug", "", "messages", "", "Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "pinnedIds", "", "", "doneIds", "remarks", "", "writeCsvToUri", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeJsonBackupToUri", "", "dao", "Lcom/mohit/officemsgsorter/storage/MessageDao;", "(Landroid/content/Context;Landroid/net/Uri;Lcom/mohit/officemsgsorter/storage/MessageDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreJsonBackupFromUri", "Lcom/mohit/officemsgsorter/storage/RestoreSummary;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class BackupAndExportManager {
    public static final int $stable = 0;
    public static final BackupAndExportManager INSTANCE = new BackupAndExportManager();

    private BackupAndExportManager() {
    }

    public final boolean createAndShareCsv(Context context, String titleSlug, List<SavedMessageEntity> messages, Set<Long> pinnedIds, Set<Long> doneIds, Map<Long, String> remarks) {
        Object m6865constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleSlug, "titleSlug");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(pinnedIds, "pinnedIds");
        Intrinsics.checkNotNullParameter(doneIds, "doneIds");
        Intrinsics.checkNotNullParameter(remarks, "remarks");
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupAndExportManager backupAndExportManager = this;
            String csv = DeskHelpers.buildCsvExport$default(DeskHelpers.INSTANCE, messages, pinnedIds, doneIds, remarks, null, 16, null);
            File $this$createAndShareCsv_u24lambda_u243_u24lambda_u240 = new File(context.getCacheDir(), "exports");
            if (!$this$createAndShareCsv_u24lambda_u243_u24lambda_u240.exists()) {
                $this$createAndShareCsv_u24lambda_u243_u24lambda_u240.mkdirs();
            }
            String stamp = new SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(new Date());
            String take = StringsKt.take(new Regex("[^A-Za-z0-9_-]").replace(titleSlug, "_"), 24);
            if (StringsKt.isBlank(take)) {
                take = "TSD_Desk";
            }
            String safeSlug = take;
            File file = new File($this$createAndShareCsv_u24lambda_u243_u24lambda_u240, safeSlug + "_" + stamp + ".csv");
            FilesKt.writeText(file, csv, Charsets.UTF_8);
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
            Intent $this$createAndShareCsv_u24lambda_u243_u24lambda_u242 = new Intent("android.intent.action.SEND");
            $this$createAndShareCsv_u24lambda_u243_u24lambda_u242.setType("text/csv");
            $this$createAndShareCsv_u24lambda_u243_u24lambda_u242.putExtra("android.intent.extra.STREAM", uri);
            $this$createAndShareCsv_u24lambda_u243_u24lambda_u242.putExtra("android.intent.extra.SUBJECT", "TSD Desk Export (" + stamp + ")");
            $this$createAndShareCsv_u24lambda_u243_u24lambda_u242.addFlags(1);
            context.startActivity(Intent.createChooser($this$createAndShareCsv_u24lambda_u243_u24lambda_u242, "Share CSV Report"));
            m6865constructorimpl = Result.m6865constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6871isFailureimpl(m6865constructorimpl)) {
            m6865constructorimpl = false;
        }
        return ((Boolean) m6865constructorimpl).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object writeCsvToUri(android.content.Context r13, android.net.Uri r14, java.util.List<com.mohit.officemsgsorter.storage.SavedMessageEntity> r15, java.util.Set<java.lang.Long> r16, java.util.Set<java.lang.Long> r17, java.util.Map<java.lang.Long, java.lang.String> r18, kotlin.coroutines.Continuation<? super java.lang.Boolean> r19) {
        /*
            r12 = this;
            r1 = 0
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5b
            r0 = r12
            com.mohit.officemsgsorter.storage.BackupAndExportManager r0 = (com.mohit.officemsgsorter.storage.BackupAndExportManager) r0     // Catch: java.lang.Throwable -> L5b
            r2 = r0
            r3 = 0
            com.mohit.officemsgsorter.rules.DeskHelpers r4 = com.mohit.officemsgsorter.rules.DeskHelpers.INSTANCE     // Catch: java.lang.Throwable -> L5b
            r10 = 16
            r11 = 0
            r9 = 0
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            java.lang.String r0 = com.mohit.officemsgsorter.rules.DeskHelpers.buildCsvExport$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L5b
            r4 = r0
            android.content.ContentResolver r0 = r13.getContentResolver()     // Catch: java.lang.Throwable -> L5b
            r5 = r14
            java.io.OutputStream r0 = r0.openOutputStream(r14)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L54
            r6 = r0
            java.io.Closeable r6 = (java.io.Closeable) r6     // Catch: java.lang.Throwable -> L59
            r0 = r6
            java.io.OutputStream r0 = (java.io.OutputStream) r0     // Catch: java.lang.Throwable -> L4b
            r7 = 0
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L4b
            byte[] r8 = r4.getBytes(r8)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r9 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)     // Catch: java.lang.Throwable -> L4b
            r0.write(r8)     // Catch: java.lang.Throwable -> L4b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r6, r0)     // Catch: java.lang.Throwable -> L59
            r0 = 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Throwable -> L59
            java.lang.Object r0 = kotlin.Result.m6865constructorimpl(r0)     // Catch: java.lang.Throwable -> L59
            goto L67
        L4b:
            r0 = move-exception
            r7 = r0
            throw r7     // Catch: java.lang.Throwable -> L4e
        L4e:
            r0 = move-exception
            r8 = r0
            kotlin.io.CloseableKt.closeFinally(r6, r7)     // Catch: java.lang.Throwable -> L59
            throw r8     // Catch: java.lang.Throwable -> L59
        L54:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)     // Catch: java.lang.Throwable -> L59
            return r0
        L59:
            r0 = move-exception
            goto L5d
        L5b:
            r0 = move-exception
            r5 = r14
        L5d:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6865constructorimpl(r0)
        L67:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            boolean r2 = kotlin.Result.m6871isFailureimpl(r0)
            if (r2 == 0) goto L72
            r0 = r1
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.BackupAndExportManager.writeCsvToUri(android.content.Context, android.net.Uri, java.util.List, java.util.Set, java.util.Set, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #2 {all -> 0x0176, blocks: (B:15:0x0068, B:16:0x00a7, B:18:0x00ad, B:64:0x0055), top: B:63:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013f A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #0 {all -> 0x0173, blocks: (B:21:0x00e9, B:25:0x010f, B:37:0x011f, B:39:0x013f, B:43:0x0157, B:53:0x016d, B:54:0x0170, B:41:0x0141, B:49:0x016a), top: B:20:0x00e9, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object writeJsonBackupToUri(android.content.Context r39, android.net.Uri r40, com.mohit.officemsgsorter.storage.MessageDao r41, kotlin.coroutines.Continuation<? super java.lang.Integer> r42) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.BackupAndExportManager.writeJsonBackupToUri(android.content.Context, android.net.Uri, com.mohit.officemsgsorter.storage.MessageDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|122|6|7|8|(2:(1:113)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x005d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x024d A[Catch: all -> 0x0293, TryCatch #1 {all -> 0x0293, blocks: (B:16:0x0241, B:18:0x024d, B:20:0x0253, B:21:0x025a, B:23:0x0260, B:24:0x0267, B:26:0x0273), top: B:15:0x0241 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018c A[Catch: all -> 0x02d1, TRY_LEAVE, TryCatch #0 {all -> 0x02d1, blocks: (B:29:0x0186, B:31:0x018c), top: B:28:0x0186 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02ea A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x023b -> B:15:0x0241). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreJsonBackupFromUri(android.content.Context r35, android.net.Uri r36, com.mohit.officemsgsorter.storage.MessageDao r37, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.storage.RestoreSummary> r38) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.BackupAndExportManager.restoreJsonBackupFromUri(android.content.Context, android.net.Uri, com.mohit.officemsgsorter.storage.MessageDao, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
