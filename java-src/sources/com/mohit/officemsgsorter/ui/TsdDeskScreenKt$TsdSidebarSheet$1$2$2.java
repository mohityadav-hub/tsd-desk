package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdSidebarSheet$1$2$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $accessEnabled;
    final /* synthetic */ Function0<Unit> $onAddLinkedChat;
    final /* synthetic */ Function0<Unit> $onImportChat;
    final /* synthetic */ Function0<Unit> $onOpenAccess;
    final /* synthetic */ Function0<Unit> $onOpenSettings;
    final /* synthetic */ Function0<Unit> $onScanPdf;
    final /* synthetic */ Function0<Unit> $onScanPhoto;
    final /* synthetic */ Function0<Unit> $onShareDigest;
    final /* synthetic */ List<String> $parsedGroups;
    final /* synthetic */ MutableState<Boolean> $quickActionsExpanded$delegate;

    TsdDeskScreenKt$TsdSidebarSheet$1$2$2(MutableState<Boolean> mutableState, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, List<String> list, Function0<Unit> function04, Function0<Unit> function05, boolean z, Function0<Unit> function06, Function0<Unit> function07) {
        this.$quickActionsExpanded$delegate = mutableState;
        this.$onScanPhoto = function0;
        this.$onScanPdf = function02;
        this.$onImportChat = function03;
        this.$parsedGroups = list;
        this.$onAddLinkedChat = function04;
        this.$onShareDigest = function05;
        this.$accessEnabled = z;
        this.$onOpenAccess = function06;
        this.$onOpenSettings = function07;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.runtime.Composer r107, int r108) {
        /*
            Method dump skipped, instructions count: 1392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdSidebarSheet$1$2$2.invoke(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $quickActionsExpanded$delegate) {
        boolean TsdSidebarSheet$lambda$275;
        TsdSidebarSheet$lambda$275 = TsdDeskScreenKt.TsdSidebarSheet$lambda$275($quickActionsExpanded$delegate);
        TsdDeskScreenKt.TsdSidebarSheet$lambda$276($quickActionsExpanded$delegate, !TsdSidebarSheet$lambda$275);
        return Unit.INSTANCE;
    }
}
