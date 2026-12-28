package com.mohit.officemsgsorter

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import com.mohit.officemsgsorter.capture.DeskAlertNotifier
import com.mohit.officemsgsorter.helpers.AutoBackupManager
import com.mohit.officemsgsorter.helpers.NotificationCenter
import com.mohit.officemsgsorter.storage.AppDatabase
import com.mohit.officemsgsorter.storage.AppPrefs
import com.mohit.officemsgsorter.storage.ThemeMode
import com.mohit.officemsgsorter.ui.TsdDeskScreen
import com.mohit.officemsgsorter.ui.theme.TsdDeskTheme

sealed interface IncomingChatPayload {
    data class SharedText(val text: String) : IncomingChatPayload
    data class SharedImage(val uri: Uri) : IncomingChatPayload
    data class SharedPdf(val uri: Uri) : IncomingChatPayload
}

class MainActivity : ComponentActivity() {
    private var pendingImport by mutableStateOf<IncomingChatPayload?>(null)
    private var pendingOpenBucket by mutableStateOf<String?>(null)
    private var themeMode by mutableStateOf(ThemeMode.SYSTEM)
    private var fontScale by mutableStateOf(1.0f)

    private val requestNotifPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* Result handled automatically via hasPostPermission checks */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        AppPrefs.syncClassifierKeyword(this)
        themeMode = AppPrefs.getThemeMode(this)
        fontScale = AppPrefs.getFontScale(this)
        NotificationCenter.refresh(this)
        com.mohit.officemsgsorter.helpers.CaptureStatusNotifier.hide(this)
        AutoBackupManager.maybeSchedule(this)
        requestNotificationPermissionIfNeeded()
        handleIncomingIntent(intent)

        val dao = AppDatabase.get(this).messageDao()

        setContent {
            TsdDeskTheme(themeMode = themeMode, fontScale = fontScale) {
                TsdDeskScreen(
                    dao = dao,
                    themeMode = themeMode,
                    onThemeModeChange = { next ->
                        AppPrefs.setThemeMode(this, next)
                        themeMode = next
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

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return
        intent.getStringExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET)?.takeIf { it.isNotBlank() }?.let {
            pendingOpenBucket = it
            intent.removeExtra(DeskAlertNotifier.EXTRA_OPEN_BUCKET)
        }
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
        }
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                this,
                "android.permission.POST_NOTIFICATIONS"
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                requestNotifPermission.launch("android.permission.POST_NOTIFICATIONS")
            }
        }
    }

    private fun extractStreamUri(intent: Intent): Uri? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(Intent.EXTRA_STREAM)
        }
    }
}
