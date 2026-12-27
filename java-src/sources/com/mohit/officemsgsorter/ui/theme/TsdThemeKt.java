package com.mohit.officemsgsorter.ui.theme;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DescriptionKt;
import androidx.compose.material.icons.rounded.ScheduleKt;
import androidx.compose.material.icons.rounded.SettingsKt;
import androidx.compose.material.icons.rounded.SwapHorizKt;
import androidx.compose.material.icons.rounded.SyncAltKt;
import androidx.compose.material.icons.rounded.TrainKt;
import androidx.compose.material.icons.rounded.WarningKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.rules.SubTypes;
import com.mohit.officemsgsorter.storage.ThemeMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdTheme.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010 \u001a\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e\u001a*\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\u0011\u0010&\u001a\r\u0012\u0004\u0012\u00020#0'¢\u0006\u0002\b(H\u0007¢\u0006\u0002\u0010)\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0013\u0010\u000b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0013\u0010\r\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0013\u0010\u000f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"OpsNavyDeep", "Landroidx/compose/ui/graphics/Color;", "getOpsNavyDeep", "()J", "J", "OpsNavy", "getOpsNavy", "OpsNavyMid", "getOpsNavyMid", "OpsSteel", "getOpsSteel", "OpsPinGold", "getOpsPinGold", "VbSaffron", "getVbSaffron", "VbCyan", "getVbCyan", "LightColors", "Landroidx/compose/material3/ColorScheme;", "DarkColors", "LocalTsdDarkTheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalTsdDarkTheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "bucketStyle", "Lcom/mohit/officemsgsorter/ui/theme/BucketVisualStyle;", "bucket", "Lcom/mohit/officemsgsorter/rules/MainBucket;", "subType", "", "darkTheme", "(Lcom/mohit/officemsgsorter/rules/MainBucket;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)Lcom/mohit/officemsgsorter/ui/theme/BucketVisualStyle;", "formatSubTypeLabel", "TsdDeskTheme", "", "themeMode", "Lcom/mohit/officemsgsorter/storage/ThemeMode;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/mohit/officemsgsorter/storage/ThemeMode;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class TsdThemeKt {
    private static final long OpsNavyDeep = ColorKt.Color(4278852915L);
    private static final long OpsNavy = ColorKt.Color(4279183682L);
    private static final long OpsNavyMid = ColorKt.Color(4279712606L);
    private static final long OpsSteel = ColorKt.Color(4278355143L);
    private static final long OpsPinGold = ColorKt.Color(4294286859L);
    private static final long VbSaffron = ColorKt.Color(4294929152L);
    private static final long VbCyan = ColorKt.Color(4281908728L);
    private static final ColorScheme LightColors = ColorSchemeKt.m1617lightColorSchemeCXl9yA$default(OpsNavy, Color.INSTANCE.m3879getWhite0d7_KjU(), ColorKt.Color(4292339445L), ColorKt.Color(4278787378L), 0, OpsSteel, Color.INSTANCE.m3879getWhite0d7_KjU(), ColorKt.Color(4292932350L), ColorKt.Color(4278598492L), 0, 0, 0, 0, ColorKt.Color(4294047225L), ColorKt.Color(4279179050L), ColorKt.Color(4294967295L), ColorKt.Color(4279179050L), ColorKt.Color(4293324277L), ColorKt.Color(4282865001L), 0, 0, 0, 0, 0, 0, 0, 0, ColorKt.Color(4292206570L), 0, 0, 0, 0, 0, 0, 0, 0, -134734320, 15, null);
    private static final ColorScheme DarkColors = ColorSchemeKt.m1613darkColorSchemeCXl9yA$default(ColorKt.Color(4284524026L), ColorKt.Color(4278656566L), ColorKt.Color(4279578959L), ColorKt.Color(4292602622L), 0, ColorKt.Color(4281908728L), ColorKt.Color(4278527030L), ColorKt.Color(4279251530L), ColorKt.Color(4290438909L), 0, 0, 0, 0, ColorKt.Color(4278849818L), ColorKt.Color(4293455863L), ColorKt.Color(4279376937L), ColorKt.Color(4293455863L), ColorKt.Color(4279969848L), ColorKt.Color(4287931320L), 0, 0, 0, 0, 0, 0, 0, 0, ColorKt.Color(4280496967L), 0, 0, 0, 0, 0, 0, 0, 0, -134734320, 15, null);
    private static final ProvidableCompositionLocal<Boolean> LocalTsdDarkTheme = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.mohit.officemsgsorter.ui.theme.TsdThemeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean LocalTsdDarkTheme$lambda$0;
            LocalTsdDarkTheme$lambda$0 = TsdThemeKt.LocalTsdDarkTheme$lambda$0();
            return Boolean.valueOf(LocalTsdDarkTheme$lambda$0);
        }
    }, 1, null);

    /* compiled from: TsdTheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MainBucket.values().length];
            try {
                iArr[MainBucket.DETENTION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MainBucket.MOVEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MainBucket.ARR_DEP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MainBucket.SHUNTING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MainBucket.POSITION.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[MainBucket.TT_WRP.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[MainBucket.MSG_NO_FROM_TO.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TsdDeskTheme$lambda$1(ThemeMode themeMode, Function2 function2, int i, int i2, Composer composer, int i3) {
        TsdDeskTheme(themeMode, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long getOpsNavyDeep() {
        return OpsNavyDeep;
    }

    public static final long getOpsNavy() {
        return OpsNavy;
    }

    public static final long getOpsNavyMid() {
        return OpsNavyMid;
    }

    public static final long getOpsSteel() {
        return OpsSteel;
    }

    public static final long getOpsPinGold() {
        return OpsPinGold;
    }

    public static final long getVbSaffron() {
        return VbSaffron;
    }

    public static final long getVbCyan() {
        return VbCyan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalTsdDarkTheme$lambda$0() {
        return false;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalTsdDarkTheme() {
        return LocalTsdDarkTheme;
    }

    public static final BucketVisualStyle bucketStyle(MainBucket bucket, String subType, boolean darkTheme, Composer $composer, int $changed, int i) {
        boolean darkTheme2;
        BucketVisualStyle bucketVisualStyle;
        Intrinsics.checkNotNullParameter(bucket, "bucket");
        $composer.startReplaceGroup(1486447919);
        ComposerKt.sourceInformation($composer, "C(bucketStyle)P(!1,2)80@2844L7:TsdTheme.kt#hojukp");
        String subType2 = (i & 2) != 0 ? "" : subType;
        if ((i & 4) != 0) {
            ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalTsdDarkTheme;
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object consume = $composer.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer);
            darkTheme2 = ((Boolean) consume).booleanValue();
        } else {
            darkTheme2 = darkTheme;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1486447919, $changed, -1, "com.mohit.officemsgsorter.ui.theme.bucketStyle (TsdTheme.kt:81)");
        }
        boolean dark = darkTheme2;
        switch (WhenMappings.$EnumSwitchMapping$0[bucket.ordinal()]) {
            case 1:
                boolean isLate = Intrinsics.areEqual(subType2, SubTypes.LATE_START);
                if (!isLate) {
                    bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4293870660L), ColorKt.Color(dark ? 4282192920L : 4294894306L), ColorKt.Color(dark ? 4294747557L : 4288224027L), WarningKt.getWarning(Icons.Rounded.INSTANCE), null);
                    break;
                } else {
                    bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4294286859L), ColorKt.Color(dark ? 4281869574L : 4294898631L), ColorKt.Color(dark ? 4294759245L : 4287774734L), WarningKt.getWarning(Icons.Rounded.INSTANCE), null);
                    break;
                }
            case 2:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4279150057L), ColorKt.Color(dark ? 4279053636L : 4292932350L), ColorKt.Color(dark ? 4286436348L : 4278671749L), SwapHorizKt.getSwapHoriz(Icons.Rounded.INSTANCE), null);
                break;
            case 3:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4279286145L), ColorKt.Color(dark ? 4278989348L : 4291951333L), ColorKt.Color(dark ? 4285458359L : 4278607686L), TrainKt.getTrain(Icons.Rounded.INSTANCE), null);
                break;
            case 4:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4279080072L), ColorKt.Color(dark ? 4279121202L : 4291623921L), ColorKt.Color(dark ? 4284410580L : 4279328345L), SyncAltKt.getSyncAlt(Icons.Rounded.INSTANCE), null);
                break;
            case 5:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4284704497L), ColorKt.Color(dark ? 4280360522L : 4292929535L), ColorKt.Color(dark ? 4289049852L : 4281807011L), ScheduleKt.getSchedule(Icons.Rounded.INSTANCE), null);
                break;
            case 6:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4287323382L), ColorKt.Color(dark ? 4280949838L : 4293782014L), ColorKt.Color(dark ? 4291081725L : 4284162486L), SettingsKt.getSettings(Icons.Rounded.INSTANCE), null);
                break;
            case 7:
                bucketVisualStyle = new BucketVisualStyle(ColorKt.Color(4292441862L), ColorKt.Color(dark ? 4281869066L : 4294962645L), ColorKt.Color(dark ? 4294818420L : 4288295954L), DescriptionKt.getDescription(Icons.Rounded.INSTANCE), null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return bucketVisualStyle;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final String formatSubTypeLabel(String subType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        switch (subType.hashCode()) {
            case -1744260232:
                if (subType.equals(SubTypes.PUT_BACK)) {
                    return "Put Back";
                }
                break;
            case -1604923015:
                if (subType.equals(SubTypes.CRO_MRO)) {
                    return SubTypes.CRO_MRO;
                }
                break;
            case -1538598993:
                if (subType.equals(SubTypes.DEPARTURE_TURNOUT)) {
                    return "Dep / Turnout";
                }
                break;
            case -1431344188:
                if (subType.equals(SubTypes.TT_WRP)) {
                    return SubTypes.TT_WRP;
                }
                break;
            case -1393329688:
                if (subType.equals(SubTypes.JOINT_NOTE)) {
                    return "Joint Note";
                }
                break;
            case -1137249987:
                if (subType.equals(SubTypes.INTER_DIV_ZONE)) {
                    return "Inter-Div / Zone";
                }
                break;
            case -1099803064:
                if (subType.equals(SubTypes.LATE_START)) {
                    return "Late Start";
                }
                break;
            case -989189264:
                if (subType.equals(SubTypes.DAILY_POSITION)) {
                    return "Daily Position";
                }
                break;
            case -968610481:
                if (subType.equals(SubTypes.SCRATCH_RAKE)) {
                    return "Scratch Rake";
                }
                break;
            case -714544384:
                if (subType.equals(SubTypes.SHUNTING_PLACEMENT)) {
                    return "Placement / Line";
                }
                break;
            case -489719795:
                if (subType.equals(SubTypes.MSG_GENERAL)) {
                    return "Official Msg";
                }
                break;
            case -236587156:
                if (subType.equals(SubTypes.RAKE_INTERCHANGE)) {
                    return "Interchange";
                }
                break;
            case -16224295:
                if (subType.equals(SubTypes.ARRIVAL)) {
                    return "Arrival";
                }
                break;
            case 404932362:
                if (subType.equals(SubTypes.CUSTOM_RULE)) {
                    return "Custom Rule";
                }
                break;
            case 811053962:
                if (subType.equals(SubTypes.STONE_PELTING)) {
                    return "Stone Pelting";
                }
                break;
            case 932895984:
                if (subType.equals(SubTypes.DETENTION_CASE)) {
                    return "Detention";
                }
                break;
            case 1000494430:
                if (subType.equals(SubTypes.SHUNTING_PROGRAM)) {
                    return "Shunting Prog";
                }
                break;
            case 1177579360:
                if (subType.equals(SubTypes.POH_RAKE)) {
                    return "POH Rake";
                }
                break;
            case 1348756200:
                if (subType.equals(SubTypes.TRUCK_MOVEMENT)) {
                    return "Road Truck";
                }
                break;
            case 1969583681:
                if (subType.equals(SubTypes.TRIAL_RUN)) {
                    return "Trial Run";
                }
                break;
        }
        return subType;
    }

    public static final void TsdDeskTheme(final ThemeMode themeMode, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(590433883);
        ComposerKt.sourceInformation($composer2, "C(TsdDeskTheme)P(1)176@6798L104,176@6740L162:TsdTheme.kt#hojukp");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(themeMode) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                themeMode = ThemeMode.SYSTEM;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(590433883, $dirty, -1, "com.mohit.officemsgsorter.ui.theme.TsdDeskTheme (TsdTheme.kt:169)");
            }
            $composer2.startReplaceGroup(479818348);
            ComposerKt.sourceInformation($composer2, "171@6589L21");
            boolean z = false;
            if (themeMode == ThemeMode.SYSTEM) {
                z = DarkThemeKt.isSystemInDarkTheme($composer2, 0);
            } else if (themeMode != ThemeMode.LIGHT) {
                if (themeMode != ThemeMode.DARK) {
                    throw new NoWhenBranchMatchedException();
                }
                z = true;
            }
            $composer2.endReplaceGroup();
            boolean dark = z;
            final ColorScheme colors = dark ? DarkColors : LightColors;
            CompositionLocalKt.CompositionLocalProvider(LocalTsdDarkTheme.provides(Boolean.valueOf(dark)), ComposableLambdaKt.rememberComposableLambda(-375811301, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.theme.TsdThemeKt$TsdDeskTheme$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C177@6808L88:TsdTheme.kt#hojukp");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-375811301, $changed2, -1, "com.mohit.officemsgsorter.ui.theme.TsdDeskTheme.<anonymous> (TsdTheme.kt:177)");
                        }
                        MaterialThemeKt.MaterialTheme(ColorScheme.this, null, null, content, $composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.mohit.officemsgsorter.ui.theme.TsdThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TsdDeskTheme$lambda$1;
                    TsdDeskTheme$lambda$1 = TsdThemeKt.TsdDeskTheme$lambda$1(ThemeMode.this, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TsdDeskTheme$lambda$1;
                }
            });
        }
    }
}
