package com.mohit.officemsgsorter.helpers;

/**
 * Colour palettes for TSD Desk Pro themes.  The app's ThemeMode enum stores the
 * ordinal/name of the active theme in tsd_desk_prefs; this bridge turns those
 * names into Material3 ColorScheme objects (via the public synthetic
 * constructor, so the helper dex does not need a compile-time Compose link)
 * and provides the accent colours used by the hand-written Compose screens.
 */
public final class ThemePaletteBridge {
    public static final String[] NAMES = {
        "SYSTEM", "LIGHT", "DARK", "MIDNIGHT", "OCEAN", "SUNSET", "FOREST", "ROYAL"
    };
    public static final String[] LABELS = {
        "Auto", "Light", "Dark", "Midnight", "Ocean", "Sunset", "Forest", "Royal"
    };

    private static final int OPS_NAVY = 0;
    private static final int OPS_NAVY_DEEP = 1;
    private static final int OPS_NAVY_MID = 2;
    private static final int OPS_STEEL = 3;
    private static final int OPS_PIN_GOLD = 4;
    private static final int VB_CYAN = 5;
    private static final int VB_SAFFRON = 6;

    private static volatile int sActive = 0;
    private static final Object[] sSchemeCache = new Object[8];

    private ThemePaletteBridge() {
    }

    public static int indexOf(String name) {
        if (name != null) {
            for (int i = 0; i < NAMES.length; i++) {
                if (NAMES[i].equals(name)) {
                    return i;
                }
            }
        }
        return 0;
    }

    public static void setActiveTheme(String name) {
        sActive = indexOf(name);
    }

    public static boolean isCustom(String name) {
        return indexOf(name) >= 3;
    }

    private static final int[][] ACCENTS = {
        // default / light / dark keep the original emerald-teal palette
        null, null, null,
        // MIDNIGHT
        {0xFF0A0A23, 0xFF14143D, 0xFF1E1B4B, 0xFF6366F1, 0xFFFDE047, 0xFFA5B4FC, 0xFFF472B6},
        // OCEAN
        {0xFF041C2C, 0xFF083344, 0xFF0E4F6B, 0xFF0EA5E9, 0xFFFBBF24, 0xFF22D3EE, 0xFFFB923C},
        // SUNSET
        {0xFF240A14, 0xFF3B0D1C, 0xFF5B1A2B, 0xFFE11D48, 0xFFFBBF24, 0xFFFDA4AF, 0xFFFB923C},
        // FOREST
        {0xFF061F14, 0xFF0B3B24, 0xFF14532D, 0xFF16A34A, 0xFFFACC15, 0xFF86EFAC, 0xFFFB923C},
        // ROYAL
        {0xFF170B2E, 0xFF28114D, 0xFF3B1D6E, 0xFF7C3AED, 0xFFFBBF24, 0xFFC4B5FD, 0xFFF472B6}
    };

    private static final int[] DEFAULT_OPS = {
        0xFF0B3B33, // OpsNavy
        0xFF07231F, // OpsNavyDeep
        0xFF145246, // OpsNavyMid
        0xFF0D9488, // OpsSteel
        0xFFF59E0B, // OpsPinGold
        0xFF2DD4BF, // VbCyan
        0xFFFF6B00  // VbSaffron
    };

    /** Returns a packed Compose Color long for the selected accent slot. */
    public static long getOpsColor(int which) {
        int idx = sActive;
        int argb;
        if (idx >= 3 && idx < ACCENTS.length && which >= 0 && which <= VB_SAFFRON) {
            argb = ACCENTS[idx][which];
        } else {
            if (which < 0 || which >= DEFAULT_OPS.length) {
                which = 0;
            }
            argb = DEFAULT_OPS[which];
        }
        return pack(argb);
    }

    /** Status bar base colour for a theme name (ARGB int). */
    public static int getStatusBarColor(String name) {
        int idx = indexOf(name);
        if (idx >= 3 && idx < ACCENTS.length) {
            return ACCENTS[idx][OPS_NAVY_DEEP];
        }
        return 0xFF07231F;
    }

