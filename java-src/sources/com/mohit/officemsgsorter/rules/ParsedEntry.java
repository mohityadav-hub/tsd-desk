package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WhatsAppChatImporter.kt */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"com/mohit/officemsgsorter/rules/WhatsAppChatImporter$importChatText$ParsedEntry", "", "timestamp", "", "body", "", "<init>", "(JLjava/lang/String;)V", "getTimestamp", "()J", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "(JLjava/lang/String;)Lcom/mohit/officemsgsorter/rules/WhatsAppChatImporter$importChatText$ParsedEntry;", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* renamed from: com.mohit.officemsgsorter.rules.WhatsAppChatImporter$importChatText$ParsedEntry, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class ParsedEntry {
    private final String body;
    private final long timestamp;

    public static /* synthetic */ ParsedEntry copy$default(ParsedEntry parsedEntry, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = parsedEntry.timestamp;
        }
        if ((i & 2) != 0) {
            str = parsedEntry.body;
        }
        return parsedEntry.copy(j, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final ParsedEntry copy(long timestamp, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new ParsedEntry(timestamp, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedEntry)) {
            return false;
        }
        ParsedEntry parsedEntry = (ParsedEntry) other;
        return this.timestamp == parsedEntry.timestamp && Intrinsics.areEqual(this.body, parsedEntry.body);
    }

    public int hashCode() {
        return (Long.hashCode(this.timestamp) * 31) + this.body.hashCode();
    }

    public String toString() {
        return "ParsedEntry(timestamp=" + this.timestamp + ", body=" + this.body + ")";
    }

    public ParsedEntry(long timestamp, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.timestamp = timestamp;
        this.body = body;
    }

    public final String getBody() {
        return this.body;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
