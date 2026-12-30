package com.mohit.officemsgsorter.rules

import com.mohit.officemsgsorter.storage.AppPrefs
import java.util.Locale

object MessageClassifier {
    @Volatile
    var targetGroupKeyword: String = AppPrefs.DEFAULT_GROUP_KEYWORD

    @Volatile
    var customKeywordRules: List<CustomKeywordRule> = emptyList()

    @Volatile
    var ignoredKeywords: List<String> = emptyList()

    @Volatile
    var learnedRules: List<LearnedRule> = emptyList()

    @Volatile
    var tabAddedKeywords: Map<String, List<String>> = emptyMap()

    @Volatile
    var tabRemovedKeywords: Map<String, List<String>> = emptyMap()

    private fun isKeywordRemoved(bucket: MainBucket, matchedKeyword: String): Boolean {
        val removed = tabRemovedKeywords[bucket.name].orEmpty()
        if (removed.isEmpty()) return false
        val mk = matchedKeyword.trim().lowercase(Locale.ROOT)
        return removed.any { rem ->
            val r = rem.trim().lowercase(Locale.ROOT)
            r.isNotEmpty() && (r == mk || mk.contains(r) || r.contains(mk))
        }
    }

    private val builtInNoisePhrases = listOf(
        "<media omitted>",
        "this message was deleted",
        "you deleted this message",
        "happy birthday",
        "जन्मदिन",
        "hrms id",
        "attendance performa",
        "cold drink"
    )

    /**
     * Boilerplate that is noise ONLY when it is the entire message. Phrases like
     * "R/Sir" or "For your kind information" wrap real reports in this chat, so
     * they must never be treated as substring ignore keywords.
     */
    private val standaloneNoiseExact = setOf(
        "r/sir", "r/sir,", "sir", "sir,", "dear sir", "ok", "okay", "ok sir",
        "noted", "noted sir", "noted sir.", "yes sir", "thank you", "thanks", "thanks sir",
        "for your kind information", "for your kind information sir",
        "for your information", "for your information sir", "for your inf",
        "noted with thanks", "please confirm", "done", "done sir", "yes", "no",
        "attended", "recived", "received", "permitted", "permitted by hq",
        "not permitted by hq", "permission pending", "ji sir", "ji sir,",
        "closed with remark", "from sr dme sir", "msg from sr dme sir",
        "good morning", "good morning sir", "good night", "good evening",
        "जय हिंद", "धन्यवाद", "ठीक है", "नमस्ते"
    )
    private val standaloneNoiseRegexes = listOf(
        Regex("^@⁨[^⁩]{1,40}⁩\\s*$"),
        Regex("(?i)^\\s*(?:msg\\s+received|informed\\s+to|please\\s+close\\s+after\\s+receiving)\\b[^\\n]{0,60}$"),
        Regex("(?i)^\\s*(?:kal\\s+ki|today\\s+|tomorrow\\s+)?\\s*(?:chhutti|chuti|छुट्टी|अवकाश)\\b[^\\n]{0,70}$"),
        Regex("(?i)^\\s*(?:r/sir|r/all|sir)[,.]?\\s*\\n?\\s*(?:i\\s+(?:am|shall\\s+be)\\s+(?:on\\s+)?leave|please\\s+grant\\s+my\\s+leave|i\\s+am\\s+leave)[^\\n]{0,90}$"),
        Regex("(?i)^\\s*(?:dear\\s+alok\\s+my\\s+sisters|.*seva\\s+nivrtti.*samaroh|.*सेवानिवृत्त.*विदाई)[^\\n]{0,160}$"),
        Regex("(?i)^\\s*\\+?91?\\s*\\d{10}\\s*[|\\n]\\s*[a-z][a-z\\s]{1,30}$"),
        Regex("(?i)^\\s*\\d{10}\\s*[|\\n]\\s*[a-z][a-z\\s]{1,30}$")
    )
    private val editedMarker = Regex("(?i)\\s*<this message was edited>\\s*")

    private val externalZonesAndDivs = listOf(
        "nwr", "ncr", "ner", "wr", "swr", "ser", "ecr", "ecor", "wcr", "scr", "secr", "nfr",
        "aii", "bsb", "cb/lko", "cb /lko", "lko", "pryj", "ald", "cnl", "cnb", "agc", "tdl",
        "jhs", "fzr", "umb", "jat", "mb", "jp", "svdk", "asr", "kurj", "ayc", "ubl", "valsad",
        "kota", "bpl", "rkmp", "ddu", "pnbe"
    )

    private val zoneCodes = setOf(
        "nwr", "ncr", "ner", "wr", "swr", "ser", "ecr", "ecor", "wcr", "scr", "secr", "nfr",
        "cb/lko", "cb /lko", "bsb", "aii"
    )

    private val ourOfficeHints = listOf("ssb", "tsd/ssb", "tsd", "shakurbasti", "ndls")

    fun matchesTargetGroup(groupTitle: String?): Boolean {
        val group = (groupTitle ?: "").trim()
        if (group.isEmpty()) return false
        return DeskHelpers.parseGroupKeywords(targetGroupKeyword).any { kw ->
            group.contains(kw, ignoreCase = true)
        }
    }

    /**
     * Checks whether a single keyword/synonym matches [lower].
     * Short tokens (<= 4 chars) use whole-word boundary matching so e.g. "cro"
     * won't falsely match "across" and "vb" won't match "above".
     */
    private fun matchesSingleToken(lower: String, rawToken: String): Boolean {
        val token = rawToken.trim().lowercase(Locale.ROOT)
        if (token.length < 2) return false
        return if (token.length <= 4 && token.all { it.isLetterOrDigit() }) {
            Regex("\\b${Regex.escape(token)}\\b").containsMatchIn(lower)
        } else {
            lower.contains(token)
        }
    }

    /** Supports comma-separated synonyms inside one custom rule, e.g. "wheel flat, hot axle". */
    private fun findMatchedRuleToken(lower: String, ruleKeyword: String): String? {
        return ruleKeyword.split(',', ';')
            .map { it.trim() }
            .filter { it.length >= 2 }
            .firstOrNull { matchesSingleToken(lower, it) }
    }

    fun classify(groupTitle: String?, rawBody: String?): ClassificationResult? {
        return classifyAll(groupTitle, rawBody).firstOrNull()
    }

    fun classifyAll(groupTitle: String?, rawBody: String?): List<ClassificationResult> {
        val body = (rawBody ?: "").trim()
        if (body.length < 4) return emptyList()
        if (!groupTitle.isNullOrBlank() && !matchesTargetGroup(groupTitle)) return emptyList()
        return explainClassification(body).matches.map { it.result }
    }

