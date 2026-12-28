package com.mohit.officemsgsorter.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.rotate
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.helpers.BellNotificationItem
import com.mohit.officemsgsorter.rules.CustomKeywordRule
import com.mohit.officemsgsorter.rules.DeskHelpers
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.SavedMessageEntity
import com.mohit.officemsgsorter.storage.ThemeMode
import com.mohit.officemsgsorter.ui.theme.LocalTsdOpsColors
import com.mohit.officemsgsorter.ui.theme.bucketStyle
import com.mohit.officemsgsorter.ui.theme.formatSubTypeLabel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TsdSidebarContent(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    fontScale: Float,
    onFontScaleChange: (Float) -> Unit,
    todayCount: Int,
    pendingCount: Int,
    alertCount: Int,
    pinnedCount: Int,
    listenerEnabled: Boolean,
    onImportChat: () -> Unit,
    onScanPhoto: () -> Unit,
    onScanPdf: () -> Unit,
    onPickWatchedFolder: () -> Unit,
    onRunAutoScan: () -> Unit,
    onShareCsv: () -> Unit,
    onExportCsv: () -> Unit,
    onBackupJson: () -> Unit,
    onRestoreJson: () -> Unit,
    onDeduplicate: () -> Unit,
    onOpenKeywordLab: () -> Unit,
    onOpenSettings: () -> Unit,
    onClose: () -> Unit
) {
    val ops = LocalTsdOpsColors.current
    var themeMenuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        // Branded header with 8-theme dropdown
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(ops.navyDeep, ops.navy, ops.navyMid))
                )
                .padding(horizontal = 18.dp, vertical = 20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.tsd_desk_logo),
                        contentDescription = "TSD Desk",
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "TSD Desk",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (listenerEnabled) Color(0xFF4ADE80) else Color(0xFFFBBF24))
                            )
                            Text(
                                text = if (listenerEnabled) "Live Capture Active" else "Capture Needs Access",
                                color = Color(0xFFD5F5EC),
                                fontSize = 12.sp
                            )
                        }
                    }
                    IconButton(onClick = onClose) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close", tint = Color.White)
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Quick Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SidebarStatPill("Today", todayCount, ops.cyan, Modifier.weight(1f))
                    SidebarStatPill("Pending", pendingCount, ops.pinGold, Modifier.weight(1f))
                    SidebarStatPill("Alerts", alertCount, Color(0xFFFB7185), Modifier.weight(1f))
                    SidebarStatPill("Pinned", pinnedCount, Color(0xFFA5B4FC), Modifier.weight(1f))
                }

                Spacer(Modifier.height(14.dp))

                // Native Compose 8-theme dropdown (replaces v122/v123 AndroidView spinner)
                Text(
                    text = "THEME",
                    color = Color(0xFFB8E6DA),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(6.dp))
                Box {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x360B1A16))
                            .border(1.dp, Color(0x55FFFFFF), RoundedCornerShape(12.dp))
                            .clickable { themeMenuExpanded = true }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = themeMode.label,
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = "Choose Theme",
                            tint = Color.White
                        )
                    }
                    DropdownMenu(
                        expanded = themeMenuExpanded,
                        onDismissRequest = { themeMenuExpanded = false }
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = if (mode == themeMode) "${mode.label}  ✓" else mode.label,
                                        fontWeight = if (mode == themeMode) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                onClick = {
                                    themeMenuExpanded = false
                                    onThemeModeChange(mode)
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Font Size control matching user's A+ / -A sketch (tap % to reset)
                val fontPercent = kotlin.math.round(fontScale * 100f).toInt()
                val canIncrease = fontScale < AppPrefs.MAX_FONT_SCALE - 0.01f
                val canDecrease = fontScale > AppPrefs.MIN_FONT_SCALE + 0.01f
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "FONT SIZE",
                        color = Color(0xFFB8E6DA),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        modifier = Modifier.weight(1f)
                    )
                    if (fontPercent != 100) {
                        Text(
                            text = "Reset",
                            color = ops.cyan,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clickable { onFontScaleChange(1.0f) }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left button: A+ (increase font size)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(if (canIncrease) 0x360B1A16 else 0x1A0B1A16))
                            .border(
                                1.dp,
                                Color(if (canIncrease) 0x66FFFFFF else 0x26FFFFFF),
                                RoundedCornerShape(12.dp)
                            )
                            .clickable(enabled = canIncrease) {
                                onFontScaleChange(fontScale + AppPrefs.FONT_SCALE_STEP)
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A+",
                            color = if (canIncrease) Color.White else Color(0x66FFFFFF),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Center live percentage readout (tap to reset to 100%)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0x2E000000))
                            .border(1.dp, Color(0x2EFFFFFF), RoundedCornerShape(10.dp))
                            .clickable { onFontScaleChange(1.0f) }
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$fontPercent%",
                            color = ops.cyan,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Right button: -A (decrease font size)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(if (canDecrease) 0x360B1A16 else 0x1A0B1A16))
                            .border(
                                1.dp,
                                Color(if (canDecrease) 0x66FFFFFF else 0x26FFFFFF),
                                RoundedCornerShape(12.dp)
                            )
                            .clickable(enabled = canDecrease) {
                                onFontScaleChange(fontScale - AppPrefs.FONT_SCALE_STEP)
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "-A",
                            color = if (canDecrease) Color.White else Color(0x66FFFFFF),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        var importExpanded by remember { mutableStateOf(false) }
        var reportsExpanded by remember { mutableStateOf(false) }

        SidebarDropdownSection(
            icon = Icons.Rounded.DocumentScanner,
            title = "Import & Scan",
            count = 5,
            expanded = importExpanded,
            onToggle = { importExpanded = !importExpanded }
        ) {
            SidebarActionRow(Icons.AutoMirrored.Rounded.Chat, "Import WhatsApp Chat (.txt / .zip)", onImportChat, indented = true)
            SidebarActionRow(Icons.Rounded.PhotoCamera, "Scan Photo (OCR)", onScanPhoto, indented = true)
            SidebarActionRow(Icons.Rounded.PictureAsPdf, "Scan PDF Document (OCR)", onScanPdf, indented = true)
            SidebarActionRow(Icons.Rounded.FolderOpen, "Set Watched Docs Folder", onPickWatchedFolder, indented = true)
            SidebarActionRow(Icons.Rounded.DocumentScanner, "Scan Watched Folder / Media", onRunAutoScan, indented = true)
        }

        Spacer(Modifier.height(8.dp))

        SidebarDropdownSection(
            icon = Icons.Rounded.Backup,
            title = "Reports & Backup",
            count = 4,
            expanded = reportsExpanded,
            onToggle = { reportsExpanded = !reportsExpanded }
        ) {
            SidebarActionRow(Icons.Rounded.Share, "Share CSV Report", onShareCsv, indented = true)
            SidebarActionRow(Icons.Rounded.Download, "Save CSV to Storage", onExportCsv, indented = true)
            SidebarActionRow(Icons.Rounded.Backup, "Create JSON Backup", onBackupJson, indented = true)
            SidebarActionRow(Icons.Rounded.Restore, "Restore JSON Backup", onRestoreJson, indented = true)
        }

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))

        SidebarSectionLabel("TOOLS")
        SidebarActionRow(Icons.Rounded.Tune, "Keyword Lab & Tester", onOpenKeywordLab)
        SidebarActionRow(Icons.Rounded.CleaningServices, "Deduplicate Messages", onDeduplicate)
        SidebarActionRow(Icons.Rounded.Settings, "Settings & Rule Tester", onOpenSettings)

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun SidebarStatPill(label: String, value: Int, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0x2E000000))
            .border(1.dp, Color(0x29FFFFFF), RoundedCornerShape(10.dp))
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value.toString(), color = color, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Color(0xFFD5F5EC), fontSize = 10.sp)
    }
}

