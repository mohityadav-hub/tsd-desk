package com.mohit.officemsgsorter.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.rotate
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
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
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.DocumentScanner
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.text.style.TextAlign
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
import com.mohit.officemsgsorter.rules.LearnedRule
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.rules.SkippedMessage
import com.mohit.officemsgsorter.rules.TabKeywordEdits
import com.mohit.officemsgsorter.rules.TabKeywordLibrary
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.SavedMessageEntity
import com.mohit.officemsgsorter.storage.ThemeMode
import com.mohit.officemsgsorter.ui.theme.LocalTsdOpsColors
import com.mohit.officemsgsorter.ui.theme.opsColorsFor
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
    var themeDropdownExpanded by remember { mutableStateOf(false) }
    var fontDropdownExpanded by remember { mutableStateOf(false) }
    var importExpanded by remember { mutableStateOf(false) }
    var reportsExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        // Branded gradient header with live status & stats
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(ops.navyDeep, ops.navy, ops.navyMid))
                )
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(11.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(15.dp))
                            .background(Color(0x2EFFFFFF))
                            .border(1.dp, Color(0x40FFFFFF), RoundedCornerShape(15.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.tsd_desk_logo),
                            contentDescription = "TSD Desk",
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "TSD Desk",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (listenerEnabled) Color(0x294ADE80) else Color(0x29FBBF24)
                                )
                                .border(
                                    1.dp,
                                    if (listenerEnabled) Color(0x664ADE80) else Color(0x66FBBF24),
                                    RoundedCornerShape(20.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(if (listenerEnabled) Color(0xFF4ADE80) else Color(0xFFFBBF24))
                            )
                            Text(
                                text = if (listenerEnabled) "LIVE CAPTURE ACTIVE" else "CAPTURE NEEDS ACCESS",
                                color = Color.White.copy(alpha = 0.88f),
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.4.sp
                            )
                        }
                        Text(
                            text = "${themeMode.label.uppercase(Locale.ROOT)} · CONTROL ROOM",
                            color = Color(0xB3FFFFFF),
                            fontSize = 8.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(11.dp))
                            .background(Color(0x1FFFFFFF))
                            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(11.dp))
                            .clickable(onClick = onClose),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.Close,
                            contentDescription = "Close",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    SidebarStatCard("Today", todayCount, ops.cyan, Modifier.weight(1f))
                    SidebarStatCard("Alerts", alertCount, Color(0xFFFB7185), Modifier.weight(1f))
                    SidebarStatCard("Pinned", pinnedCount, Color(0xFFFBBF24), Modifier.weight(1f))
                }
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SidebarDropdownSection(
                icon = Icons.Rounded.Palette,
                title = "Theme",
                count = ThemeMode.entries.size,
                expanded = themeDropdownExpanded,
                onToggle = { themeDropdownExpanded = !themeDropdownExpanded }
            ) {
                ThemeMode.entries.forEach { mode ->
                    val swatch = opsColorsFor(mode)
                    val selected = mode == themeMode
                    val cardShape = RoundedCornerShape(12.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp)
                            .clip(cardShape)
                            .background(
                                if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            )
                            .border(
                                1.dp,
                                if (selected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                                cardShape
                            )
                            .clickable { onThemeModeChange(mode) }
                            .padding(horizontal = 10.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(Modifier.size(14.dp).clip(CircleShape).background(swatch.navyDeep).border(1.dp, Color.White.copy(alpha = 0.25f), CircleShape))
                            Box(Modifier.size(14.dp).clip(CircleShape).background(swatch.steel))
                            Box(Modifier.size(14.dp).clip(CircleShape).background(swatch.pinGold))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = mode.label,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = when (mode) {
                                    ThemeMode.EMERALD_EXPRESS -> "Signature teal · dark"
                                    ThemeMode.MIDNIGHT_BLAZE -> "Indigo night · cyan & orange"
                                    ThemeMode.ROYAL_SAFRON -> "Warm ivory daylight"
                                },
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        if (selected) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = "Active theme",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            SidebarDropdownSection(
                icon = Icons.Rounded.FormatSize,
                title = "Font Size",
                count = kotlin.math.round(fontScale * 100f).toInt(),
                badgeText = "${kotlin.math.round(fontScale * 100f).toInt()}%",
                expanded = fontDropdownExpanded,
                onToggle = { fontDropdownExpanded = !fontDropdownExpanded }
            ) {
                val fontPercent = kotlin.math.round(fontScale * 100f).toInt()
                val canIncrease = fontScale < AppPrefs.MAX_FONT_SCALE - 0.01f
                val canDecrease = fontScale > AppPrefs.MIN_FONT_SCALE + 0.01f
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "FONT SIZE",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.9.sp,
                        modifier = Modifier.weight(1f)
                    )
                    if (fontPercent != 100) {
                        Text(
                            text = "Reset",
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { onFontScaleChange(1.0f) }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(Modifier.height(7.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val btnShape = RoundedCornerShape(12.dp)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(btnShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (canDecrease) 0.8f else 0.3f))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (canDecrease) 0.9f else 0.4f), btnShape)
                            .clickable(enabled = canDecrease) {
                                onFontScaleChange(fontScale - AppPrefs.FONT_SCALE_STEP)
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A−",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (canDecrease) 1f else 0.35f),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(11.dp))
                            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.55f))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(11.dp))
                            .clickable { onFontScaleChange(1.0f) }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$fontPercent%",
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(btnShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (canIncrease) 0.8f else 0.3f))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (canIncrease) 0.9f else 0.4f), btnShape)
                            .clickable(enabled = canIncrease) {
                                onFontScaleChange(fontScale + AppPrefs.FONT_SCALE_STEP)
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A+",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (canIncrease) 1f else 0.35f),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            SidebarSectionLabel("IMPORT & SCAN")
            SidebarDropdownSection(
                icon = Icons.Rounded.DocumentScanner,
                title = "Import & Scan",
                count = 5,
                expanded = importExpanded,
                onToggle = { importExpanded = !importExpanded }
            ) {
                SidebarActionRow(Icons.AutoMirrored.Rounded.Chat, "Import WhatsApp Chat (.txt / .zip)", onImportChat, tint = Color(0xFF10B981))
                SidebarActionRow(Icons.Rounded.PhotoCamera, "Scan Photo (OCR)", onScanPhoto, tint = Color(0xFF0EA5E9))
                SidebarActionRow(Icons.Rounded.PictureAsPdf, "Scan PDF Document (OCR)", onScanPdf, tint = Color(0xFFEF4444))
                SidebarActionRow(Icons.Rounded.FolderOpen, "Set Watched Docs Folder", onPickWatchedFolder, tint = Color(0xFFF59E0B))
                SidebarActionRow(Icons.Rounded.DocumentScanner, "Scan Watched Folder / Media", onRunAutoScan, tint = Color(0xFF8B5CF6))
            }

            SidebarSectionLabel("REPORTS & BACKUP")
            SidebarDropdownSection(
                icon = Icons.Rounded.Backup,
                title = "Reports & Backup",
                count = 5,
                expanded = reportsExpanded,
                onToggle = { reportsExpanded = !reportsExpanded }
            ) {
                SidebarActionRow(Icons.Rounded.Share, "Share Current Tab CSV", onShareCsv, tint = Color(0xFF10B981))
                SidebarActionRow(Icons.Rounded.Download, "Export All CSV", onExportCsv, tint = Color(0xFF0EA5E9))
                SidebarActionRow(Icons.Rounded.Backup, "Create JSON Backup", onBackupJson, tint = Color(0xFF8B5CF6))
                SidebarActionRow(Icons.Rounded.Restore, "Restore JSON Backup", onRestoreJson, tint = Color(0xFFF59E0B))
                SidebarActionRow(Icons.Rounded.CleaningServices, "Remove Duplicate Messages", onDeduplicate, tint = Color(0xFFEF4444))
            }

            SidebarSectionLabel("TOOLS")
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                    SidebarActionRow(Icons.Rounded.Tune, "Keyword Lab & Tester", onOpenKeywordLab, tint = MaterialTheme.colorScheme.primary)
                    SidebarActionRow(Icons.Rounded.Shield, "Settings & Rule Tester", onOpenSettings, tint = Color(0xFF22D3EE))
                }
            }

            val ctaShape = RoundedCornerShape(14.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(ctaShape)
                    .background(
                        Brush.linearGradient(
                            listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primary.copy(alpha = 0.72f))
                        )
                    )
                    .clickable(onClick = onOpenSettings)
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Rounded.Settings,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(17.dp)
                )
                Spacer(Modifier.width(7.dp))
                Text(
                    text = "Open Settings & Tester",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Text(
                text = "TSD Desk Pro · v1.2.30 · Control Room Edition",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 9.5.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp)
            )
        }
    }
}

