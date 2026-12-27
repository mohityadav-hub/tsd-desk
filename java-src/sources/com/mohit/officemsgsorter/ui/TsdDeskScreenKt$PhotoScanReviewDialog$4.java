package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$PhotoScanReviewDialog$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $editedText$delegate;
    final /* synthetic */ String $groupKeyword;
    final /* synthetic */ PendingPhotoScan $scan;
    final /* synthetic */ MutableState<MainBucket> $selectedBucket$delegate;
    final /* synthetic */ ImageBitmap $thumb;

    TsdDeskScreenKt$PhotoScanReviewDialog$4(ImageBitmap imageBitmap, PendingPhotoScan pendingPhotoScan, MutableState<String> mutableState, MutableState<MainBucket> mutableState2, String str) {
        this.$thumb = imageBitmap;
        this.$scan = pendingPhotoScan;
        this.$editedText$delegate = mutableState;
        this.$selectedBucket$delegate = mutableState2;
        this.$groupKeyword = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0423 A[EDGE_INSN: B:56:0x0423->B:57:0x0423 BREAK  A[LOOP:0: B:40:0x0370->B:51:0x03db], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.runtime.Composer r83, int r84) {
        /*
            Method dump skipped, instructions count: 1273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$4.invoke(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$3$lambda$2$lambda$1$lambda$0(MainBucket $bucket, MutableState $selectedBucket$delegate) {
        $selectedBucket$delegate.setValue($bucket);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $editedText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $editedText$delegate.setValue(it);
        return Unit.INSTANCE;
    }
}
