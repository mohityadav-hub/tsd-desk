package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WhatsAppChatImporter.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.mohit.officemsgsorter.rules.WhatsAppChatImporter", f = "WhatsAppChatImporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {123}, m = "importChatText", n = {"groupTitle", "dao", "entries", "recent", "entry", "matched", "saved", "savedAny"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2"})
/* loaded from: classes6.dex */
final class WhatsAppChatImporter$importChatText$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WhatsAppChatImporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WhatsAppChatImporter$importChatText$1(WhatsAppChatImporter whatsAppChatImporter, Continuation<? super WhatsAppChatImporter$importChatText$1> continuation) {
        super(continuation);
        this.this$0 = whatsAppChatImporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.importChatText(null, null, 0L, null, this);
    }
}
