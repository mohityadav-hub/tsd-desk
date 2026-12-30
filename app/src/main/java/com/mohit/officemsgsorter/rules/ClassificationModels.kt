package com.mohit.officemsgsorter.rules

enum class MainBucket(val title: String) {
    MSG_NO_FROM_TO("Msg"),
    ARR_DEP("Arr/Dep"),
    DETENTION("Detention"),
    POSITION("Position"),
    MOVEMENT("Movement"),
    SHUNTING("Shunting"),
    TT_WRP("TT/WRP"),
    OHE_LINES("OHE / Lines")
}

object SubTypes {
    const val ARRIVAL = "ARRIVAL"
    const val CRO_MRO = "CRO / MRO"
    const val CUSTOM_RULE = "CUSTOM_RULE"
    const val DAILY_POSITION = "DAILY POSITION"
    const val DEPARTURE_TURNOUT = "DEP / TURNOUT"
    const val DETENTION_CASE = "DETENTION"
    const val INTER_DIV_ZONE = "INTER-DIV / ZONE"
    const val JOINT_NOTE = "JOINT NOTE"
    const val LATE_START = "LATE START"
    const val MSG_GENERAL = "OFFICIAL_MSG"
    const val POH_RAKE = "POH RAKE"
    const val PUT_BACK = "PUT BACK"
    const val RAKE_INTERCHANGE = "INTERCHANGE"
    const val SCRATCH_RAKE = "SCRATCH RAKE"
    const val SHUNTING_PLACEMENT = "PLACEMENT / LINE"
    const val SHUNTING_PROGRAM = "SHUNTING PROG"
    const val STONE_PELTING = "STONE PELTING"
    const val TRIAL_RUN = "TRIAL RUN"
    const val TRUCK_MOVEMENT = "TRUCK (MC/TC)"
    const val TT_WRP = "TT / WRP"
    const val OHE_CHARGE = "OHE CHARGE"
    const val OHE_DISCHARGE = "OHE DISCHARGE"
    const val H2_FILLING = "H2 / FILLING"
    const val LEARNED_RULE = "LEARNED"
}

data class LearnedRule(
    val keyword: String,
    val bucket: MainBucket,
    val hits: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

data class SkippedMessage(
    val text: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

enum class DutyShift(val label: String, val rangeLabel: String) {
    ALL("All Shifts", "24h"),
    MORNING("Morning", "08–16"),
    EVENING("Evening", "16–24"),
    NIGHT("Night", "00–08")
}

data class CustomKeywordRule(
    val keyword: String,
    val bucket: MainBucket
)

data class ClassificationResult(
    val bucket: MainBucket,
    val subType: String,
    val primaryId: String,
    val routeOrLocation: String,
    val metricOrTime: String,
    val extraTag: String
)

data class ClassificationMatch(
    val result: ClassificationResult,
    val matchedKeyword: String,
    val reason: String,
    val isCustomRule: Boolean = false,
    val isFallback: Boolean = false
)

data class ClassificationReport(
    val matches: List<ClassificationMatch>,
    val ignoredByKeyword: String? = null
)

data class ExtractedMessageHighlights(
    val rake: String?,
    val dtc: String?,
    val coaches: List<String>,
    val phoneNumbers: List<String>
)

data class ParsedEntry(
    val timestampMillis: Long,
    val body: String
)

data class ImportSummary(
    val totalParsed: Int,
    val matched: Int,
    val inserted: Int,
    val skippedDuplicate: Int,
    val skippedOld: Int
)

data class BackupRecord(
    val bucket: String,
    val subType: String,
    val primaryId: String,
    val routeOrLocation: String,
    val metricOrTime: String,
    val extraTag: String,
    val groupName: String,
    val rawMessage: String,
    val contentHash: String,
    val timestamp: Long,
    val isPinned: Boolean,
    val isDone: Boolean,
    val remark: String
)

data class BackupBundle(
    val version: Int = 1,
    val exportedAt: Long = System.currentTimeMillis(),
    val groupKeywordsRaw: String = "",
    val customRules: List<CustomKeywordRule> = emptyList(),
    val records: List<BackupRecord> = emptyList(),
    /**
     * Raw ignored-noise keywords. Null means the field was absent (legacy backup),
     * in which case restore must not wipe the device's existing ignored keywords.
     * Non-null (including empty) means restore explicitly.
     */
    val ignoredKeywordsRaw: String? = null,
    val learnedRules: List<LearnedRule>? = null,
    val tabKeywordEdits: TabKeywordEdits? = null
)

data class PdfScanOutput(
    val text: String,
    val pageCount: Int,
    val scannedPages: Int,
    val ocrFailed: Boolean = false
)
