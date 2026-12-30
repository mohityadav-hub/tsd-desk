package com.mohit.officemsgsorter.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.SyncAlt
import androidx.compose.material.icons.rounded.Train
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.mohit.officemsgsorter.rules.MainBucket
import com.mohit.officemsgsorter.rules.SubTypes
import com.mohit.officemsgsorter.storage.ThemeMode

data class TsdOpsColors(
    val navy: Color,
    val navyDeep: Color,
    val navyMid: Color,
    val steel: Color,
    val pinGold: Color,
    val cyan: Color,
    val saffron: Color
)

data class BucketVisualStyle(
    val accent: Color,
    val badgeBg: Color,
    val badgeFg: Color,
    val icon: ImageVector
)

/** Emerald Express: signature emerald-teal livery matching the TSD Desk logo. */
private val EmeraldExpressOps = TsdOpsColors(
    navy = Color(0xFF0B3B33),
    navyDeep = Color(0xFF06231F),
    navyMid = Color(0xFF12564A),
    steel = Color(0xFF10B981),
    pinGold = Color(0xFFFBBF24),
    cyan = Color(0xFF34D399),
    saffron = Color(0xFFFB923C)
)

/** Midnight Blaze: deep indigo night with electric cyan & blazing orange signals. */
private val MidnightBlazeOps = TsdOpsColors(
    navy = Color(0xFF141433),
    navyDeep = Color(0xFF090920),
    navyMid = Color(0xFF252563),
    steel = Color(0xFF6366F1),
    pinGold = Color(0xFFF97316),
    cyan = Color(0xFF22D3EE),
    saffron = Color(0xFFF43F5E)
)

/** Royal Saffron: warm ivory daylight with saffron-maroon & signal green. */
private val RoyalSaffronOps = TsdOpsColors(
    navy = Color(0xFF7C2D12),
    navyDeep = Color(0xFF4A1508),
    navyMid = Color(0xFFB45309),
    steel = Color(0xFFD97706),
    pinGold = Color(0xFFFDE047),
    cyan = Color(0xFFFDBA74),
    saffron = Color(0xFF059669)
)

private val EmeraldExpressScheme = darkColorScheme(
    primary = Color(0xFF34D399),
    onPrimary = Color(0xFF04241C),
    primaryContainer = Color(0xFF0E5E4A),
    onPrimaryContainer = Color(0xFFCCFBF1),
    inversePrimary = Color(0xFF10B981),
    secondary = Color(0xFFFBBF24),
    onSecondary = Color(0xFF2E1E02),
    secondaryContainer = Color(0xFF4D3606),
    onSecondaryContainer = Color(0xFFFEF3C7),
    tertiary = Color(0xFF2DD4BF),
    onTertiary = Color(0xFF043530),
    tertiaryContainer = Color(0xFF115E59),
    onTertiaryContainer = Color(0xFFCCFBF1),
    background = Color(0xFF061411),
    onBackground = Color(0xFFE2F5EE),
    surface = Color(0xFF0D211C),
    onSurface = Color(0xFFE2F5EE),
    surfaceVariant = Color(0xFF15322B),
    onSurfaceVariant = Color(0xFF9DC6B9),
    outline = Color(0xFF6FA698),
    outlineVariant = Color(0xFF244D43)
)

private val MidnightBlazeScheme = darkColorScheme(
    primary = Color(0xFF22D3EE),
    onPrimary = Color(0xFF062330),
    primaryContainer = Color(0xFF0E4C68),
    onPrimaryContainer = Color(0xFFCFFAFE),
    inversePrimary = Color(0xFF0891B2),
    secondary = Color(0xFFFB923C),
    onSecondary = Color(0xFF341405),
    secondaryContainer = Color(0xFF5A2709),
    onSecondaryContainer = Color(0xFFFFEDD5),
    tertiary = Color(0xFFA78BFA),
    onTertiary = Color(0xFF22154A),
    tertiaryContainer = Color(0xFF3B2A7A),
    onTertiaryContainer = Color(0xFFEDE9FE),
    background = Color(0xFF0A0A1F),
    onBackground = Color(0xFFE8E8FA),
    surface = Color(0xFF12122E),
    onSurface = Color(0xFFE8E8FA),
    surfaceVariant = Color(0xFF22224A),
    onSurfaceVariant = Color(0xFFB3B3DA),
    outline = Color(0xFF8484B8),
    outlineVariant = Color(0xFF3A3A6B)
)

