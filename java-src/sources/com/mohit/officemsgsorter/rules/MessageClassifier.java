package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.storage.AppPrefs;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: MessageClassifier.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005JL\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\u0012H\u0002J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u000e\u0010)\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0005J\u0010\u0010*\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u00101\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u00102\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J8\u00104\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0012H\u0002J\u0012\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0012\u00108\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0010\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/mohit/officemsgsorter/rules/MessageClassifier;", "", "<init>", "()V", "targetGroupKeyword", "", "getTargetGroupKeyword", "()Ljava/lang/String;", "setTargetGroupKeyword", "(Ljava/lang/String;)V", "customKeywordRules", "", "Lcom/mohit/officemsgsorter/rules/CustomKeywordRule;", "getCustomKeywordRules", "()Ljava/util/List;", "setCustomKeywordRules", "(Ljava/util/List;)V", "matchesTargetGroup", "", "groupTitle", "noisePhrases", "externalZonesAndDivs", "ourOfficeHints", "classify", "Lcom/mohit/officemsgsorter/rules/ClassificationResult;", "rawBody", "classifyAll", "classifyMovement", "body", "lower", "trainOrRake", "route", "timeOrMin", "hasExternalZone", "destExternalZone", "isDeparture", "isOutDivisionOrZoneOfficialMsg", "stripStockZoneSuffix", "findDestinationExternalZone", "scopeForExternalCode", "code", "isShuntingText", "isDetentionSignal", "isPutBackSignal", "isJointNoteSignal", "isStonePeltingSignal", "isCroMroSignal", "isLateStartOrDepSignal", "isExplicitDetentionSignal", "hasExplicitMsgNoHeader", "isShuntingProgram", "isShuntingMessage", "buildShuntingResult", "isProgram", "extractTopOfficialLetterNo", "extractMessageOrRefId", "extractTopSlashRefCode", "extractPrimaryId", "text", "extractFromToOrSection", "extractDetentionMetric", "extractMetric", "extractDate", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class MessageClassifier {
    public static final MessageClassifier INSTANCE = new MessageClassifier();
    private static String targetGroupKeyword = AppPrefs.DEFAULT_GROUP_KEYWORD;
    private static List<CustomKeywordRule> customKeywordRules = CollectionsKt.emptyList();
    private static final List<String> noisePhrases = CollectionsKt.listOf((Object[]) new String[]{"<media omitted>", "this message was deleted", "you deleted this message", "happy birthday", "जन्मदिन", "hrms id", "attendance performa", "cold drink"});
    private static final List<String> externalZonesAndDivs = CollectionsKt.listOf((Object[]) new String[]{"nwr", "ncr", "ner", "wr", "swr", "ser", "ecr", "ecor", "wcr", "scr", "secr", "nfr", "aii", "bsb", "cb/lko", "cb /lko", "lko", "pryj", "ald", "cnl", "cnb", "agc", "tdl", "jhs", "fzr", "umb", "jat", "mb", "jp", "svdk", "asr", "kurj", "ayc", "ubl", "valsad", "kota", "bpl", "rkmp", "ddu", "pnbe"});
    private static final List<String> ourOfficeHints = CollectionsKt.listOf((Object[]) new String[]{"ssb", "tsd/ssb", "tsd", "shakurbasti", "ndls"});
    public static final int $stable = 8;

    private MessageClassifier() {
    }

    public final String getTargetGroupKeyword() {
        return targetGroupKeyword;
    }

    public final void setTargetGroupKeyword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        targetGroupKeyword = str;
    }

    public final List<CustomKeywordRule> getCustomKeywordRules() {
        return customKeywordRules;
    }

    public final void setCustomKeywordRules(List<CustomKeywordRule> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        customKeywordRules = list;
    }

    public final boolean matchesTargetGroup(String groupTitle) {
        String group = StringsKt.trim((CharSequence) (groupTitle == null ? "" : groupTitle)).toString();
        if (group.length() == 0) {
            return false;
        }
        Iterable $this$any$iv = DeskHelpers.parseGroupKeywords$default(DeskHelpers.INSTANCE, targetGroupKeyword, null, 2, null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String kw = (String) element$iv;
            if (StringsKt.contains((CharSequence) group, (CharSequence) kw, true)) {
                return true;
            }
        }
        return false;
    }

    public final ClassificationResult classify(String groupTitle, String rawBody) {
        return (ClassificationResult) CollectionsKt.firstOrNull((List) classifyAll(groupTitle, rawBody));
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x05b3 A[LOOP:1: B:208:0x0566->B:216:0x05b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05c5 A[EDGE_INSN: B:217:0x05c5->B:218:0x05c5 BREAK  A[LOOP:1: B:208:0x0566->B:216:0x05b3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.mohit.officemsgsorter.rules.ClassificationResult> classifyAll(java.lang.String r61, java.lang.String r62) {
        /*
            Method dump skipped, instructions count: 1801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.MessageClassifier.classifyAll(java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.mohit.officemsgsorter.rules.ClassificationResult classifyMovement(java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, java.lang.String r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.rules.MessageClassifier.classifyMovement(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, boolean):com.mohit.officemsgsorter.rules.ClassificationResult");
    }

    private final boolean isOutDivisionOrZoneOfficialMsg(String lower) {
        String withoutTrainRoutes = new Regex("\\b\\d{4,5}(?:/\\d{2,5})?\\s+[a-z]{2,5}\\s*[\\-–/]\\s*[a-z]{2,5}\\b").replace(new Regex("\\(\\s*[a-z]{2,5}\\s*[\\-–/]\\s*[a-z]{2,5}(?:\\s+[a-z.\\s]{1,18})?\\)").replace(stripStockZoneSuffix(lower), " "), " ");
        Iterable $this$any$iv = externalZonesAndDivs;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (new Regex("\\b" + Regex.INSTANCE.escape(it) + "\\b").containsMatchIn(withoutTrainRoutes)) {
                return true;
            }
        }
        return false;
    }

    private final String stripStockZoneSuffix(String lower) {
        return new Regex("\\b\\d{4,5}\\s*\\(?\\s*(?:ecr|nwr|ncr|ner|wr|swr|ser|ecor|wcr|scr|secr|nfr)\\s*\\)?").replace(new Regex("\\b(?:demu|memu|emu|vb|v\\.?b\\.?|vande\\s*bharat)\\s*\\(?\\s*(?:ecr|nwr|ncr|ner|wr|swr|ser|ecor|wcr|scr|secr|nfr)\\s*\\)?").replace(lower, " "), " ");
    }

    private final String findDestinationExternalZone(String lower) {
        String scrubbed = stripStockZoneSuffix(lower);
        for (String zone : externalZonesAndDivs) {
            String z = Regex.INSTANCE.escape(zone);
            Regex destPattern = new Regex("\\b(?:to|for|towards|via|way\\s+to|go\\s+to|proceed\\s+to|dispatch(?:ed)?\\s+to|move\\s+to|handed\\s+over\\s+to|ssb\\s*[\\-–/]\\s*|ndls\\s*[\\-–/]\\s*|tsd\\s*[\\-–/]\\s*)\\s*" + z + "\\b");
            if (destPattern.containsMatchIn(scrubbed)) {
                return zone;
            }
        }
        return null;
    }

    private final String scopeForExternalCode(String code) {
        Set zones = SetsKt.setOf((Object[]) new String[]{"nwr", "ncr", "ner", "wr", "swr", "ser", "ecr", "ecor", "wcr", "scr", "secr", "nfr", "cb/lko", "cb /lko", "bsb", "aii"});
        return zones.contains(code) ? "INTER-ZONE" : "INTER-DIV";
    }

    public final boolean isShuntingText(String rawBody) {
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        String lower = rawBody.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return isShuntingProgram(lower) || isShuntingMessage(lower);
    }

    private final boolean isDetentionSignal(String lower) {
        return isStonePeltingSignal(lower) || isCroMroSignal(lower) || isPutBackSignal(lower) || isLateStartOrDepSignal(lower) || isExplicitDetentionSignal(lower) || isJointNoteSignal(lower);
    }

    private final boolean isPutBackSignal(String lower) {
        return new Regex("\\bput[\\s\\-]?back(?:ed)?\\b").containsMatchIn(lower);
    }

    private final boolean isJointNoteSignal(String lower) {
        return StringsKt.contains$default((CharSequence) lower, (CharSequence) "joint note", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "joint inspection", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "joint report", false, 2, (Object) null);
    }

    private final boolean isStonePeltingSignal(String lower) {
        Iterable $this$any$iv;
        if (new Regex("\\b(stone[\\s\\-]*pelting|stonepelting|pelting|pelted|stone\\s+(?:hit|struck|thrown|throwing|damage|incident)|hit\\s+by\\s+stone|patthar(?:bazi)?|pathar(?:bazi)?|(?:window|windscreen|wind\\s*shield|lookout|front|side|door|coach)\\s*glass|(?:broken|cracked|damaged|shattered)\\s+glass|glass\\s+(?:broken|breaking|cracked|crack|damaged|shattered))\\b").containsMatchIn(lower)) {
            return true;
        }
        if (StringsKt.contains$default((CharSequence) lower, (CharSequence) "stone", false, 2, (Object) null)) {
            Iterable $this$any$iv2 = CollectionsKt.listOf((Object[]) new String[]{"glass", "coach", "train", "rake", "crack", "broken", "breaking", "damage", "struck"});
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (StringsKt.contains$default((CharSequence) lower, (CharSequence) it2, false, 2, (Object) null)) {
                            $this$any$iv = 1;
                            break;
                        }
                    } else {
                        $this$any$iv = null;
                        break;
                    }
                }
            } else {
                $this$any$iv = null;
            }
            if ($this$any$iv != null) {
                return true;
            }
        }
        return false;
    }

    private final boolean isCroMroSignal(String lower) {
        return new Regex("\\b(c\\.?r\\.?o\\.?|m\\.?r\\.?o\\.?|cattle\\s*run\\s*over|man\\s*run\\s*over)\\b").containsMatchIn(lower);
    }

    private final boolean isLateStartOrDepSignal(String lower) {
        return new Regex("\\b(late[\\s\\-]*start|late[\\s\\-]*dep(?:arture|arted|\\.)?|delayed[\\s\\-]*(?:start|dep(?:arture)?)|late[\\s\\-]*turn\\s*out|late[\\s\\-]*turnout)\\b").containsMatchIn(lower);
    }

    private final boolean isExplicitDetentionSignal(String lower) {
        return new Regex("\\b(detention|detained|detn\\.?)\\b").containsMatchIn(lower) || new Regex("\\b\\d+\\s*(?:min|mins|minutes|\")\\b").containsMatchIn(lower);
    }

    private final boolean hasExplicitMsgNoHeader(String lower) {
        return new Regex("\\b(msg|message|messagea|m)\\.?\\s*no\\.?\\s*[:\\-]?\\s*[a-z0-9/\\-]+").containsMatchIn(lower) || new Regex("(?im)(?:^|\\n)\\s*msg\\s*[:\\-]\\s*[a-z0-9/\\-]+").containsMatchIn(lower);
    }

    private final boolean isShuntingProgram(String lower) {
        return new Regex("\\bshunt(?:ing)?\\s*(?:program(?:me)?|prog\\.?|schedule|plan|memo|order|chart|list)\\b").containsMatchIn(lower);
    }

    private final boolean isShuntingMessage(String lower) {
        if (new Regex("\\b(shunt|shunting|shunter)\\b").containsMatchIn(lower)) {
            return true;
        }
        boolean hasYardLine = new Regex("\\b(pit\\s*line|washing\\s*line|sick\\s*line|stabling\\s*line|inspection\\s*line|yard\\s*line)\\b").containsMatchIn(lower);
        boolean hasShuntAction = new Regex("\\b(plac(?:ed|ement)|withdraw(?:n|al)|draw(?:n)?\\s*out|coupl(?:ed|ing)|uncoupl(?:ed|ing)|formation|stabl(?:ed|ing)|attach(?:ed|ing)|detach(?:ed|ing)|backing)\\b").containsMatchIn(lower);
        return hasYardLine && hasShuntAction;
    }

    private final ClassificationResult buildShuntingResult(String body, String lower, String trainOrRake, String route, String timeOrMin, boolean isProgram) {
        List<String> groupValues;
        String str;
        String sub = isProgram ? SubTypes.SHUNTING_PROGRAM : SubTypes.SHUNTING_PLACEMENT;
        MatchResult find$default = Regex.find$default(new Regex("(?i)\\b((?:pit|washing|sick|stabling|inspection)\\s*line(?:\\s*no\\.?\\s*\\d+)?|line\\s*no\\.?\\s*\\d+)\\b"), body, 0, 2, null);
        String lineTag = (find$default == null || (groupValues = find$default.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null) ? null : StringsKt.trim((CharSequence) str).toString();
        if (lineTag == null) {
            lineTag = "";
        }
        String id = !StringsKt.isBlank(trainOrRake) ? trainOrRake : isProgram ? "Shunting Prog" : "Shunting";
        String str2 = timeOrMin;
        if (str2.length() == 0) {
            str2 = INSTANCE.extractDate(body);
        }
        String metric = str2;
        MainBucket mainBucket = MainBucket.SHUNTING;
        String str3 = lineTag;
        if (str3.length() == 0) {
            String str4 = route;
            if (str4.length() == 0) {
                str4 = "SSB Yard";
            }
            str3 = str4;
        }
        return new ClassificationResult(mainBucket, sub, id, str3, metric, (StringsKt.contains$default((CharSequence) lower, (CharSequence) "vb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "vande bharat", false, 2, (Object) null)) ? "VB" : "");
    }

    private final String extractTopOfficialLetterNo(String body) {
        String topLines = CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.lines(body), 4), "\n", null, null, 0, null, null, 62, null);
        boolean z = false;
        MatchResult match = Regex.find$default(new Regex("(?im)^\\s*(?:no|ref(?:\\.\\s*no)?|letter\\.?\\s*no|l\\.?\\s*no|memo\\s*no|m\\.?\\s*no)\\.?\\s*[:\\-]?\\s*([a-z0-9][a-z0-9/&.\\-]{1,28})"), topLines, 0, 2, null);
        if (match == null) {
            return null;
        }
        String code = StringsKt.trimEnd(StringsKt.trim((CharSequence) match.getGroupValues().get(1)).toString(), ',', '.');
        String $this$any$iv = code;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                break;
            }
            char element$iv = $this$any$iv.charAt(i);
            if (Character.isDigit(element$iv)) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return null;
        }
        String upperCase = code.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final String extractMessageOrRefId(String body) {
        List<String> groupValues;
        String str;
        String sender;
        List<String> groupValues2;
        String str2;
        String trimEnd;
        List<String> groupValues3;
        String str3;
        String trimEnd2;
        List<String> groupValues4;
        String str4;
        String trimEnd3;
        MatchResult find$default = Regex.find$default(new Regex("(?i)\\b(?:msg|message|messagea|m)\\.?\\s*no\\.?\\s*[:\\-]?\\s*([a-z0-9/&\\-]+)"), body, 0, 2, null);
        if (find$default != null && (groupValues4 = find$default.getGroupValues()) != null && (str4 = (String) CollectionsKt.getOrNull(groupValues4, 1)) != null && (trimEnd3 = StringsKt.trimEnd(str4, ',', '.')) != null) {
            String it = trimEnd3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it, "toUpperCase(...)");
            if (it != null) {
                return "Msg #" + it;
            }
        }
        MatchResult find$default2 = Regex.find$default(new Regex("(?im)(?:^|\\n)\\s*msg\\s*[:\\-]\\s*([a-z0-9/&\\-]+)"), body, 0, 2, null);
        if (find$default2 != null && (groupValues3 = find$default2.getGroupValues()) != null && (str3 = (String) CollectionsKt.getOrNull(groupValues3, 1)) != null && (trimEnd2 = StringsKt.trimEnd(str3, ',', '.')) != null) {
            String it2 = trimEnd2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it2, "toUpperCase(...)");
            if (it2 != null) {
                return "Msg #" + it2;
            }
        }
        String it3 = extractTopOfficialLetterNo(body);
        if (it3 != null) {
            return "Msg #" + it3;
        }
        MatchResult find$default3 = Regex.find$default(new Regex("(?i)\\b(?:ref(?:\\.\\s*no\\.?)?|letter\\.?\\s*no\\.?|l\\.?\\s*no\\.?|memo\\s*no\\.?|m\\.?\\s*no\\.?)\\s*[:\\-]?\\s*([a-z0-9][a-z0-9/&\\-]{1,28})"), body, 0, 2, null);
        if (find$default3 != null && (groupValues2 = find$default3.getGroupValues()) != null && (str2 = (String) CollectionsKt.getOrNull(groupValues2, 1)) != null && (trimEnd = StringsKt.trimEnd(str2, ',', '.')) != null) {
            String it4 = trimEnd.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(it4, "toUpperCase(...)");
            if (it4 != null) {
                return "Msg #" + it4;
            }
        }
        String it5 = extractTopSlashRefCode(body);
        if (it5 != null) {
            return "Ref #" + it5;
        }
        MatchResult find$default4 = Regex.find$default(new Regex("(?im)(?:^|\\n)\\s*from\\s*[:\\-]\\s*([^\\n,;]{2,24})"), body, 0, 2, null);
        return (find$default4 == null || (groupValues = find$default4.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || (sender = StringsKt.trim((CharSequence) str).toString()) == null) ? "Ext Msg" : "Ext: " + sender;
    }

    private final String extractTopSlashRefCode(String body) {
        List<String> groupValues;
        String str;
        String topLines = CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.lines(body), 3), "\n", null, null, 0, null, null, 62, null);
        MatchResult find$default = Regex.find$default(new Regex("(?i)\\b([A-Z]{2,6}/[A-Z0-9/\\-]*\\d+[A-Z0-9/\\-]*|\\d{1,5}/[A-Z]{2,6}(?:/[A-Z0-9]{1,6})?)\\b"), topLines, 0, 2, null);
        if (find$default != null && (groupValues = find$default.getGroupValues()) != null && (str = (String) CollectionsKt.getOrNull(groupValues, 1)) != null) {
            String candidate = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(candidate, "toUpperCase(...)");
            if (candidate == null || StringsKt.contains((CharSequence) candidate, (CharSequence) "TSD/SSB", true) || StringsKt.contains((CharSequence) candidate, (CharSequence) "SSE/", true)) {
                return null;
            }
            return candidate;
        }
        return null;
    }

    private final String extractPrimaryId(String text) {
        MatchResult it = Regex.find$default(new Regex("(?i)\\b(?:T\\.?\\s*No\\.?|T/No\\.?|Tr\\.?\\s*No\\.?|Train(?:\\s*No\\.?)?)\\s*[:\\-]?\\s*(\\d{4,5}(?:/\\d{2,5})?)"), text, 0, 2, null);
        boolean z = true;
        if (it != null) {
            return "T." + ((Object) it.getGroupValues().get(1));
        }
        MatchResult it2 = Regex.find$default(new Regex("(?i)\\b(\\d{5})\\s*(?:\\(|\\-|\\s)*(?:VB|V\\.?B\\.?|Vande\\s*Bharat|Exp(?:ress)?|SF|Spl|Special|DEMU|EMU|MEMU)\\b"), text, 0, 2, null);
        if (it2 != null) {
            return "T." + ((Object) it2.getGroupValues().get(1));
        }
        MatchResult it3 = Regex.find$default(new Regex("(?i)\\b(IC[\\s\\-]?\\d{4})\\b"), text, 0, 2, null);
        if (it3 != null) {
            String upperCase = it3.getGroupValues().get(1).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return StringsKt.replace$default(upperCase, " ", "", false, 4, (Object) null);
        }
        MatchResult it4 = Regex.find$default(new Regex("(?i)\\b((?:DEMU|MEMU|EMU)\\s+(?:[A-Z]{2,5}\\s+)?\\d{4,6})\\b"), text, 0, 2, null);
        if (it4 != null) {
            String upperCase2 = it4.getGroupValues().get(1).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return new Regex("\\s+").replace(upperCase2, " ");
        }
        MatchResult it5 = Regex.find$default(new Regex("(?i)\\b(?:Rake|Set)\\s*(?:No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9\\-]{1,10})\\b"), text, 0, 2, null);
        if (it5 != null) {
            String token = StringsKt.trim((CharSequence) it5.getGroupValues().get(1)).toString();
            String $this$any$iv = token;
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
            if (z) {
                return "Rake " + token;
            }
        }
        MatchResult it6 = Regex.find$default(new Regex("(?i)\\b(?:Rail\\s*Car|SPIC|BD\\s*Van|Loco)\\s*(?:No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9]{4,8})"), text, 0, 2, null);
        if (it6 != null) {
            return StringsKt.trim((CharSequence) it6.getValue()).toString();
        }
        return "";
    }

    private final String extractFromToOrSection(String text) {
        MatchResult it = Regex.find$default(new Regex("(?i)(?:Div(?:ision)?\\.?\\s*/\\s*)?Section\\s*[:\\-]\\s*([^\\n]+)"), text, 0, 2, null);
        if (it != null) {
            return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
        }
        MatchResult it2 = Regex.find$default(new Regex("(?i)\\b([A-Z]{2,5}\\s*[\\-–/]\\s*[A-Z]{2,5})\\b"), text, 0, 2, null);
        if (it2 != null) {
            return StringsKt.trim((CharSequence) it2.getGroupValues().get(1)).toString();
        }
        return "";
    }

    private final String extractDetentionMetric(String text) {
        List<String> groupValues;
        String str;
        String obj;
        String value;
        MatchResult find$default = Regex.find$default(new Regex("(?im)\\bDetention\\s*[:\\-]\\s*(?:\\r?\\n\\s*)?(Nil|Zero|\\d+\\s*(?:minutes|mins|min|hrs?|\")[^\\n.]*)"), text, 0, 2, null);
        return (find$default == null || (groupValues = find$default.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null || (value = StringsKt.trimEnd(obj, '.')) == null) ? "" : "Detn: " + value;
    }

    private final String extractMetric(String text) {
        MatchResult it = Regex.find$default(new Regex("(?i)(\\d+\\s*(?:minutes|mins|min|\"))"), text, 0, 2, null);
        if (it != null) {
            return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
        }
        MatchResult it2 = Regex.find$default(new Regex("(?i)\\b(\\d{1,2}[:.]\\d{2}\\s*hrs?)\\b"), text, 0, 2, null);
        if (it2 != null) {
            return StringsKt.trim((CharSequence) it2.getGroupValues().get(1)).toString();
        }
        return "";
    }

    private final String extractDate(String text) {
        List<String> groupValues;
        String str;
        MatchResult find$default = Regex.find$default(new Regex("\\b(\\d{1,2}[./-]\\d{1,2}[./-]\\d{2,4})\\b"), text, 0, 2, null);
        return (find$default == null || (groupValues = find$default.getGroupValues()) == null || (str = (String) CollectionsKt.getOrNull(groupValues, 1)) == null) ? "" : str;
    }
}