@Composable
private fun SidebarStatCard(label: String, value: Int, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(13.dp))
            .background(Color(0x1AFFFFFF))
            .border(1.dp, Color(0x29FFFFFF), RoundedCornerShape(13.dp))
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Text(value.toString(), color = color, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Text(
                text = label.uppercase(Locale.ROOT),
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 8.5.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Composable
private fun SidebarSectionLabel(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 9.5.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 1.1.sp,
        modifier = Modifier.padding(horizontal = 3.dp, vertical = 3.dp)
    )
}

@Composable
private fun SidebarDropdownSection(
    icon: ImageVector,
    title: String,
    count: Int,
    expanded: Boolean,
    onToggle: () -> Unit,
    badgeText: String = count.toString(),
    content: @Composable ColumnScope.() -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "dropdownArrow"
    )
    val shape = RoundedCornerShape(14.dp)
    Surface(
        shape = shape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (expanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 11.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                        .border(
                            0.8.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(7.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = badgeText,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = if (expanded) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .size(17.dp)
                            .rotate(rotation)
                    )
                }
            }
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 11.dp, end = 11.dp, bottom = 10.dp)
                ) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
                    )
                    Spacer(Modifier.height(3.dp))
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
    tint: Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 5.dp)
            .clip(RoundedCornerShape(11.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
            .clickable(onClick = onClick)
            .padding(horizontal = 9.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(tint.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(15.dp)
            )
        }
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowDown,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
            modifier = Modifier
                .size(15.dp)
                .rotate(-90f)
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
        sheetState = sheetState,
        modifier = Modifier.windowInsetsPadding(
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top)
        )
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsAndTesterSheet(
    groupKeyword: String,
    initialTeachText: String = "",
    initialTeachBucket: String = "",
    savedMessageTexts: List<String> = emptyList(),
    onSaveGroupKeyword: (String) -> Unit,
    customRules: List<CustomKeywordRule>,
    onSaveCustomRules: (List<CustomKeywordRule>) -> Unit,
    keywordEdits: TabKeywordEdits,
    onSaveKeywordEdits: (TabKeywordEdits) -> Unit,
    learnedRules: List<LearnedRule>,
    skippedInbox: List<SkippedMessage>,
    onSaveLearnedRules: (List<LearnedRule>) -> Unit,
    onRemoveSkippedMessage: (String) -> Unit,
    onClearSkippedInbox: () -> Unit,
    onReclassifySaved: () -> Unit,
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
    var alertsExpanded by remember { mutableStateOf(false) }
    var chatsExpanded by remember { mutableStateOf(false) }
    var rulesExpanded by remember { mutableStateOf(false) }
    var testerExpanded by remember { mutableStateOf(false) }
    var teachExpanded by remember { mutableStateOf(initialTeachText.isNotBlank()) }
    var teachFromInbox by remember { mutableStateOf(initialTeachText.isBlank()) }
    var selectedSkipIdx by remember { mutableStateOf(0) }
    var selectedTokens by remember { mutableStateOf<Set<String>>(emptySet()) }
    var teachPhrase by remember { mutableStateOf("") }
    var teachPasteText by remember { mutableStateOf(initialTeachText) }
    // No default tab: user must explicitly choose the target tab so a stray save can never
    // dump the whole group feed into Msg.
    var teachBucket by remember {
        mutableStateOf<MainBucket?>(
            MainBucket.entries.firstOrNull { it.name == initialTeachBucket }
        )
    }
    var newRuleKw by remember { mutableStateOf("") }
    var newRuleBucket by remember { mutableStateOf(MainBucket.MSG_NO_FROM_TO) }
    var editingKeyword by remember { mutableStateOf<Pair<String, Boolean>?>(null) }
    var editingText by remember { mutableStateOf("") }
    var testerInput by remember { mutableStateOf("") }

    val testerResults = remember(testerInput, customRules, learnedRules, keywordEdits) {
        if (testerInput.trim().length < 4) emptyList()
        else MessageClassifier.classifyAll(null, testerInput)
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
            Text("Settings & Classifier Tester", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            SettingsDropdownCard(
                title = "Capture & Alerts",
                subtitle = "${if (messageAlertsEnabled) "Messages ON" else "Messages OFF"} · " +
                    "${if (criticalAlertsEnabled) "Critical ON" else "Critical OFF"} · " +
                    if (notificationAccessEnabled) "Access OK" else "Access Needed",
                expanded = alertsExpanded,
                onToggle = { alertsExpanded = !alertsExpanded }
            ) {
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

            SettingsDropdownCard(
                title = "Target WhatsApp Chats (${chatList.size})",
                subtitle = chatList.joinToString(", "),
                expanded = chatsExpanded,
                onToggle = { chatsExpanded = !chatsExpanded }
            ) {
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

            SettingsDropdownCard(
                title = "Custom Keyword Rules (${customRules.size})",
                subtitle = "${TabKeywordLibrary.totalEffectiveCount(keywordEdits)} keywords · ${MainBucket.entries.size} tabs",
                expanded = rulesExpanded,
                onToggle = { rulesExpanded = !rulesExpanded }
            ) {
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
                        enabled = newRuleKw.trim().length >= 3 && !MessageClassifier.isWeakLearnedKeyword(newRuleKw.trim()),
                        onClick = {
                            val clean = newRuleKw.trim()
                            if (clean.length >= 3 && !MessageClassifier.isWeakLearnedKeyword(clean)) {
                                val key = newRuleBucket.name
                                val updated = (keywordEdits.added[key].orEmpty() + clean).distinct()
                                onSaveKeywordEdits(keywordEdits.copy(
                                    added = keywordEdits.added + (key to updated)
                                ))
                                newRuleKw = ""
                            }
                        }
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Add keyword")
                    }
                }
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(MainBucket.entries) { bucket ->
                        FilterChip(
                            selected = newRuleBucket == bucket,
                            onClick = {
                                newRuleBucket = bucket
                                editingKeyword = null
                                editingText = ""
                            },
                            label = { Text(bucket.title, fontSize = 11.sp) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                        val accent = bucketStyle(newRuleBucket).accent
                        val key = newRuleBucket.name
                        val groups = TabKeywordLibrary.effectiveGroups(newRuleBucket, keywordEdits)
                        Text(
                            text = "${newRuleBucket.title} ke keywords  (${TabKeywordLibrary.effectiveCount(newRuleBucket, keywordEdits)})",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                        Text(
                            text = "Tap keyword to rename · × to delete · + to add (saved automatically)",
                            fontSize = 9.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 2.dp, bottom = 4.dp)
                        )

                        val activeEdit = editingKeyword
                        if (activeEdit != null) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                OutlinedTextField(
                                    value = editingText,
                                    onValueChange = { editingText = it },
                                    label = { Text("Rename keyword", fontSize = 10.sp) },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    enabled = editingText.trim().length >= 3 && !MessageClassifier.isWeakLearnedKeyword(editingText.trim()),
                                    onClick = {
                                        val clean = editingText.trim()
                                        if (clean.length >= 3 && !MessageClassifier.isWeakLearnedKeyword(clean)) {
                                            val (old, isMine) = activeEdit
                                            if (isMine) {
                                                val updated = keywordEdits.added[key].orEmpty()
                                                    .map { if (it == old) clean else it }.distinct()
                                                onSaveKeywordEdits(keywordEdits.copy(
                                                    added = keywordEdits.added + (key to updated)
                                                ))
                                            } else {
                                                val removed = (keywordEdits.removed[key].orEmpty() + old).distinct()
                                                val added = (keywordEdits.added[key].orEmpty() + clean).distinct()
                                                onSaveKeywordEdits(keywordEdits.copy(
                                                    removed = keywordEdits.removed + (key to removed),
                                                    added = keywordEdits.added + (key to added)
                                                ))
                                            }
                                            editingKeyword = null
                                        }
                                    }
                                ) { Text("Save", fontSize = 11.sp) }
                                TextButton(onClick = { editingKeyword = null }) {
                                    Text("Cancel", fontSize = 11.sp)
                                }
                            }
                        }

                        fun deleteKw(kw: String, isMine: Boolean) {
                            if (isMine) {
                                val updated = keywordEdits.added[key].orEmpty().filter { it != kw }
                                onSaveKeywordEdits(keywordEdits.copy(added = keywordEdits.added + (key to updated)))
                            } else {
                                val removed = (keywordEdits.removed[key].orEmpty() + kw).distinct()
                                onSaveKeywordEdits(keywordEdits.copy(removed = keywordEdits.removed + (key to removed)))
                            }
                            if (editingKeyword?.first == kw) editingKeyword = null
                        }

                        groups.forEach { group ->
                            Text(
                                text = group.title,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = accent.copy(alpha = 0.85f),
                                modifier = Modifier.padding(top = 8.dp, bottom = 3.dp)
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                group.keywords.forEach { kw ->
                                    val isMine = group.title == "My Keywords"
                                    val darkChipBg = com.mohit.officemsgsorter.ui.theme.LocalTsdDarkTheme.current
                                    Surface(
                                        shape = RoundedCornerShape(7.dp),
                                        color = if (isMine) {
                                            if (darkChipBg) Color(0xFFFFFBEB).copy(alpha = 0.10f)
                                            else Color(0xFFF59E0B).copy(alpha = 0.14f)
                                        } else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                        border = BorderStroke(0.6.dp, if (isMine) Color(0xFFFBBF24).copy(alpha = 0.7f) else accent.copy(alpha = 0.35f))
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .clickable {
                                                    editingKeyword = kw to isMine
                                                    editingText = kw
                                                }
                                                .padding(start = 7.dp, top = 3.dp, bottom = 3.dp, end = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            val darkChip = com.mohit.officemsgsorter.ui.theme.LocalTsdDarkTheme.current
                                            Text(
                                                text = if (isMine) "MY" else "CHAT",
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isMine) {
                                                    if (darkChip) Color(0xFFFBBF24) else Color(0xFF92400E)
                                                } else accent
                                            )
                                            Text(text = kw, fontSize = 10.5.sp, color = MaterialTheme.colorScheme.onSurface)
                                            Spacer(Modifier.width(2.dp))
                                            IconButton(
                                                onClick = { deleteKw(kw, isMine) },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(
                                                    Icons.Rounded.Close,
                                                    contentDescription = "Delete $kw",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (keywordEdits.removed[key].orEmpty().isNotEmpty()) {
                            TextButton(
                                onClick = {
                                    onSaveKeywordEdits(keywordEdits.copy(removed = keywordEdits.removed - key))
                                    editingKeyword = null
                                },
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Text("↺ Restore deleted built-in keywords", fontSize = 10.5.sp)
                            }
                        }

                        val bucketRules = customRules
                            .mapIndexed { idx, rule -> idx to rule }
                            .filter { it.second.bucket == newRuleBucket }
                        if (bucketRules.isNotEmpty()) {
                            Text(
                                text = "Your Custom Rules (${bucketRules.size})",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = accent.copy(alpha = 0.85f),
                                modifier = Modifier.padding(top = 10.dp, bottom = 2.dp)
                            )
                            bucketRules.forEach { (origIdx, rule) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "\"${rule.keyword}\"",
                                        fontSize = 13.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = {
                                            onSaveCustomRules(customRules.filterIndexed { i, _ -> i != origIdx })
                                        },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(Icons.Rounded.Delete, contentDescription = "Remove", modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            SettingsDropdownCard(
                title = "Chhute Hue Messages",
                subtitle = if (skippedInbox.isNotEmpty()) {
                    "${skippedInbox.size} messages kisi tab me match nahi hue"
                } else {
                    "Sab clear hai · ${learnedRules.size} saved"
                },
                expanded = teachExpanded,
                onToggle = { teachExpanded = !teachExpanded }
            ) {
                var showTabPicker by remember { mutableStateOf(initialTeachText.isNotBlank()) }
                val hasPrefill = initialTeachText.isNotBlank() && teachPasteText.isNotBlank()
                val safeIdx = selectedSkipIdx.coerceIn(0, (skippedInbox.size - 1).coerceAtLeast(0))
                val currentSkipped = skippedInbox.getOrNull(safeIdx)
                val teachText = if (hasPrefill) teachPasteText else currentSkipped?.text.orEmpty()

                // 1-line plain Hinglish hint
                Surface(
                    shape = RoundedCornerShape(9.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Jo message app samajh nahi paya wo yahan aata hai. Bas Tab chuno (app yaad rakhega) ya Faltu hai dabake hata do.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                    )
                }

                if (teachText.isBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Sab clear hai! Naya unmatched message aayega to yahan dikhega.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                } else {
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (hasPrefill) "Selected message" else "Message ${safeIdx + 1} of ${skippedInbox.size}",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                                if (!hasPrefill && skippedInbox.size > 1) {
                                    TextButton(
                                        onClick = {
                                            selectedSkipIdx = (safeIdx + 1) % skippedInbox.size
                                            showTabPicker = false
                                            teachPhrase = ""
                                        },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                                    ) {
                                        Text("Next →", fontSize = 10.5.sp)
                                    }
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = teachText,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 5,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    // 2 clear buttons: Faltu hai vs Tab me bhejo
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                if (hasPrefill) {
                                    teachPasteText = ""
                                } else if (currentSkipped != null) {
                                    onRemoveSkippedMessage(currentSkipped.text)
                                }
                                showTabPicker = false
                                teachPhrase = ""
                                if (selectedSkipIdx >= skippedInbox.size - 1) selectedSkipIdx = 0
                            },
                            border = BorderStroke(1.dp, Color(0xFFEF4444).copy(alpha = 0.45f)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                Icons.Rounded.Close,
                                contentDescription = null,
                                tint = Color(0xFFEF4444),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text("Faltu hai", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFEF4444))
                        }
                        Button(
                            onClick = { showTabPicker = !showTabPicker },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                Icons.Rounded.Check,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text("Tab me bhejo", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Clean 2x4 grid of all 8 tabs (nothing cut off!)
                    if (showTabPicker) {
                        val autoSuggestions = remember(teachText) {
                            MessageClassifier.suggestKeywords(teachText)
                                .filter { it.length >= 3 && !MessageClassifier.isWeakLearnedKeyword(it) }
                        }
                        val autoKeyword = autoSuggestions.firstOrNull().orEmpty()
                        val effectiveKeyword = teachPhrase.trim().ifBlank { autoKeyword }
                        val kwValid = effectiveKeyword.length >= 3 && !MessageClassifier.isWeakLearnedKeyword(effectiveKeyword)

                        Spacer(Modifier.height(10.dp))
                        if (!kwValid) {
                            OutlinedTextField(
                                value = teachPhrase,
                                onValueChange = { teachPhrase = it },
                                label = { Text("Yaad rakhne wala shabd likho (min 3 chars)", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(6.dp))
                        } else {
                            Text(
                                text = "Kis tab me dalna hai? (\"$effectiveKeyword\" yaad rakhega)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }

                        MainBucket.entries.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
                                horizontalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                pair.forEach { bucket ->
                                    val style = bucketStyle(bucket)
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)),
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable(enabled = kwValid) {
                                                val phrase = effectiveKeyword
                                                val existing = learnedRules.firstOrNull {
                                                    it.keyword.equals(phrase, ignoreCase = true) && it.bucket == bucket
                                                }
                                                val next = if (existing != null) {
                                                    learnedRules.map { if (it == existing) it.copy(hits = it.hits + 1) else it }
                                                } else {
                                                    learnedRules + LearnedRule(phrase, bucket)
                                                }
                                                onSaveLearnedRules(next)
                                                if (hasPrefill) {
                                                    teachPasteText = ""
                                                } else if (currentSkipped != null) {
                                                    onRemoveSkippedMessage(currentSkipped.text)
                                                }
                                                teachPhrase = ""
                                                showTabPicker = false
                                                if (selectedSkipIdx >= skippedInbox.size - 1) selectedSkipIdx = 0
                                            }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(8.dp)
                                                    .clip(CircleShape)
                                                    .background(style.accent)
                                            )
                                            Text(
                                                text = bucket.title,
                                                fontSize = 11.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (kwValid) 1f else 0.4f),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Compact list of saved rules (only shown when non-empty)
                if (learnedRules.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "App ne kya yaad rakha (${learnedRules.size})",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            learnedRules.forEach { rule ->
                                val style = bucketStyle(rule.bucket)
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "\"${rule.keyword}\"",
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.weight(1f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "→ ${rule.bucket.title}",
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = style.accent
                                    )
                                    IconButton(
                                        onClick = { onSaveLearnedRules(learnedRules.filterNot { it == rule }) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.Close,
                                            contentDescription = "Delete learned rule",
                                            tint = Color(0xFFEF4444),
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (skippedInbox.isNotEmpty() || learnedRules.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 8.dp)) {
                        if (learnedRules.isNotEmpty()) {
                            OutlinedButton(
                                onClick = onReclassifySaved,
                                modifier = Modifier.weight(1f)
                            ) { Text("↺ Re-classify", fontSize = 10.5.sp) }
                        }
                        if (skippedInbox.isNotEmpty()) {
                            OutlinedButton(
                                onClick = onClearSkippedInbox,
                                modifier = Modifier.weight(1f)
                            ) { Text("Sab clear", fontSize = 10.5.sp) }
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

            SettingsDropdownCard(
                title = "Self-Test Chat (\"You\")",
                subtitle = "Message daal ke exact matched keyword dekho",
                expanded = testerExpanded,
                onToggle = { testerExpanded = !testerExpanded }
            ) {
                val testerReport = remember(testerInput, customRules, learnedRules, keywordEdits) {
                    if (testerInput.trim().length < 4) null
                    else MessageClassifier.explainClassification(testerInput)
                }
                val quickSamples = listOf(
                    "Payment details",
                    "T.No 22470 को पत्थर मारा",
                    "IBL 01 OHE charged",
                    "OHE training and counseling",
                    "T.No 22436 arrived"
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    items(quickSamples) { sample ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.clickable { testerInput = sample }
                        ) {
                            Text(
                                text = sample,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = testerInput,
                    onValueChange = { testerInput = it },
                    label = { Text("Apna test message likho ya paste karo") },
                    minLines = 2,
                    maxLines = 4,
                    trailingIcon = if (testerInput.isNotEmpty()) {
                        {
                            IconButton(onClick = { testerInput = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear", modifier = Modifier.size(18.dp))
                            }
                        }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                )
                if (testerReport != null) {
                    Spacer(Modifier.height(8.dp))
                    if (testerReport.ignoredByKeyword != null) {
                        Surface(
                            color = Color(0x1FEF4444),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "IGNORED · blocked keyword: \"${testerReport.ignoredByKeyword}\"",
                                color = Color(0xFFEF4444),
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    } else if (testerReport.matches.isNotEmpty()) {
                        testerReport.matches.forEach { m ->
                            val res = m.result
                            val style = bucketStyle(res.bucket, res.subType)
                            Surface(
                                color = style.badgeBg,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(9.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                                    ) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = style.badgeFg, modifier = Modifier.size(15.dp))
                                        Text(
                                            text = "→ ${res.bucket.title} • ${formatSubTypeLabel(res.subType)}",
                                            color = style.badgeFg,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                    Text(
                                        text = "Matched keyword: \"${m.matchedKeyword}\"  (${m.reason})",
                                        color = style.badgeFg.copy(alpha = 0.88f),
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(top = 3.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        Surface(
                            color = Color(0x1FF59E0B),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "✗ SKIPPED · koi keyword match nahi hua (kisi tab me add nahi hoga)",
                                fontSize = 11.5.sp,
                                color = if (com.mohit.officemsgsorter.ui.theme.LocalTsdDarkTheme.current) Color(0xFFFBBF24) else Color(0xFF92400E),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
                Text(
                    text = "Tip: Real WhatsApp \"Message Yourself\" ka notification Android nahi banata. Live test ke liye message ko Share → TSD Desk karo ya ek Test Group add karo.",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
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

/** Independent compact dropdown for a single setting; collapsed by default. */
@Composable
fun SettingsDropdownCard(
    title: String,
    subtitle: String? = null,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "settingsDropdownArrow"
    )
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClickLabel = "Toggle $title") { onToggle() }
                    .padding(horizontal = 14.dp, vertical = 13.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.5.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp).rotate(rotation)
                )
            }
            if (expanded) {
                Column(
                    modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                    content = content
                )
            }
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
