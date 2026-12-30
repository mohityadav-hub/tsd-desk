package com.mohit.officemsgsorter

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.mohit.officemsgsorter.capture.AutoMediaScanner
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.helpers.AutoBackupManager
import com.mohit.officemsgsorter.helpers.NotificationCenter
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.MessageDao
import com.mohit.officemsgsorter.storage.ThemeMode
import com.mohit.officemsgsorter.ui.TsdDeskScreen
import com.mohit.officemsgsorter.ui.theme.TsdDeskTheme
import com.mohit.officemsgsorter.widget.DeskWidgetProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface IncomingChatPayload {
    data class SharedText(val text: String) : IncomingChatPayload
    data class SharedImage(val uri: Uri) : IncomingChatPayload
    data class SharedPdf(val uri: Uri) : IncomingChatPayload
}

class MainActivity : ComponentActivity() {
    private companion object {
        const val PREFS = "tsd_desk_prefs"
        const val KEY_NOTIF_PROMPTED = "main_notif_permission_prompted"
        const val KEY_MEDIA_PROMPTED = "main_media_permission_prompted"
        const val POST_NOTIFICATIONS = "android.permission.POST_NOTIFICATIONS"
    }

    private var pendingImport by mutableStateOf<IncomingChatPayload?>(null)
    private var pendingOpenBucket by mutableStateOf<String?>(null)
    private var themeMode by mutableStateOf(ThemeMode.EMERALD_EXPRESS)
    private var fontScale by mutableStateOf(1.0f)
    private var daoState by mutableStateOf<MessageDao?>(null)
    private var permissionEpoch by mutableStateOf(0)
    private var contentSet = false
    private var lastBarStyleKey: String? = null
    private var lastHasImagePermission = false
    private var lastHasPdfAccess = false

