package com.mohit.officemsgsorter.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohit.officemsgsorter.rules.CustomKeywordRule
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.ui.theme.bucketStyle
import com.mohit.officemsgsorter.ui.theme.formatSubTypeLabel
import java.util.Locale

private val sampleTestMessages = listOf(
    "Stone Pelting" to "T.22470 VB stone pelting near SBB-PNP, window glass cracked, detention 15 min",
    "Shunting Prog" to "Shunting Program 28/12: VB Rake IC-2245 placement Pit Line No. 3 at 14:00 hrs",
    "VB Position" to "VB Daily Position as on 28/12/2026 at SSB: 5 running, 1 under maintenance",
    "Hot Axle" to "T.12301 hot axle detected near GZB, coach B2 detached, detention 45 min",
    "Road Truck" to "MC/TC dispatched by road truck from SSB to LKO",
    "TT/WRP" to "Revised WTT / TT timing change circular for DEMU 04401",
    "Birthday" to "Happy Birthday Sir! Wishing you a great day ahead."
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KeywordLabSheet(
    initialMessage: String = "",
    customRules: List<CustomKeywordRule>,
    onSaveCustomRules: (List<CustomKeywordRule>) -> Unit,
    ignoredKeywords: List<String>,
    onSaveIgnoredKeywords: (List<String>) -> Unit,
    onReclassifySaved: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var testerInput by remember(initialMessage) { mutableStateOf(initialMessage) }
    var ruleKeywordInput by remember { mutableStateOf("") }
    var ruleBucket by remember { mutableStateOf(MainBucket.DETENTION) }
    var ignoreInput by remember { mutableStateOf("") }

    // Ensure classifier evaluates with latest rules & ignore list live
    val report = remember(testerInput, customRules, ignoredKeywords) {
        if (testerInput.trim().length < 4) null
        else MessageClassifier.explainClassification(testerInput)
    }

    val suggestedTokens = remember(testerInput) {
        if (testerInput.trim().length < 4) emptyList()
        else MessageClassifier.suggestKeywords(testerInput)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier.windowInsetsPadding(
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.Tune, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Keyword Lab & Tester", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "Test messages, inspect exact keyword matches, and tune rules live",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 1. Live Message Tester + Match Explanation
            SettingsSectionCard("1. Live Message Tester") {
                Text("Quick test samples:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(4.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(sampleTestMessages) { (label, sample) ->
                        FilterChip(
                            selected = testerInput == sample,
                            onClick = { testerInput = sample },
                            label = { Text(label, fontSize = 11.sp) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = testerInput,
                    onValueChange = { testerInput = it },
                    label = { Text("Paste any WhatsApp message to test") },
                    minLines = 2,
                    maxLines = 5,
                    trailingIcon = if (testerInput.isNotEmpty()) {
                        {
                            IconButton(onClick = { testerInput = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear", modifier = Modifier.size(18.dp))
                            }
                        }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                )

                if (report != null) {
                    Spacer(Modifier.height(8.dp))
                    if (report.ignoredByKeyword != null) {
                        Surface(
                            color = Color(0x1FEF4444),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.Block, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                                Text(
                                    text = "IGNORED — blocked by noise keyword: \"${report.ignoredByKeyword}\"",
                                    color = Color(0xFFEF4444),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    } else if (report.matches.isEmpty()) {
                        Text(
                            text = "NO KEYWORD MATCH — is message kisi bhi tab me add nahi hoga (skip)",
                            color = if (com.mohit.officemsgsorter.ui.theme.LocalTsdDarkTheme.current) Color(0xFFFBBF24) else Color(0xFF92400E),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    } else {
                        report.matches.forEach { m ->
                            val style = bucketStyle(m.result.bucket, m.result.subType)
                            Surface(
                                color = style.badgeBg,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = style.badgeFg,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "${m.result.bucket.title} • ${formatSubTypeLabel(m.result.subType)}",
                                            color = style.badgeFg,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (m.isCustomRule) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(style.accent)
                                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                                            ) {
                                                Text("CUSTOM", fontSize = 9.sp, color = Color.White, fontWeight = FontWeight.Bold)
                                            }
                                        } else if (m.isFallback) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(6.dp))
                                                    .background(Color(0xFFD97706))
                                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                                            ) {
                                                Text("FALLBACK", fontSize = 9.sp, color = Color.White, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                    Spacer(Modifier.height(3.dp))
                                    Text(
                                        text = "Matched: \"${m.matchedKeyword}\"  (${m.reason})",
                                        color = style.badgeFg.copy(alpha = 0.9f),
                                        fontSize = 11.sp
                                    )
                                    val details = listOf(
                                        m.result.primaryId.takeIf { it.isNotBlank() }?.let { "ID: $it" },
                                        m.result.routeOrLocation.takeIf { it.isNotBlank() }?.let { "Route: $it" },
                                        m.result.metricOrTime.takeIf { it.isNotBlank() }?.let { "Metric: $it" },
                                        m.result.extraTag.takeIf { it.isNotBlank() }?.let { "Tag: $it" }
                                    ).filterNotNull()
                                    if (details.isNotEmpty()) {
                                        Text(
                                            text = details.joinToString("  •  "),
                                            color = style.badgeFg.copy(alpha = 0.8f),
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 2. Add / Fix Custom Keyword Rule (with suggested chips & comma synonyms)
            SettingsSectionCard("2. Add / Improve Keyword Rule (${customRules.size})") {
                Text(
                    text = "Tip: Use comma for synonyms (e.g. \"hot axle, wheel flat\"). Custom rules override built-in sorting!",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (suggestedTokens.isNotEmpty()) {
                    Spacer(Modifier.height(6.dp))
                    Text("Tap words from tested message:", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(suggestedTokens) { token ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f))
                                    .clickable {
                                        val existing = ruleKeywordInput.trim()
                                        ruleKeywordInput = when {
                                            existing.isEmpty() -> token
                                            existing.lowercase(Locale.ROOT).split(',').map { it.trim() }.contains(token) -> existing
                                            else -> "$existing, $token"
                                        }
                                    }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text("+ $token", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = ruleKeywordInput,
                        onValueChange = { ruleKeywordInput = it },
                        label = { Text("Keyword(s)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val clean = ruleKeywordInput.trim()
                            val exists = customRules.any {
                                it.keyword.equals(clean, ignoreCase = true) && it.bucket == ruleBucket
                            }
                            if (clean.length >= 2 && !exists) {
                                onSaveCustomRules(customRules + CustomKeywordRule(clean, ruleBucket))
                                ruleKeywordInput = ""
                            } else if (exists) {
                                ruleKeywordInput = ""
                            }
                        },
                        enabled = ruleKeywordInput.trim().length >= 2
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Save Rule")
                    }
                }
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MainBucket.entries) { bucket ->
                        FilterChip(
                            selected = ruleBucket == bucket,
                            onClick = { ruleBucket = bucket },
                            label = { Text(bucket.title, fontSize = 11.sp) }
                        )
                    }
                }
                if (customRules.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    customRules.forEachIndexed { idx, rule ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, end = 2.dp, top = 2.dp, bottom = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "\"${rule.keyword}\"  →  ${rule.bucket.title}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        onSaveCustomRules(customRules.filterIndexed { i, _ -> i != idx })
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(Icons.Rounded.Delete, contentDescription = "Remove", tint = Color(0xFFEF4444), modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }

            // 3. Ignore / Noise Keywords
            SettingsSectionCard("3. Ignored / Noise Keywords (${ignoredKeywords.size})") {
                Text(
                    text = "Messages containing these words will be automatically skipped (e.g. \"good morning\", \"lunch\").",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = ignoreInput,
                        onValueChange = { ignoreInput = it },
                        label = { Text("Add ignore word") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val clean = ignoreInput.trim()
                            val exists = ignoredKeywords.any { it.equals(clean, ignoreCase = true) }
                            if (clean.length >= 2 && !exists) {
                                onSaveIgnoredKeywords(ignoredKeywords + clean)
                                ignoreInput = ""
                            } else if (exists) {
                                ignoreInput = ""
                            }
                        },
                        enabled = ignoreInput.trim().length >= 2
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add Ignore Word")
                    }
                }
                if (ignoredKeywords.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(ignoredKeywords) { kw ->
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0x1FEF4444))
                                    .clickable {
                                        onSaveIgnoredKeywords(ignoredKeywords.filterNot { it.equals(kw, ignoreCase = true) })
                                    }
                                    .padding(horizontal = 9.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(kw, fontSize = 11.sp, color = Color(0xFFEF4444), fontWeight = FontWeight.Medium)
                                Icon(Icons.Rounded.Close, contentDescription = "Remove", tint = Color(0xFFEF4444), modifier = Modifier.size(13.dp))
                            }
                        }
                    }
                }
            }

            // 4. Re-Classify Saved Messages button
            OutlinedButton(
                onClick = onReclassifySaved,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Re-Classify All Saved Messages With New Rules", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
