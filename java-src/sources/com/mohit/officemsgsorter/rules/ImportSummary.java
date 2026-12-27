package com.mohit.officemsgsorter.rules;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: WhatsAppChatImporter.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mohit/officemsgsorter/rules/ImportSummary;", "", "parsedMessages", "", "sinceCutoffCount", "matchedRulesCount", "newlySavedCount", "<init>", "(IIII)V", "getParsedMessages", "()I", "getSinceCutoffCount", "getMatchedRulesCount", "getNewlySavedCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final /* data */ class ImportSummary {
    public static final int $stable = 0;
    private final int matchedRulesCount;
    private final int newlySavedCount;
    private final int parsedMessages;
    private final int sinceCutoffCount;

    public static /* synthetic */ ImportSummary copy$default(ImportSummary importSummary, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = importSummary.parsedMessages;
        }
        if ((i5 & 2) != 0) {
            i2 = importSummary.sinceCutoffCount;
        }
        if ((i5 & 4) != 0) {
            i3 = importSummary.matchedRulesCount;
        }
        if ((i5 & 8) != 0) {
            i4 = importSummary.newlySavedCount;
        }
        return importSummary.copy(i, i2, i3, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getParsedMessages() {
        return this.parsedMessages;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSinceCutoffCount() {
        return this.sinceCutoffCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMatchedRulesCount() {
        return this.matchedRulesCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getNewlySavedCount() {
        return this.newlySavedCount;
    }

    public final ImportSummary copy(int parsedMessages, int sinceCutoffCount, int matchedRulesCount, int newlySavedCount) {
        return new ImportSummary(parsedMessages, sinceCutoffCount, matchedRulesCount, newlySavedCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportSummary)) {
            return false;
        }
        ImportSummary importSummary = (ImportSummary) other;
        return this.parsedMessages == importSummary.parsedMessages && this.sinceCutoffCount == importSummary.sinceCutoffCount && this.matchedRulesCount == importSummary.matchedRulesCount && this.newlySavedCount == importSummary.newlySavedCount;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.parsedMessages) * 31) + Integer.hashCode(this.sinceCutoffCount)) * 31) + Integer.hashCode(this.matchedRulesCount)) * 31) + Integer.hashCode(this.newlySavedCount);
    }

    public String toString() {
        return "ImportSummary(parsedMessages=" + this.parsedMessages + ", sinceCutoffCount=" + this.sinceCutoffCount + ", matchedRulesCount=" + this.matchedRulesCount + ", newlySavedCount=" + this.newlySavedCount + ")";
    }

    public ImportSummary(int parsedMessages, int sinceCutoffCount, int matchedRulesCount, int newlySavedCount) {
        this.parsedMessages = parsedMessages;
        this.sinceCutoffCount = sinceCutoffCount;
        this.matchedRulesCount = matchedRulesCount;
        this.newlySavedCount = newlySavedCount;
    }

    public final int getParsedMessages() {
        return this.parsedMessages;
    }

    public final int getSinceCutoffCount() {
        return this.sinceCutoffCount;
    }

    public final int getMatchedRulesCount() {
        return this.matchedRulesCount;
    }

    public final int getNewlySavedCount() {
        return this.newlySavedCount;
    }
}
