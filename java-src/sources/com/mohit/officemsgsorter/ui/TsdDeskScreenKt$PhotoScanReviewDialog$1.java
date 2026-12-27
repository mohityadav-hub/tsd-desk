package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.MainBucket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$PhotoScanReviewDialog$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $editedText$delegate;
    final /* synthetic */ Function2<String, MainBucket, Unit> $onSave;
    final /* synthetic */ MutableState<MainBucket> $selectedBucket$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$PhotoScanReviewDialog$1(Function2<? super String, ? super MainBucket, Unit> function2, MutableState<String> mutableState, MutableState<MainBucket> mutableState2) {
        this.$onSave = function2;
        this.$editedText$delegate = mutableState;
        this.$selectedBucket$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        String PhotoScanReviewDialog$lambda$395;
        ComposerKt.sourceInformation($composer, "C4172@186004L38,4174@186108L71,4171@185970L209:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1032530498, $changed, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog.<anonymous> (TsdDeskScreen.kt:4171)");
            }
            $composer.startReplaceGroup(117131938);
            ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onSave) | $composer.changed(this.$editedText$delegate) | $composer.changed(this.$selectedBucket$delegate);
            final Function2<String, MainBucket, Unit> function2 = this.$onSave;
            final MutableState<String> mutableState = this.$editedText$delegate;
            final MutableState<MainBucket> mutableState2 = this.$selectedBucket$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invoke$lambda$1$lambda$0;
                        invoke$lambda$1$lambda$0 = TsdDeskScreenKt$PhotoScanReviewDialog$1.invoke$lambda$1$lambda$0(Function2.this, mutableState, mutableState2);
                        return invoke$lambda$1$lambda$0;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Function0 function0 = (Function0) value$iv;
            $composer.endReplaceGroup();
            PhotoScanReviewDialog$lambda$395 = TsdDeskScreenKt.PhotoScanReviewDialog$lambda$395(this.$editedText$delegate);
            boolean z = !StringsKt.isBlank(PhotoScanReviewDialog$lambda$395);
            final MutableState<MainBucket> mutableState3 = this.$selectedBucket$delegate;
            ButtonKt.Button(function0, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1777935310, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$PhotoScanReviewDialog$1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer2, int $changed2) {
                    MainBucket PhotoScanReviewDialog$lambda$398;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer2, "C4175@186126L39:TsdDeskScreen.kt#k4xko4");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1777935310, $changed2, -1, "com.mohit.officemsgsorter.ui.PhotoScanReviewDialog.<anonymous>.<anonymous> (TsdDeskScreen.kt:4175)");
                        }
                        PhotoScanReviewDialog$lambda$398 = TsdDeskScreenKt.PhotoScanReviewDialog$lambda$398(mutableState3);
                        TextKt.m2375Text4IGK_g("Save to " + PhotoScanReviewDialog$lambda$398.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function2 $onSave, MutableState $editedText$delegate, MutableState $selectedBucket$delegate) {
        String PhotoScanReviewDialog$lambda$395;
        MainBucket PhotoScanReviewDialog$lambda$398;
        PhotoScanReviewDialog$lambda$395 = TsdDeskScreenKt.PhotoScanReviewDialog$lambda$395($editedText$delegate);
        PhotoScanReviewDialog$lambda$398 = TsdDeskScreenKt.PhotoScanReviewDialog$lambda$398($selectedBucket$delegate);
        $onSave.invoke(PhotoScanReviewDialog$lambda$395, PhotoScanReviewDialog$lambda$398);
        return Unit.INSTANCE;
    }
}
