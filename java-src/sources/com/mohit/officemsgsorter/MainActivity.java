package com.mohit.officemsgsorter;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.capture.DeskAlertNotifier;
import com.mohit.officemsgsorter.storage.AppDatabase;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.MessageDao;
import com.mohit.officemsgsorter.storage.ThemeMode;
import com.mohit.officemsgsorter.ui.theme.TsdThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR/\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002"}, d2 = {"Lcom/mohit/officemsgsorter/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "<set-?>", "Lcom/mohit/officemsgsorter/IncomingChatPayload;", "pendingImport", "getPendingImport", "()Lcom/mohit/officemsgsorter/IncomingChatPayload;", "setPendingImport", "(Lcom/mohit/officemsgsorter/IncomingChatPayload;)V", "pendingImport$delegate", "Landroidx/compose/runtime/MutableState;", "", "pendingOpenBucket", "getPendingOpenBucket", "()Ljava/lang/String;", "setPendingOpenBucket", "(Ljava/lang/String;)V", "pendingOpenBucket$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "handleIncomingIntent", "app_debug", "themeMode", "Lcom/mohit/officemsgsorter/storage/ThemeMode;"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 0;

    /* renamed from: pendingImport$delegate, reason: from kotlin metadata */
    private final MutableState pendingImport = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: pendingOpenBucket$delegate, reason: from kotlin metadata */
    private final MutableState pendingOpenBucket = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    public final IncomingChatPayload getPendingImport() {
        State $this$getValue$iv = this.pendingImport;
        return (IncomingChatPayload) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingImport(IncomingChatPayload incomingChatPayload) {
        MutableState $this$setValue$iv = this.pendingImport;
        $this$setValue$iv.setValue(incomingChatPayload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPendingOpenBucket() {
        State $this$getValue$iv = this.pendingOpenBucket;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingOpenBucket(String str) {
        MutableState $this$setValue$iv = this.pendingOpenBucket;
        $this$setValue$iv.setValue(str);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable$default(this, SystemBarStyle.INSTANCE.dark(Color.rgb(10, 29, 51)), null, 2, null);
        AppPrefs.INSTANCE.syncClassifierKeyword(this);
        DeskAlertNotifier.INSTANCE.ensureChannel(this);
        handleIncomingIntent(getIntent());
        final MessageDao dao = AppDatabase.INSTANCE.get(this).messageDao();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1237879054, true, new Function2<Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.MainActivity$onCreate$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* compiled from: MainActivity.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.mohit.officemsgsorter.MainActivity$onCreate$1$1, reason: invalid class name */
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ MessageDao $dao;
                final /* synthetic */ MutableState<ThemeMode> $themeMode$delegate;
                final /* synthetic */ MainActivity this$0;

                AnonymousClass1(MessageDao messageDao, MainActivity mainActivity, MutableState<ThemeMode> mutableState) {
                    this.$dao = messageDao;
                    this.this$0 = mainActivity;
                    this.$themeMode$delegate = mutableState;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    Object value$iv;
                    IncomingChatPayload pendingImport;
                    Object value$iv2;
                    String pendingOpenBucket;
                    Object value$iv3;
                    ComposerKt.sourceInformation($composer, "C49@1995L142,54@2237L24,56@2371L28,46@1866L551:MainActivity.kt#cmk3fq");
                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-628002919, $changed, -1, "com.mohit.officemsgsorter.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:46)");
                        }
                        MessageDao messageDao = this.$dao;
                        ThemeMode invoke$lambda$1 = MainActivity$onCreate$1.invoke$lambda$1(this.$themeMode$delegate);
                        $composer.startReplaceGroup(1644036485);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.this$0);
                        final MainActivity mainActivity = this.this$0;
                        final MutableState<ThemeMode> mutableState = this.$themeMode$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0063: CONSTRUCTOR (r5v1 'value$iv' java.lang.Object) = 
                                  (r5v0 'mainActivity' com.mohit.officemsgsorter.MainActivity A[DONT_INLINE])
                                  (r6v0 'mutableState' androidx.compose.runtime.MutableState<com.mohit.officemsgsorter.storage.ThemeMode> A[DONT_INLINE])
                                 A[MD:(com.mohit.officemsgsorter.MainActivity, androidx.compose.runtime.MutableState):void (m)] (LINE:50) call: com.mohit.officemsgsorter.MainActivity$onCreate$1$1$$ExternalSyntheticLambda0.<init>(com.mohit.officemsgsorter.MainActivity, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.mohit.officemsgsorter.MainActivity$onCreate$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes8.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.mohit.officemsgsorter.MainActivity$onCreate$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:305)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 29 more
                                */
                            /*
                                Method dump skipped, instructions count: 259
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.MainActivity$onCreate$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MainActivity this$0, MutableState $themeMode$delegate, ThemeMode nextMode) {
                            Intrinsics.checkNotNullParameter(nextMode, "nextMode");
                            AppPrefs.INSTANCE.setThemeMode(this$0, nextMode);
                            MainActivity$onCreate$1.invoke$lambda$2($themeMode$delegate, nextMode);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(MainActivity this$0) {
                            this$0.setPendingImport(null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MainActivity this$0) {
                            this$0.setPendingOpenBucket(null);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final ThemeMode invoke$lambda$1(MutableState<ThemeMode> mutableState) {
                        MutableState<ThemeMode> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$2(MutableState<ThemeMode> mutableState, ThemeMode themeMode) {
                        mutableState.setValue(themeMode);
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        Object value$iv;
                        ComposerKt.sourceInformation($composer, "C44@1743L56,45@1848L583,45@1812L619:MainActivity.kt#cmk3fq");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1237879054, $changed, -1, "com.mohit.officemsgsorter.MainActivity.onCreate.<anonymous> (MainActivity.kt:44)");
                        }
                        $composer.startReplaceGroup(-467778640);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        MainActivity mainActivity = MainActivity.this;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AppPrefs.INSTANCE.getThemeMode(mainActivity), null, 2, null);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        MutableState themeMode$delegate = (MutableState) value$iv;
                        $composer.endReplaceGroup();
                        TsdThemeKt.TsdDeskTheme(invoke$lambda$1(themeMode$delegate), ComposableLambdaKt.rememberComposableLambda(-628002919, true, new AnonymousClass1(dao, MainActivity.this, themeMode$delegate), $composer, 54), $composer, 48, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 1, null);
            }

            @Override // androidx.activity.ComponentActivity, android.app.Activity
            protected void onNewIntent(Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                super.onNewIntent(intent);
                setIntent(intent);
                handleIncomingIntent(intent);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0145  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private final void handleIncomingIntent(android.content.Intent r15) {
                /*
                    Method dump skipped, instructions count: 388
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.MainActivity.handleIncomingIntent(android.content.Intent):void");
            }
        }
