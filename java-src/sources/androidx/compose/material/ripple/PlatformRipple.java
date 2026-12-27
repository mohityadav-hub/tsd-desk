package androidx.compose.material.ripple;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Ripple.android.kt */
@Deprecated(message = "Replaced by the new RippleNode implementation")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJF\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/ripple/PlatformRipple;", "Landroidx/compose/material/ripple/Ripple;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "rememberUpdatedRippleInstance", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "rememberUpdatedRippleInstance-942rkJo", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class PlatformRipple extends Ripple {
    public static final int $stable = 0;

    public /* synthetic */ PlatformRipple(boolean z, float f, State state, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state);
    }

    private PlatformRipple(boolean bounded, float radius, State<Color> state) {
        super(bounded, radius, state, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006c, code lost:
    
        if (r25.changed(r19) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
    
        r4 = (r4 | r6) | r25.changed(r2);
        r15 = r25.rememberedValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0085, code lost:
    
        if (r4 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008d, code lost:
    
        if (r15 != androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0090, code lost:
    
        r6 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00aa, code lost:
    
        r6 = (androidx.compose.material.ripple.AndroidRippleIndicationInstance) r6;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b5, code lost:
    
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b7, code lost:
    
        androidx.compose.runtime.ComposerKt.traceEventEnd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ba, code lost:
    
        r25.endReplaceGroup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bf, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        r6 = new androidx.compose.material.ripple.AndroidRippleIndicationInstance(r21, r22, r23, r24, r2, null);
        r25.updateRememberedValue(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if ((r26 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 131072) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0050, code lost:
    
        if (r25.changed(r20) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    @Override // androidx.compose.material.ripple.Ripple
    /* renamed from: rememberUpdatedRippleInstance-942rkJo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.material.ripple.RippleIndicationInstance mo1416rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource r20, boolean r21, float r22, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r23, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            r19 = this;
            r0 = r25
            r1 = r26
            r2 = 331259447(0x13be9e37, float:4.8118755E-27)
            r0.startReplaceGroup(r2)
            java.lang.String r3 = "C(rememberUpdatedRippleInstance)P(2!1,3:c#ui.unit.Dp)93@3647L7,94@3671L138:Ripple.android.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1c
            r3 = -1
            java.lang.String r4 = "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:92)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r1, r3, r4)
        L1c:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 0
            r4 = 0
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            java.lang.Object r5 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            android.view.View r5 = (android.view.View) r5
            android.view.ViewGroup r2 = androidx.compose.material.ripple.Ripple_androidKt.access$findNearestViewGroup(r5)
            r3 = -598285110(0xffffffffdc56e4ca, float:-2.419488E17)
            java.lang.String r4 = "CC(remember):Ripple.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            r3 = r1 & 14
            r3 = r3 ^ 6
            r4 = 0
            r5 = 1
            r6 = 4
            if (r3 <= r6) goto L53
            r3 = r20
            boolean r7 = r0.changed(r3)
            if (r7 != 0) goto L59
            goto L55
        L53:
            r3 = r20
        L55:
            r7 = r1 & 6
            if (r7 != r6) goto L5b
        L59:
            r6 = r5
            goto L5c
        L5b:
            r6 = r4
        L5c:
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r1
            r8 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 ^ r8
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r7 <= r9) goto L6f
            r13 = r19
            boolean r7 = r0.changed(r13)
            if (r7 != 0) goto L75
            goto L71
        L6f:
            r13 = r19
        L71:
            r7 = r1 & r8
            if (r7 != r9) goto L76
        L75:
            r4 = r5
        L76:
            r4 = r4 | r6
            boolean r5 = r0.changed(r2)
            r4 = r4 | r5
            r5 = r25
            r14 = 0
            java.lang.Object r15 = r5.rememberedValue()
            r16 = 0
            if (r4 != 0) goto L92
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
            java.lang.Object r6 = r6.getEmpty()
            if (r15 != r6) goto L90
            goto L92
        L90:
            r6 = r15
            goto Laa
        L92:
            r17 = 0
            androidx.compose.material.ripple.AndroidRippleIndicationInstance r18 = new androidx.compose.material.ripple.AndroidRippleIndicationInstance
            r12 = 0
            r6 = r18
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r5.updateRememberedValue(r6)
        Laa:
            androidx.compose.material.ripple.AndroidRippleIndicationInstance r6 = (androidx.compose.material.ripple.AndroidRippleIndicationInstance) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Lba
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lba:
            r25.endReplaceGroup()
            androidx.compose.material.ripple.RippleIndicationInstance r6 = (androidx.compose.material.ripple.RippleIndicationInstance) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.PlatformRipple.mo1416rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource, boolean, float, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):androidx.compose.material.ripple.RippleIndicationInstance");
    }
}
