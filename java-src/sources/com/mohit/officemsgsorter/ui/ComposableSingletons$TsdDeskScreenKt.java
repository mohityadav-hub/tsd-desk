package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.ArrowDownwardKt;
import androidx.compose.material.icons.rounded.BackupKt;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.ContentCopyKt;
import androidx.compose.material.icons.rounded.DocumentScannerKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ImageKt;
import androidx.compose.material.icons.rounded.PictureAsPdfKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.RestoreKt;
import androidx.compose.material.icons.rounded.ShareKt;
import androidx.compose.material.icons.rounded.TaskAltKt;
import androidx.compose.material.icons.rounded.UploadFileKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.ui.theme.TsdThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
public final class ComposableSingletons$TsdDeskScreenKt {
    public static final ComposableSingletons$TsdDeskScreenKt INSTANCE = new ComposableSingletons$TsdDeskScreenKt();

    /* renamed from: lambda-1, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f64lambda1 = ComposableLambdaKt.composableLambdaInstance(-1221650427, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1182@53599L935:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1221650427, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-1.<anonymous> (TsdDeskScreen.kt:1182)");
                }
                Modifier m684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(9));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(m563spacedBy0680j_4, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, m684paddingVpY3zN4);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3335constructorimpl($composer);
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1308247957, "C1187@53909L295,1196@54395L10,1193@54233L275:TsdDeskScreen.kt#k4xko4");
                IconKt.m1832Iconww6aTOc(ArrowDownwardKt.getArrowDownward(Icons.Rounded.INSTANCE), "Jump to latest", SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), TsdThemeKt.getVbSaffron(), $composer, 432, 0);
                TextKt.m2375Text4IGK_g("Latest", (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 196998, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-2, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f75lambda2 = ComposableLambdaKt.composableLambdaInstance(1204952473, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1294@59224L17:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1204952473, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-2.<anonymous> (TsdDeskScreen.kt:1294)");
            }
            TextKt.m2375Text4IGK_g("Link Chat", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-3, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f86lambda3 = ComposableLambdaKt.composableLambdaInstance(-1566252201, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1302@59481L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1566252201, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-3.<anonymous> (TsdDeskScreen.kt:1302)");
            }
            TextKt.m2375Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-4, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f97lambda4 = ComposableLambdaKt.composableLambdaInstance(-52144846, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1214@54922L29:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-52144846, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-4.<anonymous> (TsdDeskScreen.kt:1214)");
            }
            TextKt.m2375Text4IGK_g("Linked WhatsApp Chats", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-5, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f108lambda5 = ComposableLambdaKt.composableLambdaInstance(948940673, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1278@58576L29:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(948940673, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-5.<anonymous> (TsdDeskScreen.kt:1278)");
            }
            TextKt.m2375Text4IGK_g("Add Chat / Group name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-6, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f114lambda6 = ComposableLambdaKt.composableLambdaInstance(-1402054718, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1279@58649L31:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1402054718, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-6.<anonymous> (TsdDeskScreen.kt:1279)");
            }
            TextKt.m2375Text4IGK_g("e.g. VBE Monitoring SSB", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-7, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f115lambda7 = ComposableLambdaKt.composableLambdaInstance(648848604, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1332@60666L11,1332@60629L55:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(648848604, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-7.<anonymous> (TsdDeskScreen.kt:1332)");
            }
            TextKt.m2375Text4IGK_g("Delete", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m1574getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-8, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f116lambda8 = ComposableLambdaKt.composableLambdaInstance(1001505118, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1336@60813L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1001505118, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-8.<anonymous> (TsdDeskScreen.kt:1336)");
            }
            TextKt.m2375Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-9, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f117lambda9 = ComposableLambdaKt.composableLambdaInstance(178263331, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1311@59680L23:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(178263331, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-9.<anonymous> (TsdDeskScreen.kt:1311)");
            }
            TextKt.m2375Text4IGK_g("Delete message?", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-10, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f65lambda10 = ComposableLambdaKt.composableLambdaInstance(1034859217, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1548@71426L12:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1034859217, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-10.<anonymous> (TsdDeskScreen.kt:1548)");
            }
            TextKt.m2375Text4IGK_g("Done", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-11, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f66lambda11 = ComposableLambdaKt.composableLambdaInstance(13715156, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1557@71808L24:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(13715156, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-11.<anonymous> (TsdDeskScreen.kt:1557)");
            }
            TextKt.m2375Text4IGK_g("Import Older Too", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-12, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f67lambda12 = ComposableLambdaKt.composableLambdaInstance(-235438102, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1534@70680L28:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235438102, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-12.<anonymous> (TsdDeskScreen.kt:1534)");
            }
            TextKt.m2375Text4IGK_g("WhatsApp Chat Import", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-13, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f68lambda13 = ComposableLambdaKt.composableLambdaInstance(1889688965, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1612@73738L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1889688965, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-13.<anonymous> (TsdDeskScreen.kt:1612)");
            }
            TextKt.m2375Text4IGK_g("Select", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-14, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f69lambda14 = ComposableLambdaKt.composableLambdaInstance(-1222718549, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1621@74031L17:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222718549, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-14.<anonymous> (TsdDeskScreen.kt:1621)");
            }
            TextKt.m2375Text4IGK_g("All Dates", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-15, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f70lambda15 = ComposableLambdaKt.composableLambdaInstance(-2120927006, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1624@74166L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2120927006, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-15.<anonymous> (TsdDeskScreen.kt:1624)");
            }
            TextKt.m2375Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-16, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f71lambda16 = ComposableLambdaKt.composableLambdaInstance(568217276, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2875@124538L1064:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(568217276, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-16.<anonymous> (TsdDeskScreen.kt:2875)");
                }
                Modifier m684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(7), Dp.m6302constructorimpl(4));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(3));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(m563spacedBy0680j_4, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, m684paddingVpY3zN4);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3335constructorimpl($composer);
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.m3342setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1122844855, "C2880@124887L325,2889@125439L10,2886@125249L319:TsdDeskScreen.kt#k4xko4");
                IconKt.m1832Iconww6aTOc(TaskAltKt.getTaskAlt(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), ColorKt.Color(4285458359L), $composer, 3504, 0);
                TextKt.m2375Text4IGK_g("Done", (Modifier) null, ColorKt.Color(4285458359L), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 196998, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-17, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f72lambda17 = ComposableLambdaKt.composableLambdaInstance(-1922905545, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(androidx.compose.runtime.Composer r34, int r35) {
            /*
                Method dump skipped, instructions count: 374
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda17$1.invoke(androidx.compose.runtime.Composer, int):void");
        }
    });

    /* renamed from: lambda-18, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f73lambda18 = ComposableLambdaKt.composableLambdaInstance(-1962836450, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3371@147556L33:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1962836450, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-18.<anonymous> (TsdDeskScreen.kt:3371)");
            }
            TextKt.m2375Text4IGK_g("Grant Notification Access", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-19, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f74lambda19 = ComposableLambdaKt.composableLambdaInstance(-2078832959, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3486@152150L64:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2078832959, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-19.<anonymous> (TsdDeskScreen.kt:3486)");
            }
            IconKt.m1832Iconww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Close settings", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-20, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f76lambda20 = ComposableLambdaKt.composableLambdaInstance(-2123031467, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope FilledTonalButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
            ComposerKt.sourceInformation($composer, "C3597@158298L13:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2123031467, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-20.<anonymous> (TsdDeskScreen.kt:3597)");
            }
            TextKt.m2375Text4IGK_g("Allow", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-21, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f77lambda21 = ComposableLambdaKt.composableLambdaInstance(-1565247826, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3645@160578L49:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1565247826, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-21.<anonymous> (TsdDeskScreen.kt:3645)");
            }
            TextKt.m2375Text4IGK_g("Group names (comma or new line separated)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-22, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f78lambda22 = ComposableLambdaKt.composableLambdaInstance(656287084, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3678@162182L21:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(656287084, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-22.<anonymous> (TsdDeskScreen.kt:3678)");
            }
            TextKt.m2375Text4IGK_g("Reset Default", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-23, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f79lambda23 = ComposableLambdaKt.composableLambdaInstance(1013494943, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3682@162376L19:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1013494943, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-23.<anonymous> (TsdDeskScreen.kt:3682)");
            }
            TextKt.m2375Text4IGK_g("Save Groups", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-24, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f80lambda24 = ComposableLambdaKt.composableLambdaInstance(176293261, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3697@163047L51:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(176293261, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-24.<anonymous> (TsdDeskScreen.kt:3697)");
            }
            TextKt.m2375Text4IGK_g("Keyword (e.g. coupler, pantry, door defect)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-25, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f81lambda25 = ComposableLambdaKt.composableLambdaInstance(217215519, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3779@167283L85,3780@167393L28,3781@167446L54:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(217215519, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-25.<anonymous> (TsdDeskScreen.kt:3779)");
                }
                IconKt.m1832Iconww6aTOc(ImageKt.getImage(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Allow Photo Access for Auto-Scan", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-26, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f82lambda26 = ComposableLambdaKt.composableLambdaInstance(-1003060330, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3801@168507L92,3802@168624L28,3803@168677L62:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1003060330, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-26.<anonymous> (TsdDeskScreen.kt:3801)");
                }
                IconKt.m1832Iconww6aTOc(PictureAsPdfKt.getPictureAsPdf(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Allow All Files Access for PDF Auto-Scan", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-27, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f83lambda27 = ComposableLambdaKt.composableLambdaInstance(234554024, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3814@169134L95,3815@169254L28,3816@169307L32:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(234554024, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-27.<anonymous> (TsdDeskScreen.kt:3814)");
                }
                IconKt.m1832Iconww6aTOc(DocumentScannerKt.getDocumentScanner(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Scan Photo", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-28, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f84lambda28 = ComposableLambdaKt.composableLambdaInstance(-1587349857, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3822@169546L92,3823@169663L28,3824@169716L30:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1587349857, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-28.<anonymous> (TsdDeskScreen.kt:3822)");
                }
                IconKt.m1832Iconww6aTOc(PictureAsPdfKt.getPictureAsPdf(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Scan PDF", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-29, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f85lambda29 = ComposableLambdaKt.composableLambdaInstance(1102393796, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3831@169962L90,3832@170073L28,3833@170122L56:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1102393796, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-29.<anonymous> (TsdDeskScreen.kt:3831)");
                }
                IconKt.m1832Iconww6aTOc(UploadFileKt.getUploadFile(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Import WhatsApp Chat (.txt / .zip)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-30, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f87lambda30 = ComposableLambdaKt.composableLambdaInstance(129950655, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope FilledTonalButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
            ComposerKt.sourceInformation($composer, "C3843@170560L91,3844@170676L28,3845@170729L32:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(129950655, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-30.<anonymous> (TsdDeskScreen.kt:3843)");
                }
                IconKt.m1832Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Copy Today", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-31, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f88lambda31 = ComposableLambdaKt.composableLambdaInstance(201609821, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-31$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3851@170969L85,3852@171079L28,3853@171132L34:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(201609821, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-31.<anonymous> (TsdDeskScreen.kt:3851)");
                }
                IconKt.m1832Iconww6aTOc(ShareKt.getShare(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Share Digest", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-32, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f89lambda32 = ComposableLambdaKt.composableLambdaInstance(1962564859, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-32$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3880@172892L30:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1962564859, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-32.<anonymous> (TsdDeskScreen.kt:3880)");
            }
            TextKt.m2375Text4IGK_g("Scan Now", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-33, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f90lambda33 = ComposableLambdaKt.composableLambdaInstance(-282908538, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-33$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3883@173082L11,3883@173046L54:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-282908538, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-33.<anonymous> (TsdDeskScreen.kt:3883)");
            }
            TextKt.m2375Text4IGK_g("Clear", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m1574getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-34, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f91lambda34 = ComposableLambdaKt.composableLambdaInstance(2013566823, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-34$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope FilledTonalButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
            ComposerKt.sourceInformation($composer, "C3907@174186L23:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2013566823, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-34.<anonymous> (TsdDeskScreen.kt:3907)");
            }
            TextKt.m2375Text4IGK_g("Paste Clipboard", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-35, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f92lambda35 = ComposableLambdaKt.composableLambdaInstance(1782688418, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-35$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3911@174383L13:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1782688418, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-35.<anonymous> (TsdDeskScreen.kt:3911)");
            }
            TextKt.m2375Text4IGK_g("Clear", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-36, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f93lambda36 = ComposableLambdaKt.composableLambdaInstance(-635591861, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-36$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3919@174626L37:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-635591861, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-36.<anonymous> (TsdDeskScreen.kt:3919)");
            }
            TextKt.m2375Text4IGK_g("Paste any WhatsApp message...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-37, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f94lambda37 = ComposableLambdaKt.composableLambdaInstance(-1552461545, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-37$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3967@177630L89,3968@177748L28,3969@177805L20:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1552461545, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-37.<anonymous> (TsdDeskScreen.kt:3967)");
                }
                IconKt.m1832Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Save to Desk", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-38, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f95lambda38 = ComposableLambdaKt.composableLambdaInstance(-539859386, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-38$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope FilledTonalButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
            ComposerKt.sourceInformation($composer, "C3991@178692L85,3992@178802L28,3993@178855L31:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-539859386, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-38.<anonymous> (TsdDeskScreen.kt:3991)");
                }
                IconKt.m1832Iconww6aTOc(ShareKt.getShare(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Share CSV", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-39, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f96lambda39 = ComposableLambdaKt.composableLambdaInstance(-577331098, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-39$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3999@179097L88,4000@179210L28,4001@179263L30:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-577331098, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-39.<anonymous> (TsdDeskScreen.kt:3999)");
                }
                IconKt.m1832Iconww6aTOc(DownloadKt.getDownload(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Save CSV", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-40, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f98lambda40 = ComposableLambdaKt.composableLambdaInstance(1962455965, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-40$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4012@179689L86,4013@179800L28,4014@179853L33:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1962455965, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-40.<anonymous> (TsdDeskScreen.kt:4012)");
                }
                IconKt.m1832Iconww6aTOc(BackupKt.getBackup(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Backup JSON", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-41, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f99lambda41 = ComposableLambdaKt.composableLambdaInstance(-835484204, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-41$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4020@180097L87,4021@180209L28,4022@180262L34:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-835484204, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-41.<anonymous> (TsdDeskScreen.kt:4020)");
                }
                IconKt.m1832Iconww6aTOc(RestoreKt.getRestore(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), $composer, 6);
                TextKt.m2375Text4IGK_g("Restore JSON", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-42, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f100lambda42 = ComposableLambdaKt.composableLambdaInstance(290508674, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-42$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4029@180512L40:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(290508674, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-42.<anonymous> (TsdDeskScreen.kt:4029)");
            }
            TextKt.m2375Text4IGK_g("Re-Sync Rules & Clean Duplicates", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-43, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f101lambda43 = ComposableLambdaKt.composableLambdaInstance(-1964049314, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-43$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4039@180935L35:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1964049314, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-43.<anonymous> (TsdDeskScreen.kt:4039)");
            }
            TextKt.m2375Text4IGK_g("Clear >7 Days", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-44, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f102lambda44 = ComposableLambdaKt.composableLambdaInstance(-467022187, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-44$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4045@181234L11,4045@181194L72:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-467022187, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-44.<anonymous> (TsdDeskScreen.kt:4045)");
            }
            TextKt.m2375Text4IGK_g("Clear All", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m1574getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122874);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-45, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f103lambda45 = ComposableLambdaKt.composableLambdaInstance(-1726442127, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-45$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4062@181848L11,4062@181808L58:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1726442127, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-45.<anonymous> (TsdDeskScreen.kt:4062)");
            }
            TextKt.m2375Text4IGK_g("Clear All", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m1574getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-46, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f104lambda46 = ComposableLambdaKt.composableLambdaInstance(1890385199, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-46$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4066@181998L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1890385199, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-46.<anonymous> (TsdDeskScreen.kt:4066)");
            }
            TextKt.m2375Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-47, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f105lambda47 = ComposableLambdaKt.composableLambdaInstance(308610058, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-47$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C4055@181468L33:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308610058, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-47.<anonymous> (TsdDeskScreen.kt:4055)");
            }
            TextKt.m2375Text4IGK_g("Clear all saved messages?", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-48, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f106lambda48 = ComposableLambdaKt.composableLambdaInstance(225160159, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-48$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4179@186263L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(225160159, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-48.<anonymous> (TsdDeskScreen.kt:4179)");
            }
            TextKt.m2375Text4IGK_g("Ignore", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-49, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f107lambda49 = ComposableLambdaKt.composableLambdaInstance(1663772168, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-49$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C4219@187517L75:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1663772168, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-49.<anonymous> (TsdDeskScreen.kt:4219)");
            }
            IconKt.m1832Iconww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Close", (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-50, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f109lambda50 = ComposableLambdaKt.composableLambdaInstance(-1057743957, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-50$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope FilledTonalButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
            ComposerKt.sourceInformation($composer, "C4278@189796L85,4279@189906L28,4280@189959L13:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1057743957, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-50.<anonymous> (TsdDeskScreen.kt:4278)");
                }
                IconKt.m1832Iconww6aTOc(ShareKt.getShare(Icons.Rounded.INSTANCE), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(5)), $composer, 6);
                TextKt.m2375Text4IGK_g("Share", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-51, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f110lambda51 = ComposableLambdaKt.composableLambdaInstance(1004326595, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-51$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C4416@196512L12:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1004326595, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-51.<anonymous> (TsdDeskScreen.kt:4416)");
            }
            TextKt.m2375Text4IGK_g("Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-52, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f111lambda52 = ComposableLambdaKt.composableLambdaInstance(-469376879, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-52$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4422@196751L11,4422@196715L54:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469376879, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-52.<anonymous> (TsdDeskScreen.kt:4422)");
            }
            TextKt.m2375Text4IGK_g("Clear", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m1574getError0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-53, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f112lambda53 = ComposableLambdaKt.composableLambdaInstance(231481718, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-53$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4425@196860L14:TsdDeskScreen.kt#k4xko4");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(231481718, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-53.<anonymous> (TsdDeskScreen.kt:4425)");
            }
            TextKt.m2375Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-54, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f113lambda54 = ComposableLambdaKt.composableLambdaInstance(-1898737934, false, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt$lambda-54$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C4409@196250L46:TsdDeskScreen.kt#k4xko4");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1898737934, $changed, -1, "com.mohit.officemsgsorter.ui.ComposableSingletons$TsdDeskScreenKt.lambda-54.<anonymous> (TsdDeskScreen.kt:4409)");
            }
            TextKt.m2375Text4IGK_g("Action / Remark (e.g. Placed on IBL-2)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6719getLambda1$app_debug() {
        return f64lambda1;
    }

    /* renamed from: getLambda-10$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6720getLambda10$app_debug() {
        return f65lambda10;
    }

    /* renamed from: getLambda-11$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6721getLambda11$app_debug() {
        return f66lambda11;
    }

    /* renamed from: getLambda-12$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6722getLambda12$app_debug() {
        return f67lambda12;
    }

    /* renamed from: getLambda-13$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6723getLambda13$app_debug() {
        return f68lambda13;
    }

    /* renamed from: getLambda-14$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6724getLambda14$app_debug() {
        return f69lambda14;
    }

    /* renamed from: getLambda-15$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6725getLambda15$app_debug() {
        return f70lambda15;
    }

    /* renamed from: getLambda-16$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6726getLambda16$app_debug() {
        return f71lambda16;
    }

    /* renamed from: getLambda-17$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6727getLambda17$app_debug() {
        return f72lambda17;
    }

    /* renamed from: getLambda-18$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6728getLambda18$app_debug() {
        return f73lambda18;
    }

    /* renamed from: getLambda-19$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6729getLambda19$app_debug() {
        return f74lambda19;
    }

    /* renamed from: getLambda-2$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6730getLambda2$app_debug() {
        return f75lambda2;
    }

    /* renamed from: getLambda-20$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6731getLambda20$app_debug() {
        return f76lambda20;
    }

    /* renamed from: getLambda-21$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6732getLambda21$app_debug() {
        return f77lambda21;
    }

    /* renamed from: getLambda-22$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6733getLambda22$app_debug() {
        return f78lambda22;
    }

    /* renamed from: getLambda-23$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6734getLambda23$app_debug() {
        return f79lambda23;
    }

    /* renamed from: getLambda-24$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6735getLambda24$app_debug() {
        return f80lambda24;
    }

    /* renamed from: getLambda-25$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6736getLambda25$app_debug() {
        return f81lambda25;
    }

    /* renamed from: getLambda-26$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6737getLambda26$app_debug() {
        return f82lambda26;
    }

    /* renamed from: getLambda-27$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6738getLambda27$app_debug() {
        return f83lambda27;
    }

    /* renamed from: getLambda-28$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6739getLambda28$app_debug() {
        return f84lambda28;
    }

    /* renamed from: getLambda-29$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6740getLambda29$app_debug() {
        return f85lambda29;
    }

    /* renamed from: getLambda-3$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6741getLambda3$app_debug() {
        return f86lambda3;
    }

    /* renamed from: getLambda-30$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6742getLambda30$app_debug() {
        return f87lambda30;
    }

    /* renamed from: getLambda-31$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6743getLambda31$app_debug() {
        return f88lambda31;
    }

    /* renamed from: getLambda-32$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6744getLambda32$app_debug() {
        return f89lambda32;
    }

    /* renamed from: getLambda-33$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6745getLambda33$app_debug() {
        return f90lambda33;
    }

    /* renamed from: getLambda-34$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6746getLambda34$app_debug() {
        return f91lambda34;
    }

    /* renamed from: getLambda-35$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6747getLambda35$app_debug() {
        return f92lambda35;
    }

    /* renamed from: getLambda-36$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6748getLambda36$app_debug() {
        return f93lambda36;
    }

    /* renamed from: getLambda-37$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6749getLambda37$app_debug() {
        return f94lambda37;
    }

    /* renamed from: getLambda-38$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6750getLambda38$app_debug() {
        return f95lambda38;
    }

    /* renamed from: getLambda-39$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6751getLambda39$app_debug() {
        return f96lambda39;
    }

    /* renamed from: getLambda-4$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6752getLambda4$app_debug() {
        return f97lambda4;
    }

    /* renamed from: getLambda-40$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6753getLambda40$app_debug() {
        return f98lambda40;
    }

    /* renamed from: getLambda-41$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6754getLambda41$app_debug() {
        return f99lambda41;
    }

    /* renamed from: getLambda-42$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6755getLambda42$app_debug() {
        return f100lambda42;
    }

    /* renamed from: getLambda-43$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6756getLambda43$app_debug() {
        return f101lambda43;
    }

    /* renamed from: getLambda-44$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6757getLambda44$app_debug() {
        return f102lambda44;
    }

    /* renamed from: getLambda-45$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6758getLambda45$app_debug() {
        return f103lambda45;
    }

    /* renamed from: getLambda-46$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6759getLambda46$app_debug() {
        return f104lambda46;
    }

    /* renamed from: getLambda-47$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6760getLambda47$app_debug() {
        return f105lambda47;
    }

    /* renamed from: getLambda-48$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6761getLambda48$app_debug() {
        return f106lambda48;
    }

    /* renamed from: getLambda-49$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6762getLambda49$app_debug() {
        return f107lambda49;
    }

    /* renamed from: getLambda-5$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6763getLambda5$app_debug() {
        return f108lambda5;
    }

    /* renamed from: getLambda-50$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6764getLambda50$app_debug() {
        return f109lambda50;
    }

    /* renamed from: getLambda-51$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6765getLambda51$app_debug() {
        return f110lambda51;
    }

    /* renamed from: getLambda-52$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6766getLambda52$app_debug() {
        return f111lambda52;
    }

    /* renamed from: getLambda-53$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6767getLambda53$app_debug() {
        return f112lambda53;
    }

    /* renamed from: getLambda-54$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6768getLambda54$app_debug() {
        return f113lambda54;
    }

    /* renamed from: getLambda-6$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6769getLambda6$app_debug() {
        return f114lambda6;
    }

    /* renamed from: getLambda-7$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6770getLambda7$app_debug() {
        return f115lambda7;
    }

    /* renamed from: getLambda-8$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6771getLambda8$app_debug() {
        return f116lambda8;
    }

    /* renamed from: getLambda-9$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6772getLambda9$app_debug() {
        return f117lambda9;
    }
}
