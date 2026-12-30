package com.mohit.officemsgsorter.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Train
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size as ComposeSize
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.mohit.officemsgsorter.IncomingChatPayload
import com.mohit.officemsgsorter.R
import com.mohit.officemsgsorter.capture.AutoDocumentIngestor
import com.mohit.officemsgsorter.capture.AutoMediaScanner
import com.mohit.officemsgsorter.capture.AutoScanCoordinator
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.helpers.NotificationCenter
import com.mohit.officemsgsorter.rules.DeskHelpers
import com.mohit.officemsgsorter.rules.DutyShift
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.MessageClassifier
import com.mohit.officemsgsorter.rules.PhotoMessageAnalyzer
import com.mohit.officemsgsorter.rules.SubTypes
import com.mohit.officemsgsorter.rules.WhatsAppChatImporter
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.BackupAndExportManager
import com.mohit.officemsgsorter.storage.MessageDao
import com.mohit.officemsgsorter.storage.SavedMessageEntity
import com.mohit.officemsgsorter.storage.ThemeMode
import com.mohit.officemsgsorter.storage.deduplicateExistingMessages
import com.mohit.officemsgsorter.storage.reclassifyAllExistingMessages
import com.mohit.officemsgsorter.storage.toSavedEntity
import com.mohit.officemsgsorter.storage.upsertSmart
import com.mohit.officemsgsorter.ui.theme.LocalTsdDarkTheme
import com.mohit.officemsgsorter.ui.theme.LocalTsdOpsColors
import com.mohit.officemsgsorter.ui.theme.bucketStyle
import com.mohit.officemsgsorter.ui.theme.formatSubTypeLabel
import com.mohit.officemsgsorter.widget.DeskWidgetProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TsdDeskScreen(
    dao: MessageDao,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    fontScale: Float,
    onFontScaleChange: (Float) -> Unit,
    pendingImport: IncomingChatPayload?,
    onConsumeImport: () -> Unit,
    pendingOpenBucket: String?,
    onConsumeOpenBucket: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val tabRowState = rememberLazyListState()
    val ops = LocalTsdOpsColors.current

    val allMessages by dao.observeAll().collectAsState(initial = emptyList())
    val bellItems by NotificationCenter.items.collectAsState()
    val bellUnread by NotificationCenter.unreadCount.collectAsState()

    val buckets = MainBucket.entries
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { buckets.size })
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchExpanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var pinnedOnly by remember { mutableStateOf(false) }
    var selectedShift by remember { mutableStateOf(DutyShift.ALL) }
    var selectedDateMillis by remember { mutableStateOf<Long?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedArrDepSubTab by remember { mutableIntStateOf(0) } // 0 = Arr., 1 = Dep.

    var pinnedIds by remember { mutableStateOf(AppPrefs.getPinnedIds(context)) }
    var doneIds by remember { mutableStateOf(AppPrefs.getDoneIds(context)) }
    var remarks by remember { mutableStateOf(AppPrefs.getRemarks(context)) }
    var lastSeenMap by remember { mutableStateOf(AppPrefs.getLastSeenBucketTimes(context)) }
    var groupKeyword by remember { mutableStateOf(AppPrefs.getTargetGroupKeyword(context)) }
    var customRules by remember { mutableStateOf(AppPrefs.getCustomRules(context)) }
    var keywordEdits by remember { mutableStateOf(AppPrefs.getTabKeywordEdits(context)) }
    var learnedRules by remember { mutableStateOf(AppPrefs.getLearnedRules(context)) }
    var skippedInbox by remember { mutableStateOf(AppPrefs.getSkippedInbox(context)) }
    var ignoredKeywords by remember { mutableStateOf(AppPrefs.getIgnoredKeywords(context)) }
    var criticalAlerts by remember { mutableStateOf(AppPrefs.isCriticalAlertsEnabled(context)) }
    var messageAlerts by remember { mutableStateOf(AppPrefs.isMessageAlertsEnabled(context)) }
    var watchedFolderUri by remember { mutableStateOf(AppPrefs.getWatchedFolderUri(context)) }

    var showBellSheet by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    LaunchedEffect(showSettingsSheet) {
        if (showSettingsSheet) {
            learnedRules = AppPrefs.getLearnedRules(context)
            skippedInbox = AppPrefs.getSkippedInbox(context)
        }
    }
    var showKeywordLab by remember { mutableStateOf(false) }
    var showAutoScanDialog by remember { mutableStateOf(false) }
    var keywordLabInitialText by remember { mutableStateOf("") }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteInitialText by remember { mutableStateOf("") }
    var remarkTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var manageTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var deleteConfirmTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var pendingPhotoScan by remember { mutableStateOf<PendingPhotoScan?>(null) }
    var teachPrefillText by remember { mutableStateOf("") }
    var teachPrefillBucket by remember { mutableStateOf("") }
    val searchFocusRequester = remember { FocusRequester() }

    fun toast(msg: String) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }

    fun selectBucketTab(index: Int, animate: Boolean = true) {
        val target = index.coerceIn(0, buckets.lastIndex)
        selectedTab = target
        val b = buckets[target]
        lastSeenMap = AppPrefs.markBucketSeen(context, b)
        scope.launch {
            if (animate) pagerState.animateScrollToPage(target)
            else pagerState.scrollToPage(target)
        }
    }

    fun deleteMessageNow(msg: SavedMessageEntity) {
        scope.launch {
            dao.deleteById(msg.id)
            AppPrefs.clearMessageMetadata(context, msg.id)
            AppPrefs.deletePhotoForHash(context, msg.contentHash)
            PhotoThumbCache.evict(msg.contentHash)
            pinnedIds = AppPrefs.getPinnedIds(context)
            doneIds = AppPrefs.getDoneIds(context)
            remarks = AppPrefs.getRemarks(context)
            DeskWidgetProvider.requestUpdate(context)
            toast("Deleted")
        }
    }

    // Mark initial tab 0 as seen on cold start so its unread dot doesn't falsely light up later
    LaunchedEffect(Unit) {
        lastSeenMap = AppPrefs.markBucketSeen(context, buckets[selectedTab])
    }

    // Keep selectedTab, unread seen timestamp, and tab row scroll synced when swiping pages
    LaunchedEffect(pagerState.settledPage) {
        val page = pagerState.settledPage
        if (page != selectedTab) {
            selectedTab = page
            lastSeenMap = AppPrefs.markBucketSeen(context, buckets[page])
        }
        tabRowState.animateScrollToItem(page)
    }

    // Auto-focus top bar search field when expanded
    LaunchedEffect(searchExpanded) {
        if (searchExpanded) {
            runCatching { searchFocusRequester.requestFocus() }
        }
    }

    // Handle deep link to bucket from notification / widget
    LaunchedEffect(pendingOpenBucket) {
        if (!pendingOpenBucket.isNullOrBlank()) {
            val idx = buckets.indexOfFirst { it.name.equals(pendingOpenBucket, ignoreCase = true) }
            if (idx >= 0) selectBucketTab(idx)
            onConsumeOpenBucket()
        }
    }

    // Handle incoming share intents (text / image / PDF)
    LaunchedEffect(pendingImport) {
        when (val payload = pendingImport) {
            is IncomingChatPayload.SharedText -> {
                pasteInitialText = payload.text
                showPasteDialog = true
                onConsumeImport()
            }
            is IncomingChatPayload.SharedImage -> {
                onConsumeImport()
                val bmp = withContext(Dispatchers.IO) {
                    PhotoMessageAnalyzer.decodeScaledBitmap(context, payload.uri, 1400)
                }
                if (bmp != null) {
                    val ocr = withContext(Dispatchers.IO) { PhotoMessageAnalyzer.extractTextFromBitmap(bmp) }
                    pendingPhotoScan = PendingPhotoScan(bmp, ocr, groupKeyword)
                } else {
                    toast("Could not read shared image")
                }
            }
            is IncomingChatPayload.SharedPdf -> {
                onConsumeImport()
                toast("Scanning shared PDF...")
                scope.launch {
                    val res = AutoDocumentIngestor.ingestPdfUri(context, payload.uri, groupKeyword, "SHARED_PDF")
                    toast(
                        if (res == null) "Could not read PDF"
                        else "PDF scanned: ${res.inserted} saved, ${res.skippedDuplicate} dup"
                    )
                }
            }
            null -> Unit
        }
    }

    // Activity result launchers
    val pickChatLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            toast("Importing chat...")
            val summary = WhatsAppChatImporter.importChatFromUri(context, uri, groupKeyword, 0L, dao)
            DeskWidgetProvider.requestUpdate(context)
            val unmatched = (summary.totalParsed - summary.matched - summary.skippedOld).coerceAtLeast(0)
            if (summary.totalParsed == 0) {
                toast("Empty or unreadable chat file")
            } else {
                toast("Chat: ${summary.inserted} saved • ${summary.skippedDuplicate} dup • $unmatched skipped (no match)")
            }
        }
    }

    var imagePermVersion by remember { mutableIntStateOf(0) }
    val requestImagePermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        imagePermVersion++
        if (AutoMediaScanner.hasImagePermission(context)) {
            toast("Photos access granted!")
        } else {
            toast("Photos permission denied — allow it to auto-read WhatsApp images")
        }
    }

    val pickPhotoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            val bmp = withContext(Dispatchers.IO) { PhotoMessageAnalyzer.decodeScaledBitmap(context, uri, 1400) }
            if (bmp == null) {
                toast("Could not open image")
                return@launch
            }
            val ocr = withContext(Dispatchers.IO) { PhotoMessageAnalyzer.recognizeBitmap(bmp) }
            if (ocr.failed) {
                toast("Photo OCR failed: ${ocr.errorMessage ?: "try again"}")
                runCatching { bmp.recycle() }
                return@launch
            }
            if (ocr.text.isBlank()) {
                toast("No readable text found in photo")
            }
            pendingPhotoScan = PendingPhotoScan(bmp, ocr.text, groupKeyword)
        }
    }

    val pickPdfLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            toast("Scanning PDF...")
            val res = AutoDocumentIngestor.ingestPdfUri(context, uri, groupKeyword, "PDF")
            val msg = when {
                res == null -> "Could not open PDF file"
                res.ocrFailed && res.inserted == 0 -> "PDF OCR failed — check clarity or try again"
                res.matched == 0 -> "PDF read OK — no keyword matched (skipped)"
                res.ocrFailed -> "PDF: ${res.inserted} saved • ${res.skippedDuplicate} dup (some pages failed)"
                else -> "PDF: ${res.inserted} saved • ${res.skippedDuplicate} dup"
            }
            toast(msg)
        }
    }

    val pickFolderLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        val persisted = runCatching {
            context.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
        }.isSuccess
        AppPrefs.setWatchedFolderUri(context, uri.toString())
        watchedFolderUri = uri.toString()
        toast(
            if (persisted) "Watched folder saved!"
            else "Folder saved (temporary access — re-select after restart)"
        )
    }

    val exportCsvLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            val ok = BackupAndExportManager.writeCsvToUri(context, uri, allMessages, pinnedIds, doneIds, remarks)
            toast(if (ok) "CSV saved!" else "Failed to save CSV")
        }
    }

    val backupJsonLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            val count = runCatching { BackupAndExportManager.writeJsonBackupToUri(context, uri, dao) }.getOrNull()
            toast(if (count != null) "Backup saved ($count records)" else "Backup failed")
        }
    }

    val restoreJsonLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            val sum = runCatching { BackupAndExportManager.restoreJsonBackupFromUri(context, uri, dao) }.getOrNull()
            if (sum != null) {
                pinnedIds = AppPrefs.getPinnedIds(context)
                doneIds = AppPrefs.getDoneIds(context)
                remarks = AppPrefs.getRemarks(context)
                customRules = AppPrefs.getCustomRules(context)
                ignoredKeywords = AppPrefs.getIgnoredKeywords(context)
                groupKeyword = AppPrefs.getTargetGroupKeyword(context)
                DeskWidgetProvider.requestUpdate(context)
                toast("Restored ${sum.inserted} new, ${sum.updated} existing")
            } else {
                toast("Invalid backup file")
            }
        }
    }

    // Refresh periodically and on resume so "today" counts roll over at midnight.
    var clockMillis by remember { mutableStateOf(System.currentTimeMillis()) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        clockMillis = System.currentTimeMillis()
    }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000L)
            clockMillis = System.currentTimeMillis()
        }
    }
    val startOfDay = Calendar.getInstance().apply {
        timeInMillis = clockMillis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val todayCount = remember(allMessages, startOfDay) { allMessages.count { it.timestamp >= startOfDay } }
    val alertCount = remember(allMessages, doneIds) { allMessages.count { it.bucket == MainBucket.DETENTION.name && it.id !in doneIds } }
    val pinnedCount = remember(allMessages, pinnedIds) { allMessages.count { it.id in pinnedIds } }

    val selectedDateRange = remember(selectedDateMillis) {
        selectedDateMillis?.let { start ->
            val end = Calendar.getInstance().apply {
                timeInMillis = start
                set(Calendar.HOUR_OF_DAY, 23)
                set(Calendar.MINUTE, 59)
                set(Calendar.SECOND, 59)
                set(Calendar.MILLISECOND, 999)
            }.timeInMillis
            start to end
        }
    }
    val selectedDateLabel = remember(selectedDateMillis) {
        selectedDateMillis?.let {
            SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(it))
        }
    }

    val countsByBucket = remember(allMessages, selectedDateRange) {
        allMessages
            .filter { m -> selectedDateRange == null || m.timestamp in selectedDateRange.first..selectedDateRange.second }
            .groupingBy { it.bucket }
            .eachCount()
    }
    val unreadByBucket = remember(allMessages, lastSeenMap, selectedDateRange) {
        buckets.associate { b ->
            val seen = lastSeenMap[b.name] ?: 0L
            b.name to allMessages.count {
                it.bucket == b.name && it.timestamp > seen &&
                    (selectedDateRange == null || it.timestamp in selectedDateRange.first..selectedDateRange.second)
            }
        }
    }

    val activeBucket = buckets[selectedTab]
    val hasActiveFilters = searchQuery.isNotBlank() || pinnedOnly ||
        selectedShift != DutyShift.ALL || selectedDateMillis != null

    fun filterMessagesForBucket(bucket: MainBucket): List<SavedMessageEntity> {
        val q = searchQuery.trim().lowercase(Locale.ROOT)
        return allMessages
            .asSequence()
            .filter { it.bucket == bucket.name }
            .filter { selectedDateRange == null || it.timestamp in selectedDateRange.first..selectedDateRange.second }
            .filter { !pinnedOnly || it.id in pinnedIds }
            .filter { DeskHelpers.matchesShift(it.timestamp, selectedShift) }
            .filter { m ->
                q.isEmpty() ||
                    m.rawMessage.lowercase(Locale.ROOT).contains(q) ||
                    m.primaryId.lowercase(Locale.ROOT).contains(q) ||
                    m.routeOrLocation.lowercase(Locale.ROOT).contains(q) ||
                    m.subType.lowercase(Locale.ROOT).contains(q) ||
                    formatSubTypeLabel(m.subType).lowercase(Locale.ROOT).contains(q) ||
                    m.extraTag.lowercase(Locale.ROOT).contains(q) ||
                    m.metricOrTime.lowercase(Locale.ROOT).contains(q) ||
                    m.groupName.lowercase(Locale.ROOT).contains(q) ||
                    remarks[m.id].orEmpty().lowercase(Locale.ROOT).contains(q)
            }
            .sortedWith(
                compareByDescending<SavedMessageEntity> { it.id in pinnedIds }
                    .thenByDescending { it.timestamp }
                    .thenByDescending { it.id }
            )
            .toList()
    }

    val activeBucketFiltered = remember(
        allMessages, activeBucket, searchQuery, pinnedOnly, selectedShift,
        selectedDateRange, pinnedIds, remarks
    ) { filterMessagesForBucket(activeBucket) }

    var listenerEnabled by remember { mutableStateOf(AppPrefs.isNotificationAccessEnabled(context)) }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        listenerEnabled = AppPrefs.isNotificationAccessEnabled(context)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.width(300.dp)) {
                TsdSidebarContent(
                    themeMode = themeMode,
                    onThemeModeChange = onThemeModeChange,
                    fontScale = fontScale,
                    onFontScaleChange = onFontScaleChange,
                    todayCount = todayCount,
                    alertCount = alertCount,
                    pinnedCount = pinnedCount,
                    listenerEnabled = listenerEnabled,
                    onImportChat = {
                        scope.launch { drawerState.close() }
                        pickChatLauncher.launch(arrayOf("text/plain", "application/zip", "*/*"))
                    },
                    onScanPhoto = {
                        scope.launch { drawerState.close() }
                        pickPhotoLauncher.launch("image/*")
                    },
                    onScanPdf = {
                        scope.launch { drawerState.close() }
                        pickPdfLauncher.launch(arrayOf("application/pdf"))
                    },
                    onPickWatchedFolder = {
                        scope.launch { drawerState.close() }
                        pickFolderLauncher.launch(null)
                    },
                    onRunAutoScan = {
                        scope.launch { drawerState.close() }
                        showAutoScanDialog = true
                    },
                    onShareCsv = {
                        scope.launch { drawerState.close() }
                        if (activeBucketFiltered.isEmpty()) {
                            toast("No messages in this view")
                        } else {
                            val ok = BackupAndExportManager.createAndShareCsv(context, activeBucket.title, activeBucketFiltered, pinnedIds, doneIds, remarks)
                            if (!ok) toast("Could not share CSV")
                        }
                    },
                    onExportCsv = {
                        scope.launch { drawerState.close() }
                        exportCsvLauncher.launch("TSD_Desk_${SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())}.csv")
                    },
                    onBackupJson = {
                        scope.launch { drawerState.close() }
                        backupJsonLauncher.launch("tsd_desk_backup_${SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())}.json")
                    },
                    onRestoreJson = {
                        scope.launch { drawerState.close() }
                        restoreJsonLauncher.launch(arrayOf("application/json", "*/*"))
                    },
                    onDeduplicate = {
                        scope.launch {
                            drawerState.close()
                            val removed = deduplicateExistingMessages(dao, context) { PhotoThumbCache.evict(it) }
                            pinnedIds = AppPrefs.getPinnedIds(context)
                            doneIds = AppPrefs.getDoneIds(context)
                            remarks = AppPrefs.getRemarks(context)
                            DeskWidgetProvider.requestUpdate(context)
                            toast("Removed $removed duplicate(s)")
                        }
                    },
                    onOpenKeywordLab = {
                        scope.launch { drawerState.close() }
                        keywordLabInitialText = ""
                        showKeywordLab = true
                    },
                    onOpenSettings = {
                        scope.launch { drawerState.close() }
                        teachPrefillText = ""
                        teachPrefillBucket = ""
                        showSettingsSheet = true
                    },
                    onClose = { scope.launch { drawerState.close() } }
                )
            }
        }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            floatingActionButton = {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .shadow(12.dp, RoundedCornerShape(19.dp), ambientColor = ops.steel, spotColor = ops.steel)
                        .clip(RoundedCornerShape(19.dp))
                        .background(Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, ops.steel)))
                        .clickable {
                            pasteInitialText = ""
                            showPasteDialog = true
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.Add,
                        contentDescription = "Add Message",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        ) { innerPadding ->
            val layoutDirection = LocalLayoutDirection.current
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = innerPadding.calculateStartPadding(layoutDirection),
                        end = innerPadding.calculateEndPadding(layoutDirection),
                        bottom = innerPadding.calculateBottomPadding()
                    )
                    .consumeWindowInsets(innerPadding)
                    .imePadding()
            ) {
                // Header / Top bar with inline Search mode (gradient draws edge-to-edge behind status bar)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(ops.navyDeep, ops.navy, ops.navyMid)))
                        .padding(top = innerPadding.calculateTopPadding())
                        .padding(horizontal = 6.dp, vertical = 8.dp)
                ) {
                    if (searchExpanded) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .padding(horizontal = 4.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0x38000000))
                                .border(1.dp, Color(0x55FFFFFF), RoundedCornerShape(14.dp)),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = { searchExpanded = false }) {
                                Icon(
                                    Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Close Search",
                                    tint = Color.White
                                )
                            }
                            Box(
                                modifier = Modifier.weight(1f),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = "Search train, rake, route, remark...",
                                        color = Color(0xB3E0F2EE),
                                        fontSize = 14.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    singleLine = true,
                                    textStyle = TextStyle(
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    cursorBrush = SolidColor(ops.cyan),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .focusRequester(searchFocusRequester)
                                )
                            }
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Clear", tint = Color.White)
                                }
                            }
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TopBarIconButton(Icons.Rounded.Menu, "Menu") { scope.launch { drawerState.open() } }
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0x2EFFFFFF))
                                        .border(0.8.dp, Color(0x40FFFFFF), RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.tsd_desk_logo),
                                        contentDescription = "TSD Desk",
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                    )
                                }
                                Spacer(Modifier.width(7.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "TSD Desk",
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "CONTROL ROOM",
                                        color = Color(0xB8FFFFFF),
                                        fontSize = 8.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.sp,
                                        maxLines = 1
                                    )
                                }
                                // Connection indicator dot after "TSD Desk" (swapped position).
                                // Outer Box provides a >=48dp touch target; halo + 9dp dot drawn inside.
                                Box(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clickable(onClickLabel = if (listenerEnabled) "Notification access status" else "Enable notification access") {
                                            if (!listenerEnabled) {
                                                runCatching {
                                                    context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                                                }.onFailure {
                                                    toast("Notification settings unavailable")
                                                }
                                            }
                                        }
                                        .semantics {
                                            role = Role.Button
                                            contentDescription = if (listenerEnabled) {
                                                "Notification access enabled, live capture active"
                                            } else {
                                                "Notification access disabled, tap to enable"
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        if (listenerEnabled) {
                                            Box(
                                                modifier = Modifier
                                                    .size(20.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(0xFF4ADE80).copy(alpha = 0.22f))
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .size(9.dp)
                                                .clip(CircleShape)
                                                .background(if (listenerEnabled) Color(0xFF4ADE80) else Color(0xFFEF4444))
                                        )
                                    }
                                }
                            }

                            // Calendar Date Picker button (moved to top bar)
                            Box {
                                TopBarIconButton(Icons.Rounded.CalendarMonth, "Calendar") { showDatePicker = true }
                                if (selectedDateMillis != null) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 7.dp, end = 7.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(ops.cyan)
                                    )
                                }
                            }

                            // Top bar Search button (with active query indicator dot)
                            Box {
                                TopBarIconButton(Icons.Rounded.Search, "Search") { searchExpanded = true }
                                if (searchQuery.isNotBlank()) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 7.dp, end = 7.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(ops.cyan)
                                    )
                                }
                            }

                            // Notification Bell with unread badge
                            Box {
                                TopBarIconButton(Icons.Rounded.Notifications, "Notifications") {
                                    NotificationCenter.markAllRead(context)
                                    showBellSheet = true
                                }
                                if (bellUnread > 0) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 2.dp, end = 2.dp)
                                            .background(ops.saffron, CircleShape)
                                            .padding(horizontal = 4.dp, vertical = 1.dp)
                                    ) {
                                        Text(
                                            text = if (bellUnread > 99) "99+" else bellUnread.toString(),
                                            color = Color.White,
                                            fontSize = 8.5.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Bucket tabs (synced with HorizontalPager)
                OpsBucketTabBar(
                    buckets = buckets,
                    selectedTab = selectedTab,
                    listState = tabRowState,
                    counts = countsByBucket,
                    unread = unreadByBucket,
                    onSelect = { idx -> selectBucketTab(idx) }
                )

                // Working filter chips: shift / pinned / selected date (previously state-only)
                DeskFilterRow(
                    selectedShift = selectedShift,
                    onShiftChange = { selectedShift = it },
                    pinnedOnly = pinnedOnly,
                    onPinnedToggle = { pinnedOnly = !pinnedOnly },
                    selectedDateLabel = selectedDateLabel,
                    onClearDate = { selectedDateMillis = null }
                )

                // Swipeable HorizontalPager across all 8 main tabs
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                ) { page ->
                    val pageBucket = buckets[page]
                    val pageListState = rememberLazyListState()
                    val baseMessages = remember(
                        allMessages, pageBucket, searchQuery, pinnedOnly,
                        selectedShift, selectedDateRange, pinnedIds, remarks
                    ) { filterMessagesForBucket(pageBucket) }

                    val isArrDepTab = pageBucket == MainBucket.ARR_DEP
                    val arrCount = if (isArrDepTab) baseMessages.count { !isDepartureMessage(it) } else 0
                    val depCount = if (isArrDepTab) baseMessages.count { isDepartureMessage(it) } else 0
                    val pageMessages = if (isArrDepTab) {
                        baseMessages.filter {
                            if (selectedArrDepSubTab == 0) !isDepartureMessage(it)
                            else isDepartureMessage(it)
                        }
                    } else {
                        baseMessages
                    }

                    Column(modifier = Modifier.fillMaxSize()) {
                        if (isArrDepTab) {
                            ArrDepSubTabBar(
                                selectedSubTab = selectedArrDepSubTab,
                                arrCount = arrCount,
                                depCount = depCount,
                                onSelect = { selectedArrDepSubTab = it }
                            )
                        }

                        if (pageMessages.isEmpty()) {
                            EmptyDeskState(
                                bucketTitle = if (isArrDepTab) {
                                    if (selectedArrDepSubTab == 0) "Arrival" else "Departure"
                                } else pageBucket.title,
                                selectedDateLabel = selectedDateLabel,
                                hasFilters = hasActiveFilters,
                                listenerEnabled = listenerEnabled,
                                onClearFilters = {
                                    searchQuery = ""
                                    pinnedOnly = false
                                    selectedShift = DutyShift.ALL
                                    selectedDateMillis = null
                                },
                                onAddOrAccess = {
                                    if (!listenerEnabled) {
                                        runCatching {
                                            context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                                        }.onFailure {
                                            toast("Notification settings unavailable")
                                        }
                                    } else {
                                        pasteInitialText = ""
                                        showPasteDialog = true
                                    }
                                },
                                modifier = Modifier.weight(1f).fillMaxWidth()
                            )
                        } else {
                            BucketMessageList(
                                messages = pageMessages,
                                listState = pageListState,
                                pinnedIds = pinnedIds,
                                doneIds = doneIds,
                                remarks = remarks,
                                onTogglePin = { id ->
                                    pinnedIds = AppPrefs.togglePinnedId(context, id)
                                    DeskWidgetProvider.requestUpdate(context)
                                },
                                onToggleDone = { id ->
                                    doneIds = AppPrefs.toggleDoneId(context, id)
                                    DeskWidgetProvider.requestUpdate(context)
                                },
                                onEditRemark = { msg -> remarkTarget = msg },
                                onCopy = { text -> copyToClipboard(context, text) },
                                onShare = { msg -> shareMessage(context, msg) },
                                onTeach = { msg ->
                                    teachPrefillText = msg.rawMessage
                                    teachPrefillBucket = msg.bucket
                                    showSettingsSheet = true
                                },
                                onDial = { phone ->
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
                                    }.onFailure { toast("No dialer app available") }
                                },
                                onManage = { msg -> manageTarget = msg },
                                modifier = Modifier.weight(1f).fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }

    // Sheets & Dialogs
    if (showBellSheet) {
        NotificationCenterSheet(
            items = bellItems,
            onMarkAllRead = { NotificationCenter.markAllRead(context) },
            onClearAll = { NotificationCenter.clearAll(context) },
            onDismiss = { showBellSheet = false }
        )
    }

    if (showSettingsSheet) {
        SettingsAndTesterSheet(
            groupKeyword = groupKeyword,
            initialTeachText = teachPrefillText,
            initialTeachBucket = teachPrefillBucket,
            savedMessageTexts = remember(allMessages) { allMessages.map { it.rawMessage } },
            onSaveGroupKeyword = { raw ->
                AppPrefs.setTargetGroupKeyword(context, raw)
                groupKeyword = AppPrefs.getTargetGroupKeyword(context)
                toast("Group keywords saved")
            },
            customRules = customRules,
            onSaveCustomRules = { next ->
                AppPrefs.saveCustomRules(context, next)
                customRules = next
                toast("Custom rules saved")
            },
            keywordEdits = keywordEdits,
            onSaveKeywordEdits = { next ->
                AppPrefs.saveTabKeywordEdits(context, next)
                keywordEdits = next
            },
            learnedRules = learnedRules,
            skippedInbox = skippedInbox,
            onSaveLearnedRules = { next ->
                val removed = next.size < learnedRules.size
                AppPrefs.saveLearnedRules(context, next)
                learnedRules = AppPrefs.getLearnedRules(context)
                toast(if (removed) "Learned rule removed" else "Learned rule saved — future matching messages will use it")
            },
            onRemoveSkippedMessage = { text ->
                AppPrefs.removeSkippedMessage(context, text)
                skippedInbox = AppPrefs.getSkippedInbox(context)
            },
            onClearSkippedInbox = {
                AppPrefs.clearSkippedInbox(context)
                skippedInbox = emptyList()
                toast("Skipped inbox cleared")
            },
            onReclassifySaved = {
                scope.launch {
                    val (moved, ignored) = reclassifyAllExistingMessages(dao, context) { PhotoThumbCache.evict(it) }
                    DeskWidgetProvider.requestUpdate(context)
                    toast("Re-classified: $moved moved, $ignored match ignore words")
                }
            },
            criticalAlertsEnabled = criticalAlerts,
            onToggleCriticalAlerts = { enabled ->
                AppPrefs.setCriticalAlertsEnabled(context, enabled)
                criticalAlerts = enabled
            },
            messageAlertsEnabled = messageAlerts,
            onToggleMessageAlerts = { enabled ->
                AppPrefs.setMessageAlertsEnabled(context, enabled)
                messageAlerts = enabled
            },
            notificationAccessEnabled = AppPrefs.isNotificationAccessEnabled(context),
            batteryIgnored = AppPrefs.isBatteryOptimizationIgnored(context),
            imagePermissionGranted = remember(imagePermVersion, showSettingsSheet) { AutoMediaScanner.hasImagePermission(context) },
            pdfAccessGranted = remember(imagePermVersion, showSettingsSheet) { AutoMediaScanner.hasPdfScanAccess(context) },
            watchedFolderUri = watchedFolderUri,
            onOpenNotificationAccess = {
                runCatching { context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
                    .onFailure { toast("Cannot open Notification Access settings") }
            },
            onOpenBatterySettings = {
                runCatching {
                    val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                        data = Uri.parse("package:${context.packageName}")
                    }
                    context.startActivity(intent)
                }.onFailure {
                    runCatching { context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)) }
                        .onFailure { toast("Cannot open Battery settings") }
                }
            },
            onRequestImagePermission = {
                if (AutoMediaScanner.hasImagePermission(context)) {
                    toast("Photos access already enabled")
                } else {
                    requestImagePermissionLauncher.launch(AutoMediaScanner.permissionsToRequest())
                }
            },
            onOpenAllFilesAccess = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    runCatching {
                        val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION).apply {
                            data = Uri.parse("package:${context.packageName}")
                        }
                        context.startActivity(intent)
                    }.onFailure {
                        runCatching { context.startActivity(Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)) }
                            .onFailure { toast("Cannot open All Files Access settings") }
                    }
                } else {
                    requestImagePermissionLauncher.launch(AutoMediaScanner.permissionsToRequest())
                }
            },
            onClearWatchedFolder = {
                AppPrefs.setWatchedFolderUri(context, null)
                watchedFolderUri = null
                toast("Watched folder cleared")
            },
            onOpenKeywordLab = {
                showSettingsSheet = false
                keywordLabInitialText = ""
                showKeywordLab = true
            },
            onDismiss = {
                showSettingsSheet = false
                teachPrefillText = ""
                teachPrefillBucket = ""
            }
        )
    }

    if (showKeywordLab) {
        KeywordLabSheet(
            initialMessage = keywordLabInitialText,
            customRules = customRules,
            onSaveCustomRules = { next ->
                AppPrefs.saveCustomRules(context, next)
                customRules = AppPrefs.getCustomRules(context)
                toast("Custom rules saved")
            },
            ignoredKeywords = ignoredKeywords,
            onSaveIgnoredKeywords = { next ->
                AppPrefs.saveIgnoredKeywords(context, next)
                ignoredKeywords = AppPrefs.getIgnoredKeywords(context)
                toast("Ignore words updated")
            },
            onReclassifySaved = {
                scope.launch {
                    val (moved, ignored) = reclassifyAllExistingMessages(dao, context) { PhotoThumbCache.evict(it) }
                    DeskWidgetProvider.requestUpdate(context)
                    toast("Re-classified: $moved moved, $ignored match ignore words")
                }
            },
            onDismiss = { showKeywordLab = false }
        )
    }

    if (showAutoScanDialog) {
        AlertDialog(
            onDismissRequest = { showAutoScanDialog = false },
            title = { Text("Connected Chat-Only Scan") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Android WhatsApp stores photos & PDFs from ALL chats in one shared folder (there is no separate folder per group).",
                        fontSize = 13.sp
                    )
                    Text(
                        text = "Live capture already reads ONLY your connected group notifications (and exact PDF filenames from those notifications). Other WhatsApp chats are never auto-scanned.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (!watchedFolderUri.isNullOrBlank()) {
                        Button(
                            onClick = {
                                showAutoScanDialog = false
                                scope.launch {
                                    toast("Scanning Watched Folder only...")
                                    val sum = AutoScanCoordinator.scanWatchedFolderOnly(context)
                                    val msg = when {
                                        sum == null -> "Could not read Watched Folder"
                                        sum.filesScanned == 0 -> "Watched Folder: 0 new files found"
                                        sum.ocrFailures > 0 ->
                                            "Watched Folder: ${sum.filesScanned} scanned • ${sum.inserted} saved • ${sum.ocrFailures} OCR failed"
                                        sum.inserted == 0 && sum.skippedDuplicate == 0 ->
                                            "Watched Folder: ${sum.filesScanned} read — no keyword matched (skipped)"
                                        else ->
                                            "Watched Folder: ${sum.filesScanned} scanned • ${sum.inserted} saved • ${sum.skippedDuplicate} dup"
                                    }
                                    toast(msg)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Scan Watched Folder Only")
                        }
                    } else {
                        Text(
                            text = "Tip: To scan any missed photo/PDF from your connected group, tap Share → TSD Desk inside WhatsApp.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            showAutoScanDialog = false
                            scope.launch {
                                toast("Scanning shared WA folder (24h, all chats)...")
                                val sum = AutoScanCoordinator.scanAll(context)
                                val totalDup = sum.media.skippedDuplicate + (sum.folder?.skippedDuplicate ?: 0)
                                val msg = when {
                                    !AutoMediaScanner.hasImagePermission(context) && !AutoMediaScanner.hasPdfScanAccess(context) ->
                                        "Enable Photos & WA Files in Settings first"
                                    sum.totalScanned == 0 ->
                                        "No new files found in last 24h"
                                    sum.totalOcrFailures > 0 ->
                                        "Scanned ${sum.totalScanned} • ${sum.totalInserted} saved • ${sum.totalOcrFailures} OCR failed"
                                    sum.totalInserted == 0 && totalDup == 0 ->
                                        "Read ${sum.totalScanned} files — no keyword matched (skipped)"
                                    else ->
                                        "Scanned ${sum.totalScanned} • ${sum.totalInserted} saved • $totalDup dup"
                                }
                                toast(msg)
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Scan Shared WA Folder (All Chats, 24h)", fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showAutoScanDialog = false }) {
                    Text("Close")
                }
            }
        )
    }

    if (showPasteDialog) {
        PasteMessageDialog(
            initialText = pasteInitialText,
            onDismiss = { showPasteDialog = false },
            onSave = { raw ->
                showPasteDialog = false
                scope.launch {
                    val results = MessageClassifier.classifyAll(null, raw)
                    if (results.isEmpty()) {
                        AppPrefs.recordSkippedMessage(context, raw)
                        skippedInbox = AppPrefs.getSkippedInbox(context)
                        toast("No rule matched — saved to Skipped Inbox; use Teach TSD Desk")
                        return@launch
                    }
                    var inserted = 0
                    for (res in results) {
                        val entity = res.toSavedEntity("Manual Entry", raw, System.currentTimeMillis())
                        val id = upsertSmart(dao, entity)
                        if (id > 0L) {
                            inserted++
                            DeskAlertNotifier.maybeNotifyCritical(context, res, entity.contentHash, raw, id)
                        }
                    }
                    DeskWidgetProvider.requestUpdate(context)
                    toast(if (inserted > 0) "Saved to ${results.first().bucket.title}" else "Already saved (duplicate)")
                    val targetIdx = buckets.indexOf(results.first().bucket)
                    if (targetIdx >= 0) selectBucketTab(targetIdx)
                }
            }
        )
    }

    remarkTarget?.let { target ->
        RemarkEditDialog(
            initialRemark = remarks[target.id].orEmpty(),
            onDismiss = { remarkTarget = null },
            onSave = { note ->
                remarks = AppPrefs.setRemark(context, target.id, note)
                remarkTarget = null
            }
        )
    }

    pendingPhotoScan?.let { scan ->
        PhotoScanReviewDialog(
            pending = scan,
            onDismiss = {
                pendingPhotoScan = null
                runCatching { scan.bitmap.recycle() }
            },
            onConfirm = { editedText ->
                pendingPhotoScan = null
                scope.launch {
                    val sum = AutoDocumentIngestor.ingestOcrText(
                        context = context,
                        ocrText = editedText,
                        groupTitle = scan.groupTitle,
                        sourceTag = "PHOTO_OCR",
                        previewBitmap = scan.bitmap
                    )
                    runCatching { scan.bitmap.recycle() }
                    val msg = when {
                        sum.matched == 0 -> "No keyword matched — skipped"
                        else -> "OCR saved: ${sum.inserted} new (${sum.skippedDuplicate} dup)"
                    }
                    toast(msg)
                }
            }
        )
    }

    manageTarget?.let { msg ->
        MessageReclassifyDialog(
            message = msg,
            onDismiss = { manageTarget = null },
            onMoveToBucket = { nextBucket ->
                scope.launch {
                    val ok = com.mohit.officemsgsorter.storage.moveMessageToBucket(
                        dao = dao,
                        context = context,
                        msg = msg,
                        nextBucket = nextBucket,
                        onEvictPhoto = { PhotoThumbCache.evict(it) }
                    )
                    if (ok) {
                        DeskWidgetProvider.requestUpdate(context)
                        toast("Moved to ${nextBucket.title}")
                    } else {
                        toast("Duplicate already exists in ${nextBucket.title}")
                    }
                    manageTarget = null
                }
            },
            onFixKeyword = {
                manageTarget = null
                keywordLabInitialText = msg.rawMessage
                showKeywordLab = true
            },
            onDelete = {
                manageTarget = null
                deleteConfirmTarget = msg
            }
        )
    }

    deleteConfirmTarget?.let { msg ->
        AlertDialog(
            onDismissRequest = { deleteConfirmTarget = null },
            title = { Text("Delete Message?") },
            text = {
                Text(
                    text = "Remove \"${msg.primaryId.ifBlank { formatSubTypeLabel(msg.subType) }}\" from ${MainBucket.entries.firstOrNull { it.name == msg.bucket }?.title ?: msg.bucket}?",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        deleteConfirmTarget = null
                        deleteMessageNow(msg)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))
                ) {
                    Text("Delete", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteConfirmTarget = null }) { Text("Cancel") }
            }
        )
    }

    if (showDatePicker) {
        val initialUtcMillis = remember(selectedDateMillis) {
            val base = selectedDateMillis ?: System.currentTimeMillis()
            val local = Calendar.getInstance().apply { timeInMillis = base }
            Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                clear()
                set(local.get(Calendar.YEAR), local.get(Calendar.MONTH), local.get(Calendar.DAY_OF_MONTH))
            }.timeInMillis
        }
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = initialUtcMillis)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val utc = datePickerState.selectedDateMillis
                        if (utc != null) {
                            val utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = utc }
                            selectedDateMillis = Calendar.getInstance().apply {
                                clear()
                                set(
                                    utcCal.get(Calendar.YEAR),
                                    utcCal.get(Calendar.MONTH),
                                    utcCal.get(Calendar.DAY_OF_MONTH),
                                    0, 0, 0
                                )
                                set(Calendar.MILLISECOND, 0)
                            }.timeInMillis
                        }
                        showDatePicker = false
                    }
                ) { Text("Apply") }
            },
            dismissButton = {
                Row {
                    if (selectedDateMillis != null) {
                        TextButton(
                            onClick = {
                                selectedDateMillis = null
                                showDatePicker = false
                            }
                        ) { Text("All Dates") }
                    }
                    TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
private fun TopBarIconButton(icon: ImageVector, description: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(13.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(11.dp))
                .background(Color(0x1FFFFFFF))
                .border(0.8.dp, Color(0x26FFFFFF), RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun DeskFilterRow(
    selectedShift: DutyShift,
    onShiftChange: (DutyShift) -> Unit,
    pinnedOnly: Boolean,
    onPinnedToggle: () -> Unit,
    selectedDateLabel: String?,
    onClearDate: () -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(DutyShift.entries) { shift ->
            DeskFilterChip(
                label = if (shift == DutyShift.ALL) "All shifts" else shift.label,
                selected = selectedShift == shift,
                onClick = { onShiftChange(shift) }
            )
        }
        item {
            DeskFilterChip(
                label = "★ Pinned",
                selected = pinnedOnly,
                onClick = onPinnedToggle
            )
        }
        if (selectedDateLabel != null) {
            item {
                DeskFilterChip(
                    label = "📅 $selectedDateLabel ✕",
                    selected = true,
                    onClick = onClearDate
                )
            }
        }
    }
}

@Composable
private fun DeskFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(20.dp)
    Box(
        modifier = Modifier
            .clip(shape)
            .background(
                if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                else MaterialTheme.colorScheme.surface
            )
            .border(
                1.dp,
                if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                else MaterialTheme.colorScheme.outlineVariant,
                shape
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun OpsBucketTabBar(
    buckets: List<MainBucket>,
    selectedTab: Int,
    listState: LazyListState,
    counts: Map<String, Int>,
    unread: Map<String, Int>,
    onSelect: (Int) -> Unit
) {
    LazyRow(
        state = listState,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = 8.dp),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        items(buckets.size) { index ->
            val bucket = buckets[index]
            val selected = index == selectedTab
            val style = bucketStyle(bucket)
            val total = counts[bucket.name] ?: 0
            val newCount = unread[bucket.name] ?: 0
            val shape = RoundedCornerShape(13.dp)

            Row(
                modifier = Modifier
                    .then(
                        if (selected) {
                            Modifier.shadow(
                                8.dp,
                                shape,
                                clip = false,
                                ambientColor = style.accent.copy(alpha = 0.55f),
                                spotColor = style.accent.copy(alpha = 0.55f)
                            )
                        } else Modifier
                    )
                    .clip(shape)
                    .background(
                        if (selected) Brush.linearGradient(listOf(style.accent, style.accent.copy(alpha = 0.72f)))
                        else Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f),
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    )
                    .border(
                        1.dp,
                        if (selected) Color.White.copy(alpha = 0.18f)
                        else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                        shape
                    )
                    .clickable { onSelect(index) }
                    .padding(start = 8.dp, end = 10.dp, top = 6.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val selectedFg = if (bucket == MainBucket.OHE_LINES) Color(0xFF1F2937) else Color.White
                val selectedPillBg = if (bucket == MainBucket.OHE_LINES) Color(0x28000000) else Color(0x33FFFFFF)
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selected) selectedPillBg else style.accent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = style.icon,
                        contentDescription = null,
                        tint = if (selected) selectedFg else style.accent,
                        modifier = Modifier.size(14.dp)
                    )
                }
                Text(
                    text = bucket.title,
                    color = if (selected) selectedFg else MaterialTheme.colorScheme.onSurface,
                    fontSize = 12.sp,
                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold
                )
                if (total > 0) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (selected) selectedPillBg else style.accent.copy(alpha = 0.16f))
                            .padding(horizontal = 6.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = total.toString(),
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (selected) selectedFg else style.accent
                        )
                    }
                }
                if (newCount > 0 && !selected) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(LocalTsdOpsColors.current.saffron)
                    )
                }
            }
        }
    }
}

