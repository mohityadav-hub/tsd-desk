package com.mohit.officemsgsorter.rules

/**
 * Chat-derived keyword catalogue grouped by tab and by specific work type.
 * Built from 15,431 real "Control Room TSD/SSB" messages (07/06/26–28/12/26).
 *
 * This is a built-in reference/display library, NOT an overriding custom rule
 * list: custom rules short-circuit classification, so keeping these as a
 * structured catalogue preserves the precision of [MessageClassifier].
 */
data class KeywordGroup(val title: String, val keywords: List<String>)
data class TabKeywordCatalog(val bucket: MainBucket, val groups: List<KeywordGroup>)

/** Persisted user edits: removed built-in keywords and added personal keywords per bucket. */
data class TabKeywordEdits(
    val removed: Map<String, List<String>> = emptyMap(),
    val added: Map<String, List<String>> = emptyMap()
)

object TabKeywordLibrary {
    val catalog: List<TabKeywordCatalog> = listOf(
        TabKeywordCatalog(MainBucket.MSG_NO_FROM_TO, listOf(
            KeywordGroup("Official Message / Letter No.", listOf(
                "Message No.", "MSG -", "M.NO-", "Reference Message No.-",
                "FROM: SSE/G/TSD/SSB", "TO: CTC NDLS", "Copy To:", "Subject:",
                "BPC No.", "Rail Car No."
            )),
            KeywordGroup("Hindi / Admin Orders", listOf(
                "कृपया ध्यान दें", "नियंत्रण प्रभारी", "रजिस्टर विवरण",
                "अनुशासनात्मक कार्रवाई", "अटेंडेंस परफॉर्मा", "Order by Sr.DME", "Duty Roster"
            )),
            KeywordGroup("Passenger / Misc", listOf(
                "PNR", "Aisle Platform", "CCTV footage", "DG Set repair", "Pass request"
            ))
        )),
        TabKeywordCatalog(MainBucket.ARR_DEP, listOf(
            KeywordGroup("Arrival", listOf(
                "arrived in TSD SSB", "arrived in the depot", "arrived", "arrival",
                "Actual Arrival", "Scheduled Arrival at Sonipat", "Expected arrival", "reached",
                "taken over", "staff received", "train reported"
            )),
            KeywordGroup("Departure / Turnout", listOf(
                "Scheduled Departure", "Actual Departure", "DEP.FROM", "departed", "departure",
                "turn out", "turnout", "turned out", "t/out", "dispatched", "dispatch",
                "right time", "before time", "r/t", "b/t", "left", "handed over"
            ))
        )),
        TabKeywordCatalog(MainBucket.DETENTION, listOf(
            KeywordGroup("CRO / MRO", listOf(
                "Case: CRO", "Case: MRO", "CRO occurred", "standard message template for cro",
                "Pole No.", "Div./Section:", "Incident:", "Action Taken:", "Detention:"
            )),
            KeywordGroup("Stone Pelting / Glass", listOf(
                "Case: Stone Pelting", "stone pelting", "pelted", "patthar", "pathar",
                "Window glass", "windscreen", "lookout glass", "broken glass", "cracked glass",
                "पत्थर मारा", "पत्थरबाजी", "शीशे की बाहरी परत", "शीशा टूटा", "कांच टूटा",
                "Joint note", "Joint inspection", "Joint report"
            )),
            KeywordGroup("Delay / Put Back", listOf(
                "running late", "late start", "late dep", "late turnout", "late by",
                "Put Back", "putbacked", "Detention", "detained", "detn"
            )),
            KeywordGroup("Technical Failure / Safety", listOf(
                "Deadman", "pressure drop", "bp drop", "fp drop", "shut down", "single DPC",
                "hydraulic oil", "braking applied", "brake binding", "brake block jammed",
                "Nut-bolt", "sparking", "derailment", "derailed", "B.D crane", "breakdown",
                "hot axle", "alarm chain", "acp", "chain pulling", "wheel flat", "flat tyre",
                "ohe failure", "signal failure", "point failure", "axle counter", "track circuit",
                "smoke", "fire alarm", "jerk", "unusual"
            ))
        )),
        TabKeywordCatalog(MainBucket.POSITION, listOf(
            KeywordGroup("Daily VB / DEMU Digest", listOf(
                "*VB RAKES POSITION*", "VB RAKE POSITION", "*VB RAKES IN SERVICE*",
                "*VB RAKES AVAILABLE AT TSD/SSB DEPOT*", "*DEMU POSITION*",
                "IC – In T.No.", "Rake Replacement Plan", "Today's Abnormalities"
            )),
            KeywordGroup("Stock / Line Status", listOf(
                "In Service", "Available at TSD/SSB Depot", "under SS-1", "under SS-I",
                "Service off", "Tendom line for WRP", "Non functional M&P position",
                "RAILCAR LOCATION & ABNORMALITY STATUS"
            )),
            KeywordGroup("Rake Formation / Crew Takeover", listOf(
                "taken charge of rake", "formation will be as follows",
                "NNO End", "DLI End", "DPC No.", "MOM –"
            ))
        )),
        TabKeywordCatalog(MainBucket.MOVEMENT, listOf(
            KeywordGroup("Hydrogen / H₂ Filling", listOf(
                "HYDROGEN TRAINSET – MOVEMENT DETAILS", "Hydrogen DPC No.",
                "Before Filling", "After Filling", "Total H₂ Kg", "Average Pressure",
                "SOC:", "Hydrogen gas is not filled"
            )),
            KeywordGroup("MC / Road Truck", listOf(
                "2 MC movement", "Truck", "mc/tc", "tc/mc", "road movement", "by road",
                "trailer", "flatbed", "lorry", "Driver:", "Current Location:"
            )),
            KeywordGroup("Interchange / POH / Trial", listOf(
                "interchange", "rake swap", "swapped", "handed over", "taken over",
                "transferred", "diverted", "dead loco", "towing", "banking", "pilot",
                "trial run", "speed trial", "oscillation trial", "rdso",
                "POH", "IOH", "shop out", "workshop", "sick marked", "fit certificate", "rerailment",
                "scratch rake", "scratch formation"
            ))
        )),
        TabKeywordCatalog(MainBucket.SHUNTING, listOf(
            KeywordGroup("Hindi Shunting Program", listOf(
                "शंटिंग प्रोग्राम", "शंटिंग", "स्टेबल", "पिट", "NWS-1", "NWS-2",
                "शिफ्ट 16-24/00:08", "लोड बॉक्स"
            )),
            KeywordGroup("Placement / Line", listOf(
                "shunt", "shunting", "shunter", "pit entry", "pit release", "turn table", "yard shunt",
                "Placed in DEMU", "Placed in IBL", "Placed at DEMU line",
                "will be placed on", "may be placed on", "Please place next coach",
                "Please place next axle", "Please place next bogie", "stabled", "backing"
            )),
            KeywordGroup("Tandem / Attachment", listOf(
                "tandem", "Tandem Machine", "Movement sign", "shunt complete",
                "detached and attached", "attachment", "detachment", "coupled", "uncoupled",
                "withdraw", "drawn out", "formation"
            ))
        )),
        TabKeywordCatalog(MainBucket.TT_WRP, listOf(
            KeywordGroup("WRP / TT Position", listOf(
                "TT", "WRP", "time table", "water recycling", "working time table",
                "wtt", "corrigendum", "timing change", "TT position", "TT नहीं होगी"
            )),
            KeywordGroup("Inspection / Officers", listOf(
                "Inspection date", "Inspection type", "Night Footplate Inspection",
                "footplate", "night inspection", "Officer:", "Day/Night:",
                "Festival Rush Duty", "VB Night Inspection"
            )),
            KeywordGroup("Crew / Staff / Training", listOf(
                "Medha Staff", "Staff depute", "Staff Deputed", "night maintenance",
                "traveling program", "training", "counseling", "OHE training", "Zagro Duty"
            ))
        )),
        TabKeywordCatalog(MainBucket.OHE_LINES, listOf(
            KeywordGroup("OHE Charge", listOf(
                "IBL line", "IBL 01", "IBL 02", "DEMU line", "Demu 01", "Demu 02",
                "OHE charged at", "charge time", "IBL # चार्ज",
                "OHE still in charge condition", "Crean power ON Time"
            )),
            KeywordGroup("OHE Discharge", listOf(
                "All line OHE discharge", "All OHE lines", "OHE discharged at",
                "discharge time", "Deshcarg", "Descharge", "ibl lane",
                "IBL # डिस्चार्ज", "वाशिंग लाइन डिस्चार्ज", "क्रेन पावर ऑफ"
            )),
            KeywordGroup("Depot Power / Plant", listOf(
                "Washing line", "Washing lane", "Caran Powar", "ACWP", "Bogie drop pit table"
            ))
        ))
    )

