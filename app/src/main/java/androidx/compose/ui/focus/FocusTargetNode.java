package androidx.compose.ui.focus;

import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.m;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.a1;
import androidx.compose.ui.node.b1;
import androidx.compose.ui.node.s0;
import androidx.compose.ui.node.w0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FocusTargetNode extends m.c implements androidx.compose.ui.node.e, x, a1, androidx.compose.ui.modifier.i {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FocusStateImpl f8521p = FocusStateImpl.Inactive;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8522q;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/s0;", "Landroidx/compose/ui/focus/FocusTargetNode;", "<init>", "()V", "create", "()Landroidx/compose/ui/focus/FocusTargetNode;", "node", "", "update", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/platform/y1;", "inspectableProperties", "(Landroidx/compose/ui/platform/y1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FocusTargetElement extends s0 {
        public static final int $stable = 0;

        @NotNull
        public static final FocusTargetElement INSTANCE = new FocusTargetElement();

        private FocusTargetElement() {
        }

        @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
            return androidx.compose.ui.n.a(this, function1);
        }

        @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
            return androidx.compose.ui.n.b(this, function1);
        }

        @Override // androidx.compose.ui.node.s0
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
            return androidx.compose.ui.n.c(this, obj, function2);
        }

        @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
            return androidx.compose.ui.n.d(this, obj, function2);
        }

        @Override // androidx.compose.ui.node.s0
        public int hashCode() {
            return 1739042953;
        }

        @Override // androidx.compose.ui.node.s0
        public void inspectableProperties(@NotNull y1 y1Var) {
            y1Var.setName("focusTarget");
        }

        @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
        @NotNull
        public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
            return androidx.compose.ui.l.a(this, mVar);
        }

        @Override // androidx.compose.ui.node.s0
        public void update(@NotNull FocusTargetNode node) {
        }

        @Override // androidx.compose.ui.node.s0
        @NotNull
        public FocusTargetNode create() {
            return new FocusTargetNode();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getFocusState$annotations() {
    }

    public final void commitFocusState$ui_release() {
        FocusStateImpl uncommittedFocusState = z.requireTransactionManager(this).getUncommittedFocusState(this);
        if (uncommittedFocusState == null) {
            throw new IllegalStateException("committing a node that was not updated in the current transaction");
        }
        this.f8521p = uncommittedFocusState;
    }

    /* JADX INFO: renamed from: fetchCustomEnter-aToIllA$ui_release, reason: not valid java name */
    public final void m2231fetchCustomEnteraToIllA$ui_release(int i10, @NotNull Function1<? super FocusRequester, Unit> function1) {
        if (this.f8520o) {
            return;
        }
        this.f8520o = true;
        try {
            FocusRequester focusRequesterInvoke = fetchFocusProperties$ui_release().getEnter().invoke(d.m2243boximpl(i10));
            if (focusRequesterInvoke != FocusRequester.Companion.getDefault()) {
                function1.invoke(focusRequesterInvoke);
            }
        } finally {
            InlineMarker.finallyStart(1);
            this.f8520o = false;
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: fetchCustomExit-aToIllA$ui_release, reason: not valid java name */
    public final void m2232fetchCustomExitaToIllA$ui_release(int i10, @NotNull Function1<? super FocusRequester, Unit> function1) {
        if (this.f8519n) {
            return;
        }
        this.f8519n = true;
        try {
            FocusRequester focusRequesterInvoke = fetchFocusProperties$ui_release().getExit().invoke(d.m2243boximpl(i10));
            if (focusRequesterInvoke != FocusRequester.Companion.getDefault()) {
                function1.invoke(focusRequesterInvoke);
            }
        } finally {
            InlineMarker.finallyStart(1);
            this.f8519n = false;
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @NotNull
    public final m fetchFocusProperties$ui_release() {
        w0 nodes$ui_release;
        FocusPropertiesImpl focusPropertiesImpl = new FocusPropertiesImpl();
        int iM3169constructorimpl = y0.m3169constructorimpl(2048);
        int iM3169constructorimpl2 = y0.m3169constructorimpl(1024);
        m.c node = getNode();
        int i10 = iM3169constructorimpl | iM3169constructorimpl2;
        if (!getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        m.c node2 = getNode();
        LayoutNode layoutNodeRequireLayoutNode = androidx.compose.ui.node.h.requireLayoutNode(this);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & i10) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui_release() & i10) != 0) {
                        if (node2 != node && (node2.getKindSet$ui_release() & iM3169constructorimpl2) != 0) {
                            return focusPropertiesImpl;
                        }
                        if ((node2.getKindSet$ui_release() & iM3169constructorimpl) != 0) {
                            ?? B2 = node2;
                            ?? bVar = 0;
                            while (B2 != 0) {
                                if (B2 instanceof o) {
                                    ((o) B2).applyFocusProperties(focusPropertiesImpl);
                                } else if ((B2.getKindSet$ui_release() & iM3169constructorimpl) != 0 && (B2 instanceof androidx.compose.ui.node.i)) {
                                    m.c delegate$ui_release = ((androidx.compose.ui.node.i) B2).getDelegate$ui_release();
                                    int i11 = 0;
                                    B2 = B2;
                                    bVar = bVar;
                                    while (delegate$ui_release != null) {
                                        if ((delegate$ui_release.getKindSet$ui_release() & iM3169constructorimpl) != 0) {
                                            i11++;
                                            bVar = bVar;
                                            if (i11 == 1) {
                                                B2 = delegate$ui_release;
                                            } else {
                                                if (bVar == 0) {
                                                    bVar = new androidx.compose.runtime.collection.b(new m.c[16], 0);
                                                }
                                                if (B2 != 0) {
                                                    bVar.add(B2);
                                                    B2 = 0;
                                                }
                                                bVar.add(delegate$ui_release);
                                            }
                                        }
                                        delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                        B2 = B2;
                                        bVar = bVar;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                B2 = androidx.compose.ui.node.h.b(bVar);
                            }
                        }
                    }
                    node2 = node2.getParent$ui_release();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodes$ui_release = layoutNodeRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        return focusPropertiesImpl;
    }

    public final androidx.compose.ui.layout.b getBeyondBoundsLayoutParent() {
        return (androidx.compose.ui.layout.b) getCurrent(BeyondBoundsLayoutKt.getModifierLocalBeyondBoundsLayout());
    }

    @Override // androidx.compose.ui.modifier.i, androidx.compose.ui.modifier.m
    public /* bridge */ /* synthetic */ Object getCurrent(@NotNull androidx.compose.ui.modifier.c cVar) {
        return androidx.compose.ui.modifier.h.a(this, cVar);
    }

    public final int getPreviouslyFocusedChildHash() {
        return this.f8522q;
    }

    @Override // androidx.compose.ui.modifier.i
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.modifier.g getProvidedValues() {
        return androidx.compose.ui.modifier.h.b(this);
    }

    public final void invalidateFocus$ui_release() {
        m mVar;
        int i10 = a.$EnumSwitchMapping$0[getFocusState().ordinal()];
        if (i10 == 1 || i10 == 2) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            b1.observeReads(this, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.m] */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    objectRef.element = this.fetchFocusProperties$ui_release();
                }
            });
            T t10 = objectRef.element;
            if (t10 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("focusProperties");
                mVar = null;
            } else {
                mVar = (m) t10;
            }
            if (mVar.getCanFocus()) {
                return;
            }
            androidx.compose.ui.node.h.requireOwner(this).getFocusOwner().clearFocus(true);
        }
    }

    @Override // androidx.compose.ui.node.a1
    public void onObservedReadsChanged() {
        FocusStateImpl focusState = getFocusState();
        invalidateFocus$ui_release();
        if (focusState != getFocusState()) {
            f.refreshFocusEventNodes(this);
        }
    }

    @Override // androidx.compose.ui.m.c
    public void onReset() {
        int i10 = a.$EnumSwitchMapping$0[getFocusState().ordinal()];
        if (i10 == 1 || i10 == 2) {
            androidx.compose.ui.node.h.requireOwner(this).getFocusOwner().clearFocus(true);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            scheduleInvalidationForFocusEvents$ui_release();
            return;
        }
        scheduleInvalidationForFocusEvents$ui_release();
        a0 a0VarRequireTransactionManager = z.requireTransactionManager(this);
        try {
            if (a0VarRequireTransactionManager.f8525c) {
                a0VarRequireTransactionManager.b();
            }
            a0VarRequireTransactionManager.a();
            setFocusState(FocusStateImpl.Inactive);
            Unit unit = Unit.INSTANCE;
            a0VarRequireTransactionManager.c();
        } catch (Throwable th2) {
            a0VarRequireTransactionManager.c();
            throw th2;
        }
    }

    @Override // androidx.compose.ui.modifier.i
    public /* bridge */ /* synthetic */ void provide(@NotNull androidx.compose.ui.modifier.c cVar, Object obj) {
        androidx.compose.ui.modifier.h.c(this, cVar, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [androidx.compose.ui.m$c] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final void scheduleInvalidationForFocusEvents$ui_release() {
        w0 nodes$ui_release;
        ?? node = getNode();
        int iM3169constructorimpl = y0.m3169constructorimpl(4096);
        ?? bVar = 0;
        while (node != 0) {
            if (node instanceof e) {
                f.invalidateFocusEvent((e) node);
            } else if ((node.getKindSet$ui_release() & iM3169constructorimpl) != 0 && (node instanceof androidx.compose.ui.node.i)) {
                m.c delegate$ui_release = ((androidx.compose.ui.node.i) node).getDelegate$ui_release();
                int i10 = 0;
                node = node;
                bVar = bVar;
                while (delegate$ui_release != null) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM3169constructorimpl) != 0) {
                        i10++;
                        bVar = bVar;
                        if (i10 == 1) {
                            node = delegate$ui_release;
                        } else {
                            if (bVar == 0) {
                                bVar = new androidx.compose.runtime.collection.b(new m.c[16], 0);
                            }
                            if (node != 0) {
                                bVar.add(node);
                                node = 0;
                            }
                            bVar.add(delegate$ui_release);
                        }
                    }
                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                    node = node;
                    bVar = bVar;
                }
                if (i10 == 1) {
                }
            }
            node = androidx.compose.ui.node.h.b(bVar);
        }
        int iM3169constructorimpl2 = y0.m3169constructorimpl(4096) | y0.m3169constructorimpl(1024);
        if (!getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        m.c parent$ui_release = getNode().getParent$ui_release();
        LayoutNode layoutNodeRequireLayoutNode = androidx.compose.ui.node.h.requireLayoutNode(this);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM3169constructorimpl2) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM3169constructorimpl2) != 0 && (y0.m3169constructorimpl(1024) & parent$ui_release.getKindSet$ui_release()) == 0 && parent$ui_release.isAttached()) {
                        int iM3169constructorimpl3 = y0.m3169constructorimpl(4096);
                        ?? bVar2 = 0;
                        ?? B2 = parent$ui_release;
                        while (B2 != 0) {
                            if (B2 instanceof e) {
                                f.invalidateFocusEvent((e) B2);
                            } else if ((B2.getKindSet$ui_release() & iM3169constructorimpl3) != 0 && (B2 instanceof androidx.compose.ui.node.i)) {
                                m.c delegate$ui_release2 = ((androidx.compose.ui.node.i) B2).getDelegate$ui_release();
                                int i11 = 0;
                                B2 = B2;
                                bVar2 = bVar2;
                                while (delegate$ui_release2 != null) {
                                    if ((delegate$ui_release2.getKindSet$ui_release() & iM3169constructorimpl3) != 0) {
                                        i11++;
                                        bVar2 = bVar2;
                                        if (i11 == 1) {
                                            B2 = delegate$ui_release2;
                                        } else {
                                            if (bVar2 == 0) {
                                                bVar2 = new androidx.compose.runtime.collection.b(new m.c[16], 0);
                                            }
                                            if (B2 != 0) {
                                                bVar2.add(B2);
                                                B2 = 0;
                                            }
                                            bVar2.add(delegate$ui_release2);
                                        }
                                    }
                                    delegate$ui_release2 = delegate$ui_release2.getChild$ui_release();
                                    B2 = B2;
                                    bVar2 = bVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            B2 = androidx.compose.ui.node.h.b(bVar2);
                        }
                    }
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            parent$ui_release = (layoutNodeRequireLayoutNode == null || (nodes$ui_release = layoutNodeRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
    }

    public void setFocusState(@NotNull FocusStateImpl focusStateImpl) {
        z.requireTransactionManager(this).setUncommittedFocusState(this, focusStateImpl);
    }

    public final void setPreviouslyFocusedChildHash(int i10) {
        this.f8522q = i10;
    }

    @Override // androidx.compose.ui.focus.x
    @NotNull
    public FocusStateImpl getFocusState() {
        FocusStateImpl uncommittedFocusState;
        a0 a0VarA = z.a(this);
        return (a0VarA == null || (uncommittedFocusState = a0VarA.getUncommittedFocusState(this)) == null) ? this.f8521p : uncommittedFocusState;
    }
}