    /**
     * Full classification with human-readable match reasons & exact matched keywords
     * for the in-app Keyword Lab / Tester.
     */
    fun explainClassification(rawBody: String?): ClassificationReport {
        val body = editedMarker.replace((rawBody ?: "").trim(), "").trim()
        val lower = body.lowercase(Locale.ROOT)

        // 0a. Standalone-only boilerplate (never discards operational reports)
        val flat = Regex("\\s+").replace(lower, " ").trim('.', ' ', '\n', '\r')
        if (flat in standaloneNoiseExact ||
            standaloneNoiseRegexes.any { it.matches(body.trim()) }
        ) {
            return ClassificationReport(emptyList(), ignoredByKeyword = flat.ifBlank { "standalone noise" })
        }
        if (body.length < 4) return ClassificationReport(emptyList())

        // 0. Check built-in + user-defined ignore/noise keywords first
        val matchedBuiltInNoise = builtInNoisePhrases.firstOrNull { matchesSingleToken(lower, it) }
        if (matchedBuiltInNoise != null) {
            return ClassificationReport(emptyList(), ignoredByKeyword = matchedBuiltInNoise)
        }
        val matchedUserNoise = ignoredKeywords.firstOrNull { matchesSingleToken(lower, it) }
        if (matchedUserNoise != null) {
            return ClassificationReport(emptyList(), ignoredByKeyword = matchedUserNoise)
        }

        val matches = mutableListOf<ClassificationMatch>()

        val primaryId = extractPrimaryId(body)
        val route = extractFromToOrSection(body)
        val metric = extractMetric(body)
        val dateTag = extractDate(body)
        val detnMetric = extractDetentionMetric(body)

        // 1. Custom keyword rules (sorted longest-match-first so specific rules override general ones)
        val sortedCustom = customKeywordRules
            .filter { it.keyword.isNotBlank() }
            .sortedByDescending { it.keyword.length }
        for (rule in sortedCustom) {
            val hit = findMatchedRuleToken(lower, rule.keyword)
            if (hit != null) {
                matches.add(
                    ClassificationMatch(
                        result = ClassificationResult(
                            bucket = rule.bucket,
                            subType = SubTypes.CUSTOM_RULE,
                            primaryId = primaryId.ifBlank { hit.take(24) },
                            routeOrLocation = route,
                            metricOrTime = detnMetric.ifBlank { metric.ifBlank { dateTag } },
                            extraTag = hit.uppercase(Locale.ROOT).take(16)
                        ),
                        matchedKeyword = hit,
                        reason = "Custom Rule → ${rule.bucket.title}",
                        isCustomRule = true
                    )
                )
                return ClassificationReport(matches)
            }
        }

        val hasStockTag = when {
            lower.contains("vande bharat") || Regex("\\bv\\.?b\\.?\\b").containsMatchIn(lower) -> "VB"
            // Word boundaries prevent "demurrage" from being tagged as DEMU stock.
            Regex("\\bdemu\\b").containsMatchIn(lower) -> "DEMU"
            Regex("\\bmemu\\b").containsMatchIn(lower) -> "MEMU"
            Regex("\\bh2\\b|hydrogen|h₂").containsMatchIn(lower) -> "H2"
            else -> ""
        }

        // 1a. Structure-first templates: large digests and proformas contain many
        // cross-trigger words (Put Back, WRP, Detention: NIL, Truck), so their
        // document type must be decided BEFORE individual keyword rules run.
        val structuredMatch = detectStructuredTemplate(body, lower, primaryId, route, metric, dateTag, hasStockTag)
        if (structuredMatch != null) {
            if (!isKeywordRemoved(structuredMatch.result.bucket, structuredMatch.matchedKeyword)) {
                matches.add(structuredMatch)
            }
            // Never let a Position / H2 / Shunting template hide a real Detention / CRO / Stone alert.
            if (structuredMatch.result.bucket != MainBucket.DETENTION) {
                val detnHit = findDetentionMatch(lower)
                if (detnHit != null && !isKeywordRemoved(MainBucket.DETENTION, detnHit.second)) {
                    val (sub, kw) = detnHit
                    matches.add(
                        ClassificationMatch(
                            result = ClassificationResult(
                                bucket = MainBucket.DETENTION,
                                subType = sub,
                                primaryId = primaryId.ifBlank { "Incident" },
                                routeOrLocation = route,
                                metricOrTime = detnMetric.ifBlank { metric.ifBlank { dateTag } },
                                extraTag = hasStockTag
                            ),
                            matchedKeyword = kw,
                            reason = "Detention / Safety rule ($sub)"
                        )
                    )
                }
            }
            if (matches.isNotEmpty()) return ClassificationReport(matches.distinctBy { it.result.bucket to it.result.subType })
        } else {
            // 1b. User-taught learned rules: run AFTER structure templates (official letters,
            // digests, proformas, OHE status) so a taught keyword can never hijack them, but
            // BEFORE generic keyword heuristics so teaching a normal message still works.
            val sortedLearned = learnedRules
                .filter { it.keyword.isNotBlank() && !isWeakLearnedKeyword(it.keyword) }
                .sortedByDescending { it.keyword.length }
            for (rule in sortedLearned) {
                val hit = findMatchedRuleToken(lower, rule.keyword)
                if (hit != null) {
                    matches.add(
                        ClassificationMatch(
                            result = ClassificationResult(
                                bucket = rule.bucket,
                                subType = SubTypes.LEARNED_RULE,
                                primaryId = primaryId.ifBlank { hit.take(24) },
                                routeOrLocation = route,
                                metricOrTime = detnMetric.ifBlank { metric.ifBlank { dateTag } },
                                extraTag = hit.uppercase(Locale.ROOT).take(16)
                            ),
                            matchedKeyword = hit,
                            reason = "Learned rule → ${rule.bucket.title}"
                        )
                    )
                    return ClassificationReport(matches)
                }
            }
        }

        // 2. Detention & Safety Incidents
        val detnHit = findDetentionMatch(lower)
        if (detnHit != null && !isKeywordRemoved(MainBucket.DETENTION, detnHit.second)) {
            val (sub, kw) = detnHit
            matches.add(
                ClassificationMatch(
                    result = ClassificationResult(
                        bucket = MainBucket.DETENTION,
                        subType = sub,
                        primaryId = primaryId.ifBlank { "Incident" },
                        routeOrLocation = route,
                        metricOrTime = detnMetric.ifBlank { metric.ifBlank { dateTag } },
                        extraTag = hasStockTag
                    ),
                    matchedKeyword = kw,
                    reason = "Detention / Safety rule ($sub)"
                )
            )
        }

        // 2b. User-added tab keywords from Settings (filtered against boilerplate, run AFTER Detention
        // so personal keywords can never suppress safety/detention alerts).
        val addedRules = tabAddedKeywords.entries.flatMap { (bucketName, list) ->
            val bucket = MainBucket.entries.firstOrNull { it.name == bucketName } ?: return@flatMap emptyList()
            list.filter { it.length >= 3 && !isWeakLearnedKeyword(it) }
                .map { kw -> CustomKeywordRule(kw, bucket) }
        }.sortedByDescending { it.keyword.length }
        for (rule in addedRules) {
            val hit = findMatchedRuleToken(lower, rule.keyword)
            if (hit != null && matches.none { it.result.bucket == rule.bucket }) {
                matches.add(
                    ClassificationMatch(
                        result = ClassificationResult(
                            bucket = rule.bucket,
                            subType = SubTypes.CUSTOM_RULE,
                            primaryId = primaryId.ifBlank { hit.take(24) },
                            routeOrLocation = route,
                            metricOrTime = detnMetric.ifBlank { metric.ifBlank { dateTag } },
                            extraTag = hit.uppercase(Locale.ROOT).take(16)
                        ),
                        matchedKeyword = hit,
                        reason = "Tab keyword → ${rule.bucket.title}",
                        isCustomRule = true
                    )
                )
                return ClassificationReport(matches.distinctBy { it.result.bucket to it.result.subType })
            }
        }

        // 3. TT / WRP
        val ttMatch = Regex("\\b(tt|t\\.?t\\.?|wrp|w\\.?r\\.?p\\.?|time\\s*table|water\\s*recycling|working\\s*time\\s*table|wtt|corrigendum|timing\\s*change|inspection\\s*date|inspection\\s*type|night\\s+(?:footplate\\s+)?inspection|footplate|medha\\s+staff|staff\\s+deput(?:e[ds]?|y)|night\\s+maintenance|traveling\\s+program|training|counsel+ing|festival\\s+rush\\s+duty|zagro\\s+duty)\\b|(?:^|\\n)\\s*officer\\s*[:\\-]|(?:^|\\n)\\s*day\\s*[/\\-]\\s*night\\s*[:\\-]")
            .find(lower)
        if (ttMatch != null && !isKeywordRemoved(MainBucket.TT_WRP, ttMatch.value)) {
            matches.add(
                ClassificationMatch(
                    result = ClassificationResult(
                        bucket = MainBucket.TT_WRP,
                        subType = SubTypes.TT_WRP,
                        primaryId = primaryId.ifBlank { extractMessageOrRefId(body).takeIf { it != "Ext Msg" } ?: SubTypes.TT_WRP },
                        routeOrLocation = route,
                        metricOrTime = metric.ifBlank { dateTag },
                        extraTag = hasStockTag
                    ),
                    matchedKeyword = ttMatch.value,
                    reason = "TT / WRP rule"
                )
            )
        }

        // 4. Shunting Program / Yard Placement
        val shuntProgMatch = Regex("\\bshunt(?:ing)?\\s*(?:program(?:me)?|prog\\.?|schedule|plan|memo|order|chart|list)\\b").find(lower)
        val shuntMsgMatch = findShuntingMessageKeyword(lower)
            ?: Regex("(?i)\\b(?:will|may|to)\\s+be\\s+placed\\s+on\\b").find(lower)?.value
        if (shuntProgMatch != null && !isKeywordRemoved(MainBucket.SHUNTING, shuntProgMatch.value)) {
            matches.add(
                ClassificationMatch(
                    result = buildShuntingResult(body, lower, primaryId, route, metric, isProgram = true),
                    matchedKeyword = shuntProgMatch.value,
                    reason = "Shunting Program rule"
                )
            )
        } else if (shuntMsgMatch != null && !isKeywordRemoved(MainBucket.SHUNTING, shuntMsgMatch)) {
            matches.add(
                ClassificationMatch(
                    result = buildShuntingResult(body, lower, primaryId, route, metric, isProgram = false),
                    matchedKeyword = shuntMsgMatch,
                    reason = "Shunting / Yard Line rule"
                )
            )
        }

        // 5. Daily Position (VB / DEMU / H2 / Fleet)
        val posMatch = Regex("\\b(daily\\s*position|position\\s*as\\s*on|fleet\\s*position|holding|stabled\\s*position|morning\\s*position|evening\\s*position|night\\s*position|yard\\s*pos(?:ition)?|depot\\s*pos(?:ition)?|vb\\s*position|demu\\s*position|h2\\s*position|rakes?\\s*position|stock\\s*position|coach\\s*position|loco\\s*position|spares?\\s*position|rake\\s*hold|available\\s*rakes?|available\\s+at\\s+tsd|in\\s+service|under\\s*maintenance|under\\s*poh|under\\s+ss[\\s\\-]?\\d|service\\s+off)\\b|\\bic\\s*\\d{4}\\s*[–\\-:]\\s*(?:in\\s*t\\.?no|at\\s)|taken\\s+charge\\s+of\\s+rake|formation\\s+will\\s+be|railcar\\s+location\\s*(?:&|and)\\s*abnormality|non\\s*functional[\\s\\S]{0,60}?position")
            .find(lower)
        if (posMatch != null && !isKeywordRemoved(MainBucket.POSITION, posMatch.value)) {
            val posId = when {
                hasStockTag == "VB" -> "VB Position"
                hasStockTag == "DEMU" -> "DEMU Position"
                hasStockTag == "H2" -> "H2 Position"
                else -> primaryId.ifBlank { "FLEET Position" }
            }
            matches.add(
                ClassificationMatch(
                    result = ClassificationResult(
                        bucket = MainBucket.POSITION,
                        subType = SubTypes.DAILY_POSITION,
                        primaryId = posId,
                        routeOrLocation = route.ifBlank { if (ourOfficeHints.any { lower.contains(it) }) "SSB" else "" },
                        metricOrTime = dateTag.ifBlank { metric },
                        extraTag = hasStockTag
                    ),
                    matchedKeyword = posMatch.value,
                    reason = "Daily Position rule"
                )
            )
        }

        // 6. Movement (Road Truck, Scratch Rake, POH, Trial Run, Interchange, Inter-Div/Zone)
        val hasMsgHeader = hasExplicitMsgNoHeader(lower)
        val destExt = findDestinationExternalZone(lower)
        val hasExtZone = destExt != null || isOutDivisionOrZoneOfficialMsg(lower)
        val strongDepMatch = Regex("\\b(dep(?:arted|arture|\\.)?|turn\\s*out|turnout|turned\\s+out|t/out|dispatch(?:ed)?|r/t|b/t|right\\s*time|before\\s*time)\\b").find(lower)
        // Generic verbs like "left" / "sent" are only departure cues with train/route context,
        // and never when an explicit Msg No header should take precedence.
        val weakDepMatch = Regex("\\b(left|handed\\s*over|send|sent)\\b").find(lower)?.takeIf {
            !hasMsgHeader &&
                Regex("\\b(?:from|to|towards|for|via|at|ex)\\b|\\b\\d{1,2}[:.]\\d{2}\\b").containsMatchIn(lower) &&
                Regex("\\b(?:train|rake|stock|formation|coach|loco|t\\.?\\s*no|dep\\.?|departure|turnout)\\b").containsMatchIn(lower)
        }
        val depMatch = strongDepMatch ?: weakDepMatch
        val arrMatch = Regex("\\b(arr(?:ived|ival|\\.)?|reached|taken\\s*over|expected\\s+arrival|scheduled\\s+arrival|scheduled\\s+departure|actual\\s+arrival|actual\\s+departure|(?:train|rake|depot|staff|crew)\\s+(?:received|reported))\\b").find(lower)

        val movement = classifyMovement(lower, primaryId, route, metric.ifBlank { dateTag }, hasExtZone, destExt, depMatch != null)
        if (movement != null && !isKeywordRemoved(MainBucket.MOVEMENT, movement.matchedKeyword)) {
            matches.add(movement)
        } else if (arrMatch != null || depMatch != null) {
            val arrDepKw = (depMatch ?: arrMatch)?.value.orEmpty()
            if (!isKeywordRemoved(MainBucket.ARR_DEP, arrDepKw)) {
                // 7. Arr/Dep
                val isDep = depMatch != null
                matches.add(
                    ClassificationMatch(
                        result = ClassificationResult(
                            bucket = MainBucket.ARR_DEP,
                            subType = if (isDep) SubTypes.DEPARTURE_TURNOUT else SubTypes.ARRIVAL,
                            primaryId = primaryId.ifBlank { if (hasStockTag.isNotEmpty()) "$hasStockTag Rake" else "MSG" },
                            routeOrLocation = route,
                            metricOrTime = metric.ifBlank { dateTag },
                            extraTag = hasStockTag
                        ),
                        matchedKeyword = arrDepKw,
                        reason = if (isDep) "Departure / Turnout rule" else "Arrival rule"
                    )
                )
            }
        }

        // 8. Official Msg / External letter — ONLY with a real keyword/header match.
        // Strict rule: a message that matches NO keyword/header is never assigned to
        // any tab by default; it must be skipped instead of being dropped into Msg.
        val hasOfficialHeader = hasMsgHeader || destExt != null ||
            Regex("(?im)^\\s*(?:from|to|subject|copy\\s+to)\\s*:|(?:^|\\n)\\s*(?:msg|message|reference)\\s*(?:no)?\\s*[:.\\-]")
                .containsMatchIn(body)
        if (hasOfficialHeader && matches.none { it.result.bucket == MainBucket.MSG_NO_FROM_TO }) {
            val msgNoMatch = Regex("\\b(msg|message|messagea|m)\\.?\\s*no\\.?").find(lower)?.value
                ?: destExt ?: "Official header"
            if (!isKeywordRemoved(MainBucket.MSG_NO_FROM_TO, msgNoMatch)) {
                matches.add(
                    ClassificationMatch(
                        result = ClassificationResult(
                            bucket = MainBucket.MSG_NO_FROM_TO,
                            subType = if (hasExtZone) SubTypes.INTER_DIV_ZONE else SubTypes.MSG_GENERAL,
                            primaryId = extractMessageOrRefId(body).takeIf { it != "Ext Msg" } ?: primaryId.ifBlank { "MSG" },
                            routeOrLocation = route.ifBlank { destExt?.uppercase(Locale.ROOT).orEmpty() },
                            metricOrTime = dateTag.ifBlank { metric },
                            extraTag = destExt?.let { scopeForExternalCode(it) } ?: hasStockTag
                        ),
                        matchedKeyword = msgNoMatch,
                        reason = "Official message / external header rule"
                    )
                )
            }
        }

        return ClassificationReport(matches.distinctBy { it.result.bucket to it.result.subType })
    }

