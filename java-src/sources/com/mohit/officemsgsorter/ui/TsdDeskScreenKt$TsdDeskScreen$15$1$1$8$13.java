package com.mohit.officemsgsorter.ui;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.rules.DutyShift;
import com.mohit.officemsgsorter.rules.MainBucket;
import com.mohit.officemsgsorter.storage.AppPrefs;
import com.mohit.officemsgsorter.storage.SavedMessageEntity;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TsdDeskScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$13 implements Function4<PagerScope, Integer, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $accessEnabled$delegate;
    final /* synthetic */ Map<String, List<SavedMessageEntity>> $bucketGroups;
    final /* synthetic */ EnumEntries<MainBucket> $buckets;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Set<Long>> $doneIds$delegate;
    final /* synthetic */ String $effectiveDateKey;
    final /* synthetic */ MutableState<String> $fullScreenPhotoPath$delegate;
    final /* synthetic */ MutableState<String> $groupKeyword$delegate;
    final /* synthetic */ MutableState<String> $manualDateKey$delegate;
    final /* synthetic */ List<LazyListState> $pageListStates;
    final /* synthetic */ MutableState<SavedMessageEntity> $pendingDelete$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingOnly$delegate;
    final /* synthetic */ MutableState<Set<Long>> $pinnedIds$delegate;
    final /* synthetic */ MutableState<Boolean> $pinnedOnly$delegate;
    final /* synthetic */ MutableState<SavedMessageEntity> $remarkTargetItem$delegate;
    final /* synthetic */ MutableState<Map<Long, String>> $remarksMap$delegate;
    final /* synthetic */ MutableState<String> $searchQuery$delegate;
    final /* synthetic */ MutableState<DutyShift> $selectedShift$delegate;
    final /* synthetic */ MutableState<String> $selectedSubChip$delegate;
    final /* synthetic */ MutableIntState $selectedTab$delegate;
    final /* synthetic */ boolean $showDateSections;
    final /* synthetic */ MutableState<String> $timelineTargetId$delegate;
    final /* synthetic */ String $todayKey;
    final /* synthetic */ String $yesterdayKey;

    /* JADX WARN: Multi-variable type inference failed */
    TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$13(EnumEntries<MainBucket> enumEntries, Map<String, ? extends List<SavedMessageEntity>> map, List<LazyListState> list, MutableIntState mutableIntState, MutableState<String> mutableState, String str, String str2, String str3, Context context, boolean z, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<DutyShift> mutableState7, MutableState<String> mutableState8, MutableState<Set<Long>> mutableState9, MutableState<Set<Long>> mutableState10, MutableState<Map<Long, String>> mutableState11, MutableState<SavedMessageEntity> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<SavedMessageEntity> mutableState15) {
        this.$buckets = enumEntries;
        this.$bucketGroups = map;
        this.$pageListStates = list;
        this.$selectedTab$delegate = mutableIntState;
        this.$selectedSubChip$delegate = mutableState;
        this.$effectiveDateKey = str;
        this.$todayKey = str2;
        this.$yesterdayKey = str3;
        this.$context = context;
        this.$showDateSections = z;
        this.$pendingOnly$delegate = mutableState2;
        this.$pinnedOnly$delegate = mutableState3;
        this.$groupKeyword$delegate = mutableState4;
        this.$accessEnabled$delegate = mutableState5;
        this.$manualDateKey$delegate = mutableState6;
        this.$selectedShift$delegate = mutableState7;
        this.$searchQuery$delegate = mutableState8;
        this.$pinnedIds$delegate = mutableState9;
        this.$doneIds$delegate = mutableState10;
        this.$remarksMap$delegate = mutableState11;
        this.$remarkTargetItem$delegate = mutableState12;
        this.$timelineTargetId$delegate = mutableState13;
        this.$fullScreenPhotoPath$delegate = mutableState14;
        this.$pendingDelete$delegate = mutableState15;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer, Integer num2) {
        invoke(pagerScope, num.intValue(), composer, num2.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0503 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0489 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.foundation.pager.PagerScope r65, int r66, androidx.compose.runtime.Composer r67, int r68) {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mohit.officemsgsorter.ui.TsdDeskScreenKt$TsdDeskScreen$15$1$1$8$13.invoke(androidx.compose.foundation.pager.PagerScope, int, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$3$lambda$2(MutableState $manualDateKey$delegate, MutableState $selectedShift$delegate, MutableState $pendingOnly$delegate, MutableState $pinnedOnly$delegate, MutableState $searchQuery$delegate, MutableState $selectedSubChip$delegate) {
        $manualDateKey$delegate.setValue("ALL_DATES");
        $selectedShift$delegate.setValue(DutyShift.ALL);
        TsdDeskScreenKt.TsdDeskScreen$lambda$37($pendingOnly$delegate, false);
        TsdDeskScreenKt.TsdDeskScreen$lambda$34($pinnedOnly$delegate, false);
        $searchQuery$delegate.setValue("");
        $selectedSubChip$delegate.setValue("ALL");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$5$lambda$4(Context $context) {
        $context.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$7$lambda$6(Context $context, MutableState $pinnedIds$delegate, long id) {
        $pinnedIds$delegate.setValue(AppPrefs.INSTANCE.togglePinnedId($context, id));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$9$lambda$8(Context $context, MutableState $doneIds$delegate, long id) {
        $doneIds$delegate.setValue(AppPrefs.INSTANCE.toggleDoneId($context, id));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$11$lambda$10(MutableState $remarkTargetItem$delegate, SavedMessageEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        $remarkTargetItem$delegate.setValue(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$13$lambda$12(MutableState $timelineTargetId$delegate, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        $timelineTargetId$delegate.setValue(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$15$lambda$14(MutableState $fullScreenPhotoPath$delegate, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        $fullScreenPhotoPath$delegate.setValue(path);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$17$lambda$16(Context $context, String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        TsdDeskScreenKt.dialPhoneNumber($context, phone);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$19$lambda$18(Context $context, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        TsdDeskScreenKt.copyToClipboard($context, body);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$21$lambda$20(Context $context, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        TsdDeskScreenKt.shareText($context, body);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$23$lambda$22(MutableState $pendingDelete$delegate, SavedMessageEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        $pendingDelete$delegate.setValue(item);
        return Unit.INSTANCE;
    }
}
