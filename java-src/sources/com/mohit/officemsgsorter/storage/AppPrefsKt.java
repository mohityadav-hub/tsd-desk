package com.mohit.officemsgsorter.storage;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import com.mohit.officemsgsorter.rules.SubTypes;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: AppPrefs.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010\u001f\u001a\u0016\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\"\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"toSavedEntity", "Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "groupTitle", "", "rawBody", "timestampMillis", "", "nonSenderPrefixes", "", "stripLeadingSenderPrefix", "normalizeBodyForDedup", "tokenSimilarity", "", "a", "b", "genericPrimaryIds", "updateOrFinalRegex", "Lkotlin/text/Regex;", "hasConcretePrimaryId", "", "id", "isSameOrEditedMessage", "existing", "incoming", "dbWriteMutex", "Lkotlinx/coroutines/sync/Mutex;", "upsertSmart", "dao", "Lcom/mohit/officemsgsorter/storage/MessageDao;", "entity", "(Lcom/mohit/officemsgsorter/storage/MessageDao;Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deduplicateExistingMessages", "", "(Lcom/mohit/officemsgsorter/storage/MessageDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class AppPrefsKt {
    private static final Set<String> nonSenderPrefixes = SetsKt.setOf((Object[]) new String[]{NotificationCompat.CATEGORY_MESSAGE, "msg no", "message", "message no", "messagea", "m", "from", "to", "dt", "date", "sub", "subject", "ref", "reference", "cc", "train", "train no", "t.no", "t no", "truck", "truck no", "rake", "rake no", "div", "div/section", "section", "current location", "location", "note", "remark", "remarks", "attention", "time", "dep", "arr", "ic", "loco", "spic", "vb", "demu", "case", "incident", "detention", "report", "alert", "info", "shunting", "shunting program", "shunting programme"});
    private static final Set<String> genericPrimaryIds = SetsKt.setOf((Object[]) new String[]{"MSG", "VB Position", "DEMU Position", "H2 Position", "FLEET Position", SubTypes.TT_WRP, "Incident", "Road Truck", "Scratch Rake", "Rake Swap", "Trial Stock", "POH Stock", "Stock Move", "Stock"});
    private static final Regex updateOrFinalRegex = new Regex("\\b(final|modified|modify|revised|revise|updated|update|amended|amend|corrected|correction|superseded|supersede|instead\\s+of|read\\s+as)\\b", RegexOption.IGNORE_CASE);
    private static final Mutex dbWriteMutex = MutexKt.Mutex$default(false, 1, null);

    public static /* synthetic */ SavedMessageEntity toSavedEntity$default(ClassificationResult classificationResult, String str, String str2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return toSavedEntity(classificationResult, str, str2, j);
    }

    public static final SavedMessageEntity toSavedEntity(ClassificationResult $this$toSavedEntity, String groupTitle, String rawBody, long timestampMillis) {
        Intrinsics.checkNotNullParameter($this$toSavedEntity, "<this>");
        Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        String normalized = normalizeBodyForDedup(rawBody);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = ($this$toSavedEntity.getBucket() + "|" + normalized).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        String digest2 = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mohit.officemsgsorter.storage.AppPrefsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence savedEntity$lambda$0;
                savedEntity$lambda$0 = AppPrefsKt.toSavedEntity$lambda$0(((Byte) obj).byteValue());
                return savedEntity$lambda$0;
            }
        }, 30, (Object) null);
        return new SavedMessageEntity(0L, $this$toSavedEntity.getBucket().name(), $this$toSavedEntity.getSubType(), $this$toSavedEntity.getPrimaryId(), $this$toSavedEntity.getRouteOrLocation(), $this$toSavedEntity.getMetricOrTime(), $this$toSavedEntity.getExtraTag(), groupTitle, StringsKt.trim((CharSequence) rawBody).toString(), digest2, timestampMillis, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toSavedEntity$lambda$0(byte it) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea A[LOOP:0: B:24:0x0098->B:34:0x00ea, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String stripLeadingSenderPrefix(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.AppPrefsKt.stripLeadingSenderPrefix(java.lang.String):java.lang.String");
    }

    public static final String normalizeBodyForDedup(String rawBody) {
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        String lowerCase = stripLeadingSenderPrefix(rawBody).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(lowerCase, " ")).toString();
    }

    private static final double tokenSimilarity(String a, String b) {
        String normA = normalizeBodyForDedup(a);
        String normB = normalizeBodyForDedup(b);
        if (Intrinsics.areEqual(normA, normB)) {
            return 1.0d;
        }
        int intersection = 0;
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) normA, new char[]{' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List tokensA = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = StringsKt.split$default((CharSequence) normB, new char[]{' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv2;
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List tokensB = (List) destination$iv$iv2;
        if (tokensA.isEmpty() || tokensB.isEmpty()) {
            return 0.0d;
        }
        Set setA = CollectionsKt.toSet(tokensA);
        Set setB = CollectionsKt.toSet(tokensB);
        Set $this$count$iv = setA;
        if (!($this$count$iv instanceof Collection) || !$this$count$iv.isEmpty()) {
            intersection = 0;
            for (Object element$iv : $this$count$iv) {
                String it3 = (String) element$iv;
                if (setB.contains(it3) && (intersection = intersection + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int union = RangesKt.coerceAtLeast((setA.size() + setB.size()) - intersection, 1);
        return intersection / union;
    }

    private static final boolean hasConcretePrimaryId(String id) {
        String clean = StringsKt.trim((CharSequence) id).toString();
        return (clean.length() > 0) && !genericPrimaryIds.contains(clean);
    }

    private static final boolean isSameOrEditedMessage(SavedMessageEntity existing, SavedMessageEntity incoming) {
        if (!Intrinsics.areEqual(existing.getBucket(), incoming.getBucket())) {
            return false;
        }
        if (Intrinsics.areEqual(existing.getContentHash(), incoming.getContentHash())) {
            return true;
        }
        String normExisting = normalizeBodyForDedup(existing.getRawMessage());
        String normIncoming = normalizeBodyForDedup(incoming.getRawMessage());
        if (Intrinsics.areEqual(normExisting, normIncoming)) {
            return true;
        }
        double sim = tokenSimilarity(normExisting, normIncoming);
        boolean sameConcreteId = hasConcretePrimaryId(incoming.getPrimaryId()) && Intrinsics.areEqual(existing.getPrimaryId(), incoming.getPrimaryId());
        boolean sameRoute = !StringsKt.isBlank(existing.getRouteOrLocation()) && StringsKt.equals(existing.getRouteOrLocation(), incoming.getRouteOrLocation(), true);
        boolean isMarkedFinalOrModified = updateOrFinalRegex.containsMatchIn(incoming.getRawMessage());
        long timeDiff = Math.abs(incoming.getTimestamp() - existing.getTimestamp());
        if (timeDiff <= 2000 && (sameConcreteId || sim >= 0.6d)) {
            return true;
        }
        if (Intrinsics.areEqual(incoming.getBucket(), "MSG_NO_FROM_TO") && sameConcreteId && timeDiff <= 64800000) {
            return true;
        }
        if (sameConcreteId && timeDiff <= 64800000 && (isMarkedFinalOrModified || sameRoute || sim >= 0.45d)) {
            return true;
        }
        if (timeDiff > 7200000 || !isMarkedFinalOrModified || (!sameRoute && sim < 0.35d)) {
            return timeDiff <= 900000 && sim >= 0.75d;
        }
        return true;
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Failed to apply debug info
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnoreUnknown(TypeUpdate.java:74)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
     */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x02ab: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$f$withLock' int)]), block:B:97:0x02a9 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x006a: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:130:0x0068 */
    public static final java.lang.Object upsertSmart(com.mohit.officemsgsorter.storage.MessageDao r29, com.mohit.officemsgsorter.storage.SavedMessageEntity r30, kotlin.coroutines.Continuation<? super java.lang.Long> r31) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.AppPrefsKt.upsertSmart(com.mohit.officemsgsorter.storage.MessageDao, com.mohit.officemsgsorter.storage.SavedMessageEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|8))|533|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0260, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0a39 A[Catch: all -> 0x0b81, TRY_LEAVE, TryCatch #14 {all -> 0x0b81, blocks: (B:103:0x0a33, B:105:0x0a39), top: B:102:0x0a33 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0645 A[Catch: all -> 0x0d8c, TryCatch #20 {all -> 0x0d8c, blocks: (B:381:0x0611, B:226:0x0645, B:227:0x064d, B:229:0x0653, B:233:0x066c, B:235:0x0689, B:239:0x06c7, B:248:0x072c, B:255:0x0694, B:256:0x0698, B:258:0x069e, B:260:0x06af, B:274:0x079b, B:275:0x07a0, B:277:0x07b9, B:280:0x07c5, B:282:0x07ce, B:286:0x080f, B:287:0x0817, B:289:0x081d, B:293:0x0835, B:295:0x084f, B:299:0x0881, B:305:0x08e3, B:312:0x085a, B:313:0x085e, B:315:0x0864, B:324:0x094e, B:325:0x0953, B:326:0x0956, B:327:0x095e, B:329:0x0964, B:334:0x098a, B:336:0x098e, B:338:0x099d, B:340:0x09ab, B:366:0x07db, B:367:0x07df, B:369:0x07e5, B:218:0x061c, B:219:0x0620, B:221:0x0626, B:157:0x0bd0, B:158:0x0be0, B:160:0x0be6, B:165:0x0bfb, B:171:0x0bff), top: B:380:0x0611 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0c36 A[Catch: all -> 0x0d84, TryCatch #17 {all -> 0x0d84, blocks: (B:20:0x0c30, B:22:0x0c36, B:23:0x0c43), top: B:19:0x0c30 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x02a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0d6a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0b07 A[Catch: all -> 0x0b35, TRY_LEAVE, TryCatch #10 {all -> 0x0b35, blocks: (B:97:0x0afb, B:99:0x0b07), top: B:96:0x0afb }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0aee -> B:92:0x0afb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x0567 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x0590 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0719 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x0782 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:277:0x08d1 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:284:0x0936 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:320:0x0a2d -> B:97:0x0a33). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:379:0x04ec -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:408:0x0412 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:422:0x0330 -> B:141:0x0b77). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0d51 -> B:16:0x0d54). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0d5c -> B:18:0x0c30). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object deduplicateExistingMessages(com.mohit.officemsgsorter.storage.MessageDao r58, kotlin.coroutines.Continuation<? super java.lang.Integer> r59) {
        /*
            Method dump skipped, instructions count: 3518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.storage.AppPrefsKt.deduplicateExistingMessages(com.mohit.officemsgsorter.storage.MessageDao, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