    fun groupsFor(bucket: MainBucket): List<KeywordGroup> =
        catalog.firstOrNull { it.bucket == bucket }?.groups.orEmpty()

    fun keywordCountFor(bucket: MainBucket): Int =
        groupsFor(bucket).sumOf { it.keywords.size }

    val totalKeywordCount: Int get() = catalog.sumOf { entry -> entry.groups.sumOf { it.keywords.size } }

    /** Built-in groups with user deletions applied, plus a "My Keywords" group for additions. */
    fun effectiveGroups(bucket: MainBucket, edits: TabKeywordEdits): List<KeywordGroup> {
        val removed = edits.removed[bucket.name].orEmpty().toSet()
        val builtIn = groupsFor(bucket).mapNotNull { group ->
            val kept = group.keywords.filter { it !in removed }
            if (kept.isEmpty()) null else KeywordGroup(group.title, kept)
        }.toMutableList()
        val mine = edits.added[bucket.name].orEmpty().distinct()
        if (mine.isNotEmpty()) builtIn.add(KeywordGroup("My Keywords", mine))
        return builtIn
    }

    fun effectiveCount(bucket: MainBucket, edits: TabKeywordEdits): Int =
        effectiveGroups(bucket, edits).sumOf { it.keywords.size }

    fun totalEffectiveCount(edits: TabKeywordEdits): Int =
        catalog.sumOf { effectiveCount(it.bucket, edits) }
}
