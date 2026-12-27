package com.mohit.officemsgsorter.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.ExtractedMessageHighlights;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import com.mohit.officemsgsorter.ui.theme.BucketVisualStyle;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$MessageCard$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ AnnotatedString $formattedBody;
    final /* synthetic */ MutableState<Boolean> $hasOverflow$delegate;
    final /* synthetic */ ExtractedMessageHighlights $highlights;
    final /* synthetic */ boolean $isDone;
    final /* synthetic */ boolean $isPinned;
    final /* synthetic */ SavedMessageEntity $item;
    final /* synthetic */ MutableState<Boolean> $justCopied$delegate;
    final /* synthetic */ Function1<String, Unit> $onCallPhone;
    final /* synthetic */ Function0<Unit> $onCopy;
    final /* synthetic */ Function0<Unit> $onDelete;
    final /* synthetic */ Function0<Unit> $onEditRemark;
    final /* synthetic */ Function1<String, Unit> $onOpenPhoto;
    final /* synthetic */ Function1<String, Unit> $onOpenTimeline;
    final /* synthetic */ Function0<Unit> $onShare;
    final /* synthetic */ Function0<Unit> $onToggleDone;
    final /* synthetic */ Function0<Unit> $onTogglePin;
    final /* synthetic */ File $photoFile;
    final /* synthetic */ State<ImageBitmap> $photoThumb$delegate;
    final /* synthetic */ String $remark;
    final /* synthetic */ BucketVisualStyle $style;
    final /* synthetic */ String $timeLabel;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$MessageCard$4(BucketVisualStyle bucketVisualStyle, ExtractedMessageHighlights extractedMessageHighlights, SavedMessageEntity savedMessageEntity, File file, Function1<? super String, Unit> function1, String str, Function0<Unit> function0, Function1<? super String, Unit> function12, boolean z, String str2, boolean z2, Function0<Unit> function02, Function1<? super String, Unit> function13, AnnotatedString annotatedString, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<? extends ImageBitmap> state, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, MutableState<Boolean> mutableState3) {
        this.$style = bucketVisualStyle;
        this.$highlights = extractedMessageHighlights;
        this.$item = savedMessageEntity;
        this.$photoFile = file;
        this.$onOpenPhoto = function1;
        this.$remark = str;
        this.$onEditRemark = function0;
        this.$onOpenTimeline = function12;
        this.$isDone = z;
        this.$timeLabel = str2;
        this.$isPinned = z2;
        this.$onTogglePin = function02;
        this.$onCallPhone = function13;
        this.$formattedBody = annotatedString;
        this.$expanded$delegate = mutableState;
        this.$hasOverflow$delegate = mutableState2;
        this.$photoThumb$delegate = state;
        this.$onToggleDone = function03;
        this.$onDelete = function04;
        this.$onShare = function05;
        this.$onCopy = function06;
        this.$justCopied$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0abc  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0adc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0c78  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0cd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0d0c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0d5b A[LOOP:0: B:147:0x0d55->B:149:0x0d5b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0dc4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0efb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0f07  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0f0d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x1119 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x1242  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x124e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x13b2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x13be  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x13f7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1562  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x1838  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x186b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x18d1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x1ba3  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x1baf  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x1be2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x1c7a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x1d20  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x1d2c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x1d65  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x1dd5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x1de9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x1f02  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x1f0e  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x1f47  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x1fbb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x20d5  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x20e1  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x2118  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x220d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x2222  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x222f  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x2245  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x226e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x22f8  */
    /* JADX WARN: Removed duplicated region for block: B:318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x224f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x2239  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x2225  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x2214  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x212e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x20e7  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x1fd3  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x1f5d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x1f14  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x1df3  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x1dd8  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x1d7b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x1d32  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x1c86  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x1bf8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x1bb3  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x1942  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x19ed  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x19f9  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x1a32  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x1a9c  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x1ad7  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x1ada  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x1aa3  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x1a48 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x19ff  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x1950  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x1881  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x183c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x17a2  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x140d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x13c4  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x1254  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x1086  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x09bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x081c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0535 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x03ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0961  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x09a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.runtime.Composer r189, int r190) {
        /*
            Method dump skipped, instructions count: 8956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$MessageCard$4.invoke(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(BucketVisualStyle $style, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float vPad = drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl(14));
        DrawScope.m4394drawRoundRectuAw5IA$default(drawBehind, $style.m6856getAccent0d7_KjU(), OffsetKt.Offset(drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl(8)), vPad), SizeKt.Size(drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl(4)), RangesKt.coerceAtLeast(Size.m3667getHeightimpl(drawBehind.mo4398getSizeNHjbRc()) - (2 * vPad), 0.0f)), CornerRadiusKt.CornerRadius$default(drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl(4)), 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$7$lambda$4$lambda$3$lambda$2(Function1 $onOpenTimeline, SavedMessageEntity $item) {
        $onOpenTimeline.invoke($item.getPrimaryId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$14$lambda$13$lambda$11$lambda$10(Function1 $onCallPhone, String $phone) {
        $onCallPhone.invoke($phone);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$16$lambda$15(Function1 $onOpenPhoto, File $photoFile) {
        String absolutePath = $photoFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        $onOpenPhoto.invoke(absolutePath);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$29$lambda$21$lambda$20(MutableState $expanded$delegate) {
        boolean MessageCard$lambda$346;
        MessageCard$lambda$346 = TsdDeskScreenKt.MessageCard$lambda$346($expanded$delegate);
        TsdDeskScreenKt.MessageCard$lambda$347($expanded$delegate, !MessageCard$lambda$346);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(Function0 $onCopy, MutableState $justCopied$delegate) {
        TsdDeskScreenKt.MessageCard$lambda$353($justCopied$delegate, true);
        $onCopy.invoke();
        return Unit.INSTANCE;
    }
}