    /**
     * Boilerplate words/phrases that appear in almost every group message. Teaching one of
     * these as a learned rule would route the whole feed into one tab, so they are blocked.
     */
    private val weakLearnedKeywords = setOf(
        "r/sir", "sir", "madam", "please", "kindly", "thanks", "thank", "regards", "dear",
        "hai", "hain", "ho", "ki", "ka", "ke", "ko", "me", "se", "par", "kar", "karo", "karna",
        "diya", "gaya", "gayi", "nahi", "hua", "hui", "tha", "thi", "the", "for", "from", "with",
        "and", "to", "info", "information", "note", "remarks", "remark", "message", "msg",
        "control", "control room", "railway", "indian railway", "ssb", "tsd", "tsd/ssb", "room",
        "kind information", "kindly", "pls", "plz", "ok", "okay", "yes", "no"
    )

    fun isWeakLearnedKeyword(rawKeyword: String): Boolean {
        val tokens = rawKeyword.lowercase(Locale.ROOT)
            .split(',', ';')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
        if (tokens.isEmpty()) return true
        return tokens.any { tok ->
            tok in weakLearnedKeywords ||
                tok.length < 3 ||
                (tok.all { it.isDigit() } && tok.length < 4)
        }
    }

    /** True when [keyword] (supporting comma/semicolon synonyms) matches [rawBody]. */
    fun ruleMatches(rawBody: String, keyword: String): Boolean {
        val body = (rawBody ?: "").trim().lowercase(Locale.ROOT)
        if (body.length < 4 || keyword.isBlank()) return false
        return findMatchedRuleToken(body, keyword) != null
    }

