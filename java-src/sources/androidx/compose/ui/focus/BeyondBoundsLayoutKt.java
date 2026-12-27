package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeyondBoundsLayout.kt */
@Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0019\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0006¢\u0006\u0002\b\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"searchBeyondBounds", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/ui/focus/FocusTargetNode;", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "searchBeyondBounds--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BeyondBoundsLayoutKt {
    /* renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m3509searchBeyondBoundsOMvw8(FocusTargetNode focusTargetNode, int i, Function1<? super BeyondBoundsLayout.BeyondBoundsScope, ? extends T> function1) {
        Modifier.Node node;
        T t;
        int m5164getBeforehoxUOeE;
        FocusTargetNode focusTargetNode2;
        int i2;
        int i3;
        FocusTargetNode focusTargetNode3;
        NodeChain nodes;
        int i4;
        int i5;
        FocusTargetNode focusTargetNode4;
        int i6;
        int i7;
        FocusTargetNode focusTargetNode5;
        int i8;
        MutableVector mutableVector;
        FocusTargetNode focusTargetNode6 = focusTargetNode;
        int m5413constructorimpl = NodeKind.m5413constructorimpl(1024);
        int i9 = 0;
        FocusTargetNode focusTargetNode7 = focusTargetNode6;
        if (!focusTargetNode7.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node parent = focusTargetNode7.getNode().getParent();
        LayoutNode requireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode7);
        loop0: while (true) {
            if (requireLayoutNode == null) {
                node = null;
                break;
            }
            if ((requireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & m5413constructorimpl) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & m5413constructorimpl) != 0) {
                        MutableVector mutableVector2 = null;
                        Modifier.Node node2 = parent;
                        while (node2 != null) {
                            FocusTargetNode focusTargetNode8 = focusTargetNode6;
                            if (node2 instanceof FocusTargetNode) {
                                node = node2;
                                break loop0;
                            }
                            if (((node2.getKindSet() & m5413constructorimpl) != 0 ? 1 : 0) == 0 || !(node2 instanceof DelegatingNode)) {
                                i4 = m5413constructorimpl;
                                i5 = i9;
                                focusTargetNode4 = focusTargetNode7;
                            } else {
                                int i10 = 0;
                                Modifier.Node delegate = ((DelegatingNode) node2).getDelegate();
                                while (delegate != null) {
                                    Modifier.Node node3 = delegate;
                                    if ((node3.getKindSet() & m5413constructorimpl) != 0) {
                                        i10++;
                                        i6 = m5413constructorimpl;
                                        if (i10 == 1) {
                                            node2 = node3;
                                            i7 = i9;
                                            focusTargetNode5 = focusTargetNode7;
                                        } else {
                                            if (mutableVector2 == null) {
                                                i8 = i10;
                                                i7 = i9;
                                                focusTargetNode5 = focusTargetNode7;
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            } else {
                                                i8 = i10;
                                                i7 = i9;
                                                focusTargetNode5 = focusTargetNode7;
                                                mutableVector = mutableVector2;
                                            }
                                            MutableVector mutableVector3 = mutableVector;
                                            Modifier.Node node4 = node2;
                                            if (node4 != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.add(node4);
                                                }
                                                node2 = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.add(node3);
                                            }
                                            mutableVector2 = mutableVector3;
                                            i10 = i8;
                                        }
                                    } else {
                                        i6 = m5413constructorimpl;
                                        i7 = i9;
                                        focusTargetNode5 = focusTargetNode7;
                                    }
                                    delegate = delegate.getChild();
                                    m5413constructorimpl = i6;
                                    i9 = i7;
                                    focusTargetNode7 = focusTargetNode5;
                                }
                                i4 = m5413constructorimpl;
                                i5 = i9;
                                focusTargetNode4 = focusTargetNode7;
                                if (i10 == 1) {
                                    focusTargetNode6 = focusTargetNode8;
                                    m5413constructorimpl = i4;
                                    i9 = i5;
                                    focusTargetNode7 = focusTargetNode4;
                                }
                            }
                            node2 = DelegatableNodeKt.pop(mutableVector2);
                            focusTargetNode6 = focusTargetNode8;
                            m5413constructorimpl = i4;
                            i9 = i5;
                            focusTargetNode7 = focusTargetNode4;
                        }
                    }
                    parent = parent.getParent();
                    focusTargetNode6 = focusTargetNode6;
                    m5413constructorimpl = m5413constructorimpl;
                    i9 = i9;
                    focusTargetNode7 = focusTargetNode7;
                }
                focusTargetNode2 = focusTargetNode6;
                i2 = m5413constructorimpl;
                i3 = i9;
                focusTargetNode3 = focusTargetNode7;
            } else {
                focusTargetNode2 = focusTargetNode6;
                i2 = m5413constructorimpl;
                i3 = i9;
                focusTargetNode3 = focusTargetNode7;
            }
            requireLayoutNode = requireLayoutNode.getParent$ui_release();
            parent = (requireLayoutNode == null || (nodes = requireLayoutNode.getNodes()) == null) ? null : nodes.getTail();
            focusTargetNode6 = focusTargetNode2;
            m5413constructorimpl = i2;
            i9 = i3;
            focusTargetNode7 = focusTargetNode3;
        }
        FocusTargetNode focusTargetNode9 = (FocusTargetNode) node;
        if (focusTargetNode9 == null) {
            t = null;
        } else {
            if (Intrinsics.areEqual(focusTargetNode9.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) {
                return null;
            }
            t = null;
        }
        BeyondBoundsLayout beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent();
        if (beyondBoundsLayoutParent == null) {
            return t;
        }
        if (FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3526getUpdhqQ8s())) {
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5162getAbovehoxUOeE();
        } else if (FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3519getDowndhqQ8s())) {
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5165getBelowhoxUOeE();
        } else if (FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3522getLeftdhqQ8s())) {
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5166getLefthoxUOeE();
        } else if (FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3525getRightdhqQ8s())) {
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5167getRighthoxUOeE();
        } else if (FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3523getNextdhqQ8s())) {
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5163getAfterhoxUOeE();
        } else {
            if (!FocusDirection.m3513equalsimpl0(i, FocusDirection.INSTANCE.m3524getPreviousdhqQ8s())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
            }
            m5164getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.INSTANCE.m5164getBeforehoxUOeE();
        }
        return (T) beyondBoundsLayoutParent.mo836layouto7g1Pn8(m5164getBeforehoxUOeE, function1);
    }
}
