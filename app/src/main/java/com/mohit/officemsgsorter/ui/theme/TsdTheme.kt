package com.mohit.officemsgsorter.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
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

private val DefaultOpsColors = TsdOpsColors(
    navy = Color(0xFF0B3B33),
    navyDeep = Color(0xFF07231F),
    navyMid = Color(0xFF145246),
    steel = Color(0xFF0D9488),
    pinGold = Color(0xFFF59E0B),
    cyan = Color(0xFF2DD4BF),
    saffron = Color(0xFFFF6B00)
)

private val MidnightOps = TsdOpsColors(
    navy = Color(0xFF0A0A23),
    navyDeep = Color(0xFF14143D),
    navyMid = Color(0xFF1E1B4B),
    steel = Color(0xFF6366F1),
    pinGold = Color(0xFFFDE047),
    cyan = Color(0xFFA5B4FC),
    saffron = Color(0xFFF472B6)
)

private val OceanOps = TsdOpsColors(
    navy = Color(0xFF041C2C),
    navyDeep = Color(0xFF083344),
    navyMid = Color(0xFF0E4F6B),
    steel = Color(0xFF0EA5E9),
    pinGold = Color(0xFFFBBF24),
    cyan = Color(0xFF22D3EE),
    saffron = Color(0xFFFB923C)
)

private val SunsetOps = TsdOpsColors(
    navy = Color(0xFF240A14),
    navyDeep = Color(0xFF3B0D1C),
    navyMid = Color(0xFF5B1A2B),
    steel = Color(0xFFE11D48),
    pinGold = Color(0xFFFBBF24),
    cyan = Color(0xFFFDA4AF),
    saffron = Color(0xFFFB923C)
)

private val ForestOps = TsdOpsColors(
    navy = Color(0xFF061F14),
    navyDeep = Color(0xFF0B3B24),
    navyMid = Color(0xFF14532D),
    steel = Color(0xFF16A34A),
    pinGold = Color(0xFFFACC15),
    cyan = Color(0xFF86EFAC),
    saffron = Color(0xFFFB923C)
)

private val RoyalOps = TsdOpsColors(
    navy = Color(0xFF170B2E),
    navyDeep = Color(0xFF28114D),
    navyMid = Color(0xFF3B1D6E),
    steel = Color(0xFF7C3AED),
    pinGold = Color(0xFFFBBF24),
    cyan = Color(0xFFC4B5FD),
    saffron = Color(0xFFF472B6)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B3B33),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD5F2EA),
    onPrimaryContainer = Color(0xFF06251F),
    secondary = Color(0xFF0D9488),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = Color(0xFF083B35),
    background = Color(0xFFF2F7F6),
    onBackground = Color(0xFF0E1F1C),
    surface = Color.White,
    onSurface = Color(0xFF0E1F1C),
    surfaceVariant = Color(0xFFE2ECEA),
    onSurfaceVariant = Color(0xFF425954),
    outlineVariant = Color(0xFFC9DCD8)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF5EEAD4),
    onPrimary = Color(0xFF042620),
    primaryContainer = Color(0xFF114B42),
    onPrimaryContainer = Color(0xFFCCFBF1),
    secondary = Color(0xFF2DD4BF),
    onSecondary = Color(0xFF04221D),
    secondaryContainer = Color(0xFF0D3D36),
    onSecondaryContainer = Color(0xFF99F6E4),
    background = Color(0xFF071210),
    onBackground = Color(0xFFE2F2EE),
    surface = Color(0xFF0E1D1A),
    onSurface = Color(0xFFE2F2EE),
    surfaceVariant = Color(0xFF162C28),
    onSurfaceVariant = Color(0xFF98B9B2),
    outlineVariant = Color(0xFF223E38)
)

private val MidnightScheme = darkColorScheme(
    primary = Color(0xFF818CF8),
    onPrimary = Color(0xFF1E1B4B),
    primaryContainer = Color(0xFF312E81),
    onPrimaryContainer = Color(0xFFE0E7FF),
    inversePrimary = Color(0xFF3730A3),
    secondary = Color(0xFFC4B5FD),
    onSecondary = Color(0xFF2E1065),
    secondaryContainer = Color(0xFF4C1D95),
    onSecondaryContainer = Color(0xFFEDE9FE),
    tertiary = Color(0xFFF0ABFC),
    onTertiary = Color(0xFF4A044E),
    tertiaryContainer = Color(0xFF701A75),
    onTertiaryContainer = Color(0xFFFAE8FF),
    background = Color(0xFF0A0A1F),
    onBackground = Color(0xFFE2E2F5),
    surface = Color(0xFF10102A),
    onSurface = Color(0xFFE2E2F5),
    surfaceVariant = Color(0xFF26264A),
    onSurfaceVariant = Color(0xFFB9BBE0),
    outline = Color(0xFF8E90B8),
    outlineVariant = Color(0xFF43446A)
)