    /** Suggests clean candidate keywords from a message for 1-tap rule creation in Keyword Lab. */
    fun suggestKeywords(rawBody: String): List<String> {
        val stopWords = setOf(
            "the", "and", "for", "with", "that", "this", "from", "will", "have", "been",
            "are", "was", "were", "has", "not", "but", "into", "near", "time", "date",
            "sir", "dear", "please", "kindly", "info", "information", "regards", "thanks",
            "all", "your", "our", "msg", "message", "note", "remarks", "remark", "number",
            "hai", "hain", "ki", "ka", "ke", "ko", "me", "se", "par", "kar", "karo", "karna",
            "diya", "gaya", "gayi", "nahi", "hua", "hui", "tha", "thi", "r/sir", "shri"
        )
        return rawBody.lowercase(Locale.ROOT)
            // Unicode-aware tokenization keeps Devanagari and other non-ASCII keywords.
            .split(Regex("[^\\p{L}\\p{N}/\\-]+"))
            .map { it.trim('-', '/') }
            .filter { it.length in 3..20 }
            .filter { it !in stopWords }
            .filter { tok -> tok.any { it.isLetter() } }
            .distinct()
            .take(8)
    }

    /**
     * Recognises the recurring document templates in the Control Room feed before
     * individual keywords are evaluated. Digests, incident proformas, hydrogen
     * filling logs and official letters contain cross-trigger vocabulary, so
     * matching their structural signature first prevents mis-routing.
     */
    private fun detectStructuredTemplate(
        body: String,
        lower: String,
        primaryId: String,
        route: String,
        metric: String,
        dateTag: String,
        hasStockTag: String
    ): ClassificationMatch? {
        // A. Daily VB / DEMU rake position digest
        val posHeader = Regex("(?i)(?:vb\\s*rakes?\\s*(?:position|in\\s+service|available\\s+at)|demu\\s+position|daily\\s+position|rakes?\\s+position|fleet\\s+position|position\\s+as\\s+on|stock\\s+position)")
        val icStatusLine = Regex("(?im)^\\s*[*_\\-\\s]*ic\\s*\\d{4}\\s*[–\\-:]\\s*(?:in\\s*t\\.?no|at\\s|available|will\\s+work)")
        if (posHeader.containsMatchIn(lower) ||
            body.lineSequence().count { icStatusLine.containsMatchIn(it) } >= 3
        ) {
            val posId = when {
                lower.contains("demu position") && !lower.contains("vb rake") -> "DEMU Position"
                lower.contains("vb") || lower.contains("vande bharat") -> "VB Position"
                else -> primaryId.ifBlank { "FLEET Position" }
            }
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.POSITION,
                    subType = SubTypes.DAILY_POSITION,
                    primaryId = posId,
                    routeOrLocation = route.ifBlank { "TSD/SSB" },
                    metricOrTime = dateTag.ifBlank { metric },
                    extraTag = hasStockTag
                ),
                matchedKeyword = posHeader.find(lower)?.value ?: "IC rake position list",
                reason = "Structured daily rake position digest"
            )
        }

        // B. CRO / Detention / Stone-pelting / Incident proforma
        val proforma = Regex("(?i)(\\bcase\\s*[:.*\\-]?\\s*(?:cro|detention|stone\\s*pelting|window\\s*glass|abnormalit|incident|failure)|standard\\s+message\\s+template\\s+for\\s+cro|\\bincident\\b[\\s\\S]{0,400}?\\baction\\s+taken\\b)")
        if (proforma.containsMatchIn(lower)) {
            val detn = findDetentionMatch(lower)
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.DETENTION,
                    subType = detn?.first ?: SubTypes.DETENTION_CASE,
                    primaryId = primaryId.ifBlank { "Incident" },
                    routeOrLocation = route,
                    metricOrTime = extractDetentionMetric(body).ifBlank { dateTag.ifBlank { metric } },
                    extraTag = hasStockTag
                ),
                matchedKeyword = proforma.find(lower)?.value?.trim().orEmpty().ifBlank { "Incident proforma" },
                reason = "Structured CRO / detention incident proforma"
            )
        }

        // C. Hydrogen DPC filling log / hydrogen trainset movement details
        val h2Match = Regex("(?i)(hydrogen\\s+(?:trainset|dpc|gas)|before\\s+filling|after\\s+filling|total\\s+h[₂2]|h[₂2]\\s*:)")
            .find(lower)
        if (h2Match != null) {
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.MOVEMENT,
                    subType = SubTypes.H2_FILLING,
                    primaryId = primaryId.ifBlank { "H2 Filling" },
                    routeOrLocation = route,
                    metricOrTime = dateTag.ifBlank { metric },
                    extraTag = "H2"
                ),
                matchedKeyword = h2Match.value,
                reason = "Hydrogen filling / movement details"
            )
        }

        // D. Official Message-No / reference letter with FROM/TO header
        if (hasExplicitMsgNoHeader(lower) &&
            Regex("(?im)^\\s*(?:from|to|subject|copy\\s+to|date)\\s*:|^\\s*(?:to|subject)\\s*,").containsMatchIn(lower) &&
            findDetentionMatch(lower) == null
        ) {
            val destExt = findDestinationExternalZone(lower)
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.MSG_NO_FROM_TO,
                    subType = if (destExt != null || isOutDivisionOrZoneOfficialMsg(lower)) SubTypes.INTER_DIV_ZONE else SubTypes.MSG_GENERAL,
                    primaryId = extractMessageOrRefId(body),
                    routeOrLocation = route.ifBlank { destExt?.uppercase(Locale.ROOT).orEmpty() },
                    metricOrTime = dateTag.ifBlank { metric },
                    extraTag = destExt?.let { scopeForExternalCode(it) } ?: hasStockTag
                ),
                matchedKeyword = "Official message header",
                reason = "Official Message-No letter"
            )
        }

        // D2. Official letter with Subject + To header (even without a Msg No)
        if (Regex("(?im)^\\s*(?:\\*?\\s*)?subject\\s*[:\\-]").containsMatchIn(body) &&
            Regex("(?im)^\\s*(?:\\*?\\s*)?(?:to|copy\\s+to)\\s*[:\\-,]").containsMatchIn(body) &&
            findDetentionMatch(lower) == null
        ) {
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.MSG_NO_FROM_TO,
                    subType = SubTypes.MSG_GENERAL,
                    primaryId = extractMessageOrRefId(body),
                    routeOrLocation = route,
                    metricOrTime = dateTag.ifBlank { metric },
                    extraTag = ""
                ),
                matchedKeyword = "Official letter subject header",
                reason = "Official letter with Subject/To"
            )
        }

        // E. OHE line charge / discharge status (IBL / DEMU / Washing / All lines)
        val oheAction = Regex("(?i)(?<![a-z])(?:charg(?:e[ds]?)?|discharg(?:e[ds]?)?|descharg(?:e[ds]?)?|deshcarg(?:e[ds]?)?|power\\s+(?:on|off)|powar\\s+(?:on|off))(?![a-z])|चार्ज|डिस्चार्ज|पावर\\s+(?:ऑन|ऑफ|ऑफ़)|charged\\s+condition|discharge\\s+position")
        val oheScope = Regex("(?i)\\bohe\\b|\\bibl\\b|\\bdemu\\b|washing\\s+l[ai]n[ea]|\\b(?:crean|caran|crane)\\s+p[oa]w[ae]r|क्रेन\\s+पावर|लाइन")
        val isRakeTakeover = Regex("(?i)\\b(?:taken|taking)\\s+charge\\b|\\bcharge\\s+of\\s+(?:the\\s+)?rake\\b").containsMatchIn(lower)
        if (oheAction.containsMatchIn(lower) && oheScope.containsMatchIn(lower) &&
            !isRakeTakeover && findDetentionMatch(lower) == null && !lower.contains("hydrogen")
        ) {
            val discharging = Regex("(?i)discharg|descharg|deshcarg|डिस्चार्ज|पावर\\s+(?:ऑफ|ऑफ़)").containsMatchIn(lower)
            val lineTag = Regex("(?i)\\b((?:ibl|demu|washing|pit|sick|stabling|nws)[\\s\\-#]*(?:line|lane)?[\\s\\-]*(?:no\\.?\\s*)?\\d*|all\\s+(?:lines?|ohe\\s+lines?)|(?:crean|caran|crane)\\s+p[oa]war|क्रेन\\s+पावर)\\b")
                .find(lower)?.value?.trim().orEmpty()
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.OHE_LINES,
                    subType = if (discharging) SubTypes.OHE_DISCHARGE else SubTypes.OHE_CHARGE,
                    primaryId = lineTag.ifBlank { "OHE Line" },
                    routeOrLocation = "TSD/SSB",
                    metricOrTime = metric.ifBlank { dateTag },
                    extraTag = if (lower.contains("ibl")) "IBL" else ""
                ),
                matchedKeyword = oheAction.find(lower)?.value.orEmpty(),
                reason = "OHE line charge / discharge status"
            )
        }

        // F. Hindi shunting program (numbered line/stabling instructions)
        if (lower.contains("शंटिंग") &&
            Regex("(प्रोग्राम|शिफ्ट|दिनांक|पिट|स्टेबल|लाइन|nws)").containsMatchIn(lower)
        ) {
            return ClassificationMatch(
                result = buildShuntingResult(body, lower, primaryId, route, metric.ifBlank { dateTag }, isProgram = true),
                matchedKeyword = "शंटिंग प्रोग्राम",
                reason = "Hindi shunting program rule"
            )
        }

        // G. Hindi administrative / disciplinary orders
        if (Regex("(नियंत्रण\\s+प्रभारी|अनुशासनात्मक\\s+कार्रवाई|रजिस्टर\\s+विवरण|कृपया\\s+ध्यान\\s+दें)").containsMatchIn(lower)) {
            return ClassificationMatch(
                result = ClassificationResult(
                    bucket = MainBucket.MSG_NO_FROM_TO,
                    subType = SubTypes.MSG_GENERAL,
                    primaryId = "Hindi Admin Order",
                    routeOrLocation = "TSD/SSB",
                    metricOrTime = dateTag.ifBlank { metric },
                    extraTag = ""
                ),
                matchedKeyword = "Hindi admin order",
                reason = "Hindi administrative order"
            )
        }

        return null
    }

    private fun findDetentionMatch(lower: String): Pair<String, String>? {
        val stone = Regex("\\b(stone[\\s\\-]*pelting|stonepelting|pelting|pelted|stone\\s+(?:hit|struck|thrown|throwing|damage|incident)|hit\\s+by\\s+stone|patthar(?:bazi)?|pathar(?:bazi)?|(?:window|windscreen|wind\\s*shield|lookout|front|side|door|coach)\\s*glass|(?:broken|cracked|damaged|shattered)\\s+glass|glass\\s+(?:broken|breaking|cracked|crack|damaged|shattered))\\b|(पत्थर\\s*मार[ाेी]?|पत्थरबाज[ी]?|शीश[ाे]\\s+की\\s+बाहरी|शीश[ाे]\\s+(?:टूट|फूट|चटक)|कांच\\s*(?:टूट|फूट|चटक))").find(lower)
        if (stone != null) return SubTypes.STONE_PELTING to stone.value
        if (Regex("\\bstones?\\b").containsMatchIn(lower)) {
            val hit = listOf("glass", "coach", "train", "rake", "crack", "broken", "breaking", "damage", "struck").firstOrNull { lower.contains(it) }
            if (hit != null) return SubTypes.STONE_PELTING to "stone + $hit"
        }

        val cro = Regex("\\b(c\\.?r\\.?o\\.?|m\\.?r\\.?o\\.?|cattle\\s*run\\s*over|man\\s*run\\s*over)\\b").find(lower)
        if (cro != null) return SubTypes.CRO_MRO to cro.value

        val putBack = Regex("\\bput[\\s\\-]?back(?:ed)?\\b").find(lower)
        if (putBack != null) return SubTypes.PUT_BACK to putBack.value

        val joint = listOf("joint note", "joint inspection", "joint report").firstOrNull { lower.contains(it) }
        if (joint != null) return SubTypes.JOINT_NOTE to joint

        val late = Regex("\\b(running\\s+late|late[\\s\\-]*start|late[\\s\\-]*dep(?:arture|arted|\\.)?|delayed[\\s\\-]*(?:start|dep(?:arture)?)|late[\\s\\-]*turn\\s*out|late[\\s\\-]*turnout|late\\s+by\\s+\\d+)\\b").find(lower)
        if (late != null) return SubTypes.LATE_START to late.value

        val safety = Regex("\\b(detention|detained|detn\\.?|alarm\\s*chain|acp|chain\\s*pull(?:ing|ed)?|hot\\s*axle|wheel\\s*flat|flat\\s*tyre|brake\\s*binding|brake\\s*block\\s*jammed|braking\\s+applied|bp\\s*drop|fp\\s*drop|deadman|pressure\\s+drop|ohe\\s*fail(?:ure)?|signal\\s*fail(?:ure)?|point\\s*fail(?:ure)?|axle\\s*counter|track\\s*circuit|smoke|fire\\s+(?:in|alarm|detection\\s+system\\s+fault)|jerk|unusual|derailment|derailed|shut[\\s\\-]*down|hydraulic\\s+oil|single\\s+dpc|spark(?:ing)?|nut[\\s\\-]bolt|b\\.?d\\.?\\s*crane|breakdown|break\\s*down)\\b").find(lower)
        if (safety != null) return SubTypes.DETENTION_CASE to safety.value

        // Bare "<N> min(s)" / "<N>\"" is only a detention signal in an incident/delay context;
        // otherwise it belongs to shunting programs, TT/WRP or Arr/Dep timings.
        val detentionContext = Regex("\\b(detention|detained|detn\\.?|detain|held|delay(?:ed|s)?|late|stopped|stoppage|stalled|stranded|incident|safety|failure|breakdown|alarm\\s*chain|hot\\s*axle|wheel\\s*flat|cro|mro|put[\\s\\-]?back|stone\\s*pelting)\\b")
        if (detentionContext.containsMatchIn(lower)) {
            val mins = Regex("\\b\\d+\\s*(?:minutes|mins|min|\")(?=\\s|$)").find(lower)
            if (mins != null) return SubTypes.DETENTION_CASE to mins.value
        }

        return null
    }

    private fun classifyMovement(
        lower: String,
        trainOrRake: String,
        route: String,
        timeOrMin: String,
        hasExternalZone: Boolean,
        destExternalZone: String?,
        isDeparture: Boolean
    ): ClassificationMatch? {
        Regex("\\b(truck|mc/tc|tc/mc|road\\s*movement|by\\s*road|send\\s*by\\s*road|trailer|flat\\s*bed|flatbed|lorry)\\b").find(lower)?.let { m ->
            return ClassificationMatch(
                result = ClassificationResult(MainBucket.MOVEMENT, SubTypes.TRUCK_MOVEMENT, trainOrRake.ifBlank { "Road Truck" }, route, timeOrMin, "ROAD"),
                matchedKeyword = m.value,
                reason = "Road / Truck Movement rule"
            )
        }
        Regex("\\b(scratch\\s*rake|scratch\\s*formation)\\b").find(lower)?.let { m ->
            return ClassificationMatch(
                result = ClassificationResult(MainBucket.MOVEMENT, SubTypes.SCRATCH_RAKE, trainOrRake.ifBlank { "Scratch Rake" }, route, timeOrMin, "SCRATCH"),
                matchedKeyword = m.value,
                reason = "Scratch Rake rule"
            )
        }
        Regex("\\b(poh|p\\.o\\.h\\.?|ioh|i\\.o\\.h\\.?|shop\\s*out|workshop|sick\\s*marked|fit\\s*certificate|rerailment)\\b").find(lower)?.let { m ->
            return ClassificationMatch(
                result = ClassificationResult(MainBucket.MOVEMENT, SubTypes.POH_RAKE, trainOrRake.ifBlank { "POH Stock" }, route, timeOrMin, "POH"),
                matchedKeyword = m.value,
                reason = "POH / Workshop rule"
            )
        }
        Regex("\\b(trial\\s*run|trial\\s*stock|speed\\s*trial|oscillation\\s*trial|rdso)\\b").find(lower)?.let { m ->
            return ClassificationMatch(
                result = ClassificationResult(MainBucket.MOVEMENT, SubTypes.TRIAL_RUN, trainOrRake.ifBlank { "Trial Stock" }, route, timeOrMin, "TRIAL"),
                matchedKeyword = m.value,
                reason = "Trial Run rule"
            )
        }
        Regex("\\b(interchange|rake\\s*swap|swap(?:ped)?|hand(?:ed)?\\s*over|taken\\s*over|transfer(?:red)?|diverted|dead\\s*loco|towing|banking|pilot)\\b").find(lower)?.let { m ->
            return ClassificationMatch(
                result = ClassificationResult(
                    MainBucket.MOVEMENT,
                    SubTypes.RAKE_INTERCHANGE,
                    trainOrRake.ifBlank { "Rake Swap" },
                    route.ifBlank { destExternalZone?.uppercase(Locale.ROOT).orEmpty() },
                    timeOrMin,
                    destExternalZone?.let { scopeForExternalCode(it) } ?: if (isDeparture) "OUT" else ""
                ),
                matchedKeyword = m.value,
                reason = "Interchange / Swap rule"
            )
        }
        if (hasExternalZone) {
            val moveVerb = Regex("\\b(dispatch|move|moving|proceed|transfer|sent|send|bound)\\b").find(lower)
            if (destExternalZone != null || moveVerb != null) {
                return ClassificationMatch(
                    result = ClassificationResult(
                        MainBucket.MOVEMENT,
                        SubTypes.INTER_DIV_ZONE,
                        trainOrRake.ifBlank { "Stock Move" },
                        route.ifBlank { destExternalZone?.uppercase(Locale.ROOT).orEmpty() },
                        timeOrMin,
                        destExternalZone?.let { scopeForExternalCode(it) } ?: "INTER-DIV"
                    ),
                    matchedKeyword = destExternalZone ?: moveVerb?.value.orEmpty(),
                    reason = "Inter-Div / Inter-Zone Movement rule"
                )
            }
        }
        return null
    }

    private fun isOutDivisionOrZoneOfficialMsg(lower: String): Boolean {
        val cleaned = Regex("\\b\\d{4,5}(?:/\\d{2,5})?\\s+[a-z]{2,5}\\s*[\\-–/]\\s*[a-z]{2,5}\\b").replace(
            Regex("\\(\\s*[a-z]{2,5}\\s*[\\-–/]\\s*[a-z]{2,5}(?:\\s+[a-z.\\s]{1,18})?\\)").replace(
                stripStockZoneSuffix(lower),
                " "
            ),
            " "
        )
        return externalZonesAndDivs.any { code ->
            Regex("\\b${Regex.escape(code)}\\b").containsMatchIn(cleaned)
        }
    }

    private fun stripStockZoneSuffix(lower: String): String {
        val s = Regex("\\b(?:demu|memu|emu|vb|v\\.?b\\.?|vande\\s*bharat)\\s*\\(?\\s*(?:ecr|nwr|ncr|ner|wr|swr|ser|ecor|wcr|scr|secr|nfr)\\s*\\)?")
            .replace(lower, " ")
        return Regex("\\b\\d{4,5}\\s*\\(?\\s*(?:ecr|nwr|ncr|ner|wr|swr|ser|ecor|wcr|scr|secr|nfr)\\s*\\)?")
            .replace(s, " ")
    }

    private fun findDestinationExternalZone(lower: String): String? {
        val scrubbed = stripStockZoneSuffix(lower)
        for (zone in externalZonesAndDivs) {
            val z = Regex.escape(zone)
            val destPattern = Regex(
                "\\b(?:to|for|towards|via|way\\s+to|go\\s+to|proceed\\s+to|dispatch(?:ed)?\\s+to|move\\s+to|handed\\s+over\\s+to|ssb\\s*[\\-–/]\\s*|ndls\\s*[\\-–/]\\s*|tsd\\s*[\\-–/]\\s*)\\s*$z\\b"
            )
            if (destPattern.containsMatchIn(scrubbed)) return zone
        }
        return null
    }

    private fun scopeForExternalCode(code: String): String =
        if (code in zoneCodes) "INTER-ZONE" else "INTER-DIV"

    fun isShuntingText(rawBody: String): Boolean {
        val lower = rawBody.lowercase(Locale.ROOT)
        return Regex("\\bshunt(?:ing)?\\s*(?:program(?:me)?|prog\\.?|schedule|plan|memo|order|chart|list)\\b").containsMatchIn(lower) ||
            findShuntingMessageKeyword(lower) != null
    }

    private fun findShuntingMessageKeyword(lower: String): String? {
        Regex("\\b(shunt|shunting|shunter|pit\\s*entry|pit\\s*release|turn\\s*table|yard\\s*shunt|movement\\s+sign|tandem|place\\s+next\\s+(?:coach|bogie|axle))\\b|शंटिंग|स्टेबल|पिट").find(lower)?.let {
            return it.value
        }
        val line = Regex("\\b(pit\\s*line|washing\\s*line|sick\\s*line|sickline|stabling\\s*line|inspection\\s*line|yard\\s*line|demu\\s*line(?:\\s*no\\.?\\s*\\d+)?|demu\\s*\\d|ibl\\s*\\d|nws[\\s\\-]?\\d)\\b").find(lower)
        val action = Regex("\\b(plac(?:ed|ement)|withdraw(?:n|al)|draw(?:n)?\\s*out|coupl(?:ed|ing)|uncoupl(?:ed|ing)|formation|stabl(?:ed|ing)|attach(?:ed|ing)?|detach(?:ed|ing)?|backing)\\b").find(lower)
        return if (line != null && action != null) "${line.value} + ${action.value}" else null
    }

    private fun hasExplicitMsgNoHeader(lower: String): Boolean =
        Regex("\\b(msg|message|messagea|m)\\.?\\s*no\\.?\\s*[:\\-]?\\s*[a-z0-9/\\-]+").containsMatchIn(lower) ||
            Regex("(?im)(?:^|\\n)\\s*msg\\s*[:\\-]\\s*[a-z0-9/\\-]+").containsMatchIn(lower)

    private fun buildShuntingResult(
        body: String,
        lower: String,
        trainOrRake: String,
        route: String,
        timeOrMin: String,
        isProgram: Boolean
    ): ClassificationResult {
        val sub = if (isProgram) SubTypes.SHUNTING_PROGRAM else SubTypes.SHUNTING_PLACEMENT
        val lineTag = Regex("(?i)\\b((?:pit|washing|sick|stabling|inspection)\\s*line(?:\\s*no\\.?\\s*\\d+)?|line\\s*no\\.?\\s*\\d+)\\b")
            .find(body)?.groupValues?.getOrNull(1)?.trim().orEmpty()
        val id = trainOrRake.ifBlank { if (isProgram) "Shunting Prog" else "Shunting" }
        val metric = timeOrMin.ifEmpty { extractDate(body) }
        val extra = if (Regex("\\bv\\.?b\\.?\\b").containsMatchIn(lower) || lower.contains("vande bharat")) "VB" else ""
        return ClassificationResult(
            bucket = MainBucket.SHUNTING,
            subType = sub,
            primaryId = id,
            routeOrLocation = lineTag.ifEmpty { route.ifEmpty { "SSB Yard" } },
            metricOrTime = metric,
            extraTag = extra
        )
    }

    private fun extractTopOfficialLetterNo(body: String): String? {
        val topLines = body.lines().take(4).joinToString("\n")
        val match = Regex("(?im)^\\s*(?:no|ref(?:\\.\\s*no)?|letter\\.?\\s*no|l\\.?\\s*no|memo\\s*no|m\\.?\\s*no)\\.?\\s*[:\\-]?\\s*([a-z0-9][a-z0-9/&.\\-]{1,28})")
            .find(topLines) ?: return null
        val code = match.groupValues[1].trim().trimEnd(',', '.')
        if (code.none { it.isDigit() }) return null
        return code.uppercase(Locale.ROOT)
    }

    private fun extractMessageOrRefId(body: String): String {
        Regex("(?i)\\b(?:msg|message|messagea|m)\\.?\\s*no\\.?\\s*[:\\-]?\\s*([a-z0-9/&\\-]+)")
            .find(body)?.groupValues?.getOrNull(1)?.trimEnd(',', '.')
            ?.let { return "Msg #${it.uppercase(Locale.ROOT)}" }

        Regex("(?im)(?:^|\\n)\\s*msg\\s*[:\\-]\\s*([a-z0-9/&\\-]+)")
            .find(body)?.groupValues?.getOrNull(1)?.trimEnd(',', '.')
            ?.let { return "Msg #${it.uppercase(Locale.ROOT)}" }

        extractTopOfficialLetterNo(body)?.let { return "Msg #$it" }

        Regex("(?i)\\b(?:ref(?:\\.\\s*no\\.?)?|letter\\.?\\s*no\\.?|l\\.?\\s*no\\.?|memo\\s*no\\.?|m\\.?\\s*no\\.?)\\s*[:\\-]?\\s*([a-z0-9][a-z0-9/&\\-]{1,28})")
            .find(body)?.groupValues?.getOrNull(1)?.trimEnd(',', '.')
            ?.let { return "Msg #${it.uppercase(Locale.ROOT)}" }

        extractTopSlashRefCode(body)?.let { return "Ref #$it" }

        Regex("(?im)(?:^|\\n)\\s*from\\s*[:\\-]\\s*([^\\n,;]{2,24})")
            .find(body)?.groupValues?.getOrNull(1)?.trim()
            ?.let { return "Ext: $it" }

        return "Ext Msg"
    }

    private fun extractTopSlashRefCode(body: String): String? {
        val topLines = body.lines().take(3).joinToString("\n")
        val candidate = Regex("(?i)\\b([A-Z]{2,6}/[A-Z0-9/\\-]*\\d+[A-Z0-9/\\-]*|\\d{1,5}/[A-Z]{2,6}(?:/[A-Z0-9]{1,6})?)\\b")
            .find(topLines)?.groupValues?.getOrNull(1)?.uppercase(Locale.ROOT) ?: return null
        if (candidate.contains("TSD/SSB", ignoreCase = true) || candidate.contains("SSE/", ignoreCase = true)) {
            return null
        }
        return candidate
    }

    private fun extractPrimaryId(text: String): String {
        Regex("(?i)\\b(?:T\\.?\\s*No\\.?|T/No\\.?|Tr\\.?\\s*No\\.?|Train(?:\\s*No\\.?)?)\\s*[:\\-]?\\s*(\\d{4,5}(?:/\\d{2,5})?)")
            .find(text)?.let { return "T.${it.groupValues[1]}" }

        Regex("(?i)\\b(\\d{5})\\s*(?:\\(|\\-|\\s)*(?:VB|V\\.?B\\.?|Vande\\s*Bharat|Exp(?:ress)?|SF|Spl|Special|DEMU|EMU|MEMU)\\b")
            .find(text)?.let { return "T.${it.groupValues[1]}" }

        Regex("(?i)\\b(IC[\\s\\-]?\\d{4})\\b")
            .find(text)?.let { return it.groupValues[1].uppercase(Locale.ROOT).replace(" ", "") }

        Regex("(?i)\\b((?:DEMU|MEMU|EMU)\\s+(?:[A-Z]{2,5}\\s+)?\\d{4,6})\\b")
            .find(text)?.let { return Regex("\\s+").replace(it.groupValues[1].uppercase(Locale.ROOT), " ") }

        Regex("(?i)\\b(?:Rake|Set)\\s*(?:No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9\\-]{1,10})\\b")
            .find(text)?.let {
                val token = it.groupValues[1].trim()
                if (token.any { ch -> ch.isDigit() }) return "Rake $token"
            }

        Regex("(?i)\\b(?:Rail\\s*Car|SPIC|BD\\s*Van|Loco)\\s*(?:No\\.?)?\\s*[:\\-]?\\s*([A-Z0-9]{4,8})")
            .find(text)?.let { return it.value.trim() }

        Regex("(?i)\\b(?:Hydrogen\\s+)?(?:DPC|TC)\\s*(?:No\\.?)?\\s*[:\\-]?\\s*(\\d{5,6})\\b")
            .find(text)?.let { return "DPC ${it.groupValues[1]}" }

        return ""
    }

    private fun extractFromToOrSection(text: String): String {
        Regex("(?i)(?:Div(?:ision)?\\.?\\s*/\\s*)?Section\\s*[:\\-]\\s*([^\\n]+)")
            .find(text)?.let { return it.groupValues[1].trim() }
        Regex("(?i)\\b([A-Z]{2,5}\\s*[\\-–/]\\s*[A-Z]{2,5})\\b")
            .find(text)?.let { return it.groupValues[1].trim() }
        return ""
    }

    private fun extractDetentionMetric(text: String): String {
        val value = Regex("(?im)\\bDetention\\s*[:\\-]\\s*(?:\\r?\\n\\s*)?(Nil|Zero|\\d+\\s*(?:minutes|mins|min|hrs?|\")[^\\n.]*)")
            .find(text)?.groupValues?.getOrNull(1)?.trim()?.trimEnd('.')
        return if (!value.isNullOrEmpty()) "Detn: $value" else ""
    }

    private fun extractMetric(text: String): String {
        Regex("(?i)(\\d+\\s*(?:minutes|mins|min|\"))")
            .find(text)?.let { return it.groupValues[1].trim() }
        Regex("(?i)\\b(\\d{1,2}[:.]\\d{2}\\s*hrs?)\\b")
            .find(text)?.let { return it.groupValues[1].trim() }
        Regex("(?<!\\d)(\\d{1,2}[:.]\\d{2})(?![./-]\\d{2,4}|\\d)")
            .find(text)?.let { return it.groupValues[1].trim() }
        return ""
    }

    private fun extractDate(text: String): String {
        return Regex("\\b(\\d{1,2}[./-]\\d{1,2}[./-]\\d{2,4})\\b")
            .find(text)?.groupValues?.getOrNull(1).orEmpty()
    }
}
