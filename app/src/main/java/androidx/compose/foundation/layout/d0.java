package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends IntrinsicSizeModifier {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IntrinsicSize f5239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5240o;

    public d0(@NotNull IntrinsicSize intrinsicSize, boolean z10) {
        this.f5239n = intrinsicSize;
        this.f5240o = z10;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0 */
    public long mo513calculateContentConstraintsl58MMJ0(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
        int iMinIntrinsicHeight = this.f5239n == IntrinsicSize.Min ? j0Var.minIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10)) : j0Var.maxIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10));
        if (iMinIntrinsicHeight < 0) {
            iMinIntrinsicHeight = 0;
        }
        return o4.b.Companion.m5591fixedHeightOenEA2s(iMinIntrinsicHeight);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public boolean getEnforceIncoming() {
        return this.f5240o;
    }

    @NotNull
    public final IntrinsicSize getHeight() {
        return this.f5239n;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.a0
    public int maxIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return this.f5239n == IntrinsicSize.Min ? nVar.minIntrinsicHeight(i10) : nVar.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.a0
    public int minIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return this.f5239n == IntrinsicSize.Min ? nVar.minIntrinsicHeight(i10) : nVar.maxIntrinsicHeight(i10);
    }

    public void setEnforceIncoming(boolean z10) {
        this.f5240o = z10;
    }

    public final void setHeight(@NotNull IntrinsicSize intrinsicSize) {
        this.f5239n = intrinsicSize;
    }
}