private val OceanScheme = darkColorScheme(
    primary = Color(0xFF38BDF8),
    onPrimary = Color(0xFF082F49),
    primaryContainer = Color(0xFF0C4A6E),
    onPrimaryContainer = Color(0xFFE0F2FE),
    inversePrimary = Color(0xFF0284C7),
    secondary = Color(0xFF7DD3FC),
    onSecondary = Color(0xFF0C4A6E),
    secondaryContainer = Color(0xFF075985),
    onSecondaryContainer = Color(0xFFE0F2FE),
    tertiary = Color(0xFF5EEAD4),
    onTertiary = Color(0xFF134E4A),
    tertiaryContainer = Color(0xFF115E59),
    onTertiaryContainer = Color(0xFFCCFBF1),
    background = Color(0xFF041C2C),
    onBackground = Color(0xFFDBEAF5),
    surface = Color(0xFF071E2F),
    onSurface = Color(0xFFDBEAF5),
    surfaceVariant = Color(0xFF12384D),
    onSurfaceVariant = Color(0xFFA8C7DA),
    outline = Color(0xFF7C9DB1),
    outlineVariant = Color(0xFF36586B)
)

private val SunsetScheme = darkColorScheme(
    primary = Color(0xFFFB923C),
    onPrimary = Color(0xFF431407),
    primaryContainer = Color(0xFF7C2D12),
    onPrimaryContainer = Color(0xFFFFEDD5),
    inversePrimary = Color(0xFFEA580C),
    secondary = Color(0xFFF472B6),
    onSecondary = Color(0xFF500724),
    secondaryContainer = Color(0xFF831843),
    onSecondaryContainer = Color(0xFFFCE7F3),
    tertiary = Color(0xFFFACC15),
    onTertiary = Color(0xFF422006),
    tertiaryContainer = Color(0xFF713F12),
    onTertiaryContainer = Color(0xFFFEF9C3),
    background = Color(0xFF1F0A10),
    onBackground = Color(0xFFF5DFE3),
    surface = Color(0xFF261015),
    onSurface = Color(0xFFF5DFE3),
    surfaceVariant = Color(0xFF44222B),
    onSurfaceVariant = Color(0xFFE2BCC5),
    outline = Color(0xFFB58A93),
    outlineVariant = Color(0xFF5C3A43)
)

private val ForestScheme = darkColorScheme(
    primary = Color(0xFF4ADE80),
    onPrimary = Color(0xFF052E16),
    primaryContainer = Color(0xFF14532D),
    onPrimaryContainer = Color(0xFFDCFCE7),
    inversePrimary = Color(0xFF16A34A),
    secondary = Color(0xFF86EFAC),
    onSecondary = Color(0xFF14532D),
    secondaryContainer = Color(0xFF166534),
    onSecondaryContainer = Color(0xFFDCFCE7),
    tertiary = Color(0xFFFDE047),
    onTertiary = Color(0xFF422006),
    tertiaryContainer = Color(0xFF713F12),
    onTertiaryContainer = Color(0xFFFEF9C3),
    background = Color(0xFF061A10),
    onBackground = Color(0xFFD9F2E0),
    surface = Color(0xFF0A2116),
    onSurface = Color(0xFFD9F2E0),
    surfaceVariant = Color(0xFF1B3D2B),
    onSurfaceVariant = Color(0xFFB0D6BE),
    outline = Color(0xFF7FA98F),
    outlineVariant = Color(0xFF3E5F4C)
)

private val RoyalScheme = darkColorScheme(
    primary = Color(0xFFA78BFA),
    onPrimary = Color(0xFF2E1065),
    primaryContainer = Color(0xFF4C1D95),
    onPrimaryContainer = Color(0xFFEDE9FE),
    inversePrimary = Color(0xFF7C3AED),
    secondary = Color(0xFFF0ABFC),
    onSecondary = Color(0xFF4A044E),
    secondaryContainer = Color(0xFF701A75),
    onSecondaryContainer = Color(0xFFFAE8FF),
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF422006),
    tertiaryContainer = Color(0xFF713F12),
    onTertiaryContainer = Color(0xFFFEF9C3),
    background = Color(0xFF160A2A),
    onBackground = Color(0xFFEBE0F7),
    surface = Color(0xFF1C0F33),
    onSurface = Color(0xFFEBE0F7),
    surfaceVariant = Color(0xFF352257),
    onSurfaceVariant = Color(0xFFD0BCEC),
    outline = Color(0xFF9F87BE),
    outlineVariant = Color(0xFF533D70)
)

val LocalTsdDarkTheme = compositionLocalOf { false }
val LocalTsdOpsColors = compositionLocalOf { DefaultOpsColors }

fun opsColorsFor(mode: ThemeMode): TsdOpsColors = when (mode) {
    ThemeMode.MIDNIGHT -> MidnightOps
    ThemeMode.OCEAN -> OceanOps
    ThemeMode.SUNSET -> SunsetOps
    ThemeMode.FOREST -> ForestOps
    ThemeMode.ROYAL -> RoyalOps
    else -> DefaultOpsColors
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
    else -> subType
}

@Composable
fun TsdDeskTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        else -> true
    }
    val colors: ColorScheme = when (themeMode) {
        ThemeMode.MIDNIGHT -> MidnightScheme
        ThemeMode.OCEAN -> OceanScheme
        ThemeMode.SUNSET -> SunsetScheme
        ThemeMode.FOREST -> ForestScheme
        ThemeMode.ROYAL -> RoyalScheme
        ThemeMode.DARK -> DarkColors
        ThemeMode.LIGHT -> LightColors
        ThemeMode.SYSTEM -> if (systemDark) DarkColors else LightColors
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
