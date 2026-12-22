package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.c0;
import androidx.compose.ui.node.s0;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/AnimateItemElement;", "Landroidx/compose/ui/node/s0;", "Landroidx/compose/foundation/lazy/layout/f;", "Landroidx/compose/animation/core/c0;", "Lo4/q;", "placementSpec", "<init>", "(Landroidx/compose/animation/core/c0;)V", "create", "()Landroidx/compose/foundation/lazy/layout/f;", "node", "", "update", "(Landroidx/compose/foundation/lazy/layout/f;)V", "Landroidx/compose/ui/platform/y1;", "inspectableProperties", "(Landroidx/compose/ui/platform/y1;)V", "component1", "()Landroidx/compose/animation/core/c0;", "copy", "(Landroidx/compose/animation/core/c0;)Landroidx/compose/foundation/lazy/staggeredgrid/AnimateItemElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Landroidx/compose/animation/core/c0;", "getPlacementSpec", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class AnimateItemElement extends s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final c0 placementSpec;

    public AnimateItemElement(@NotNull c0 c0Var) {
        this.placementSpec = c0Var;
    }

    public static /* synthetic */ AnimateItemElement copy$default(AnimateItemElement animateItemElement, c0 c0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c0Var = animateItemElement.placementSpec;
        }
        return animateItemElement.copy(c0Var);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final c0 getPlacementSpec() {
        return this.placementSpec;
    }

    @NotNull
    public final AnimateItemElement copy(@NotNull c0 placementSpec) {
        return new AnimateItemElement(placementSpec);
    }

    @Override // androidx.compose.ui.node.s0
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AnimateItemElement) && Intrinsics.areEqual(this.placementSpec, ((AnimateItemElement) other).placementSpec);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @NotNull
    public final c0 getPlacementSpec() {
        return this.placementSpec;
    }

    @Override // androidx.compose.ui.node.s0
    public int hashCode() {
        return this.placementSpec.hashCode();
    }

    @Override // androidx.compose.ui.node.s0
    public void inspectableProperties(@NotNull y1 y1Var) {
        y1Var.setName("animateItemPlacement");
        y1Var.setValue(this.placementSpec);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }

    @NotNull
    public String toString() {
        return "AnimateItemElement(placementSpec=" + this.placementSpec + ')';
    }

    @Override // androidx.compose.ui.node.s0
    @NotNull
    public androidx.compose.foundation.lazy.layout.f create() {
        return new androidx.compose.foundation.lazy.layout.f(null, this.placementSpec);
    }

    @Override // androidx.compose.ui.node.s0
    public void update(@NotNull androidx.compose.foundation.lazy.layout.f node) {
        node.setPlacementSpec(this.placementSpec);
    }
}