    /**
     * Returns an ARGB accent colour for a theme name using the same slots as
     * {@link #getOpsColor(int)}.  Used by non-Compose helper views (notification
     * bell + popup) so they follow the active theme just like the Compose UI.
     */
    public static int getThemeColor(String name, int which) {
        int idx = indexOf(name);
        if (idx >= 3 && idx < ACCENTS.length && which >= 0 && which <= VB_SAFFRON) {
            return ACCENTS[idx][which];
        }
        if (which < 0 || which >= DEFAULT_OPS.length) {
            which = 0;
        }
        return DEFAULT_OPS[which];
    }

    // Order matches ColorScheme.copy-C-Xl9yA (36 colour slots).
    // 0 primary, 1 onPrimary, 2 primaryContainer, 3 onPrimaryContainer,
    // 4 inversePrimary, 5 secondary, 6 onSecondary, 7 secondaryContainer,
    // 8 onSecondaryContainer, 9 tertiary, 10 onTertiary, 11 tertiaryContainer,
    // 12 onTertiaryContainer, 13 background, 14 onBackground, 15 surface,
    // 16 onSurface, 17 surfaceVariant, 18 onSurfaceVariant, 19 surfaceTint,
    // 20 inverseSurface, 21 inverseOnSurface, 22 error, 23 onError,
    // 24 errorContainer, 25 onErrorContainer, 26 outline, 27 outlineVariant,
    // 28 scrim, 29 surfaceBright, 30 surfaceDim, 31 surfaceContainer,
    // 32 surfaceContainerHigh, 33 surfaceContainerHighest,
    // 34 surfaceContainerLow, 35 surfaceContainerLowest.
    private static final int[] MIDNIGHT_SCHEME = {
        0xFF818CF8, 0xFF1E1B4B, 0xFF312E81, 0xFFE0E7FF, 0xFF3730A3,
        0xFFC4B5FD, 0xFF2E1065, 0xFF4C1D95, 0xFFEDE9FE, 0xFFF0ABFC,
        0xFF4A044E, 0xFF701A75, 0xFFFAE8FF, 0xFF0A0A1F, 0xFFE2E2F5,
        0xFF10102A, 0xFFE2E2F5, 0xFF26264A, 0xFFB9BBE0, 0xFF818CF8,
        0xFFE2E2F5, 0xFF1A1A35, 0xFFFFB4AB, 0xFF690005, 0xFF93000A,
        0xFFFFDAD6, 0xFF8E90B8, 0xFF43446A, 0xFF000000, 0xFF33335A,
        0xFF0A0A1F, 0xFF18183A, 0xFF222247, 0xFF2C2C55, 0xFF121230,
        0xFF070714
    };

    private static final int[] OCEAN_SCHEME = {
        0xFF38BDF8, 0xFF082F49, 0xFF0C4A6E, 0xFFE0F2FE, 0xFF0284C7,
        0xFF7DD3FC, 0xFF0C4A6E, 0xFF075985, 0xFFE0F2FE, 0xFF5EEAD4,
        0xFF134E4A, 0xFF115E59, 0xFFCCFBF1, 0xFF041C2C, 0xFFDBEAF5,
        0xFF071E2F, 0xFFDBEAF5, 0xFF12384D, 0xFFA8C7DA, 0xFF38BDF8,
        0xFFDBEAF5, 0xFF0A2A3D, 0xFFFFB4AB, 0xFF690005, 0xFF93000A,
        0xFFFFDAD6, 0xFF7C9DB1, 0xFF36586B, 0xFF000000, 0xFF1A4C66,
        0xFF041C2C, 0xFF0B2D41, 0xFF12364B, 0xFF1A4259, 0xFF082436,
        0xFF031520
    };

    private static final int[] SUNSET_SCHEME = {
        0xFFFB923C, 0xFF431407, 0xFF7C2D12, 0xFFFFEDD5, 0xFFEA580C,
        0xFFF472B6, 0xFF500724, 0xFF831843, 0xFFFCE7F3, 0xFFFACC15,
        0xFF422006, 0xFF713F12, 0xFFFEF9C3, 0xFF1F0A10, 0xFFF5DFE3,
        0xFF261015, 0xFFF5DFE3, 0xFF44222B, 0xFFE2BCC5, 0xFFFB923C,
        0xFFF5DFE3, 0xFF3A1D25, 0xFFFFB4AB, 0xFF690005, 0xFF93000A,
        0xFFFFDAD6, 0xFFB58A93, 0xFF5C3A43, 0xFF000000, 0xFF522832,
        0xFF1F0A10, 0xFF30161D, 0xFF3A1C24, 0xFF46252E, 0xFF281117,
        0xFF16060B
    };

