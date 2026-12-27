package com.mohit.officemsgsorter.widget;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.mohit.officemsgsorter.widget.DeskWidgetProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DeskWidgetProvider.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.widget.DeskWidgetProvider$Companion", f = "DeskWidgetProvider.kt", i = {0, 0, 0}, l = {58}, m = "updateWidgets", n = {"context", "appWidgetManager", "appWidgetIds"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class DeskWidgetProvider$Companion$updateWidgets$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeskWidgetProvider.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeskWidgetProvider$Companion$updateWidgets$1(DeskWidgetProvider.Companion companion, Continuation<? super DeskWidgetProvider$Companion$updateWidgets$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateWidgets;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateWidgets = this.this$0.updateWidgets(null, null, null, this);
        return updateWidgets;
    }
}
