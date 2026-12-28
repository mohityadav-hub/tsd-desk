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
        val body = (rawBody ?: "").trim()
        if (body.length < 4) return ClassificationReport(emptyList())

        val lower = body.lowercase(Locale.ROOT)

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
            lower.contains("demu") -> "DEMU"
            lower.contains("memu") -> "MEMU"
            Regex("\\bh2\\b|hydrogen").containsMatchIn(lower) -> "H2"
            else -> ""
        }

        // 2. Detention & Safety Incidents
        val detnHit = findDetentionMatch(lower)
        if (detnHit != null) {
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

        // 3. TT / WRP
        val ttMatch = Regex("\\b(tt|t\\.?t\\.?|wrp|w\\.?r\\.?p\\.?|time\\s*table|water\\s*recycling|working\\s*time\\s*table|wtt|corrigendum|timing\\s*change)\\b")
            .find(lower)
        if (ttMatch != null) {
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
        if (shuntProgMatch != null) {
            matches.add(
                ClassificationMatch(
                    result = buildShuntingResult(body, lower, primaryId, route, metric, isProgram = true),
                    matchedKeyword = shuntProgMatch.value,
                    reason = "Shunting Program rule"
                )
            )
        } else if (shuntMsgMatch != null) {
            matches.add(
                ClassificationMatch(
                    result = buildShuntingResult(body, lower, primaryId, route, metric, isProgram = false),
                    matchedKeyword = shuntMsgMatch,
                    reason = "Shunting / Yard Line rule"
                )
            )
        }

        // 5. Daily Position (VB / DEMU / H2 / Fleet)
        val posMatch = Regex("\\b(daily\\s*position|position\\s*as\\s*on|fleet\\s*position|holding|stabled\\s*position|morning\\s*position|evening\\s*position|night\\s*position|yard\\s*pos(?:ition)?|depot\\s*pos(?:ition)?|vb\\s*position|demu\\s*position|h2\\s*position|rake\\s*position|stock\\s*position|coach\\s*position|loco\\s*position|spares?\\s*position|rake\\s*hold|available\\s*rakes?|under\\s*maintenance|under\\s*poh)\\b")
            .find(lower)
        if (posMatch != null) {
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
        val destExt = findDestinationExternalZone(lower)
        val hasExtZone = destExt != null || isOutDivisionOrZoneOfficialMsg(lower)
        val depMatch = Regex("\\b(dep(?:arted|arture|\\.)?|turn\\s*out|turnout|dispatch(?:ed)?|left|handed\\s*over|send|sent|r/t|b/t|right\\s*time|before\\s*time)\\b").find(lower)
        val arrMatch = Regex("\\b(arr(?:ived|ival|\\.)?|reached|received|taken\\s*over|reported)\\b").find(lower)

        val movement = classifyMovement(lower, primaryId, route, metric.ifBlank { dateTag }, hasExtZone, destExt, depMatch != null)
        if (movement != null) {
            matches.add(movement)
        } else if (arrMatch != null || depMatch != null) {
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
                    matchedKeyword = (depMatch ?: arrMatch)?.value.orEmpty(),
                    reason = if (isDep) "Departure / Turnout rule" else "Arrival rule"
                )
            )
        }

        // 8. Official Msg / External letter / Fallback
        val hasMsgHeader = hasExplicitMsgNoHeader(lower)
        if (matches.isEmpty() || (hasMsgHeader && matches.none { it.result.bucket == MainBucket.MSG_NO_FROM_TO })) {
            val isFallback = matches.isEmpty() && !hasMsgHeader
            val msgNoMatch = Regex("\\b(msg|message|messagea|m)\\.?\\s*no\\.?").find(lower)?.value
                ?: destExt ?: ""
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
                    matchedKeyword = msgNoMatch.ifBlank { "No specific keyword" },
                    reason = if (isFallback) "Fallback — add a custom rule to sort elsewhere" else "Official message / external header rule",
                    isFallback = isFallback
                )
            )
        }

        return ClassificationReport(matches.distinctBy { it.result.bucket to it.result.subType })
    }

    /** Suggests clean candidate keywords from a message for 1-tap rule creation in Keyword Lab. */
    fun suggestKeywords(rawBody: String): List<String> {
        val stopWords = setOf(
            "the", "and", "for", "with", "that", "this", "from", "will", "have", "been",
            "are", "was", "were", "has", "not", "but", "into", "near", "time", "date",
            "sir", "dear", "please", "kindly", "info", "information", "regards", "thanks",
            "all", "your", "our", "msg", "message", "note", "remarks", "remark", "number"
        )
        return rawBody.lowercase(Locale.ROOT)
            .split(Regex("[^a-z0-9/\\-]+"))
            .map { it.trim('-', '/') }
            .filter { it.length in 3..20 }
            .filter { it !in stopWords }
            .filter { tok -> tok.any { it.isLetter() } }
            .distinct()
            .take(8)
    }

    private fun findDetentionMatch(lower: String): Pair<String, String>? {
        val stone = Regex("\\b(stone[\\s\\-]*pelting|stonepelting|pelting|pelted|stone\\s+(?:hit|struck|thrown|throwing|damage|incident)|hit\\s+by\\s+stone|patthar(?:bazi)?|pathar(?:bazi)?|(?:window|windscreen|wind\\s*shield|lookout|front|side|door|coach)\\s*glass|(?:broken|cracked|damaged|shattered)\\s+glass|glass\\s+(?:broken|breaking|cracked|crack|damaged|shattered))\\b").find(lower)
        if (stone != null) return SubTypes.STONE_PELTING to stone.value
        if (lower.contains("stone")) {
            val hit = listOf("glass", "coach", "train", "rake", "crack", "broken", "breaking", "damage", "struck").firstOrNull { lower.contains(it) }
            if (hit != null) return SubTypes.STONE_PELTING to "stone + $hit"
        }

        val cro = Regex("\\b(c\\.?r\\.?o\\.?|m\\.?r\\.?o\\.?|cattle\\s*run\\s*over|man\\s*run\\s*over)\\b").find(lower)
        if (cro != null) return SubTypes.CRO_MRO to cro.value

        val putBack = Regex("\\bput[\\s\\-]?back(?:ed)?\\b").find(lower)
        if (putBack != null) return SubTypes.PUT_BACK to putBack.value

        val joint = listOf("joint note", "joint inspection", "joint report").firstOrNull { lower.contains(it) }
        if (joint != null) return SubTypes.JOINT_NOTE to joint

        val late = Regex("\\b(late[\\s\\-]*start|late[\\s\\-]*dep(?:arture|arted|\\.)?|delayed[\\s\\-]*(?:start|dep(?:arture)?)|late[\\s\\-]*turn\\s*out|late[\\s\\-]*turnout)\\b").find(lower)
        if (late != null) return SubTypes.LATE_START to late.value

        val safety = Regex("\\b(detention|detained|detn\\.?|alarm\\s*chain|acp|chain\\s*pull(?:ing|ed)?|hot\\s*axle|wheel\\s*flat|flat\\s*tyre|brake\\s*binding|bp\\s*drop|fp\\s*drop|ohe\\s*fail(?:ure)?|signal\\s*fail(?:ure)?|point\\s*fail(?:ure)?|axle\\s*counter|track\\s*circuit|smoke|fire|jerk|unusual)\\b").find(lower)
        if (safety != null) return SubTypes.DETENTION_CASE to safety.value

        val mins = Regex("\\b\\d+\\s*(?:min|mins|minutes|\")\\b").find(lower)
        if (mins != null) return SubTypes.DETENTION_CASE to mins.value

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
        Regex("\\b(truck|mc/tc|tc/mc|road\\s*movement|by\\s*road|send\\s*by\\s*road|trailer|flat\\s*bed|flatbed|lorry|crane)\\b").find(lower)?.let { m ->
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
        Regex("\\b(shunt|shunting|shunter|pit\\s*entry|pit\\s*release|turn\\s*table|yard\\s*shunt)\\b").find(lower)?.let {
            return it.value
        }
        val line = Regex("\\b(pit\\s*line|washing\\s*line|sick\\s*line|sickline|stabling\\s*line|inspection\\s*line|yard\\s*line)\\b").find(lower)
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
        val extra = if (lower.contains("vb") || lower.contains("vande bharat")) "VB" else ""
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
        return ""
    }

    private fun extractDate(text: String): String {
        return Regex("\\b(\\d{1,2}[./-]\\d{1,2}[./-]\\d{2,4})\\b")
            .find(text)?.groupValues?.getOrNull(1).orEmpty()
    }
}