    private static final int[] FOREST_SCHEME = {
        0xFF4ADE80, 0xFF052E16, 0xFF14532D, 0xFFDCFCE7, 0xFF16A34A,
        0xFF86EFAC, 0xFF14532D, 0xFF166534, 0xFFDCFCE7, 0xFFFDE047,
        0xFF422006, 0xFF713F12, 0xFFFEF9C3, 0xFF061A10, 0xFFD9F2E0,
        0xFF0A2116, 0xFFD9F2E0, 0xFF1B3D2B, 0xFFB0D6BE, 0xFF4ADE80,
        0xFFD9F2E0, 0xFF163524, 0xFFFFB4AB, 0xFF690005, 0xFF93000A,
        0xFFFFDAD6, 0xFF7FA98F, 0xFF3E5F4C, 0xFF000000, 0xFF24543A,
        0xFF061A10, 0xFF0F2D1E, 0xFF163827, 0xFF1E4431, 0xFF0B2518,
        0xFF04120B
    };

    private static final int[] ROYAL_SCHEME = {
        0xFFA78BFA, 0xFF2E1065, 0xFF4C1D95, 0xFFEDE9FE, 0xFF7C3AED,
        0xFFF0ABFC, 0xFF4A044E, 0xFF701A75, 0xFFFAE8FF, 0xFFFBBF24,
        0xFF422006, 0xFF713F12, 0xFFFEF9C3, 0xFF160A2A, 0xFFEBE0F7,
        0xFF1C0F33, 0xFFEBE0F7, 0xFF352257, 0xFFD0BCEC, 0xFFA78BFA,
        0xFFEBE0F7, 0xFF2D1B4E, 0xFFFFB4AB, 0xFF690005, 0xFF93000A,
        0xFFFFDAD6, 0xFF9F87BE, 0xFF533D70, 0xFF000000, 0xFF44306A,
        0xFF160A2A, 0xFF251543, 0xFF2E1B50, 0xFF38225E, 0xFF200F3A,
        0xFF10061F
    };

    private static int[] schemeFor(int idx) {
        switch (idx) {
            case 3: return MIDNIGHT_SCHEME;
            case 4: return OCEAN_SCHEME;
            case 5: return SUNSET_SCHEME;
            case 6: return FOREST_SCHEME;
            case 7: return ROYAL_SCHEME;
            default: return null;
        }
    }

    /**
     * Sets the active accent palette and returns the custom ColorScheme for
     * that mode (or null for SYSTEM / LIGHT / DARK, which keep the original
     * Material light/dark schemes).
     */
    public static Object applyTheme(String name) {
        int idx = indexOf(name);
        sActive = idx;
        if (idx < 3 || schemeFor(idx) == null) {
            return null;
        }
        return getColorScheme(name);
    }

    public static Object getColorScheme(String name) {
        int idx = indexOf(name);
        int[] palette = schemeFor(idx);
        if (palette == null) {
            return null;
        }
        synchronized (sSchemeCache) {
            Object cached = sSchemeCache[idx];
            if (cached != null) {
                return cached;
            }
            Object built = buildScheme(name, palette);
            if (built != null) {
                sSchemeCache[idx] = built;
            }
            return built;
        }
    }

    private static Object buildScheme(String name, int[] palette) {
        try {
            Class<?> schemeClass = Class.forName("androidx.compose.material3.ColorScheme");
            Class<?> markerClass = Class.forName("kotlin.jvm.internal.DefaultConstructorMarker");
            Class<?>[] types = new Class<?>[37];
            for (int i = 0; i < 36; i++) {
                types[i] = long.class;
            }
            types[36] = markerClass;
            java.lang.reflect.Constructor<?> ctor = schemeClass.getConstructor(types);
            Object[] args = new Object[37];
            for (int i = 0; i < 36; i++) {
                args[i] = Long.valueOf(pack(palette[i]));
            }
            args[36] = null;
            return ctor.newInstance(args);
        } catch (Throwable t) {
            android.util.Log.w("TSDDeskPro", "Theme palette creation failed: " + name, t);
            return null;
        }
    }

    private static long pack(int argb) {
        return (((long) argb) & 0xFFFFFFFFL) << 32;
    }
}
