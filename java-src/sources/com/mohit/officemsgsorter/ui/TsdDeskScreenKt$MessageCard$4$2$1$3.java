package com.mohit.officemsgsorter.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$MessageCard$4$2$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ AnnotatedString $formattedBody;
    final /* synthetic */ MutableState<Boolean> $hasOverflow$delegate;

    TsdDeskScreenKt$MessageCard$4$2$1$3(AnnotatedString annotatedString, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$formattedBody = annotatedString;
        this.$expanded$delegate = mutableState;
        this.$hasOverflow$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        boolean MessageCard$lambda$346;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C3053@133579L10,3062@134045L11,3057@133814L183,3051@133481L697:TsdDeskScreen.kt#k4xko4");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1062875998, $changed, -1, "com.mohit.officemsgsorter.ui.MessageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TsdDeskScreen.kt:3051)");
        }
        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
        long sp = TextUnitKt.getSp(21);
        MessageCard$lambda$346 = TsdDeskScreenKt.MessageCard$lambda$346(this.$expanded$delegate);
        int i = MessageCard$lambda$346 ? Integer.MAX_VALUE : 4;
        int m6241getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
        long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
        Modifier m684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(11), Dp.m6302constructorimpl(9));
        AnnotatedString annotatedString = this.$formattedBody;
        $composer.startReplaceGroup(2100742904);
        ComposerKt.sourceInformation($composer, "CC(remember):TsdDeskScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$expanded$delegate;
        final MutableState<Boolean> mutableState2 = this.$hasOverflow$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$MessageCard$4$2$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = TsdDeskScreenKt$MessageCard$4$2$1$3.invoke$lambda$1$lambda$0(MutableState.this, mutableState2, (TextLayoutResult) obj);
                    return invoke$lambda$1$lambda$0;
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        TextKt.m2376TextIbK3jfQ(annotatedString, m684paddingVpY3zN4, onSurface, 0L, null, null, null, 0L, null, null, sp, m6241getEllipsisgIe3tQ8, false, i, 0, null, (Function1) value$iv, bodyMedium, $composer, 48, 1572918, 54264);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $expanded$delegate, MutableState $hasOverflow$delegate, TextLayoutResult layout) {
        boolean MessageCard$lambda$346;
        Intrinsics.checkNotNullParameter(layout, "layout");
        MessageCard$lambda$346 = TsdDeskScreenKt.MessageCard$lambda$346($expanded$delegate);
        if (!MessageCard$lambda$346) {
            TsdDeskScreenKt.MessageCard$lambda$350($hasOverflow$delegate, layout.getHasVisualOverflow());
        }
        return Unit.INSTANCE;
    }
}
