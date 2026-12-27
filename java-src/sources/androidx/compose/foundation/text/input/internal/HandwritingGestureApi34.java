package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: HandwritingGesture.android.kt */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J>\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00162\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J8\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0003J&\u0010\u001e\u001a\u00020\n*\u00020\u001d2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J0\u0010#\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010#\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0003J0\u0010(\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010(\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010&\u001a\u00020'H\u0003J&\u0010*\u001a\u00020\n*\u00020\u001d2\u0006\u0010+\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-JA\u0010.\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0002\b2J+\u0010.\u001a\u00020\u0004*\u00020\u001d2\u0006\u00103\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0002\b2J2\u00104\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002052\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00104\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002052\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J:\u00106\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00106\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002072\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J:\u00108\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u0001012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J&\u00108\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u0002092\u0006\u0010&\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0003J2\u0010:\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020;2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010:\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020;2\u0006\u0010&\u001a\u00020'H\u0003J2\u0010<\u001a\u00020\u0004*\u00020$2\u0006\u0010\u0005\u001a\u00020=2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003J\u001c\u0010<\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020=2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010>\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010>\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010?\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020)2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010?\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020)2\u0006\u0010&\u001a\u00020'H\u0003J-\u0010@\u001a\u00020\u0011*\u00020$2\u0006\u0010\u0005\u001a\u00020A2\b\u0010/\u001a\u0004\u0018\u00010\u00192\b\u0010B\u001a\u0004\u0018\u00010CH\u0001¢\u0006\u0002\bDJ+\u0010@\u001a\u00020\u0011*\u00020\u001d2\u0006\u00103\u001a\u00020A2\u0006\u0010&\u001a\u00020'2\b\u0010B\u001a\u0004\u0018\u00010CH\u0001¢\u0006\u0002\bDJ\u001e\u0010E\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020;2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010E\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020;2\u0006\u0010&\u001a\u00020'H\u0003J\u001e\u0010F\u001a\u00020\n*\u00020$2\u0006\u0010\u0005\u001a\u00020=2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0003J\u001c\u0010F\u001a\u00020\n*\u00020\u001d2\u0006\u0010\u0005\u001a\u00020=2\u0006\u0010&\u001a\u00020'H\u0003J\u0019\u0010G\u001a\u00020H*\u00020\u0004H\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006K"}, d2 = {"Landroidx/compose/foundation/text/input/internal/HandwritingGestureApi34;", "", "()V", "fallbackOnLegacyTextField", "", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "editCommandConsumer", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "", "performDeletionOnLegacyTextField", "range", "Landroidx/compose/ui/text/TextRange;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "adjustRange", "", "performDeletionOnLegacyTextField-vJH6DeI", "(JLandroidx/compose/ui/text/AnnotatedString;ZLkotlin/jvm/functions/Function1;)V", "performInsertionOnLegacyTextField", "offset", "", "performSelectionOnLegacyTextField", "textSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "performSelectionOnLegacyTextField-8ffj60Q", "(JLandroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function1;)V", "fallback", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "highlightRange", "type", "Landroidx/compose/foundation/text/input/TextHighlightType;", "highlightRange-XJREzCE", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JI)V", "performDeleteGesture", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "Landroid/view/inputmethod/DeleteGesture;", "layoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "performDeleteRangeGesture", "Landroid/view/inputmethod/DeleteRangeGesture;", "performDeletion", "rangeInTransformedText", "performDeletion-Sb-Bc2M", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JZ)V", "performHandwritingGesture", "textFieldSelectionManager", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "performHandwritingGesture$foundation_release", "handwritingGesture", "performInsertGesture", "Landroid/view/inputmethod/InsertGesture;", "performJoinOrSplitGesture", "Landroid/view/inputmethod/JoinOrSplitGesture;", "performRemoveSpaceGesture", "Landroid/view/inputmethod/RemoveSpaceGesture;", "performSelectGesture", "Landroid/view/inputmethod/SelectGesture;", "performSelectRangeGesture", "Landroid/view/inputmethod/SelectRangeGesture;", "previewDeleteGesture", "previewDeleteRangeGesture", "previewHandwritingGesture", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "previewHandwritingGesture$foundation_release", "previewSelectGesture", "previewSelectRangeGesture", "toTextGranularity", "Landroidx/compose/ui/text/TextGranularity;", "toTextGranularity-NUwxegE", "(I)I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class HandwritingGestureApi34 {
    public static final int $stable = 0;
    public static final HandwritingGestureApi34 INSTANCE = new HandwritingGestureApi34();

    private HandwritingGestureApi34() {
    }

    public final int performHandwritingGesture$foundation_release(TransformedTextFieldState $this$performHandwritingGesture, HandwritingGesture handwritingGesture, TextLayoutState layoutState, ViewConfiguration viewConfiguration) {
        if (handwritingGesture instanceof SelectGesture) {
            return performSelectGesture($this$performHandwritingGesture, (SelectGesture) handwritingGesture, layoutState);
        }
        if (handwritingGesture instanceof DeleteGesture) {
            return performDeleteGesture($this$performHandwritingGesture, (DeleteGesture) handwritingGesture, layoutState);
        }
        if (handwritingGesture instanceof SelectRangeGesture) {
            return performSelectRangeGesture($this$performHandwritingGesture, (SelectRangeGesture) handwritingGesture, layoutState);
        }
        if (handwritingGesture instanceof DeleteRangeGesture) {
            return performDeleteRangeGesture($this$performHandwritingGesture, (DeleteRangeGesture) handwritingGesture, layoutState);
        }
        if (handwritingGesture instanceof JoinOrSplitGesture) {
            return performJoinOrSplitGesture($this$performHandwritingGesture, (JoinOrSplitGesture) handwritingGesture, layoutState, viewConfiguration);
        }
        if (handwritingGesture instanceof InsertGesture) {
            return performInsertGesture($this$performHandwritingGesture, (InsertGesture) handwritingGesture, layoutState, viewConfiguration);
        }
        if (handwritingGesture instanceof RemoveSpaceGesture) {
            return performRemoveSpaceGesture($this$performHandwritingGesture, (RemoveSpaceGesture) handwritingGesture, layoutState, viewConfiguration);
        }
        return 2;
    }

    public final boolean previewHandwritingGesture$foundation_release(final TransformedTextFieldState $this$previewHandwritingGesture, PreviewableHandwritingGesture handwritingGesture, TextLayoutState layoutState, CancellationSignal cancellationSignal) {
        if (handwritingGesture instanceof SelectGesture) {
            previewSelectGesture($this$previewHandwritingGesture, (SelectGesture) handwritingGesture, layoutState);
        } else if (handwritingGesture instanceof DeleteGesture) {
            previewDeleteGesture($this$previewHandwritingGesture, (DeleteGesture) handwritingGesture, layoutState);
        } else if (handwritingGesture instanceof SelectRangeGesture) {
            previewSelectRangeGesture($this$previewHandwritingGesture, (SelectRangeGesture) handwritingGesture, layoutState);
        } else {
            if (!(handwritingGesture instanceof DeleteRangeGesture)) {
                return false;
            }
            previewDeleteRangeGesture($this$previewHandwritingGesture, (DeleteRangeGesture) handwritingGesture, layoutState);
        }
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda1
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    HandwritingGestureApi34.previewHandwritingGesture$lambda$1(TransformedTextFieldState.this);
                }
            });
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$1(TransformedTextFieldState $this_previewHandwritingGesture) {
        TextFieldState $this$iv$iv = $this_previewHandwritingGesture.textFieldState;
        InputTransformation inputTransformation$iv$iv = $this_previewHandwritingGesture.inputTransformation;
        TextFieldEditUndoBehavior undoBehavior$iv$iv = TextFieldEditUndoBehavior.MergeIfPossible;
        $this$iv$iv.getMainBuffer().getChangeTracker().clearChanges();
        EditingBuffer $this$previewHandwritingGesture_u24lambda_u241_u24lambda_u240 = $this$iv$iv.getMainBuffer();
        $this$previewHandwritingGesture_u24lambda_u241_u24lambda_u240.clearHighlight();
        $this$iv$iv.commitEditAsUser(inputTransformation$iv$iv, true, undoBehavior$iv$iv);
    }

    private final int performSelectGesture(TransformedTextFieldState $this$performSelectGesture, SelectGesture gesture, TextLayoutState layoutState) {
        long rangeInTransformedText;
        rangeInTransformedText = HandwritingGesture_androidKt.m1172getRangeForScreenRectOH9lIzo(layoutState, RectHelper_androidKt.toComposeRect(gesture.getSelectionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(rangeInTransformedText)) {
            return INSTANCE.fallback($this$performSelectGesture, gesture);
        }
        $this$performSelectGesture.m1235selectCharsIn5zctL8(rangeInTransformedText);
        return 1;
    }

    private final void previewSelectGesture(TransformedTextFieldState $this$previewSelectGesture, SelectGesture gesture, TextLayoutState layoutState) {
        long m1172getRangeForScreenRectOH9lIzo;
        m1172getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1172getRangeForScreenRectOH9lIzo(layoutState, RectHelper_androidKt.toComposeRect(gesture.getSelectionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        m1150highlightRangeXJREzCE($this$previewSelectGesture, m1172getRangeForScreenRectOH9lIzo, TextHighlightType.INSTANCE.m1123getHandwritingSelectPreviewsxJuwY());
    }

    private final int performDeleteGesture(TransformedTextFieldState $this$performDeleteGesture, DeleteGesture gesture, TextLayoutState layoutState) {
        long rangeInTransformedText;
        int granularity = m1154toTextGranularityNUwxegE(gesture.getGranularity());
        rangeInTransformedText = HandwritingGesture_androidKt.m1172getRangeForScreenRectOH9lIzo(layoutState, RectHelper_androidKt.toComposeRect(gesture.getDeletionArea()), granularity, TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(rangeInTransformedText)) {
            return INSTANCE.fallback($this$performDeleteGesture, gesture);
        }
        m1151performDeletionSbBc2M($this$performDeleteGesture, rangeInTransformedText, TextGranularity.m5747equalsimpl0(granularity, TextGranularity.INSTANCE.m5752getWordDRrd7Zo()));
        return 1;
    }

    private final void previewDeleteGesture(TransformedTextFieldState $this$previewDeleteGesture, DeleteGesture gesture, TextLayoutState layoutState) {
        long m1172getRangeForScreenRectOH9lIzo;
        m1172getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1172getRangeForScreenRectOH9lIzo(layoutState, RectHelper_androidKt.toComposeRect(gesture.getDeletionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        m1150highlightRangeXJREzCE($this$previewDeleteGesture, m1172getRangeForScreenRectOH9lIzo, TextHighlightType.INSTANCE.m1122getHandwritingDeletePreviewsxJuwY());
    }

    private final int performSelectRangeGesture(TransformedTextFieldState $this$performSelectRangeGesture, SelectRangeGesture gesture, TextLayoutState layoutState) {
        long rangeInTransformedText;
        rangeInTransformedText = HandwritingGesture_androidKt.m1174getRangeForScreenRectsO048IG0(layoutState, RectHelper_androidKt.toComposeRect(gesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getSelectionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(rangeInTransformedText)) {
            return INSTANCE.fallback($this$performSelectRangeGesture, gesture);
        }
        $this$performSelectRangeGesture.m1235selectCharsIn5zctL8(rangeInTransformedText);
        return 1;
    }

    private final void previewSelectRangeGesture(TransformedTextFieldState $this$previewSelectRangeGesture, SelectRangeGesture gesture, TextLayoutState layoutState) {
        long m1174getRangeForScreenRectsO048IG0;
        m1174getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1174getRangeForScreenRectsO048IG0(layoutState, RectHelper_androidKt.toComposeRect(gesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getSelectionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        m1150highlightRangeXJREzCE($this$previewSelectRangeGesture, m1174getRangeForScreenRectsO048IG0, TextHighlightType.INSTANCE.m1123getHandwritingSelectPreviewsxJuwY());
    }

    private final int performDeleteRangeGesture(TransformedTextFieldState $this$performDeleteRangeGesture, DeleteRangeGesture gesture, TextLayoutState layoutState) {
        long rangeInTransformedText;
        int granularity = m1154toTextGranularityNUwxegE(gesture.getGranularity());
        rangeInTransformedText = HandwritingGesture_androidKt.m1174getRangeForScreenRectsO048IG0(layoutState, RectHelper_androidKt.toComposeRect(gesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getDeletionEndArea()), granularity, TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(rangeInTransformedText)) {
            return INSTANCE.fallback($this$performDeleteRangeGesture, gesture);
        }
        m1151performDeletionSbBc2M($this$performDeleteRangeGesture, rangeInTransformedText, TextGranularity.m5747equalsimpl0(granularity, TextGranularity.INSTANCE.m5752getWordDRrd7Zo()));
        return 1;
    }

    private final void previewDeleteRangeGesture(TransformedTextFieldState $this$previewDeleteRangeGesture, DeleteRangeGesture gesture, TextLayoutState layoutState) {
        long m1174getRangeForScreenRectsO048IG0;
        m1174getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1174getRangeForScreenRectsO048IG0(layoutState, RectHelper_androidKt.toComposeRect(gesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getDeletionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        m1150highlightRangeXJREzCE($this$previewDeleteRangeGesture, m1174getRangeForScreenRectsO048IG0, TextHighlightType.INSTANCE.m1122getHandwritingDeletePreviewsxJuwY());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int performJoinOrSplitGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r17, android.view.inputmethod.JoinOrSplitGesture r18, androidx.compose.foundation.text.input.internal.TextLayoutState r19, androidx.compose.ui.platform.ViewConfiguration r20) {
        /*
            r16 = this;
            r0 = r16
            r9 = r17
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r17.getOutputText()
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r17.getUntransformedText()
            if (r1 == r2) goto L10
            r1 = 3
            return r1
        L10:
            android.graphics.PointF r1 = r18.getJoinOrSplitPoint()
            long r1 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$toOffset(r1)
            r10 = r19
            r11 = r20
            int r12 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.m1157access$getOffsetForHandwritingGestured4ec7I(r10, r1, r11)
            r1 = -1
            if (r12 == r1) goto L61
            androidx.compose.ui.text.TextLayoutResult r1 = r19.getLayoutResult()
            r13 = 1
            r2 = 0
            if (r1 == 0) goto L35
            boolean r1 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$isBiDiBoundary(r1, r12)
            if (r1 != r13) goto L35
            r1 = r13
            goto L36
        L35:
            r1 = r2
        L36:
            if (r1 == 0) goto L39
            goto L61
        L39:
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r17.getVisualText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            long r14 = androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt.access$rangeOfWhitespaces(r1, r12)
            boolean r1 = androidx.compose.ui.text.TextRange.m5781getCollapsedimpl(r14)
            if (r1 == 0) goto L5a
            java.lang.String r1 = " "
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            r1 = r17
            r3 = r14
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1228replaceTextM8tDOmk$default(r1, r2, r3, r5, r6, r7, r8)
            goto L60
        L5a:
            r0.m1151performDeletionSbBc2M(r9, r14, r2)
        L60:
            return r13
        L61:
            r1 = r18
            android.view.inputmethod.HandwritingGesture r1 = (android.view.inputmethod.HandwritingGesture) r1
            int r1 = r0.fallback(r9, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.performJoinOrSplitGesture(androidx.compose.foundation.text.input.internal.TransformedTextFieldState, android.view.inputmethod.JoinOrSplitGesture, androidx.compose.foundation.text.input.internal.TextLayoutState, androidx.compose.ui.platform.ViewConfiguration):int");
    }

    private final int performInsertGesture(TransformedTextFieldState $this$performInsertGesture, InsertGesture gesture, TextLayoutState layoutState, ViewConfiguration viewConfiguration) {
        long offset;
        int offset2;
        offset = HandwritingGesture_androidKt.toOffset(gesture.getInsertionPoint());
        offset2 = HandwritingGesture_androidKt.m1167getOffsetForHandwritingGestured4ec7I(layoutState, offset, viewConfiguration);
        if (offset2 == -1) {
            return fallback($this$performInsertGesture, gesture);
        }
        TransformedTextFieldState.m1228replaceTextM8tDOmk$default($this$performInsertGesture, gesture.getTextToInsert(), TextRangeKt.TextRange(offset2), null, false, 12, null);
        return 1;
    }

    private final int performRemoveSpaceGesture(TransformedTextFieldState $this$performRemoveSpaceGesture, RemoveSpaceGesture gesture, TextLayoutState layoutState, ViewConfiguration viewConfiguration) {
        long offset;
        long offset2;
        long $this$performRemoveSpaceGesture_u24lambda_u246;
        TextLayoutResult layoutResult = layoutState.getLayoutResult();
        offset = HandwritingGesture_androidKt.toOffset(gesture.getStartPoint());
        offset2 = HandwritingGesture_androidKt.toOffset(gesture.getEndPoint());
        $this$performRemoveSpaceGesture_u24lambda_u246 = HandwritingGesture_androidKt.m1169getRangeForRemoveSpaceGesture5iVPX68(layoutResult, offset, offset2, layoutState.getTextLayoutNodeCoordinates(), viewConfiguration);
        if (TextRange.m5781getCollapsedimpl($this$performRemoveSpaceGesture_u24lambda_u246)) {
            return INSTANCE.fallback($this$performRemoveSpaceGesture, gesture);
        }
        final Ref.IntRef firstMatchStart = new Ref.IntRef();
        firstMatchStart.element = -1;
        final Ref.IntRef lastMatchEnd = new Ref.IntRef();
        lastMatchEnd.element = -1;
        String newText = new Regex("\\s+").replace(TextRangeKt.m5794substringFDrldGo($this$performRemoveSpaceGesture.getVisualText(), $this$performRemoveSpaceGesture_u24lambda_u246), new Function1<MatchResult, CharSequence>() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult it) {
                if (Ref.IntRef.this.element == -1) {
                    Ref.IntRef.this.element = it.getRange().getFirst();
                }
                lastMatchEnd.element = it.getRange().getLast() + 1;
                return "";
            }
        });
        if (firstMatchStart.element == -1 || lastMatchEnd.element == -1) {
            return fallback($this$performRemoveSpaceGesture, gesture);
        }
        long finalRange = TextRangeKt.TextRange(TextRange.m5787getStartimpl($this$performRemoveSpaceGesture_u24lambda_u246) + firstMatchStart.element, TextRange.m5787getStartimpl($this$performRemoveSpaceGesture_u24lambda_u246) + lastMatchEnd.element);
        String finalNewText = newText.substring(firstMatchStart.element, newText.length() - (TextRange.m5783getLengthimpl($this$performRemoveSpaceGesture_u24lambda_u246) - lastMatchEnd.element));
        Intrinsics.checkNotNullExpressionValue(finalNewText, "this as java.lang.String…ing(startIndex, endIndex)");
        TransformedTextFieldState.m1228replaceTextM8tDOmk$default($this$performRemoveSpaceGesture, finalNewText, finalRange, null, false, 12, null);
        return 1;
    }

    /* renamed from: performDeletion-Sb-Bc2M, reason: not valid java name */
    private final void m1151performDeletionSbBc2M(TransformedTextFieldState $this$performDeletion_u2dSb_u2dBc2M, long rangeInTransformedText, boolean adjustRange) {
        long finalRange;
        long m1163adjustHandwritingDeleteGestureRange72CqOWE;
        if (adjustRange) {
            m1163adjustHandwritingDeleteGestureRange72CqOWE = HandwritingGesture_androidKt.m1163adjustHandwritingDeleteGestureRange72CqOWE(rangeInTransformedText, $this$performDeletion_u2dSb_u2dBc2M.getVisualText());
            finalRange = m1163adjustHandwritingDeleteGestureRange72CqOWE;
        } else {
            finalRange = rangeInTransformedText;
        }
        TransformedTextFieldState.m1228replaceTextM8tDOmk$default($this$performDeletion_u2dSb_u2dBc2M, "", finalRange, null, false, 12, null);
    }

    private final int fallback(TransformedTextFieldState $this$fallback, HandwritingGesture gesture) {
        TextFieldState $this$iv$iv = $this$fallback.textFieldState;
        InputTransformation inputTransformation$iv$iv = $this$fallback.inputTransformation;
        TextFieldEditUndoBehavior undoBehavior$iv$iv = TextFieldEditUndoBehavior.MergeIfPossible;
        $this$iv$iv.getMainBuffer().getChangeTracker().clearChanges();
        EditingBuffer $this$fallback_u24lambda_u247 = $this$iv$iv.getMainBuffer();
        $this$fallback_u24lambda_u247.clearHighlight();
        $this$iv$iv.commitEditAsUser(inputTransformation$iv$iv, true, undoBehavior$iv$iv);
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        TransformedTextFieldState.replaceSelectedText$default($this$fallback, fallbackText, true, null, 4, null);
        return 5;
    }

    /* renamed from: highlightRange-XJREzCE, reason: not valid java name */
    private final void m1150highlightRangeXJREzCE(TransformedTextFieldState $this$highlightRange_u2dXJREzCE, long range, int type) {
        if (TextRange.m5781getCollapsedimpl(range)) {
            TextFieldState $this$iv$iv = $this$highlightRange_u2dXJREzCE.textFieldState;
            InputTransformation inputTransformation$iv$iv = $this$highlightRange_u2dXJREzCE.inputTransformation;
            TextFieldEditUndoBehavior undoBehavior$iv$iv = TextFieldEditUndoBehavior.MergeIfPossible;
            $this$iv$iv.getMainBuffer().getChangeTracker().clearChanges();
            EditingBuffer $this$highlightRange_XJREzCE_u24lambda_u248 = $this$iv$iv.getMainBuffer();
            $this$highlightRange_XJREzCE_u24lambda_u248.clearHighlight();
            $this$iv$iv.commitEditAsUser(inputTransformation$iv$iv, true, undoBehavior$iv$iv);
            return;
        }
        $this$highlightRange_u2dXJREzCE.m1229highlightCharsIn7RAjNK8(type, range);
    }

    public final int performHandwritingGesture$foundation_release(LegacyTextFieldState $this$performHandwritingGesture, HandwritingGesture gesture, TextFieldSelectionManager textFieldSelectionManager, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString text = $this$performHandwritingGesture.getUntransformedText();
        if (text == null) {
            return 3;
        }
        TextLayoutResultProxy layoutResult = $this$performHandwritingGesture.getLayoutResult();
        if (!Intrinsics.areEqual(text, (layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (gesture instanceof SelectGesture) {
            return performSelectGesture($this$performHandwritingGesture, (SelectGesture) gesture, textFieldSelectionManager, function1);
        }
        if (gesture instanceof DeleteGesture) {
            return performDeleteGesture($this$performHandwritingGesture, (DeleteGesture) gesture, text, function1);
        }
        if (gesture instanceof SelectRangeGesture) {
            return performSelectRangeGesture($this$performHandwritingGesture, (SelectRangeGesture) gesture, textFieldSelectionManager, function1);
        }
        if (gesture instanceof DeleteRangeGesture) {
            return performDeleteRangeGesture($this$performHandwritingGesture, (DeleteRangeGesture) gesture, text, function1);
        }
        if (gesture instanceof JoinOrSplitGesture) {
            return performJoinOrSplitGesture($this$performHandwritingGesture, (JoinOrSplitGesture) gesture, text, viewConfiguration, function1);
        }
        if (gesture instanceof InsertGesture) {
            return performInsertGesture($this$performHandwritingGesture, (InsertGesture) gesture, viewConfiguration, function1);
        }
        if (gesture instanceof RemoveSpaceGesture) {
            return performRemoveSpaceGesture($this$performHandwritingGesture, (RemoveSpaceGesture) gesture, text, viewConfiguration, function1);
        }
        return 2;
    }

    public final boolean previewHandwritingGesture$foundation_release(LegacyTextFieldState $this$previewHandwritingGesture, PreviewableHandwritingGesture gesture, final TextFieldSelectionManager textFieldSelectionManager, CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString text = $this$previewHandwritingGesture.getUntransformedText();
        if (text == null) {
            return false;
        }
        TextLayoutResultProxy layoutResult = $this$previewHandwritingGesture.getLayoutResult();
        if (!Intrinsics.areEqual(text, (layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (gesture instanceof SelectGesture) {
            previewSelectGesture($this$previewHandwritingGesture, (SelectGesture) gesture, textFieldSelectionManager);
        } else if (gesture instanceof DeleteGesture) {
            previewDeleteGesture($this$previewHandwritingGesture, (DeleteGesture) gesture, textFieldSelectionManager);
        } else if (gesture instanceof SelectRangeGesture) {
            previewSelectRangeGesture($this$previewHandwritingGesture, (SelectRangeGesture) gesture, textFieldSelectionManager);
        } else {
            if (!(gesture instanceof DeleteRangeGesture)) {
                return false;
            }
            previewDeleteRangeGesture($this$previewHandwritingGesture, (DeleteRangeGesture) gesture, textFieldSelectionManager);
        }
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda0
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    HandwritingGestureApi34.previewHandwritingGesture$lambda$9(TextFieldSelectionManager.this);
                }
            });
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$9(TextFieldSelectionManager $textFieldSelectionManager) {
        if ($textFieldSelectionManager != null) {
            $textFieldSelectionManager.clearPreviewHighlight$foundation_release();
        }
    }

    private final int performSelectGesture(LegacyTextFieldState $this$performSelectGesture, SelectGesture gesture, TextFieldSelectionManager textSelectionManager, Function1<? super EditCommand, Unit> function1) {
        long range;
        range = HandwritingGesture_androidKt.m1171getRangeForScreenRectOH9lIzo($this$performSelectGesture, RectHelper_androidKt.toComposeRect(gesture.getSelectionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(range)) {
            return INSTANCE.fallbackOnLegacyTextField(gesture, function1);
        }
        m1153performSelectionOnLegacyTextField8ffj60Q(range, textSelectionManager, function1);
        return 1;
    }

    private final void previewSelectGesture(LegacyTextFieldState $this$previewSelectGesture, SelectGesture gesture, TextFieldSelectionManager textFieldSelectionManager) {
        long m1171getRangeForScreenRectOH9lIzo;
        if (textFieldSelectionManager != null) {
            m1171getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1171getRangeForScreenRectOH9lIzo($this$previewSelectGesture, RectHelper_androidKt.toComposeRect(gesture.getSelectionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
            textFieldSelectionManager.m1406setSelectionPreviewHighlight5zctL8$foundation_release(m1171getRangeForScreenRectOH9lIzo);
        }
    }

    private final int performDeleteGesture(LegacyTextFieldState $this$performDeleteGesture, DeleteGesture gesture, AnnotatedString text, Function1<? super EditCommand, Unit> function1) {
        long range;
        int granularity = m1154toTextGranularityNUwxegE(gesture.getGranularity());
        range = HandwritingGesture_androidKt.m1171getRangeForScreenRectOH9lIzo($this$performDeleteGesture, RectHelper_androidKt.toComposeRect(gesture.getDeletionArea()), granularity, TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(range)) {
            return INSTANCE.fallbackOnLegacyTextField(gesture, function1);
        }
        m1152performDeletionOnLegacyTextFieldvJH6DeI(range, text, TextGranularity.m5747equalsimpl0(granularity, TextGranularity.INSTANCE.m5752getWordDRrd7Zo()), function1);
        return 1;
    }

    private final void previewDeleteGesture(LegacyTextFieldState $this$previewDeleteGesture, DeleteGesture gesture, TextFieldSelectionManager textFieldSelectionManager) {
        long m1171getRangeForScreenRectOH9lIzo;
        if (textFieldSelectionManager != null) {
            m1171getRangeForScreenRectOH9lIzo = HandwritingGesture_androidKt.m1171getRangeForScreenRectOH9lIzo($this$previewDeleteGesture, RectHelper_androidKt.toComposeRect(gesture.getDeletionArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
            textFieldSelectionManager.m1405setDeletionPreviewHighlight5zctL8$foundation_release(m1171getRangeForScreenRectOH9lIzo);
        }
    }

    private final int performSelectRangeGesture(LegacyTextFieldState $this$performSelectRangeGesture, SelectRangeGesture gesture, TextFieldSelectionManager textSelectionManager, Function1<? super EditCommand, Unit> function1) {
        long range;
        range = HandwritingGesture_androidKt.m1173getRangeForScreenRectsO048IG0($this$performSelectRangeGesture, RectHelper_androidKt.toComposeRect(gesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getSelectionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(range)) {
            return INSTANCE.fallbackOnLegacyTextField(gesture, function1);
        }
        m1153performSelectionOnLegacyTextField8ffj60Q(range, textSelectionManager, function1);
        return 1;
    }

    private final void previewSelectRangeGesture(LegacyTextFieldState $this$previewSelectRangeGesture, SelectRangeGesture gesture, TextFieldSelectionManager textFieldSelectionManager) {
        long m1173getRangeForScreenRectsO048IG0;
        if (textFieldSelectionManager != null) {
            m1173getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1173getRangeForScreenRectsO048IG0($this$previewSelectRangeGesture, RectHelper_androidKt.toComposeRect(gesture.getSelectionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getSelectionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
            textFieldSelectionManager.m1406setSelectionPreviewHighlight5zctL8$foundation_release(m1173getRangeForScreenRectsO048IG0);
        }
    }

    private final int performDeleteRangeGesture(LegacyTextFieldState $this$performDeleteRangeGesture, DeleteRangeGesture gesture, AnnotatedString text, Function1<? super EditCommand, Unit> function1) {
        long range;
        int granularity = m1154toTextGranularityNUwxegE(gesture.getGranularity());
        range = HandwritingGesture_androidKt.m1173getRangeForScreenRectsO048IG0($this$performDeleteRangeGesture, RectHelper_androidKt.toComposeRect(gesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getDeletionEndArea()), granularity, TextInclusionStrategy.INSTANCE.getContainsCenter());
        if (TextRange.m5781getCollapsedimpl(range)) {
            return INSTANCE.fallbackOnLegacyTextField(gesture, function1);
        }
        m1152performDeletionOnLegacyTextFieldvJH6DeI(range, text, TextGranularity.m5747equalsimpl0(granularity, TextGranularity.INSTANCE.m5752getWordDRrd7Zo()), function1);
        return 1;
    }

    private final void previewDeleteRangeGesture(LegacyTextFieldState $this$previewDeleteRangeGesture, DeleteRangeGesture gesture, TextFieldSelectionManager textFieldSelectionManager) {
        long m1173getRangeForScreenRectsO048IG0;
        if (textFieldSelectionManager != null) {
            m1173getRangeForScreenRectsO048IG0 = HandwritingGesture_androidKt.m1173getRangeForScreenRectsO048IG0($this$previewDeleteRangeGesture, RectHelper_androidKt.toComposeRect(gesture.getDeletionStartArea()), RectHelper_androidKt.toComposeRect(gesture.getDeletionEndArea()), m1154toTextGranularityNUwxegE(gesture.getGranularity()), TextInclusionStrategy.INSTANCE.getContainsCenter());
            textFieldSelectionManager.m1405setDeletionPreviewHighlight5zctL8$foundation_release(m1173getRangeForScreenRectsO048IG0);
        }
    }

    private final int performJoinOrSplitGesture(LegacyTextFieldState $this$performJoinOrSplitGesture, JoinOrSplitGesture gesture, AnnotatedString text, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        long offset;
        int offset2;
        long range;
        TextLayoutResult value;
        boolean isBiDiBoundary;
        if (viewConfiguration != null) {
            offset = HandwritingGesture_androidKt.toOffset(gesture.getJoinOrSplitPoint());
            offset2 = HandwritingGesture_androidKt.m1166getOffsetForHandwritingGestured4ec7I($this$performJoinOrSplitGesture, offset, viewConfiguration);
            if (offset2 != -1) {
                TextLayoutResultProxy layoutResult = $this$performJoinOrSplitGesture.getLayoutResult();
                boolean z = false;
                if (layoutResult != null && (value = layoutResult.getValue()) != null) {
                    isBiDiBoundary = HandwritingGesture_androidKt.isBiDiBoundary(value, offset2);
                    if (isBiDiBoundary) {
                        z = true;
                    }
                }
                if (!z) {
                    range = HandwritingGesture_androidKt.rangeOfWhitespaces(text, offset2);
                    if (TextRange.m5781getCollapsedimpl(range)) {
                        performInsertionOnLegacyTextField(TextRange.m5787getStartimpl(range), " ", function1);
                    } else {
                        m1152performDeletionOnLegacyTextFieldvJH6DeI(range, text, false, function1);
                    }
                    return 1;
                }
            }
            return fallbackOnLegacyTextField(gesture, function1);
        }
        return fallbackOnLegacyTextField(gesture, function1);
    }

    private final int performInsertGesture(LegacyTextFieldState $this$performInsertGesture, InsertGesture gesture, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        long offset;
        int offset2;
        TextLayoutResult value;
        boolean isBiDiBoundary;
        if (viewConfiguration != null) {
            offset = HandwritingGesture_androidKt.toOffset(gesture.getInsertionPoint());
            offset2 = HandwritingGesture_androidKt.m1166getOffsetForHandwritingGestured4ec7I($this$performInsertGesture, offset, viewConfiguration);
            if (offset2 != -1) {
                TextLayoutResultProxy layoutResult = $this$performInsertGesture.getLayoutResult();
                boolean z = false;
                if (layoutResult != null && (value = layoutResult.getValue()) != null) {
                    isBiDiBoundary = HandwritingGesture_androidKt.isBiDiBoundary(value, offset2);
                    if (isBiDiBoundary) {
                        z = true;
                    }
                }
                if (!z) {
                    performInsertionOnLegacyTextField(offset2, gesture.getTextToInsert(), function1);
                    return 1;
                }
            }
            return fallbackOnLegacyTextField(gesture, function1);
        }
        return fallbackOnLegacyTextField(gesture, function1);
    }

    private final int performRemoveSpaceGesture(LegacyTextFieldState $this$performRemoveSpaceGesture, RemoveSpaceGesture gesture, AnnotatedString text, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        long offset;
        long offset2;
        long range;
        EditCommand compoundEditCommand;
        TextLayoutResultProxy layoutResult = $this$performRemoveSpaceGesture.getLayoutResult();
        TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
        offset = HandwritingGesture_androidKt.toOffset(gesture.getStartPoint());
        offset2 = HandwritingGesture_androidKt.toOffset(gesture.getEndPoint());
        range = HandwritingGesture_androidKt.m1169getRangeForRemoveSpaceGesture5iVPX68(value, offset, offset2, $this$performRemoveSpaceGesture.getLayoutCoordinates(), viewConfiguration);
        if (TextRange.m5781getCollapsedimpl(range)) {
            return INSTANCE.fallbackOnLegacyTextField(gesture, function1);
        }
        final Ref.IntRef firstMatchStart = new Ref.IntRef();
        firstMatchStart.element = -1;
        final Ref.IntRef lastMatchEnd = new Ref.IntRef();
        lastMatchEnd.element = -1;
        String newText = new Regex("\\s+").replace(TextRangeKt.m5794substringFDrldGo(text, range), new Function1<MatchResult, CharSequence>() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult it) {
                if (Ref.IntRef.this.element == -1) {
                    Ref.IntRef.this.element = it.getRange().getFirst();
                }
                lastMatchEnd.element = it.getRange().getLast() + 1;
                return "";
            }
        });
        if (firstMatchStart.element == -1 || lastMatchEnd.element == -1) {
            return fallbackOnLegacyTextField(gesture, function1);
        }
        int replacedRangeStart = TextRange.m5787getStartimpl(range) + firstMatchStart.element;
        int replacedRangeEnd = TextRange.m5787getStartimpl(range) + lastMatchEnd.element;
        String finalNewText = newText.substring(firstMatchStart.element, newText.length() - (TextRange.m5783getLengthimpl(range) - lastMatchEnd.element));
        Intrinsics.checkNotNullExpressionValue(finalNewText, "this as java.lang.String…ing(startIndex, endIndex)");
        compoundEditCommand = HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(replacedRangeStart, replacedRangeEnd), new CommitTextCommand(finalNewText, 1));
        function1.invoke(compoundEditCommand);
        return 1;
    }

    private final void performInsertionOnLegacyTextField(int offset, String text, Function1<? super EditCommand, Unit> editCommandConsumer) {
        EditCommand compoundEditCommand;
        compoundEditCommand = HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(offset, offset), new CommitTextCommand(text, 1));
        editCommandConsumer.invoke(compoundEditCommand);
    }

    /* renamed from: performSelectionOnLegacyTextField-8ffj60Q, reason: not valid java name */
    private final void m1153performSelectionOnLegacyTextField8ffj60Q(long range, TextFieldSelectionManager textSelectionManager, Function1<? super EditCommand, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(new SetSelectionCommand(TextRange.m5787getStartimpl(range), TextRange.m5782getEndimpl(range)));
        if (textSelectionManager != null) {
            textSelectionManager.enterSelectionMode$foundation_release(true);
        }
    }

    /* renamed from: performDeletionOnLegacyTextField-vJH6DeI, reason: not valid java name */
    private final void m1152performDeletionOnLegacyTextFieldvJH6DeI(long range, AnnotatedString text, boolean adjustRange, Function1<? super EditCommand, Unit> editCommandConsumer) {
        long finalRange;
        EditCommand compoundEditCommand;
        if (adjustRange) {
            finalRange = HandwritingGesture_androidKt.m1163adjustHandwritingDeleteGestureRange72CqOWE(range, text);
        } else {
            finalRange = range;
        }
        compoundEditCommand = HandwritingGesture_androidKt.compoundEditCommand(new SetSelectionCommand(TextRange.m5782getEndimpl(finalRange), TextRange.m5782getEndimpl(finalRange)), new DeleteSurroundingTextCommand(TextRange.m5783getLengthimpl(finalRange), 0));
        editCommandConsumer.invoke(compoundEditCommand);
    }

    private final int fallbackOnLegacyTextField(HandwritingGesture gesture, Function1<? super EditCommand, Unit> editCommandConsumer) {
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        editCommandConsumer.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* renamed from: toTextGranularity-NUwxegE, reason: not valid java name */
    private final int m1154toTextGranularityNUwxegE(int $this$toTextGranularity_u2dNUwxegE) {
        switch ($this$toTextGranularity_u2dNUwxegE) {
            case 1:
                return TextGranularity.INSTANCE.m5752getWordDRrd7Zo();
            case 2:
                return TextGranularity.INSTANCE.m5751getCharacterDRrd7Zo();
            default:
                return TextGranularity.INSTANCE.m5751getCharacterDRrd7Zo();
        }
    }
}
