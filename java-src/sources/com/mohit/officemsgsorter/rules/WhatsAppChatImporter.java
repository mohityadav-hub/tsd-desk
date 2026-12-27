package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: WhatsAppChatImporter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mohit/officemsgsorter/rules/WhatsAppChatImporter;", "", "<init>", "()V", "lineHeaderDash", "Lkotlin/text/Regex;", "lineHeaderBracket", "dateFormats", "", "", "readChatTextFromUri", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "importChatText", "Lcom/mohit/officemsgsorter/rules/ImportSummary;", "rawChat", "groupTitle", "sinceMillis", "", "dao", "Lcom/mohit/officemsgsorter/storage/MessageDao;", "(Ljava/lang/String;Ljava/lang/String;JLcom/mohit/officemsgsorter/storage/MessageDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseExportTimestamp", "datePart", "timePart", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class WhatsAppChatImporter {
    public static final WhatsAppChatImporter INSTANCE = new WhatsAppChatImporter();
    private static final Regex lineHeaderDash = new Regex("^(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\s*-\\s*(.*)$", RegexOption.IGNORE_CASE);
    private static final Regex lineHeaderBracket = new Regex("^\\[(\\d{1,2}/\\d{1,2}/\\d{2,4}),\\s*(\\d{1,2}:\\d{2}(?::\\d{2})?(?:[\\s\\u202F\\u00A0]*[ap]m)?)\\]\\s*(.*)$", RegexOption.IGNORE_CASE);
    private static final List<String> dateFormats = CollectionsKt.listOf((Object[]) new String[]{"dd/MM/yy hh:mm a", "dd/MM/yyyy hh:mm a", "dd/MM/yy hh:mm:ss a", "dd/MM/yyyy hh:mm:ss a", "dd/MM/yy HH:mm", "dd/MM/yyyy HH:mm", "dd/MM/yy HH:mm:ss", "dd/MM/yyyy HH:mm:ss"});
    public static final int $stable = 8;

    private WhatsAppChatImporter() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String readChatTextFromUri(android.content.Context r19, android.net.Uri r20) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.WhatsAppChatImporter.readChatTextFromUri(android.content.Context, android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r6v9, types: [T, java.lang.Long] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x020f -> B:12:0x0217). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01c1 -> B:15:0x01d3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object importChatText(java.lang.String r27, java.lang.String r28, long r29, com.mohit.officemsgsorter.storage.MessageDao r31, kotlin.coroutines.Continuation<? super com.mohit.officemsgsorter.rules.ImportSummary> r32) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.WhatsAppChatImporter.importChatText(java.lang.String, java.lang.String, long, com.mohit.officemsgsorter.storage.MessageDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void importChatText$flushCurrent(Ref.ObjectRef<Long> objectRef, List<String> list, List<ParsedEntry> list2) {
        Long l = objectRef.element;
        if (l == null) {
            return;
        }
        long ts = l.longValue();
        if (!list.isEmpty()) {
            String joined = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, null, 62, null)).toString();
            if (!StringsKt.isBlank(joined)) {
                list2.add(new ParsedEntry(ts, joined));
            }
        }
        objectRef.element = null;
        list.clear();
    }

    private final Long parseExportTimestamp(String datePart, String timePart) {
        Date date;
        String obj = StringsKt.trim((CharSequence) new Regex("\\s+").replace(StringsKt.replace$default(StringsKt.replace$default(timePart, (char) 8239, ' ', false, 4, (Object) null), Typography.nbsp, ' ', false, 4, (Object) null), " ")).toString();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String cleanTime = obj.toUpperCase(US);
        Intrinsics.checkNotNullExpressionValue(cleanTime, "toUpperCase(...)");
        String combined = datePart + " " + cleanTime;
        Iterator<String> it = dateFormats.iterator();
        while (it.hasNext()) {
            String pattern = it.next();
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.US);
                sdf.setLenient(false);
                date = sdf.parse(combined);
            } catch (Exception e) {
            }
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            continue;
        }
        return null;
    }
}