private fun isDepartureMessage(msg: SavedMessageEntity): Boolean {
    if (msg.subType == SubTypes.DEPARTURE_TURNOUT) return true
    if (msg.subType == SubTypes.ARRIVAL) return false
    val lower = msg.rawMessage.lowercase(Locale.ROOT)
    return lower.contains("dep") ||
        lower.contains("turnout") ||
        lower.contains("turn out") ||
        lower.contains("departure") ||
        lower.contains("left") ||
        lower.contains("dispatch")
}

@Composable
private fun ArrDepSubTabBar(
    selectedSubTab: Int,
    arrCount: Int,
    depCount: Int,
    onSelect: (Int) -> Unit
) {
    val accent = bucketStyle(MainBucket.ARR_DEP).accent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(13.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), RoundedCornerShape(13.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        listOf("Arr." to arrCount, "Dep." to depCount).forEachIndexed { idx, (label, count) ->
            val selected = selectedSubTab == idx
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (selected) accent else Color.Transparent)
                    .clickable { onSelect(idx) }
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold
                )
                Spacer(Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            if (selected) Color(0x38FFFFFF)
                            else accent.copy(alpha = 0.14f)
                        )
                        .padding(horizontal = 7.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = count.toString(),
                        color = if (selected) Color.White else accent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun BucketMessageList(
    messages: List<SavedMessageEntity>,
    listState: LazyListState,
    pinnedIds: Set<Long>,
    doneIds: Set<Long>,
    remarks: Map<Long, String>,
    onTogglePin: (Long) -> Unit,
    onToggleDone: (Long) -> Unit,
    onEditRemark: (SavedMessageEntity) -> Unit,
    onCopy: (String) -> Unit,
    onShare: (SavedMessageEntity) -> Unit,
    onTeach: (SavedMessageEntity) -> Unit,
    onDial: (String) -> Unit,
    onManage: (SavedMessageEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFmt = remember { SimpleDateFormat("dd MMM yyyy (EEE)", Locale.US) }
    val grouped = remember(messages) {
        messages.groupBy { dateFmt.format(Date(it.timestamp)) }
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(11.dp)
    ) {
        grouped.forEach { (dateLabel, groupItems) ->
            item(key = "hdr_$dateLabel") {
                DateSectionHeader(dateLabel, groupItems.size)
            }
            items(groupItems, key = { it.id }) { msg ->
                MessageCard(
                    message = msg,
                    isPinned = msg.id in pinnedIds,
                    isDone = msg.id in doneIds,
                    remark = remarks[msg.id].orEmpty(),
                    onTogglePin = { onTogglePin(msg.id) },
                    onToggleDone = { onToggleDone(msg.id) },
                    onEditRemark = { onEditRemark(msg) },
                    onCopy = { onCopy(msg.rawMessage) },
                    onShare = { onShare(msg) },
                    onTeach = { onTeach(msg) },
                    onDial = onDial,
                    onManage = { onManage(msg) }
                )
            }
        }
    }
}

@Composable
private fun DateSectionHeader(dateLabel: String, count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 1.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, MaterialTheme.colorScheme.outlineVariant)
                    )
                )
        )
        Text(
            text = dateLabel.uppercase(Locale.ROOT),
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.8.sp,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text(
                text = "$count msg",
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(MaterialTheme.colorScheme.outlineVariant, Color.Transparent)
                    )
                )
        )
    }
}

