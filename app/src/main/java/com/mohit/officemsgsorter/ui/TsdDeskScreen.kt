package com.mohit.officemsgsorter.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohit.officemsgsorter.IncomingChatPayload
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
    var hideDone by remember { mutableStateOf(false) }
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
    var ignoredKeywords by remember { mutableStateOf(AppPrefs.getIgnoredKeywords(context)) }
    var criticalAlerts by remember { mutableStateOf(AppPrefs.isCriticalAlertsEnabled(context)) }
    var messageAlerts by remember { mutableStateOf(AppPrefs.isMessageAlertsEnabled(context)) }
    var watchedFolderUri by remember { mutableStateOf(AppPrefs.getWatchedFolderUri(context)) }

    var showBellSheet by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var showKeywordLab by remember { mutableStateOf(false) }
    var showAutoScanDialog by remember { mutableStateOf(false) }
    var keywordLabInitialText by remember { mutableStateOf("") }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteInitialText by remember { mutableStateOf("") }
    var remarkTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var manageTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var deleteConfirmTarget by remember { mutableStateOf<SavedMessageEntity?>(null) }
    var pendingPhotoScan by remember { mutableStateOf<PendingPhotoScan?>(null) }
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
            pinnedIds = AppPrefs.getPinnedIds(context)
            doneIds = AppPrefs.getDoneIds(context)
            remarks = AppPrefs.getRemarks(context)
            DeskWidgetProvider.requestUpdate(context)
            toast("Deleted")
        }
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
            val text = withContext(Dispatchers.IO) { WhatsAppChatImporter.readChatTextFromUri(context, uri) }
            if (text.isBlank()) {
                toast("Empty or unreadable chat file")
                return@launch
            }
            val summary = withContext(Dispatchers.IO) {
                WhatsAppChatImporter.importChatText(text, groupKeyword, 0L, dao)
            }
            DeskWidgetProvider.requestUpdate(context)
            toast("Imported ${summary.inserted} new (${summary.skippedDuplicate} dup / ${summary.totalParsed} total)")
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
            val ocr = withContext(Dispatchers.IO) { PhotoMessageAnalyzer.extractTextFromBitmap(bmp) }
            pendingPhotoScan = PendingPhotoScan(bmp, ocr, groupKeyword)
        }
    }

    val pickPdfLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        scope.launch {
            toast("Scanning PDF...")
            val res = AutoDocumentIngestor.ingestPdfUri(context, uri, groupKeyword, "PDF")
            toast(
                if (res == null) "Could not read PDF"
                else "PDF scanned: ${res.inserted} saved, ${res.skippedDuplicate} dup"
            )
        }
    }

    val pickFolderLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        uri ?: return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
        }
        AppPrefs.setWatchedFolderUri(context, uri.toString())
        watchedFolderUri = uri.toString()
        toast("Watched folder saved!")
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

    val startOfDay = remember {
        Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
    val todayCount = remember(allMessages) { allMessages.count { it.timestamp >= startOfDay } }
    val pendingCount = remember(allMessages, doneIds) { allMessages.count { it.id !in doneIds } }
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
    val unreadByBucket = remember(allMessages, lastSeenMap) {
        buckets.associate { b ->
            val seen = lastSeenMap[b.name] ?: 0L
            b.name to allMessages.count { it.bucket == b.name && it.timestamp > seen }
        }
    }

    val activeBucket = buckets[selectedTab]
    val hasActiveFilters = searchQuery.isNotBlank() || pinnedOnly || hideDone ||
        selectedShift != DutyShift.ALL || selectedDateMillis != null

    fun filterMessagesForBucket(bucket: MainBucket): List<SavedMessageEntity> {
        val q = searchQuery.trim().lowercase(Locale.ROOT)
        return allMessages
            .asSequence()
            .filter { it.bucket == bucket.name }
            .filter { selectedDateRange == null || it.timestamp in selectedDateRange.first..selectedDateRange.second }
            .filter { !pinnedOnly || it.id in pinnedIds }
            .filter { !hideDone || it.id !in doneIds }
            .filter { DeskHelpers.matchesShift(it.timestamp, selectedShift) }
            .filter { m ->
                q.isEmpty() ||
                    m.rawMessage.lowercase(Locale.ROOT).contains(q) ||
                    m.primaryId.lowercase(Locale.ROOT).contains(q) ||
                    m.routeOrLocation.lowercase(Locale.ROOT).contains(q) ||
                    m.subType.lowercase(Locale.ROOT).contains(q) ||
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
        allMessages, activeBucket, searchQuery, pinnedOnly, hideDone, selectedShift,
        selectedDateRange, pinnedIds, doneIds, remarks
    ) { filterMessagesForBucket(activeBucket) }

    val listenerEnabled = remember(showSettingsSheet, drawerState.isOpen) {
        AppPrefs.isNotificationAccessEnabled(context)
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
                    pendingCount = pendingCount,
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
                        val ok = BackupAndExportManager.createAndShareCsv(context, activeBucket.title, activeBucketFiltered.ifEmpty { allMessages }, pinnedIds, doneIds, remarks)
                        if (!ok) toast("Could not share CSV")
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
                            val removed = deduplicateExistingMessages(dao)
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
                FloatingActionButton(
                    onClick = {
                        pasteInitialText = ""
                        showPasteDialog = true
                    },
                    containerColor = ops.steel,
                    contentColor = Color.White,
                    modifier = Modifier.navigationBarsPadding()
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = "Add Message")
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding())
            ) {
                // Header / Top bar with inline Search mode
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(ops.navyDeep, ops.navy, ops.navyMid)))
                        .statusBarsPadding()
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
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Rounded.Menu, contentDescription = "Menu", tint = Color.White)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "TSD Desk",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    // Connection indicator dot only: green = connected, red = disconnected
                                    Box(
                                        modifier = Modifier
                                            .size(9.dp)
                                            .clip(CircleShape)
                                            .background(if (listenerEnabled) Color(0xFF4ADE80) else Color(0xFFEF4444))
                                            .clickable {
                                                if (!listenerEnabled) {
                                                    runCatching {
                                                        context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                                                    }
                                                }
                                            }
                                    )
                                    // Clickable pending filter chip
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (hideDone) ops.cyan.copy(alpha = 0.28f) else Color.Transparent)
                                            .border(
                                                width = if (hideDone) 1.dp else 0.dp,
                                                color = if (hideDone) ops.cyan else Color.Transparent,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable {
                                                hideDone = !hideDone
                                                toast(if (hideDone) "Showing pending only ($pendingCount)" else "Showing all messages")
                                            }
                                            .padding(horizontal = if (hideDone) 6.dp else 2.dp, vertical = 1.dp)
                                    ) {
                                        Text(
                                            text = if (hideDone) "$pendingCount pending • ON" else "$pendingCount pending",
                                            color = if (hideDone) ops.cyan else Color(0xFFD0F0E8),
                                            fontSize = 11.sp,
                                            fontWeight = if (hideDone) FontWeight.Bold else FontWeight.Medium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }

                            // Calendar Date Picker button (moved to top bar)
                            Box {
                                IconButton(onClick = { showDatePicker = true }) {
                                    Icon(Icons.Rounded.CalendarMonth, contentDescription = "Calendar", tint = Color.White)
                                }
                                if (selectedDateMillis != null) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 10.dp, end = 10.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(ops.cyan)
                                    )
                                }
                            }

                            // Top bar Search button (with active query indicator dot)
                            Box {
                                IconButton(onClick = { searchExpanded = true }) {
                                    Icon(Icons.Rounded.Search, contentDescription = "Search", tint = Color.White)
                                }
                                if (searchQuery.isNotBlank()) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 10.dp, end = 10.dp)
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(ops.cyan)
                                    )
                                }
                            }

                            // Notification Bell with unread badge
                            Box {
                                IconButton(onClick = {
                                    NotificationCenter.markAllRead(context)
                                    showBellSheet = true
                                }) {
                                    Icon(
                                        Icons.Rounded.Notifications,
                                        contentDescription = "Notifications",
                                        tint = Color.White
                                    )
                                }
                                if (bellUnread > 0) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(top = 6.dp, end = 6.dp)
                                            .background(ops.saffron, CircleShape)
                                            .padding(horizontal = 5.dp, vertical = 1.dp)
                                    ) {
                                        Text(
                                            text = if (bellUnread > 99) "99+" else bellUnread.toString(),
                                            color = Color.White,
                                            fontSize = 9.sp,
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

                // Swipeable HorizontalPager across all 7 main tabs
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                ) { page ->
                    val pageBucket = buckets[page]
                    val pageListState = rememberLazyListState()
                    val baseMessages = remember(
                        allMessages, pageBucket, searchQuery, pinnedOnly, hideDone,
                        selectedShift, selectedDateRange, pinnedIds, doneIds, remarks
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
                                    hideDone = false
                                    selectedShift = DutyShift.ALL
                                    selectedDateMillis = null
                                },
                                onAddOrAccess = {
                                    if (!listenerEnabled) {
                                        context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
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
                                onDelete = { msg -> deleteConfirmTarget = msg },
                                onDial = { phone ->
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
                                    }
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
            },
            onOpenBatterySettings = {
                runCatching {
                    val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                        data = Uri.parse("package:${context.packageName}")
                    }
                    context.startActivity(intent)
                }.onFailure {
                    runCatching { context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)) }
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
            onDismiss = { showSettingsSheet = false }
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
                    val (moved, ignored) = reclassifyAllExistingMessages(dao)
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
                                    toast(
                                        if (sum == null) "Could not read Watched Folder"
                                        else "Watched Folder: ${sum.filesScanned} scanned • ${sum.inserted} saved"
                                    )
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
                                val msg = when {
                                    sum.totalOcrFailures > 0 ->
                                        "Scanned ${sum.totalScanned} • ${sum.totalInserted} saved • ${sum.totalOcrFailures} OCR pending"
                                    !AutoMediaScanner.hasImagePermission(context) && !AutoMediaScanner.hasPdfScanAccess(context) ->
                                        "Enable Photos & WA Files in Settings first"
                                    else ->
                                        "Scanned ${sum.totalScanned} files • ${sum.totalInserted} new saved"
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
                        toast("No rule matched — try adding more details")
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
            onDismiss = { pendingPhotoScan = null },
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
                    toast("OCR saved: ${sum.inserted} new (${sum.skippedDuplicate} dup)")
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
                    dao.update(msg.copy(bucket = nextBucket.name))
                    DeskWidgetProvider.requestUpdate(context)
                    toast("Moved to ${nextBucket.title}")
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
                deleteMessageNow(msg)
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
private fun OpsBucketTabBar(
    buckets: List<MainBucket>,
    selectedTab: Int,
    listState: LazyListState,
    counts: Map<String, Int>,
    unread: Map<String, Int>,
    onSelect: (Int) -> Unit
) {
    val ops = LocalTsdOpsColors.current
    LazyRow(
        state = listState,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 8.dp),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(buckets.size) { index ->
            val bucket = buckets[index]
            val selected = index == selectedTab
            val style = bucketStyle(bucket)
            val total = counts[bucket.name] ?: 0
            val newCount = unread[bucket.name] ?: 0

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (selected) style.accent else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
                    .clickable { onSelect(index) }
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = style.icon,
                    contentDescription = null,
                    tint = if (selected) Color.White else style.accent,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = bucket.title,
                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
                if (total > 0) {
                    Box(
                        modifier = Modifier
                            .background(
                                if (selected) Color(0x38FFFFFF) else style.badgeBg,
                                CircleShape
                            )
                            .padding(horizontal = 6.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = total.toString(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selected) Color.White else style.badgeFg
                        )
                    }
                }
                if (newCount > 0 && !selected) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(ops.saffron)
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
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        listOf("Arr." to arrCount, "Dep." to depCount).forEachIndexed { idx, (label, count) ->
            val selected = selectedSubTab == idx
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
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
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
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
    onDelete: (SavedMessageEntity) -> Unit,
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
        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 92.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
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
                    onDelete = { onDelete(msg) },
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
            .padding(top = 6.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = dateLabel,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "$count msg",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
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
    onDelete: () -> Unit,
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
    val thumb = remember(message.contentHash) { PhotoThumbCache.get(context, message.contentHash) }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = if (isPinned) 3.dp else 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isPinned) 1.5.dp else 1.dp,
                color = if (isPinned) ops.pinGold else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Top badge row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(style.badgeBg)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = formatSubTypeLabel(message.subType),
                        color = style.badgeFg,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (message.extraTag.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = message.extraTag,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                Text(
                    text = timeText,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Primary ID + Route + Metric
            if (message.primaryId.isNotBlank() || message.routeOrLocation.isNotBlank() || message.metricOrTime.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (message.primaryId.isNotBlank()) {
                        Text(
                            text = message.primaryId,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = style.accent
                        )
                    }
                    if (message.routeOrLocation.isNotBlank()) {
                        Text(
                            text = message.routeOrLocation,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                    }
                    if (message.metricOrTime.isNotBlank()) {
                        Text(
                            text = message.metricOrTime,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ops.pinGold
                        )
                    }
                }
            }

            Spacer(Modifier.height(6.dp))
            Text(
                text = message.rawMessage,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (isDone) 0.58f else 0.94f)
            )

            // Photo thumbnail preview if present
            if (thumb != null) {
                Spacer(Modifier.height(8.dp))
                Image(
                    bitmap = thumb.asImageBitmap(),
                    contentDescription = "Captured attachment",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            }

            // Extracted highlight chips (Rake / DTC / Coaches / Phones)
            val hasHighlights = highlights.rake != null || highlights.dtc != null ||
                highlights.coaches.isNotEmpty() || highlights.phoneNumbers.isNotEmpty()
            if (hasHighlights) {
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    highlights.rake?.let { rake ->
                        item { HighlightChip("Rake: $rake", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) }
                    }
                    highlights.dtc?.let { dtc ->
                        item { HighlightChip("DTC: $dtc", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) }
                    }
                    items(highlights.coaches) { coach ->
                        HighlightChip("Coach: $coach", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    items(highlights.phoneNumbers) { phone ->
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0x1F10B981))
                                .clickable { onDial(phone) }
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Phone, contentDescription = "Call", tint = Color(0xFF10B981), modifier = Modifier.size(12.dp))
                            Text(phone, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF10B981))
                        }
                    }
                }
            }

            // Remark note
            if (remark.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = ops.pinGold.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Note: $remark",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            // Action strip
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    IconButton(onClick = onTogglePin, modifier = Modifier.size(34.dp)) {
                        Icon(
                            Icons.Rounded.PushPin,
                            contentDescription = "Pin",
                            tint = if (isPinned) ops.pinGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(onClick = onToggleDone, modifier = Modifier.size(34.dp)) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = "Done",
                            tint = if (isDone) Color(0xFF10B981) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(onClick = onEditRemark, modifier = Modifier.size(34.dp)) {
                        Icon(
                            Icons.Rounded.EditNote,
                            contentDescription = "Remark",
                            tint = if (remark.isNotBlank()) ops.pinGold else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    IconButton(onClick = onCopy, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(17.dp))
                    }
                    IconButton(onClick = onShare, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(17.dp))
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onManage, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.MoreVert, contentDescription = "More", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                    }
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
        Text(text, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = fg)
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
            Icon(
                imageVector = Icons.Rounded.Train,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f),
                modifier = Modifier.size(52.dp)
            )
            Text(
                text = when {
                    selectedDateLabel != null -> "No $bucketTitle messages on $selectedDateLabel"
                    hasFilters -> "No matching $bucketTitle messages"
                    else -> "No $bucketTitle messages yet"
                },
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = when {
                    hasFilters -> "Try clearing your search, date, or shift filter."
                    !listenerEnabled -> "Enable Notification Access so WhatsApp group messages auto-sort here."
                    else -> "New WhatsApp messages will appear here automatically, or tap + to paste one."
                },
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            if (hasFilters) {
                OutlinedButton(onClick = onClearFilters) { Text("Clear Filters") }
            } else {
                Button(onClick = onAddOrAccess) {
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
    context.startActivity(Intent.createChooser(intent, "Share Message"))
}