private val RoyalSaffronScheme = lightColorScheme(
    primary = Color(0xFF9A3412),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFED7AA),
    onPrimaryContainer = Color(0xFF5C1A06),
    inversePrimary = Color(0xFFFDBA74),
    secondary = Color(0xFF047857),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFA7F3D0),
    onSecondaryContainer = Color(0xFF053E2B),
    tertiary = Color(0xFFB45309),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFEF08A),
    onTertiaryContainer = Color(0xFF713F12),
    background = Color(0xFFFFFBEB),
    onBackground = Color(0xFF2B1A0E),
    surface = Color(0xFFFFFDF5),
    onSurface = Color(0xFF2B1A0E),
    surfaceVariant = Color(0xFFF8E7CC),
    onSurfaceVariant = Color(0xFF6E4A32),
    outline = Color(0xFFC49A75),
    outlineVariant = Color(0xFFEBD5B8)
)

val LocalTsdDarkTheme = compositionLocalOf { false }
val LocalTsdOpsColors = compositionLocalOf { EmeraldExpressOps }

fun opsColorsFor(mode: ThemeMode): TsdOpsColors = when (mode) {
    ThemeMode.EMERALD_EXPRESS -> EmeraldExpressOps
    ThemeMode.MIDNIGHT_BLAZE -> MidnightBlazeOps
    ThemeMode.ROYAL_SAFRON -> RoyalSaffronOps
}

@Composable
fun bucketStyle(
    bucket: MainBucket,
    subType: String = "",
    darkTheme: Boolean = LocalTsdDarkTheme.current
): BucketVisualStyle = when (bucket) {
    MainBucket.DETENTION -> {
        if (subType == SubTypes.LATE_START) {
            BucketVisualStyle(
                accent = Color(0xFFF59E0B),
                badgeBg = Color(if (darkTheme) 0xFF3D2A06 else 0xFFFEF3C7),
                badgeFg = Color(if (darkTheme) 0xFFFDE08D else 0xFF92400E),
                icon = Icons.Rounded.Warning
            )
        } else {
            BucketVisualStyle(
                accent = Color(0xFFEF4444),
                badgeBg = Color(if (darkTheme) 0xFF3F1218 else 0xFFFEE2E2),
                badgeFg = Color(if (darkTheme) 0xFFFDA4AF else 0xFF991B1B),
                icon = Icons.Rounded.Warning
            )
        }
    }
    MainBucket.MOVEMENT -> BucketVisualStyle(
        accent = Color(0xFF0EA5E9),
        badgeBg = Color(if (darkTheme) 0xFF0C2D44 else 0xFFE0F2FE),
        badgeFg = Color(if (darkTheme) 0xFF7DD3FC else 0xFF075985),
        icon = Icons.Rounded.SwapHoriz
    )
    MainBucket.ARR_DEP -> BucketVisualStyle(
        accent = Color(0xFF10B981),
        badgeBg = Color(if (darkTheme) 0xFF0A3224 else 0xFFD1FAE5),
        badgeFg = Color(if (darkTheme) 0xFF6EE7B7 else 0xFF065F46),
        icon = Icons.Rounded.Train
    )
    MainBucket.SHUNTING -> BucketVisualStyle(
        accent = Color(0xFF0D9488),
        badgeBg = Color(if (darkTheme) 0xFF0B3532 else 0xFFCCFBF1),
        badgeFg = Color(if (darkTheme) 0xFF5EEAD4 else 0xFF115E59),
        icon = Icons.Rounded.SyncAlt
    )
    MainBucket.POSITION -> BucketVisualStyle(
        accent = Color(0xFF6366F1),
        badgeBg = Color(if (darkTheme) 0xFF1E1B4A else 0xFFE0E7FF),
        badgeFg = Color(if (darkTheme) 0xFFA5B4FC else 0xFF3730A3),
        icon = Icons.Rounded.Schedule
    )
    MainBucket.TT_WRP -> BucketVisualStyle(
        accent = Color(0xFF8B5CF6),
        badgeBg = Color(if (darkTheme) 0xFF2B184E else 0xFFEDE9FE),
        badgeFg = Color(if (darkTheme) 0xFFC4B5FD else 0xFF5B21B6),
        icon = Icons.Rounded.Settings
    )
    MainBucket.MSG_NO_FROM_TO -> BucketVisualStyle(
        accent = Color(0xFFD97706),
        badgeBg = Color(if (darkTheme) 0xFF3B280A else 0xFFFEF3C7),
        badgeFg = Color(if (darkTheme) 0xFFFCD34D else 0xFF92400E),
        icon = Icons.Rounded.Description
    )
    MainBucket.OHE_LINES -> BucketVisualStyle(
        accent = Color(0xFFEAB308),
        badgeBg = Color(if (darkTheme) 0xFF3B3006 else 0xFFFEF9C3),
        badgeFg = Color(if (darkTheme) 0xFFFDE047 else 0xFF854D0E),
        icon = Icons.Rounded.Bolt
    )
}