@Composable
private fun SidebarSectionLabel(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
    )
}

@Composable
private fun SidebarDropdownSection(
    icon: ImageVector,
    title: String,
    count: Int,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "dropdownArrow"
    )
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (expanded) 0.55f else 0.35f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 14.dp, vertical = 13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(21.dp)
                )
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = count.toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowDown,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(20.dp)
                        .rotate(rotation)
                )
            }
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                    content()
                }
            }
        }
    }
}

@Composable
private fun SidebarActionRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    indented: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                start = if (indented) 22.dp else 18.dp,
                end = 16.dp,
                top = if (indented) 10.dp else 12.dp,
                bottom = if (indented) 10.dp else 12.dp
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(if (indented) 19.dp else 21.dp)
        )
        Text(
            text = label,
            fontSize = if (indented) 13.sp else 14.sp,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationCenterSheet(
    items: List<BellNotificationItem>,
    onMarkAllRead: () -> Unit,
    onClearAll: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val sdf = remember { SimpleDateFormat("dd MMM • HH:mm", Locale.US) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .padding(bottom = 24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text("Notification Center", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                if (items.isNotEmpty()) {
                    TextButton(onClick = onMarkAllRead) { Text("Mark read") }
                    IconButton(onClick = onClearAll) {
                        Icon(Icons.Rounded.DeleteSweep, contentDescription = "Clear all")
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            if (items.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 36.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No recent notifications yet.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        val isAlert = item.kind == "alert"
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isAlert) Color(0x1FEF4444) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = if (isAlert) Icons.Rounded.Warning else Icons.Rounded.NotificationsActive,
                                    contentDescription = null,
                                    tint = if (isAlert) Color(0xFFEF4444) else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.title,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 13.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = item.body,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    if (item.time > 0L) {
                                        Text(
                                            text = sdf.format(Date(item.time)),
                                            fontSize = 10.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsAndTesterSheet(
    groupKeyword: String,
    onSaveGroupKeyword: (String) -> Unit,
    customRules: List<CustomKeywordRule>,
    onSaveCustomRules: (List<CustomKeywordRule>) -> Unit,
    criticalAlertsEnabled: Boolean,
    onToggleCriticalAlerts: (Boolean) -> Unit,
    messageAlertsEnabled: Boolean,
    onToggleMessageAlerts: (Boolean) -> Unit,
    notificationAccessEnabled: Boolean,
    batteryIgnored: Boolean,
    imagePermissionGranted: Boolean,
    pdfAccessGranted: Boolean,
    watchedFolderUri: String?,
    onOpenNotificationAccess: () -> Unit,
    onOpenBatterySettings: () -> Unit,
    onRequestImagePermission: () -> Unit,
    onOpenAllFilesAccess: () -> Unit,
    onClearWatchedFolder: () -> Unit,
    onOpenKeywordLab: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var newChatInput by remember { mutableStateOf("") }
    val chatList = remember(groupKeyword) {
        DeskHelpers.parseGroupKeywords(groupKeyword)
    }
    var newRuleKw by remember { mutableStateOf("") }
    var newRuleBucket by remember { mutableStateOf(MainBucket.MOVEMENT) }
    var testerInput by remember { mutableStateOf("") }

    val testerResults = remember(testerInput, customRules) {
        if (testerInput.trim().length < 4) emptyList()
        else MessageClassifier.classifyAll(null, testerInput)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Settings & Classifier Tester", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            SettingsSectionCard("Capture & Alerts") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("New Message Alerts", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text(
                            "Notify only when a new Arr/Dep, Movement, Shunting, or other message arrives",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = messageAlertsEnabled, onCheckedChange = onToggleMessageAlerts)
                }

                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Critical Alerts", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text(
                            "High-priority notification for Stone Pelting, CRO, MRO",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = criticalAlertsEnabled, onCheckedChange = onToggleCriticalAlerts)
                }

                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onOpenNotificationAccess,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            if (notificationAccessEnabled) Icons.Rounded.CheckCircle else Icons.Rounded.NotificationsActive,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (notificationAccessEnabled) "Access OK" else "Allow Capture", fontSize = 12.sp)
                    }
                    OutlinedButton(
                        onClick = onOpenBatterySettings,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.BatteryChargingFull, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (batteryIgnored) "Battery OK" else "No Optimize", fontSize = 12.sp)
                    }
                }

                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onRequestImagePermission,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            if (imagePermissionGranted) Icons.Rounded.CheckCircle else Icons.Rounded.PhotoCamera,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (imagePermissionGranted) "Photos OK" else "Allow Photos", fontSize = 12.sp)
                    }
                    OutlinedButton(
                        onClick = onOpenAllFilesAccess,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            if (pdfAccessGranted) Icons.Rounded.CheckCircle else Icons.Rounded.PictureAsPdf,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (pdfAccessGranted) "WA Files OK" else "Allow WA PDFs", fontSize = 12.sp)
                    }
                }
                Text(
                    text = "Connected chat-only mode: Photos & PDFs are read ONLY from your connected group notifications (exact PDF filename match uses WA Files). Other chats are never auto-scanned.",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )

                if (!watchedFolderUri.isNullOrBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Watched folder active",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onClearWatchedFolder) { Text("Clear") }
                    }
                }
            }

            SettingsSectionCard("Target WhatsApp Chats (${chatList.size})") {
                Text(
                    text = "Add one or more WhatsApp group or contact names to auto-capture:",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newChatInput,
                        onValueChange = { newChatInput = it },
                        label = { Text("Add group / chat name") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val clean = newChatInput.trim()
                            if (clean.length >= 2) {
                                val updated = (chatList + clean)
                                    .distinctBy { it.lowercase(Locale.ROOT) }
                                onSaveGroupKeyword(updated.joinToString(", "))
                                newChatInput = ""
                            }
                        },
                        enabled = newChatInput.trim().length >= 2
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add chat")
                    }
                }
                Spacer(Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    chatList.forEachIndexed { idx, chatName ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                                    RoundedCornerShape(10.dp)
                                )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Chat,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = chatName,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        val remaining = chatList.filterIndexed { i, _ -> i != idx }
                                        if (remaining.isNotEmpty()) {
                                            onSaveGroupKeyword(remaining.joinToString(", "))
                                        }
                                    },
                                    enabled = chatList.size > 1,
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Close,
                                        contentDescription = "Remove chat",
                                        tint = if (chatList.size > 1) Color(0xFFEF4444) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                if (chatList.size == 1) {
                    Text(
                        text = "Tip: At least 1 target chat stays active. Add more chats above to monitor them together.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
            }

            SettingsSectionCard("Custom Keyword Rules (${customRules.size})") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newRuleKw,
                        onValueChange = { newRuleKw = it },
                        label = { Text("Keyword") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val clean = newRuleKw.trim()
                            if (clean.length >= 2) {
                                onSaveCustomRules(customRules + CustomKeywordRule(clean, newRuleBucket))
                                newRuleKw = ""
                            }
                        }
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add")
                    }
                }
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MainBucket.entries) { bucket ->
                        FilterChip(
                            selected = newRuleBucket == bucket,
                            onClick = { newRuleBucket = bucket },
                            label = { Text(bucket.title, fontSize = 11.sp) }
                        )
                    }
                }
                if (customRules.isNotEmpty()) {
                    Spacer(Modifier.height(6.dp))
                    customRules.forEachIndexed { idx, rule ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "\"${rule.keyword}\" → ${rule.bucket.title}",
                                fontSize = 13.sp,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = {
                                    onSaveCustomRules(customRules.filterIndexed { i, _ -> i != idx })
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Remove", modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onOpenKeywordLab,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Open Keyword Lab & Tester", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }

            SettingsSectionCard("Live Classifier Tester") {
                OutlinedTextField(
                    value = testerInput,
                    onValueChange = { testerInput = it },
                    label = { Text("Paste any sample message to test rules") },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
                if (testerResults.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    testerResults.forEach { res ->
                        val style = bucketStyle(res.bucket, res.subType)
                        Surface(
                            color = style.badgeBg,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = style.badgeFg, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "${res.bucket.title} • ${formatSubTypeLabel(res.subType)}  |  ${res.primaryId.ifBlank { "-" }}  |  ${res.routeOrLocation.ifBlank { "-" }}",
                                    color = style.badgeFg,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsSectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
fun PasteMessageDialog(
    initialText: String = "",
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var text by remember(initialText) { mutableStateOf(initialText) }
    val preview = remember(text) {
        if (text.trim().length < 4) emptyList() else MessageClassifier.classifyAll(null, text)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add / Paste Message") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("WhatsApp message text") },
                    minLines = 4,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )
                if (preview.isNotEmpty()) {
                    Text(
                        text = "Detected: " + preview.joinToString(", ") {
                            "${it.bucket.title} (${formatSubTypeLabel(it.subType)})"
                        },
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(text.trim()) },
                enabled = text.trim().length >= 4
            ) {
                Text("Classify & Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun RemarkEditDialog(
    initialRemark: String,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var remark by remember(initialRemark) { mutableStateOf(initialRemark) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Remark") },
        text = {
            OutlinedTextField(
                value = remark,
                onValueChange = { remark = it },
                label = { Text("Officer note / remark") },
                minLines = 2,
                maxLines = 5,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            Button(onClick = { onSave(remark) }) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun PhotoScanReviewDialog(
    pending: PendingPhotoScan,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var text by remember(pending) { mutableStateOf(pending.ocrText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Review Scanned OCR Text") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Image(
                    bitmap = pending.bitmap.asImageBitmap(),
                    contentDescription = "Scanned preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Extracted text (editable)") },
                    minLines = 4,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(text.trim()) },
                enabled = text.trim().length >= 4
            ) { Text("Save to Desk") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Discard") }
        }
    )
}

@Composable
fun MessageReclassifyDialog(
    message: SavedMessageEntity,
    onDismiss: () -> Unit,
    onMoveToBucket: (MainBucket) -> Unit,
    onFixKeyword: () -> Unit,
    onDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Manage Message") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Move \"${message.primaryId.ifBlank { formatSubTypeLabel(message.subType) }}\" to bucket:",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                MainBucket.entries.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        row.forEach { bucket ->
                            val selected = message.bucket == bucket.name
                            OutlinedButton(
                                onClick = { onMoveToBucket(bucket) },
                                modifier = Modifier.weight(1f),
                                colors = if (selected) {
                                    ButtonDefaults.outlinedButtonColors(
                                        containerColor = MaterialTheme.colorScheme.primaryContainer
                                    )
                                } else ButtonDefaults.outlinedButtonColors()
                            ) {
                                Text(bucket.title, fontSize = 12.sp, maxLines = 1)
                            }
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = onFixKeyword,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Test & Fix Keyword Rule", fontSize = 12.sp)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDelete,
                colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFEF4444))
            ) {
                Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Delete")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}
