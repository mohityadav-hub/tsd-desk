package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: DeskHelpers.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eJ \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0014\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\"\u001a\u00020\u000eJN\u0010#\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0*2\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002J\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u000eJ\u0010\u00102\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/mohit/officemsgsorter/rules/DeskHelpers;", "", "<init>", "()V", "markdownCleanRegex", "Lkotlin/text/Regex;", "whitespaceRegex", "rakeRegex", "icFallbackRegex", "dtcRegex", "coachRegex", "phoneRegex", "parseGroupKeywords", "", "", "raw", "fallback", "matchesShift", "", "timestampMillis", "", "shift", "Lcom/mohit/officemsgsorter/rules/DutyShift;", "timeZone", "Ljava/util/TimeZone;", "shiftLabelForTimestamp", "parseCustomKeywordRules", "Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "serializeCustomKeywordRules", "rules", "extractMessageHighlights", "Lcom/mohit/officemsgsorter/rules/ExtractedMessageHighlights;", "rawMessage", "extractPhoneNumbers", "text", "buildCsvExport", "messages", "Lcom/mohit/officemsgsorter/storage/SavedMessageEntity;", "pinnedIds", "", "doneIds", "remarks", "", "escapeCsv", "value", "buildJsonBackup", "bundle", "Lcom/mohit/officemsgsorter/rules/BackupBundle;", "parseJsonBackup", "jsonText", "jsonString", "MiniJsonParser", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class DeskHelpers {
    public static final DeskHelpers INSTANCE = new DeskHelpers();
    private static final Regex markdownCleanRegex = new Regex("[*_~`]");
    private static final Regex whitespaceRegex = new Regex("\\s+");
    private static final Regex rakeRegex = new Regex("(?i)\\bRake(?:\\s*No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9][A-Z0-9/\\-\\s]{1,17}?)(?=[,\\n.;)]|$)");
    private static final Regex icFallbackRegex = new Regex("(?i)\\b(IC[\\s\\-]?\\d{4})\\b");
    private static final Regex dtcRegex = new Regex("(?i)\\bDTC(?:\\s*No\\.?)?\\s*[:\\-]?\\s*(\\d{5,7}(?:/\\d{2,6})?)");
    private static final Regex coachRegex = new Regex("(?i)\\bCoach(?:\\s*No\\.?)?\\s*[:\\-]?\\s*((?:[A-Z]{1,3}\\-?\\d{1,4}|\\d{5,7})(?:\\s*/\\s*(?:[A-Z]{1,3}\\-?\\d{1,4}|\\d{5,7}))?)");
    private static final Regex phoneRegex = new Regex("(?i)(?:(?:\\+?91[\\s\\-]?)?\\b([6-9]\\d{9})\\b|\\b(?:Mob|Ph|Phone|Contact|CUG)\\.?\\s*[:\\-]?\\s*(?:\\+?91[\\s\\-]?)?([6-9]\\d{9})\\b)");
    public static final int $stable = 8;

    /* compiled from: DeskHelpers.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DutyShift.values().length];
            try {
                iArr[DutyShift.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[DutyShift.MORNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[DutyShift.EVENING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[DutyShift.NIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeskHelpers() {
    }

    public static /* synthetic */ List parseGroupKeywords$default(DeskHelpers deskHelpers, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = AppPrefs.DEFAULT_GROUP_KEYWORD;
        }
        return deskHelpers.parseGroupKeywords(str, str2);
    }

    public final List<String> parseGroupKeywords(String raw, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) (raw == null ? "" : raw), new char[]{',', '\n', ';'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            String it3 = (String) e$iv;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = it3.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set$iv.add(lowerCase)) {
                list$iv.add(e$iv);
            }
        }
        ArrayList tokens = list$iv;
        ArrayList arrayList = tokens;
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOf(fallback);
        }
        return arrayList;
    }

    public static /* synthetic */ boolean matchesShift$default(DeskHelpers deskHelpers, long j, DutyShift dutyShift, TimeZone timeZone, int i, Object obj) {
        if ((i & 4) != 0) {
            timeZone = TimeZone.getDefault();
        }
        return deskHelpers.matchesShift(j, dutyShift, timeZone);
    }

    public final boolean matchesShift(long timestampMillis, DutyShift shift, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(shift, "shift");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        if (shift == DutyShift.ALL) {
            return true;
        }
        Calendar $this$matchesShift_u24lambda_u244 = Calendar.getInstance(timeZone);
        $this$matchesShift_u24lambda_u244.setTimeInMillis(timestampMillis);
        int hour = $this$matchesShift_u24lambda_u244.get(11);
        switch (WhenMappings.$EnumSwitchMapping$0[shift.ordinal()]) {
            case 1:
                return true;
            case 2:
                return 8 <= hour && hour < 16;
            case 3:
                return 16 <= hour && hour < 24;
            case 4:
                return hour >= 0 && hour < 8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ String shiftLabelForTimestamp$default(DeskHelpers deskHelpers, long j, TimeZone timeZone, int i, Object obj) {
        if ((i & 2) != 0) {
            timeZone = TimeZone.getDefault();
        }
        return deskHelpers.shiftLabelForTimestamp(j, timeZone);
    }

    public final String shiftLabelForTimestamp(long timestampMillis, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Calendar $this$shiftLabelForTimestamp_u24lambda_u245 = Calendar.getInstance(timeZone);
        $this$shiftLabelForTimestamp_u24lambda_u245.setTimeInMillis(timestampMillis);
        int hour = $this$shiftLabelForTimestamp_u24lambda_u245.get(11);
        if (8 <= hour && hour < 16) {
            return "Morning (08-16)";
        }
        return 16 <= hour && hour < 24 ? "Evening (16-24)" : "Night (00-08)";
    }

    public final List<CustomKeywordRule> parseCustomKeywordRules(String raw) {
        String str = raw;
        return str == null || StringsKt.isBlank(str) ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.distinctBy(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(raw), new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String parseCustomKeywordRules$lambda$6;
                parseCustomKeywordRules$lambda$6 = DeskHelpers.parseCustomKeywordRules$lambda$6((String) obj);
                return parseCustomKeywordRules$lambda$6;
            }
        }), new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean parseCustomKeywordRules$lambda$7;
                parseCustomKeywordRules$lambda$7 = DeskHelpers.parseCustomKeywordRules$lambda$7((String) obj);
                return Boolean.valueOf(parseCustomKeywordRules$lambda$7);
            }
        }), new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CustomKeywordRule parseCustomKeywordRules$lambda$9;
                parseCustomKeywordRules$lambda$9 = DeskHelpers.parseCustomKeywordRules$lambda$9((String) obj);
                return parseCustomKeywordRules$lambda$9;
            }
        }), new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair parseCustomKeywordRules$lambda$10;
                parseCustomKeywordRules$lambda$10 = DeskHelpers.parseCustomKeywordRules$lambda$10((CustomKeywordRule) obj);
                return parseCustomKeywordRules$lambda$10;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseCustomKeywordRules$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseCustomKeywordRules$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, '|', false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomKeywordRule parseCustomKeywordRules$lambda$9(String line) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(line, "line");
        int idx = StringsKt.lastIndexOf$default((CharSequence) line, '|', 0, false, 6, (Object) null);
        String substring = line.substring(0, idx);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String kw = StringsKt.trim((CharSequence) substring).toString();
        String substring2 = line.substring(idx + 1);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        String bucketName = StringsKt.trim((CharSequence) substring2).toString();
        Iterable $this$firstOrNull$iv = MainBucket.getEntries();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                MainBucket it2 = (MainBucket) element$iv;
                if (Intrinsics.areEqual(it2.name(), bucketName)) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        MainBucket bucket = (MainBucket) element$iv;
        if (bucket != null && kw.length() >= 2) {
            return new CustomKeywordRule(kw, bucket);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parseCustomKeywordRules$lambda$10(CustomKeywordRule it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String keyword = it.getKeyword();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = keyword.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return TuplesKt.to(lowerCase, it.getBucket());
    }

    public final String serializeCustomKeywordRules(List<CustomKeywordRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        List<CustomKeywordRule> $this$distinctBy$iv = rules;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            CustomKeywordRule it = (CustomKeywordRule) e$iv;
            String keyword = it.getKeyword();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = keyword.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set$iv.add(TuplesKt.to(lowerCase, it.getBucket()))) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        return CollectionsKt.joinToString$default($this$distinctBy$iv2, "\n", null, null, 0, null, new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence serializeCustomKeywordRules$lambda$12;
                serializeCustomKeywordRules$lambda$12 = DeskHelpers.serializeCustomKeywordRules$lambda$12((CustomKeywordRule) obj);
                return serializeCustomKeywordRules$lambda$12;
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence serializeCustomKeywordRules$lambda$12(CustomKeywordRule it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) StringsKt.replace$default(it.getKeyword(), "|", " ", false, 4, (Object) null)).toString() + "|" + it.getBucket().name();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mohit.officemsgsorter.rules.ExtractedMessageHighlights extractMessageHighlights(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "rawMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r0 = r15
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            kotlin.text.Regex r1 = com.mohit.officemsgsorter.rules.DeskHelpers.markdownCleanRegex
            java.lang.String r2 = ""
            java.lang.String r0 = r1.replace(r0, r2)
            kotlin.text.Regex r1 = com.mohit.officemsgsorter.rules.DeskHelpers.rakeRegex
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            r4 = 2
            r5 = 0
            kotlin.sequences.Sequence r1 = kotlin.text.Regex.findAll$default(r1, r2, r3, r4, r5)
            com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda1 r2 = new com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda1
            r2.<init>()
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.mapNotNull(r1, r2)
            java.lang.Object r1 = kotlin.sequences.SequencesKt.firstOrNull(r1)
            java.lang.String r1 = (java.lang.String) r1
            kotlin.text.Regex r2 = com.mohit.officemsgsorter.rules.DeskHelpers.icFallbackRegex
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            kotlin.text.MatchResult r2 = kotlin.text.Regex.find$default(r2, r6, r3, r4, r5)
            r6 = 1
            if (r2 == 0) goto L67
        L3d:
            java.util.List r2 = r2.getGroupValues()
            if (r2 == 0) goto L67
        L44:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r6)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L67
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r8 = r2.toUpperCase(r7)
            java.lang.String r2 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            if (r8 == 0) goto L67
        L5b:
            r12 = 4
            r13 = 0
            java.lang.String r9 = " "
            java.lang.String r10 = ""
            r11 = 0
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r8, r9, r10, r11, r12, r13)
            goto L68
        L67:
            r2 = r5
        L68:
            if (r1 != 0) goto L6d
            r7 = r2
            goto L6e
        L6d:
            r7 = r1
        L6e:
            kotlin.text.Regex r8 = com.mohit.officemsgsorter.rules.DeskHelpers.dtcRegex
            r9 = r0
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            kotlin.text.MatchResult r8 = kotlin.text.Regex.find$default(r8, r9, r3, r4, r5)
            if (r8 == 0) goto L97
        L7d:
            java.util.List r8 = r8.getGroupValues()
            if (r8 == 0) goto L97
        L84:
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r8, r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L97
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.lang.CharSequence r6 = kotlin.text.StringsKt.trim(r6)
            java.lang.String r6 = r6.toString()
            goto L98
        L97:
            r6 = r5
        L98:
            kotlin.text.Regex r8 = com.mohit.officemsgsorter.rules.DeskHelpers.coachRegex
            r9 = r0
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            kotlin.sequences.Sequence r3 = kotlin.text.Regex.findAll$default(r8, r9, r3, r4, r5)
            com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda2 r4 = new com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda2
            r4.<init>()
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.mapNotNull(r3, r4)
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.distinct(r3)
            r4 = 3
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.take(r3, r4)
            java.util.List r3 = kotlin.sequences.SequencesKt.toList(r3)
            java.util.List r4 = r14.extractPhoneNumbers(r0)
            com.mohit.officemsgsorter.rules.ExtractedMessageHighlights r5 = new com.mohit.officemsgsorter.rules.ExtractedMessageHighlights
            r5.<init>(r7, r6, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.DeskHelpers.extractMessageHighlights(java.lang.String):com.mohit.officemsgsorter.rules.ExtractedMessageHighlights");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractMessageHighlights$lambda$14(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        boolean z = true;
        String v = whitespaceRegex.replace(StringsKt.trim((CharSequence) m.getGroupValues().get(1)).toString(), " ");
        String $this$any$iv = v;
        int i = 0;
        while (true) {
            if (i < $this$any$iv.length()) {
                char element$iv = $this$any$iv.charAt(i);
                if (Character.isDigit(element$iv)) {
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            return null;
        }
        String upperCase = v.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractMessageHighlights$lambda$16(MatchResult it) {
        String obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) CollectionsKt.getOrNull(it.getGroupValues(), 1);
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
            return null;
        }
        String c = obj.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(c, "toUpperCase(...)");
        if (c == null || StringsKt.isBlank(c)) {
            return null;
        }
        return c;
    }

    public final List<String> extractPhoneNumbers(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return SequencesKt.toList(SequencesKt.take(SequencesKt.distinct(SequencesKt.mapNotNull(Regex.findAll$default(phoneRegex, text, 0, 2, null), new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String extractPhoneNumbers$lambda$19;
                extractPhoneNumbers$lambda$19 = DeskHelpers.extractPhoneNumbers$lambda$19((MatchResult) obj);
                return extractPhoneNumbers$lambda$19;
            }
        })), 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractPhoneNumbers$lambda$19(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String str = m.getGroupValues().get(1);
        if (StringsKt.isBlank(str)) {
            str = m.getGroupValues().get(2);
        }
        String num = StringsKt.trim((CharSequence) str).toString();
        if (num.length() == 10) {
            return num;
        }
        return null;
    }

    public static /* synthetic */ String buildCsvExport$default(DeskHelpers deskHelpers, List list, Set set, Set set2, Map map, TimeZone timeZone, int i, Object obj) {
        TimeZone timeZone2;
        if ((i & 16) == 0) {
            timeZone2 = timeZone;
        } else {
            timeZone2 = TimeZone.getDefault();
        }
        return deskHelpers.buildCsvExport(list, set, set2, map, timeZone2);
    }

    public final String buildCsvExport(List<SavedMessageEntity> messages, Set<Long> pinnedIds, Set<Long> doneIds, Map<Long, String> remarks, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(pinnedIds, "pinnedIds");
        Intrinsics.checkNotNullParameter(doneIds, "doneIds");
        Intrinsics.checkNotNullParameter(remarks, "remarks");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        sdf.setTimeZone(timeZone);
        final Comparator comparator = new Comparator() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$buildCsvExport$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SavedMessageEntity it = (SavedMessageEntity) t;
                Long valueOf = Long.valueOf(it.getTimestamp());
                SavedMessageEntity it2 = (SavedMessageEntity) t2;
                return ComparisonsKt.compareValues(valueOf, Long.valueOf(it2.getTimestamp()));
            }
        };
        List sorted = CollectionsKt.sortedWith(messages, new Comparator() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$buildCsvExport$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SavedMessageEntity it = (SavedMessageEntity) t;
                Long valueOf = Long.valueOf(it.getId());
                SavedMessageEntity it2 = (SavedMessageEntity) t2;
                return ComparisonsKt.compareValues(valueOf, Long.valueOf(it2.getId()));
            }
        });
        StringBuilder $this$buildCsvExport_u24lambda_u2424 = new StringBuilder();
        int i = 0;
        StringBuilder append = $this$buildCsvExport_u24lambda_u2424.append("ID,DateTime,Shift,Bucket,SubType,PrimaryID,RouteOrLocation,MetricOrTime,ExtraTag,GroupName,Pinned,Done,Remark,Message");
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
        Iterator it = sorted.iterator();
        while (it.hasNext()) {
            SavedMessageEntity msg = (SavedMessageEntity) it.next();
            String[] strArr = new String[14];
            strArr[0] = String.valueOf(msg.getId());
            int i2 = i;
            Iterator it2 = it;
            strArr[1] = sdf.format(new Date(msg.getTimestamp()));
            SimpleDateFormat sdf2 = sdf;
            List sorted2 = sorted;
            strArr[2] = INSTANCE.shiftLabelForTimestamp(msg.getTimestamp(), timeZone);
            strArr[3] = msg.getBucket();
            strArr[4] = msg.getSubType();
            strArr[5] = msg.getPrimaryId();
            strArr[6] = msg.getRouteOrLocation();
            strArr[7] = msg.getMetricOrTime();
            strArr[8] = msg.getExtraTag();
            strArr[9] = msg.getGroupName();
            strArr[10] = pinnedIds.contains(Long.valueOf(msg.getId())) ? "Yes" : "No";
            strArr[11] = doneIds.contains(Long.valueOf(msg.getId())) ? "Yes" : "No";
            String str = remarks.get(Long.valueOf(msg.getId()));
            if (str == null) {
                str = "";
            }
            strArr[12] = str;
            strArr[13] = msg.getRawMessage();
            List fields = CollectionsKt.listOf((Object[]) strArr);
            StringBuilder append2 = $this$buildCsvExport_u24lambda_u2424.append(CollectionsKt.joinToString$default(fields, ",", null, null, 0, null, new Function1() { // from class: com.mohit.officemsgsorter.rules.DeskHelpers$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence buildCsvExport$lambda$24$lambda$23;
                    buildCsvExport$lambda$24$lambda$23 = DeskHelpers.buildCsvExport$lambda$24$lambda$23((String) obj);
                    return buildCsvExport$lambda$24$lambda$23;
                }
            }, 30, null));
            Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append2.append('\n'), "append(...)");
            sdf = sdf2;
            sorted = sorted2;
            i = i2;
            it = it2;
        }
        String sb = $this$buildCsvExport_u24lambda_u2424.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildCsvExport$lambda$24$lambda$23(String it) {
        DeskHelpers deskHelpers = INSTANCE;
        Intrinsics.checkNotNull(it);
        return deskHelpers.escapeCsv(it);
    }

    private final String escapeCsv(String value) {
        String $this$any$iv = value;
        CharSequence $this$any$iv2 = null;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                break;
            }
            char element$iv = $this$any$iv.charAt(i);
            char it = (element$iv == ',' || element$iv == '\"' || element$iv == '\n' || element$iv == '\r') ? (char) 1 : (char) 0;
            if (it != 0) {
                $this$any$iv2 = 1;
                break;
            }
            i++;
        }
        if ($this$any$iv2 == null) {
            return value;
        }
        return "\"" + StringsKt.replace$default(value, "\"", "\"\"", false, 4, (Object) null) + "\"";
    }

    public final String buildJsonBackup(BackupBundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder $this$buildJsonBackup_u24lambda_u2428 = new StringBuilder();
        int i = 0;
        $this$buildJsonBackup_u24lambda_u2428.append("{\n");
        $this$buildJsonBackup_u24lambda_u2428.append("  \"version\": ").append(bundle.getVersion()).append(",\n");
        $this$buildJsonBackup_u24lambda_u2428.append("  \"exportedAt\": ").append(bundle.getExportedAt()).append(",\n");
        $this$buildJsonBackup_u24lambda_u2428.append("  \"groupKeywordsRaw\": ").append(INSTANCE.jsonString(bundle.getGroupKeywordsRaw())).append(",\n");
        $this$buildJsonBackup_u24lambda_u2428.append("  \"customRules\": [");
        if (!bundle.getCustomRules().isEmpty()) {
            $this$buildJsonBackup_u24lambda_u2428.append("\n");
            Iterable $this$forEachIndexed$iv = bundle.getCustomRules();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CustomKeywordRule r = (CustomKeywordRule) item$iv;
                int i2 = i;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                $this$buildJsonBackup_u24lambda_u2428.append("    {\"keyword\": ").append(INSTANCE.jsonString(r.getKeyword())).append(", \"bucket\": ").append(INSTANCE.jsonString(r.getBucket().name())).append("}");
                if (index$iv < CollectionsKt.getLastIndex(bundle.getCustomRules())) {
                    $this$buildJsonBackup_u24lambda_u2428.append(",");
                }
                $this$buildJsonBackup_u24lambda_u2428.append("\n");
                index$iv = index$iv2;
                i = i2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            }
            $this$buildJsonBackup_u24lambda_u2428.append("  ");
        }
        $this$buildJsonBackup_u24lambda_u2428.append("],\n");
        $this$buildJsonBackup_u24lambda_u2428.append("  \"records\": [");
        if (!bundle.getRecords().isEmpty()) {
            $this$buildJsonBackup_u24lambda_u2428.append("\n");
            Iterable $this$forEachIndexed$iv3 = bundle.getRecords();
            int $i$f$forEachIndexed = 0;
            int index$iv3 = 0;
            Iterator it = $this$forEachIndexed$iv3.iterator();
            while (it.hasNext()) {
                Object item$iv2 = it.next();
                int index$iv4 = index$iv3 + 1;
                if (index$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                BackupRecord rec = (BackupRecord) item$iv2;
                $this$buildJsonBackup_u24lambda_u2428.append("    {\n");
                Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv3;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                $this$buildJsonBackup_u24lambda_u2428.append("      \"bucket\": ").append(INSTANCE.jsonString(rec.getBucket())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"subType\": ").append(INSTANCE.jsonString(rec.getSubType())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"primaryId\": ").append(INSTANCE.jsonString(rec.getPrimaryId())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"routeOrLocation\": ").append(INSTANCE.jsonString(rec.getRouteOrLocation())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"metricOrTime\": ").append(INSTANCE.jsonString(rec.getMetricOrTime())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"extraTag\": ").append(INSTANCE.jsonString(rec.getExtraTag())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"groupName\": ").append(INSTANCE.jsonString(rec.getGroupName())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"rawMessage\": ").append(INSTANCE.jsonString(rec.getRawMessage())).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"contentHash\": ").append(INSTANCE.jsonString(rec.getContentHash())).append(",\n");
                Iterator it2 = it;
                $this$buildJsonBackup_u24lambda_u2428.append("      \"timestamp\": ").append(rec.getTimestamp()).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"isPinned\": ").append(rec.isPinned()).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"isDone\": ").append(rec.isDone()).append(",\n");
                $this$buildJsonBackup_u24lambda_u2428.append("      \"remark\": ").append(INSTANCE.jsonString(rec.getRemark())).append("\n");
                $this$buildJsonBackup_u24lambda_u2428.append("    }");
                if (index$iv3 < CollectionsKt.getLastIndex(bundle.getRecords())) {
                    $this$buildJsonBackup_u24lambda_u2428.append(",");
                }
                $this$buildJsonBackup_u24lambda_u2428.append("\n");
                it = it2;
                index$iv3 = index$iv4;
                $this$forEachIndexed$iv3 = $this$forEachIndexed$iv4;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
            }
            $this$buildJsonBackup_u24lambda_u2428.append("  ");
        }
        $this$buildJsonBackup_u24lambda_u2428.append("]\n");
        $this$buildJsonBackup_u24lambda_u2428.append("}");
        String sb = $this$buildJsonBackup_u24lambda_u2428.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    public final BackupBundle parseJsonBackup(String jsonText) {
        Object m6865constructorimpl;
        DeskHelpers $this$parseJsonBackup_u24lambda_u2432;
        int i;
        Map root;
        String str;
        Map root2;
        String str2;
        Iterable $this$mapNotNullTo$iv$iv;
        String str3;
        BackupRecord backupRecord;
        int i2;
        Object element$iv;
        CustomKeywordRule customKeywordRule;
        Intrinsics.checkNotNullParameter(jsonText, "jsonText");
        try {
            Result.Companion companion = Result.INSTANCE;
            $this$parseJsonBackup_u24lambda_u2432 = this;
            i = 0;
            Object parseValue = new MiniJsonParser(jsonText).parseValue();
            root = parseValue instanceof Map ? (Map) parseValue : null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (root == null) {
            return null;
        }
        Object obj = root.get("version");
        Number number = obj instanceof Number ? (Number) obj : null;
        int version = number != null ? number.intValue() : 1;
        Object obj2 = root.get("exportedAt");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        long exportedAt = number2 != null ? number2.longValue() : 0L;
        Object obj3 = root.get("groupKeywordsRaw");
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        String str5 = "";
        String groupKeywordsRaw = str4 == null ? "" : str4;
        Object obj4 = root.get("customRules");
        Iterable $this$mapNotNull$iv = obj4 instanceof List ? (List) obj4 : null;
        if ($this$mapNotNull$iv == null) {
            $this$mapNotNull$iv = CollectionsKt.emptyList();
        }
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            str = "bucket";
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            DeskHelpers $this$parseJsonBackup_u24lambda_u24322 = $this$parseJsonBackup_u24lambda_u2432;
            Map obj5 = element$iv$iv$iv instanceof Map ? (Map) element$iv$iv$iv : null;
            if (obj5 == null) {
                i2 = i;
                customKeywordRule = null;
            } else {
                Object obj6 = obj5.get("keyword");
                i2 = i;
                String str6 = obj6 instanceof String ? (String) obj6 : null;
                String kw = str6 != null ? StringsKt.trim((CharSequence) str6).toString() : null;
                if (kw == null) {
                    kw = "";
                }
                Object obj7 = obj5.get("bucket");
                String str7 = obj7 instanceof String ? (String) obj7 : null;
                String bucketName = str7 != null ? StringsKt.trim((CharSequence) str7).toString() : null;
                if (bucketName == null) {
                    bucketName = "";
                }
                Iterable $this$firstOrNull$iv = MainBucket.getEntries();
                Iterator it2 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    MainBucket it3 = (MainBucket) element$iv;
                    Map obj8 = obj5;
                    if (Intrinsics.areEqual(it3.name(), bucketName)) {
                        break;
                    }
                    obj5 = obj8;
                }
                MainBucket bucket = (MainBucket) element$iv;
                customKeywordRule = bucket == null ? null : StringsKt.isBlank(kw) ? null : new CustomKeywordRule(kw, bucket);
            }
            if (customKeywordRule != null) {
                destination$iv$iv.add(customKeywordRule);
            }
            $this$parseJsonBackup_u24lambda_u2432 = $this$parseJsonBackup_u24lambda_u24322;
            i = i2;
        }
        List customRules = (List) destination$iv$iv;
        Object obj9 = root.get("records");
        Iterable iterable = obj9 instanceof List ? (List) obj9 : null;
        if (iterable == null) {
            iterable = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv2 = iterable;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
        for (Object element$iv$iv$iv2 : $this$mapNotNullTo$iv$iv2) {
            Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Map obj10 = element$iv$iv$iv2 instanceof Map ? (Map) element$iv$iv$iv2 : null;
            if (obj10 == null) {
                str2 = str;
                root2 = root;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                str3 = str5;
                backupRecord = null;
            } else {
                Object obj11 = obj10.get("rawMessage");
                root2 = root;
                String rawMessage = obj11 instanceof String ? (String) obj11 : null;
                if (rawMessage == null) {
                    rawMessage = str5;
                }
                Object obj12 = obj10.get(str);
                str2 = str;
                String str8 = obj12 instanceof String ? (String) obj12 : null;
                if (str8 == null) {
                    str8 = str5;
                }
                String bucket2 = str8;
                if (StringsKt.isBlank(rawMessage)) {
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    str3 = str5;
                } else if (StringsKt.isBlank(bucket2)) {
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    str3 = str5;
                } else {
                    $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                    Object obj13 = obj10.get("subType");
                    str3 = str5;
                    String str9 = obj13 instanceof String ? (String) obj13 : null;
                    String str10 = str9 == null ? str3 : str9;
                    Object obj14 = obj10.get("primaryId");
                    String str11 = obj14 instanceof String ? (String) obj14 : null;
                    String str12 = str11 == null ? str3 : str11;
                    Object obj15 = obj10.get("routeOrLocation");
                    String str13 = obj15 instanceof String ? (String) obj15 : null;
                    String str14 = str13 == null ? str3 : str13;
                    Object obj16 = obj10.get("metricOrTime");
                    String str15 = obj16 instanceof String ? (String) obj16 : null;
                    String str16 = str15 == null ? str3 : str15;
                    Object obj17 = obj10.get("extraTag");
                    String str17 = obj17 instanceof String ? (String) obj17 : null;
                    String str18 = str17 == null ? str3 : str17;
                    Object obj18 = obj10.get("groupName");
                    String str19 = obj18 instanceof String ? (String) obj18 : null;
                    String str20 = str19 == null ? str3 : str19;
                    Object obj19 = obj10.get("contentHash");
                    String str21 = obj19 instanceof String ? (String) obj19 : null;
                    String str22 = str21 == null ? str3 : str21;
                    Object obj20 = obj10.get("timestamp");
                    Number number3 = obj20 instanceof Number ? (Number) obj20 : null;
                    long longValue = number3 != null ? number3.longValue() : System.currentTimeMillis();
                    Object obj21 = obj10.get("isPinned");
                    Boolean bool = obj21 instanceof Boolean ? (Boolean) obj21 : null;
                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                    Object obj22 = obj10.get("isDone");
                    Boolean bool2 = obj22 instanceof Boolean ? (Boolean) obj22 : null;
                    boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                    Object obj23 = obj10.get("remark");
                    String str23 = obj23 instanceof String ? (String) obj23 : null;
                    backupRecord = new BackupRecord(bucket2, str10, str12, str14, str16, str18, str20, rawMessage, str22, longValue, booleanValue, booleanValue2, str23 == null ? str3 : str23);
                }
                backupRecord = null;
            }
            if (backupRecord != null) {
                destination$iv$iv2.add(backupRecord);
            }
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
            root = root2;
            str = str2;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            str5 = str3;
        }
        List records = (List) destination$iv$iv2;
        m6865constructorimpl = Result.m6865constructorimpl(new BackupBundle(version, exportedAt, groupKeywordsRaw, customRules, records));
        return (BackupBundle) (Result.m6871isFailureimpl(m6865constructorimpl) ? null : m6865constructorimpl);
    }

    private final String jsonString(String value) {
        StringBuilder sb = new StringBuilder(value.length() + 2);
        sb.append(Typography.quote);
        int length = value.length();
        for (int i = 0; i < length; i++) {
            char ch = value.charAt(i);
            switch (ch) {
                case '\b':
                    sb.append("\\b");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                default:
                    if (ch < ' ') {
                        String format = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(ch)}, 1));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                        sb.append(format);
                        break;
                    } else {
                        sb.append(ch);
                        break;
                    }
            }
        }
        sb.append(Typography.quote);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* compiled from: DeskHelpers.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0002J\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mohit/officemsgsorter/rules/DeskHelpers$MiniJsonParser;", "", "src", "", "<init>", "(Ljava/lang/String;)V", "pos", "", "parseValue", "parseObject", "", "parseArray", "", "parseString", "parseBoolean", "", "parseNull", "parseNumber", "", "skipWhitespace", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    private static final class MiniJsonParser {
        private int pos;
        private final String src;

        public MiniJsonParser(String src) {
            Intrinsics.checkNotNullParameter(src, "src");
            this.src = src;
        }

        public final Object parseValue() {
            skipWhitespace();
            if (this.pos >= this.src.length()) {
                throw new IllegalStateException("Unexpected EOF".toString());
            }
            char charAt = this.src.charAt(this.pos);
            if (charAt == '{') {
                return parseObject();
            }
            if (charAt == '[') {
                return parseArray();
            }
            if (charAt == '\"') {
                return parseString();
            }
            if (charAt == 't' || charAt == 'f') {
                return Boolean.valueOf(parseBoolean());
            }
            if (charAt == 'n') {
                return parseNull();
            }
            if (charAt != '-') {
                boolean z = false;
                if ('0' <= charAt && charAt < ':') {
                    z = true;
                }
                if (!z) {
                    throw new IllegalStateException(("Unexpected char '" + this.src.charAt(this.pos) + "' at " + this.pos).toString());
                }
            }
            return parseNumber();
        }

        private final Map<String, Object> parseObject() {
            this.pos++;
            LinkedHashMap map = new LinkedHashMap();
            skipWhitespace();
            if (this.pos < this.src.length() && this.src.charAt(this.pos) == '}') {
                this.pos++;
                return map;
            }
            while (true) {
                skipWhitespace();
                String key = parseString();
                skipWhitespace();
                if (this.pos < this.src.length() && this.src.charAt(this.pos) == ':') {
                    this.pos++;
                    Object value = parseValue();
                    map.put(key, value);
                    skipWhitespace();
                    if (this.pos >= this.src.length()) {
                        throw new IllegalStateException("Unterminated object".toString());
                    }
                    switch (this.src.charAt(this.pos)) {
                        case ',':
                            this.pos++;
                        case '}':
                            this.pos++;
                            return map;
                        default:
                            throw new IllegalStateException(("Expected ',' or '}' at " + this.pos).toString());
                    }
                }
            }
            throw new IllegalStateException(("Expected ':' at " + this.pos).toString());
        }

        private final List<Object> parseArray() {
            this.pos++;
            List list = new ArrayList();
            skipWhitespace();
            if (this.pos < this.src.length() && this.src.charAt(this.pos) == ']') {
                this.pos++;
                return list;
            }
            while (true) {
                list.add(parseValue());
                skipWhitespace();
                if (this.pos >= this.src.length()) {
                    throw new IllegalStateException("Unterminated array".toString());
                }
                switch (this.src.charAt(this.pos)) {
                    case ',':
                        this.pos++;
                    case ']':
                        this.pos++;
                        return list;
                    default:
                        throw new IllegalStateException(("Expected ',' or ']' at " + this.pos).toString());
                }
            }
        }

        private final String parseString() {
            if (this.src.charAt(this.pos) != '\"') {
                throw new IllegalStateException(("Expected '\"' at " + this.pos).toString());
            }
            this.pos++;
            StringBuilder sb = new StringBuilder();
            while (this.pos < this.src.length()) {
                String str = this.src;
                int i = this.pos;
                this.pos = i + 1;
                char ch = str.charAt(i);
                switch (ch) {
                    case '\"':
                        String sb2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                        return sb2;
                    case '\\':
                        if (this.pos >= this.src.length()) {
                            throw new IllegalStateException("Bad escape".toString());
                        }
                        String str2 = this.src;
                        int i2 = this.pos;
                        this.pos = i2 + 1;
                        char esc = str2.charAt(i2);
                        switch (esc) {
                            case '\"':
                                sb.append(Typography.quote);
                                break;
                            case '/':
                                sb.append('/');
                                break;
                            case '\\':
                                sb.append('\\');
                                break;
                            case 'b':
                                sb.append('\b');
                                break;
                            case 'f':
                                sb.append('\f');
                                break;
                            case 'n':
                                sb.append('\n');
                                break;
                            case 'r':
                                sb.append('\r');
                                break;
                            case 't':
                                sb.append('\t');
                                break;
                            case 'u':
                                String hex = this.src.substring(this.pos, this.pos + 4);
                                Intrinsics.checkNotNullExpressionValue(hex, "substring(...)");
                                this.pos += 4;
                                sb.append((char) Integer.parseInt(hex, CharsKt.checkRadix(16)));
                                break;
                            default:
                                sb.append(esc);
                                break;
                        }
                    default:
                        sb.append(ch);
                        break;
                }
            }
            throw new IllegalStateException("Unterminated string".toString());
        }

        private final boolean parseBoolean() {
            if (StringsKt.startsWith$default(this.src, "true", this.pos, false, 4, (Object) null)) {
                this.pos += 4;
                return true;
            }
            if (StringsKt.startsWith$default(this.src, "false", this.pos, false, 4, (Object) null)) {
                this.pos += 5;
                return false;
            }
            throw new IllegalStateException(("Invalid boolean at " + this.pos).toString());
        }

        private final Object parseNull() {
            if (StringsKt.startsWith$default(this.src, "null", this.pos, false, 4, (Object) null)) {
                this.pos += 4;
                return null;
            }
            throw new IllegalStateException(("Invalid null at " + this.pos).toString());
        }

        private final Number parseNumber() {
            int start = this.pos;
            while (this.pos < this.src.length() && StringsKt.contains$default((CharSequence) "0123456789-.eE+", this.src.charAt(this.pos), false, 2, (Object) null)) {
                this.pos++;
            }
            String token = this.src.substring(start, this.pos);
            Intrinsics.checkNotNullExpressionValue(token, "substring(...)");
            if (StringsKt.contains$default((CharSequence) token, '.', false, 2, (Object) null) || StringsKt.contains((CharSequence) token, 'e', true)) {
                return Double.valueOf(Double.parseDouble(token));
            }
            return Long.valueOf(Long.parseLong(token));
        }

        private final void skipWhitespace() {
            while (this.pos < this.src.length() && CharsKt.isWhitespace(this.src.charAt(this.pos))) {
                this.pos++;
            }
        }
    }
}
