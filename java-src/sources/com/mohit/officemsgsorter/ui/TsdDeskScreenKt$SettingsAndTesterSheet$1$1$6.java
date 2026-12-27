package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$SettingsAndTesterSheet$1$1$6 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $onClearWatchedFolder;
    final /* synthetic */ Function0<Unit> $onCopyTodayDigest;
    final /* synthetic */ Function0<Unit> $onPickExportFile;
    final /* synthetic */ Function0<Unit> $onPickWatchedFolder;
    final /* synthetic */ Function0<Unit> $onRequestAutoScanPermission;
    final /* synthetic */ Function0<Unit> $onScanPdf;
    final /* synthetic */ Function0<Unit> $onScanPhoto;
    final /* synthetic */ Function0<Unit> $onScanWatchedFolderNow;
    final /* synthetic */ Function0<Unit> $onShareTodayDigest;
    final /* synthetic */ String $watchedFolderUri;

    TsdDeskScreenKt$SettingsAndTesterSheet$1$1$6(Context context, Function0<Unit> function0, Function0<Unit> function02, String str, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, Function0<Unit> function07, Function0<Unit> function08, Function0<Unit> function09) {
        this.$context = context;
        this.$onRequestAutoScanPermission = function0;
        this.$onPickExportFile = function02;
        this.$watchedFolderUri = str;
        this.$onScanPhoto = function03;
        this.$onScanPdf = function04;
        this.$onCopyTodayDigest = function05;
        this.$onShareTodayDigest = function06;
        this.$onPickWatchedFolder = function07;
        this.$onScanWatchedFolderNow = function08;
        this.$onClearWatchedFolder = function09;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0642 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(final androidx.compose.foundation.layout.ColumnScope r68, androidx.compose.runtime.Composer r69, int r70) {
        /*
            Method dump skipped, instructions count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$SettingsAndTesterSheet$1$1$6.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Context $context, ColumnScope $this_SettingsSectionCard) {
        Object m6865constructorimpl;
        Intent direct = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + $context.getPackageName()));
        try {
            Result.Companion companion = Result.INSTANCE;
            $context.startActivity(direct);
            m6865constructorimpl = Result.m6865constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m6865constructorimpl = Result.m6865constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6868exceptionOrNullimpl(m6865constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                $context.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                Result.m6865constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m6865constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return Unit.INSTANCE;
    }
}