    private val requestNotifPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        // Chain the media permission prompt so two dialogs never overlap.
        requestMediaPermissionIfNeeded()
    }

    private val requestMediaPermissions = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        // Re-evaluate both full and Android 14/15 "selected photos" grants.
        refreshPermissionState()
        DeskWidgetProvider.requestUpdate(this)
    }

    private fun applySystemBarStyle(mode: ThemeMode) {
        // The Compose header draws a dark navy gradient edge-to-edge behind the status
        // bar in every theme, so status bar icons must always be light (dark style).
        // The navigation bar shows the theme's background, so its icons follow the theme.
        val lightNavigationBar = mode == ThemeMode.ROYAL_SAFRON
        val key = "${mode.name}|$lightNavigationBar"
        if (key == lastBarStyleKey) return
        lastBarStyleKey = key
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = if (lightNavigationBar) {
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
            } else {
                SystemBarStyle.dark(Color.TRANSPARENT)
            }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppPrefs.syncClassifierKeyword(this)
        themeMode = AppPrefs.getThemeMode(this)
        applySystemBarStyle(themeMode)
        fontScale = AppPrefs.getFontScale(this)
        NotificationCenter.refresh(this)
        lastHasImagePermission = AutoMediaScanner.hasImagePermission(this)
        lastHasPdfAccess = AutoMediaScanner.hasPdfScanAccess(this)
        com.mohit.officemsgsorter.helpers.CaptureStatusNotifier.hide(this)
        AutoBackupManager.maybeSchedule(this)
        requestNotificationPermissionIfNeeded()
        handleIncomingIntent(intent)

        // Room initialization / DAO creation off the main thread to avoid startup jank.
        lifecycleScope.launch(Dispatchers.IO) {
            val loaded = runCatching { AppDatabase.get(this@MainActivity).messageDao() }.getOrNull()
            withContext(Dispatchers.Main) { daoState = loaded }
        }

        setContent {
            TsdDeskTheme(themeMode = themeMode, fontScale = fontScale) {
                val dao = daoState
                if (dao == null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                    )
                } else {
                    // Compose Scaffold/TsdDeskScreen already consumes system bar and cutout
                    // insets; adding another safe-area root padding here would double-pad.
                    // Keying on permissionEpoch lets the UI re-evaluate remembered permission
                    // statuses after a grant/denial in system settings on resume.
                    key(permissionEpoch) {
                        TsdDeskScreen(
                            dao = dao,
                            themeMode = themeMode,
                            onThemeModeChange = { next ->
                                AppPrefs.setThemeMode(this, next)
                                themeMode = next
                                applySystemBarStyle(next)
                            },
                            fontScale = fontScale,
                            onFontScaleChange = { next ->
                                val clamped = (kotlin.math.round(next * 10f) / 10f)
                                    .coerceIn(AppPrefs.MIN_FONT_SCALE, AppPrefs.MAX_FONT_SCALE)
                                AppPrefs.setFontScale(this, clamped)
                                fontScale = clamped
                            },
                            pendingImport = pendingImport,
                            onConsumeImport = { pendingImport = null },
                            pendingOpenBucket = pendingOpenBucket,
                            onConsumeOpenBucket = { pendingOpenBucket = null }
                        )
                    }
                }
            }
        }
        contentSet = true
        // Only touch the insets controller / requestApplyInsets after setContentView.
        window.decorView.requestApplyInsets()
    }

    override fun onResume() {
        super.onResume()
        if (contentSet) {
            applySystemBarStyle(themeMode)
            window.decorView.requestApplyInsets()
        }
        refreshPermissionState()
    }

    private fun refreshPermissionState() {
        val hasImage = AutoMediaScanner.hasImagePermission(this)
        val hasPdf = AutoMediaScanner.hasPdfScanAccess(this)
        if (hasImage != lastHasImagePermission || hasPdf != lastHasPdfAccess) {
            lastHasImagePermission = hasImage
            lastHasPdfAccess = hasPdf
            AutoMediaScanner.notePermissionStateChanged()
            NotificationCenter.refresh(this)
            permissionEpoch += 1
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return
        intent.getStringExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET)?.takeIf { it.isNotBlank() }?.let {
            pendingOpenBucket = it
        }
        intent.removeExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET)

        if (intent.action == Intent.ACTION_SEND) {
            val type = intent.type.orEmpty()
            when {
                type.startsWith("text/") -> {
                    intent.getStringExtra(Intent.EXTRA_TEXT)?.takeIf { it.isNotBlank() }?.let {
                        pendingImport = IncomingChatPayload.SharedText(it)
                    }
                }
                type.startsWith("image/") -> {
                    val uri = extractStreamUri(intent)
                    if (uri != null) pendingImport = IncomingChatPayload.SharedImage(uri)
                }
                type == "application/pdf" -> {
                    val uri = extractStreamUri(intent)
                    if (uri != null) pendingImport = IncomingChatPayload.SharedPdf(uri)
                }
            }
            // Consume ACTION_SEND extras so configuration changes / rotation cannot re-fire import.
            intent.removeExtra(Intent.EXTRA_TEXT)
            intent.removeExtra(Intent.EXTRA_STREAM)
            intent.action = null
        }
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            DeskAlertNotifier.hasPostPermission(this)
        ) {
            requestMediaPermissionIfNeeded()
            return
        }
        val sp = getSharedPreferences(PREFS, MODE_PRIVATE)
        if (sp.getBoolean(KEY_NOTIF_PROMPTED, false)) {
            requestMediaPermissionIfNeeded()
            return
        }
        // Ask once; afterwards let the user enable it from Settings (no nag on every onCreate).
        sp.edit().putBoolean(KEY_NOTIF_PROMPTED, true).apply()
        requestNotifPermission.launch(POST_NOTIFICATIONS)
    }

    private fun requestMediaPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        if (AutoMediaScanner.hasImagePermission(this)) return
        val sp = getSharedPreferences(PREFS, MODE_PRIVATE)
        if (sp.getBoolean(KEY_MEDIA_PROMPTED, false)) return
        sp.edit().putBoolean(KEY_MEDIA_PROMPTED, true).apply()
        requestMediaPermissions.launch(AutoMediaScanner.permissionsToRequest())
    }

    private fun extractStreamUri(intent: Intent): Uri? {
        val parcelable = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(Intent.EXTRA_STREAM)
        }
        if (parcelable != null) return parcelable
        // Some share targets supply EXTRA_STREAM as a String URI instead of a Parcelable Uri.
        return intent.getStringExtra(Intent.EXTRA_STREAM)
            ?.takeIf { it.isNotBlank() }
            ?.let { raw -> runCatching { Uri.parse(raw) }.getOrNull() }
    }
}