@Composable
private fun CardAction(
    icon: ImageVector,
    description: String,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    stateDescription: String? = null
) {
    Box(
        modifier = modifier
            .height(34.dp)
            .clip(RoundedCornerShape(9.dp))
            .clickable(onClick = onClick)
            .then(
                if (stateDescription != null) {
                    Modifier.semantics { this.stateDescription = stateDescription }
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = tint,
            modifier = Modifier.size(17.dp)
        )
    }
}

@Composable
private fun MessageCard(
    message: SavedMessageEntity,
    isPinned: Boolean,
    isDone: Boolean,
    remark: String,
    onTogglePin: () -> Unit,
    onToggleDone: () -> Unit,
    onEditRemark: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onTeach: () -> Unit,
    onDial: (String) -> Unit,
    onManage: () -> Unit
) {
    val context = LocalContext.current
    val ops = LocalTsdOpsColors.current
    val dark = LocalTsdDarkTheme.current
    val bucket = remember(message.bucket) {
        MainBucket.entries.firstOrNull { it.name == message.bucket } ?: MainBucket.MSG_NO_FROM_TO
    }
    val style = bucketStyle(bucket, message.subType, dark)
    val timeText = remember(message.timestamp) {
        SimpleDateFormat("HH:mm", Locale.US).format(Date(message.timestamp))
    }
    val highlights = remember(message.rawMessage) {
        DeskHelpers.extractMessageHighlights(message.rawMessage)
    }
    var thumb by remember(message.contentHash) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(message.contentHash) {
        thumb = withContext(Dispatchers.IO) {
            PhotoThumbCache.get(context, message.contentHash)
        }
    }

    val shape = RoundedCornerShape(18.dp)
    val cardBrush = Brush.linearGradient(
        listOf(
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (dark) 0.72f else 0.55f),
            MaterialTheme.colorScheme.surface
        )
    )
    val borderColor = if (isPinned) ops.pinGold.copy(alpha = 0.85f)
    else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)

    Surface(
        shape = shape,
        color = Color.Transparent,
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isPinned) {
                    Modifier.shadow(
                        8.dp,
                        shape,
                        clip = false,
                        ambientColor = ops.pinGold.copy(alpha = 0.35f),
                        spotColor = ops.pinGold.copy(alpha = 0.35f)
                    )
                } else Modifier
            )
            .border(1.dp, borderColor, shape)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(cardBrush)
                .drawBehind {
                    drawRect(
                        brush = Brush.verticalGradient(
                            listOf(style.accent, style.accent.copy(alpha = 0.45f))
                        ),
                        topLeft = Offset.Zero,
                        size = ComposeSize(4.dp.toPx(), size.height)
                    )
                }
        ) {
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 12.dp, top = 12.dp, bottom = 8.dp)
            ) {
                // Top badge row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .clip(RoundedCornerShape(7.dp))
                            .background(style.accent.copy(alpha = if (dark) 0.20f else 0.14f))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = formatSubTypeLabel(message.subType).uppercase(Locale.ROOT),
                            color = style.accent,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.3.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (message.extraTag.isNotBlank()) {
                        Box(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .clip(RoundedCornerShape(7.dp))
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.55f))
                                .border(0.6.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(7.dp))
                                .padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = message.extraTag,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                val pinFg = if (dark) ops.pinGold else Color(0xFF92400E)
                if (isPinned) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(ops.pinGold.copy(alpha = if (dark) 0.18f else 0.28f))
                                .padding(horizontal = 6.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                Icons.Rounded.PushPin,
                                contentDescription = null,
                                tint = pinFg,
                                modifier = Modifier.size(10.dp)
                            )
                            Text(
                                text = "PINNED",
                                color = pinFg,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.4.sp
                            )
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = timeText,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }

                // Primary ID + Route + Metric
                if (message.primaryId.isNotBlank() || message.routeOrLocation.isNotBlank() || message.metricOrTime.isNotBlank()) {
                    Spacer(Modifier.height(7.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        if (message.primaryId.isNotBlank()) {
                            Text(
                                text = message.primaryId,
                                fontWeight = FontWeight.ExtraBold,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 15.5.sp,
                                color = style.accent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                        }
                        if (message.routeOrLocation.isNotBlank()) {
                            Text(
                                text = message.routeOrLocation,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                        }
                        if (message.metricOrTime.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(7.dp))
                                    .background(ops.pinGold.copy(alpha = 0.14f))
                                    .padding(horizontal = 7.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = message.metricOrTime,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (dark) ops.pinGold else Color(0xFF92400E),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(6.dp))
                Text(
                    text = message.rawMessage,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (isDone) 0.55f else 0.92f)
                )

                // Photo thumbnail preview if present
                val thumbBitmap = thumb
                if (thumbBitmap != null) {
                    Spacer(Modifier.height(8.dp))
                    Image(
                        bitmap = thumbBitmap.asImageBitmap(),
                        contentDescription = "Captured attachment",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                }

                // Extracted highlight chips (Rake / DTC / Coaches / Phones)
                val hasHighlights = highlights.rake != null || highlights.dtc != null ||
                    highlights.coaches.isNotEmpty() || highlights.phoneNumbers.isNotEmpty()
                if (hasHighlights) {
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        highlights.rake?.let { rake ->
                            item { HighlightChip("Rake: $rake", MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f), MaterialTheme.colorScheme.onSecondaryContainer) }
                        }
                        highlights.dtc?.let { dtc ->
                            item { HighlightChip("DTC: $dtc", MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f), MaterialTheme.colorScheme.onSecondaryContainer) }
                        }
                        items(highlights.coaches) { coach ->
                            HighlightChip("Coach: $coach", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(highlights.phoneNumbers) { phone ->
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0x1F10B981))
                                    .border(0.6.dp, Color(0x5510B981), RoundedCornerShape(8.dp))
                                    .clickable { onDial(phone) }
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.Phone, contentDescription = "Call", tint = Color(0xFF10B981), modifier = Modifier.size(12.dp))
                                Text(phone, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF10B981))
                            }
                        }
                    }
                }

                // Remark note
                if (remark.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = ops.pinGold.copy(alpha = 0.11f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(0.8.dp, ops.pinGold.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            Text(
                                text = "NOTE",
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.6.sp,
                                color = if (dark) ops.pinGold else Color(0xFF92400E)
                            )
                            Text(
                                text = remark,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Grouped action toolbar: Pin · Done · Note | Copy · Share · Teach · More
                Spacer(Modifier.height(9.dp))
                val actionBarShape = RoundedCornerShape(12.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(actionBarShape)
                        .background(MaterialTheme.colorScheme.background.copy(alpha = 0.45f))
                        .border(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), actionBarShape)
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val muted = MaterialTheme.colorScheme.onSurfaceVariant
                    val activePinColor = if (dark) ops.pinGold else Color(0xFF92400E)
                    CardAction(Icons.Rounded.PushPin, "Pin", if (isPinned) activePinColor else muted, onTogglePin, Modifier.weight(1f), if (isPinned) "Pinned" else "Not pinned")
                    CardAction(Icons.Rounded.CheckCircle, "Done", if (isDone) Color(0xFF10B981) else muted, onToggleDone, Modifier.weight(1f), if (isDone) "Done" else "Not done")
                    CardAction(Icons.Rounded.EditNote, "Remark", if (remark.isNotBlank()) activePinColor else muted, onEditRemark, Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 2.dp)
                            .width(1.dp)
                            .height(16.dp)
                            .background(MaterialTheme.colorScheme.outlineVariant)
                    )
                    CardAction(Icons.Rounded.ContentCopy, "Copy", muted, onCopy, Modifier.weight(1f))
                    CardAction(Icons.Rounded.Share, "Share", muted, onShare, Modifier.weight(1f))
                    CardAction(Icons.Rounded.School, "Teach TSD Desk", MaterialTheme.colorScheme.primary, onTeach, Modifier.weight(1f))
                    CardAction(Icons.Rounded.MoreVert, "More", muted, onManage, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun HighlightChip(text: String, bg: Color, fg: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(text, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = fg)
    }
}

@Composable
private fun EmptyDeskState(
    bucketTitle: String,
    selectedDateLabel: String?,
    hasFilters: Boolean,
    listenerEnabled: Boolean,
    onClearFilters: () -> Unit,
    onAddOrAccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.04f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Train,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                )
            }
            Text(
                text = when {
                    selectedDateLabel != null -> "No $bucketTitle messages on $selectedDateLabel"
                    hasFilters -> "No matching $bucketTitle messages"
                    else -> "No $bucketTitle messages yet"
                },
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Text(
                text = when {
                    hasFilters -> "Try clearing your search, date, or shift filter."
                    !listenerEnabled -> "Enable Notification Access so WhatsApp group messages auto-sort here."
                    else -> "New WhatsApp messages will appear here automatically, or tap + to paste one."
                },
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            if (hasFilters) {
                OutlinedButton(onClick = onClearFilters, shape = RoundedCornerShape(13.dp)) { Text("Clear Filters") }
            } else {
                Button(onClick = onAddOrAccess, shape = RoundedCornerShape(13.dp)) {
                    Text(if (!listenerEnabled) "Enable Notification Access" else "Paste First Message")
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
    cm.setPrimaryClip(ClipData.newPlainText("TSD Message", text))
    Toast.makeText(context, "Copied!", Toast.LENGTH_SHORT).show()
}

private fun shareMessage(context: Context, msg: SavedMessageEntity) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, msg.rawMessage)
    }
    runCatching {
        context.startActivity(Intent.createChooser(intent, "Share Message"))
    }.onFailure {
        Toast.makeText(context, "Could not share message", Toast.LENGTH_SHORT).show()
    }
}
