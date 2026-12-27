package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ClassificationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$PhotoScanReviewDialog$4$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ PendingPhotoScan $scan;

    TsdDeskScreenKt$PhotoScanReviewDialog$4$1$1(PendingPhotoScan pendingPhotoScan) {
        this.$scan = pendingPhotoScan;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        String targets;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C4144@184864L10,4136@184319L679:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1397483736, $changed, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog.<anonymous>.<anonymous>.<anonymous> (TsdDeskScreen.kt:4136)");
        }
        $composer.startReplaceGroup(-909260968);
        ComposerKt.sourceInformation($composer, "4138@184474L42");
        if (this.$scan.getDetectedList().isEmpty()) {
            targets = "Auto-check unsure — review/edit text before saving";
        } else {
            List<ClassificationResult> detectedList = this.$scan.getDetectedList();
            $composer.startReplaceGroup(-909257500);
            ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$4$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence invoke$lambda$1$lambda$0;
                        invoke$lambda$1$lambda$0 = TsdDeskScreenKt$PhotoScanReviewDialog$4$1$1.invoke$lambda$1$lambda$0((ClassificationResult) obj);
                        return invoke$lambda$1$lambda$0;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            String targets2 = CollectionsKt.joinToString$default(detectedList, r6, null, null, 0, null, (Function1) value$iv, 30, null);
            targets = "Detected → " + targets2;
        }
        $composer.endReplaceGroup();
        TextKt.m2375Text4IGK_g(targets, PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(6)), ColorKt.Color(!this.$scan.getDetectedList().isEmpty() ? 4285458359L : 4294759245L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 48, 0, 65528);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invoke$lambda$1$lambda$0(ClassificationResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBucket().getTitle() + " (" + it.getPrimaryId() + ")";
    }
}
