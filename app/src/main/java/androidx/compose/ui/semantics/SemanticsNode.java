package androidx.compose.ui.semantics;

import androidx.compose.ui.layout.t;
import androidx.compose.ui.layout.y;
import androidx.compose.ui.m;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.n1;
import androidx.compose.ui.node.o1;
import androidx.compose.ui.node.p1;
import androidx.compose.ui.node.q1;
import androidx.compose.ui.node.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import o4.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SemanticsNode {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m.c f10112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutNode f10114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f10115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SemanticsNode f10117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10118g;

    public static final class a extends m.c implements p1 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final /* synthetic */ Function1 f10119n;

        public a(Function1 function1) {
            this.f10119n = function1;
        }

        @Override // androidx.compose.ui.node.p1
        public void applySemantics(@NotNull s sVar) {
            this.f10119n.invoke(sVar);
        }

        @Override // androidx.compose.ui.node.p1
        public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
            return o1.a(this);
        }

        @Override // androidx.compose.ui.node.p1
        public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
            return o1.b(this);
        }
    }

    public SemanticsNode(@NotNull m.c cVar, boolean z10, @NotNull LayoutNode layoutNode, @NotNull l lVar) {
        this.f10112a = cVar;
        this.f10113b = z10;
        this.f10114c = layoutNode;
        this.f10115d = lVar;
        this.f10118g = layoutNode.getSemanticsId();
    }

    public static /* synthetic */ List e(SemanticsNode semanticsNode, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        return semanticsNode.d(list);
    }

    public static /* synthetic */ List unmergedChildren$ui_release$default(SemanticsNode semanticsNode, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return semanticsNode.unmergedChildren$ui_release(z10);
    }

    public final void a(List list) {
        final i iVarB = p.b(this);
        if (iVarB != null && this.f10115d.isMergingSemanticsOfDescendants() && !list.isEmpty()) {
            list.add(b(iVarB, new Function1<s, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(s sVar) {
                    invoke2(sVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull s sVar) {
                    r.m3262setRolekuIjeqM(sVar, iVarB.m3250unboximpl());
                }
            }));
        }
        l lVar = this.f10115d;
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (lVar.contains(semanticsProperties.getContentDescription()) && !list.isEmpty() && this.f10115d.isMergingSemanticsOfDescendants()) {
            List list2 = (List) SemanticsConfigurationKt.getOrNull(this.f10115d, semanticsProperties.getContentDescription());
            final String str = list2 != null ? (String) p0.firstOrNull(list2) : null;
            if (str != null) {
                list.add(0, b(null, new Function1<s, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(s sVar) {
                        invoke2(sVar);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull s sVar) {
                        r.setContentDescription(sVar, str);
                    }
                }));
            }
        }
    }

    public final SemanticsNode b(i iVar, Function1 function1) {
        l lVar = new l();
        lVar.setMergingSemanticsOfDescendants(false);
        lVar.setClearingSemantics(false);
        function1.invoke(lVar);
        SemanticsNode semanticsNode = new SemanticsNode(new a(function1), false, new LayoutNode(true, iVar != null ? p.c(this) : p.a(this)), lVar);
        semanticsNode.f10116e = true;
        semanticsNode.f10117f = this;
        return semanticsNode;
    }

    public final void c(LayoutNode layoutNode, List list) {
        androidx.compose.runtime.collection.b zSortedChildren = layoutNode.getZSortedChildren();
        int size = zSortedChildren.getSize();
        if (size > 0) {
            Object[] content = zSortedChildren.getContent();
            int i10 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) content[i10];
                if (layoutNode2.isAttached()) {
                    if (layoutNode2.getNodes$ui_release().m3162hasH91voCI$ui_release(y0.m3169constructorimpl(8))) {
                        list.add(p.SemanticsNode(layoutNode2, this.f10113b));
                    } else {
                        c(layoutNode2, list);
                    }
                }
                i10++;
            } while (i10 < size);
        }
    }

    @NotNull
    public final SemanticsNode copyWithMergingEnabled$ui_release() {
        return new SemanticsNode(this.f10112a, true, this.f10114c, this.f10115d);
    }

    public final List d(List list) {
        List listUnmergedChildren$ui_release$default = unmergedChildren$ui_release$default(this, false, 1, null);
        int size = listUnmergedChildren$ui_release$default.size();
        for (int i10 = 0; i10 < size; i10++) {
            SemanticsNode semanticsNode = (SemanticsNode) listUnmergedChildren$ui_release$default.get(i10);
            if (semanticsNode.g()) {
                list.add(semanticsNode);
            } else if (!semanticsNode.f10115d.isClearingSemantics()) {
                semanticsNode.d(list);
            }
        }
        return list;
    }

    public final List f(boolean z10, boolean z11) {
        return (z10 || !this.f10115d.isClearingSemantics()) ? g() ? e(this, null, 1, null) : unmergedChildren$ui_release(z11) : f0.emptyList();
    }

    public final NodeCoordinator findCoordinatorToGetBounds$ui_release() {
        if (this.f10116e) {
            SemanticsNode parent = getParent();
            if (parent != null) {
                return parent.findCoordinatorToGetBounds$ui_release();
            }
            return null;
        }
        androidx.compose.ui.node.g outerMergingSemantics = p.getOuterMergingSemantics(this.f10114c);
        if (outerMergingSemantics == null) {
            outerMergingSemantics = this.f10112a;
        }
        return androidx.compose.ui.node.h.m3119requireCoordinator64DMado(outerMergingSemantics, y0.m3169constructorimpl(8));
    }

    public final boolean g() {
        return this.f10113b && this.f10115d.isMergingSemanticsOfDescendants();
    }

    public final int getAlignmentLinePosition(@NotNull androidx.compose.ui.layout.a aVar) {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            return nodeCoordinatorFindCoordinatorToGetBounds$ui_release.get(aVar);
        }
        return Integer.MIN_VALUE;
    }

    @NotNull
    public final z3.h getBoundsInParent$ui_release() {
        androidx.compose.ui.layout.s coordinates;
        SemanticsNode parent = getParent();
        if (parent == null) {
            return z3.h.Companion.getZero();
        }
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null && (coordinates = nodeCoordinatorFindCoordinatorToGetBounds$ui_release.getCoordinates()) != null) {
                return androidx.compose.ui.layout.r.c(androidx.compose.ui.node.h.m3119requireCoordinator64DMado(parent.f10112a, y0.m3169constructorimpl(8)), coordinates, false, 2, null);
            }
        }
        return z3.h.Companion.getZero();
    }

    @NotNull
    public final z3.h getBoundsInRoot() {
        z3.h hVarBoundsInRoot;
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null && (hVarBoundsInRoot = t.boundsInRoot(nodeCoordinatorFindCoordinatorToGetBounds$ui_release)) != null) {
                return hVarBoundsInRoot;
            }
        }
        return z3.h.Companion.getZero();
    }

    @NotNull
    public final z3.h getBoundsInWindow() {
        z3.h hVarBoundsInWindow;
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null && (hVarBoundsInWindow = t.boundsInWindow(nodeCoordinatorFindCoordinatorToGetBounds$ui_release)) != null) {
                return hVarBoundsInWindow;
            }
        }
        return z3.h.Companion.getZero();
    }

    @NotNull
    public final List<SemanticsNode> getChildren() {
        return f(!this.f10113b, false);
    }

    @NotNull
    public final l getConfig() {
        if (!g()) {
            return this.f10115d;
        }
        l lVarCopy = this.f10115d.copy();
        h(lVarCopy);
        return lVarCopy;
    }

    public final int getId() {
        return this.f10118g;
    }

    @NotNull
    public final y getLayoutInfo() {
        return this.f10114c;
    }

    @NotNull
    public final LayoutNode getLayoutNode$ui_release() {
        return this.f10114c;
    }

    public final boolean getMergingEnabled() {
        return this.f10113b;
    }

    @NotNull
    public final m.c getOuterSemanticsNode$ui_release() {
        return this.f10112a;
    }

    public final SemanticsNode getParent() {
        SemanticsNode semanticsNode = this.f10117f;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        LayoutNode layoutNodeFindClosestParentNode = this.f10113b ? p.findClosestParentNode(this.f10114c, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull LayoutNode layoutNode) {
                l collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
                boolean z10 = false;
                if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }) : null;
        if (layoutNodeFindClosestParentNode == null) {
            layoutNodeFindClosestParentNode = p.findClosestParentNode(this.f10114c, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull LayoutNode layoutNode) {
                    return Boolean.valueOf(layoutNode.getNodes$ui_release().m3162hasH91voCI$ui_release(y0.m3169constructorimpl(8)));
                }
            });
        }
        if (layoutNodeFindClosestParentNode == null) {
            return null;
        }
        return p.SemanticsNode(layoutNodeFindClosestParentNode, this.f10113b);
    }

    /* JADX INFO: renamed from: getPositionInRoot-F1C5BW0, reason: not valid java name */
    public final long m3233getPositionInRootF1C5BW0() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
                return t.positionInRoot(nodeCoordinatorFindCoordinatorToGetBounds$ui_release);
            }
        }
        return z3.f.Companion.m6863getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: getPositionInWindow-F1C5BW0, reason: not valid java name */
    public final long m3234getPositionInWindowF1C5BW0() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
                return t.positionInWindow(nodeCoordinatorFindCoordinatorToGetBounds$ui_release);
            }
        }
        return z3.f.Companion.m6863getZeroF1C5BW0();
    }

    @NotNull
    public final List<SemanticsNode> getReplacedChildren$ui_release() {
        return f(false, true);
    }

    public final n1 getRoot() {
        f1 owner$ui_release = this.f10114c.getOwner$ui_release();
        if (owner$ui_release != null) {
            return owner$ui_release.getRootForTest();
        }
        return null;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m3235getSizeYbymL2g() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        return nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null ? nodeCoordinatorFindCoordinatorToGetBounds$ui_release.mo2997getSizeYbymL2g() : u.Companion.m5767getZeroYbymL2g();
    }

    @NotNull
    public final z3.h getTouchBoundsInRoot() {
        androidx.compose.ui.node.g outerMergingSemantics;
        if (!this.f10115d.isMergingSemanticsOfDescendants() || (outerMergingSemantics = p.getOuterMergingSemantics(this.f10114c)) == null) {
            outerMergingSemantics = this.f10112a;
        }
        return q1.touchBoundsInRoot(outerMergingSemantics.getNode(), q1.getUseMinimumTouchTarget(this.f10115d));
    }

    @NotNull
    public final l getUnmergedConfig$ui_release() {
        return this.f10115d;
    }

    public final void h(l lVar) {
        if (this.f10115d.isClearingSemantics()) {
            return;
        }
        List listUnmergedChildren$ui_release$default = unmergedChildren$ui_release$default(this, false, 1, null);
        int size = listUnmergedChildren$ui_release$default.size();
        for (int i10 = 0; i10 < size; i10++) {
            SemanticsNode semanticsNode = (SemanticsNode) listUnmergedChildren$ui_release$default.get(i10);
            if (!semanticsNode.g()) {
                lVar.mergeChild$ui_release(semanticsNode.f10115d);
                semanticsNode.h(lVar);
            }
        }
    }

    public final boolean isFake$ui_release() {
        return this.f10116e;
    }

    public final boolean isRoot() {
        return getParent() == null;
    }

    public final boolean isTransparent$ui_release() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            return nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isTransparent();
        }
        return false;
    }

    public final boolean isUnmergedLeafNode$ui_release() {
        return !this.f10116e && getReplacedChildren$ui_release().isEmpty() && p.findClosestParentNode(this.f10114c, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull LayoutNode layoutNode) {
                l collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
                boolean z10 = false;
                if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }) == null;
    }

    public final void setFake$ui_release(boolean z10) {
        this.f10116e = z10;
    }

    @NotNull
    public final List<SemanticsNode> unmergedChildren$ui_release(boolean z10) {
        if (this.f10116e) {
            return f0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        c(this.f10114c, arrayList);
        if (z10) {
            a(arrayList);
        }
        return arrayList;
    }
}