fun formatSubTypeLabel(subType: String): String = when (subType) {
    SubTypes.PUT_BACK -> "Put Back"
    SubTypes.CRO_MRO -> "CRO / MRO"
    SubTypes.DEPARTURE_TURNOUT -> "Dep / Turnout"
    SubTypes.TT_WRP -> "TT / WRP"
    SubTypes.JOINT_NOTE -> "Joint Note"
    SubTypes.INTER_DIV_ZONE -> "Inter-Div / Zone"
    SubTypes.LATE_START -> "Late Start"
    SubTypes.DAILY_POSITION -> "Daily Position"
    SubTypes.SCRATCH_RAKE -> "Scratch Rake"
    SubTypes.SHUNTING_PLACEMENT -> "Placement / Line"
    SubTypes.MSG_GENERAL -> "Official Msg"
    SubTypes.RAKE_INTERCHANGE -> "Interchange"
    SubTypes.ARRIVAL -> "Arrival"
    SubTypes.CUSTOM_RULE -> "Custom Rule"
    SubTypes.STONE_PELTING -> "Stone Pelting"
    SubTypes.DETENTION_CASE -> "Detention"
    SubTypes.SHUNTING_PROGRAM -> "Shunting Prog"
    SubTypes.POH_RAKE -> "POH Rake"
    SubTypes.TRUCK_MOVEMENT -> "Road Truck"
    SubTypes.TRIAL_RUN -> "Trial Run"
    SubTypes.OHE_CHARGE -> "OHE Charge"
    SubTypes.OHE_DISCHARGE -> "OHE Discharge"
    SubTypes.H2_FILLING -> "H2 / Filling"
    SubTypes.LEARNED_RULE -> "Learned"
    else -> subType
}

@Composable
fun TsdDeskTheme(
    themeMode: ThemeMode = ThemeMode.EMERALD_EXPRESS,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val dark = themeMode != ThemeMode.ROYAL_SAFRON
    val colors: ColorScheme = when (themeMode) {
        ThemeMode.EMERALD_EXPRESS -> EmeraldExpressScheme
        ThemeMode.MIDNIGHT_BLAZE -> MidnightBlazeScheme
        ThemeMode.ROYAL_SAFRON -> RoyalSaffronScheme
    }
    val ops = opsColorsFor(themeMode)
    val baseDensity = LocalDensity.current
    val scaledDensity = Density(
        density = baseDensity.density,
        fontScale = baseDensity.fontScale * fontScale
    )

    CompositionLocalProvider(
        LocalDensity provides scaledDensity,
        LocalTsdDarkTheme provides dark,
        LocalTsdOpsColors provides ops
    ) {
        MaterialTheme(
            colorScheme = colors,
            content = content
        )
    }
}
