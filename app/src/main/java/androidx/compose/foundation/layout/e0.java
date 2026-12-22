package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends IntrinsicSizeModifier {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IntrinsicSize f5245n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5246o;

    public e0(@NotNull IntrinsicSize intrinsicSize, boolean z10) {
        this.f5245n = intrinsicSize;
        this.f5246o = z10;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0 */
    public long mo513calculateContentConstraintsl58MMJ0(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
        int iMinIntrinsicWidth = this.f5245n == IntrinsicSize.Min ? j0Var.minIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10)) : j0Var.maxIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10));
        if (iMinIntrinsicWidth < 0) {
            iMinIntrinsicWidth = 0;
        }
        return o4.b.Companion.m5592fixedWidthOenEA2s(iMinIntrinsicWidth);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public boolean getEnforceIncoming() {
        return this.f5246o;
    }

    @NotNull
    public final IntrinsicSize getWidth() {
        return this.f5245n;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.a0
    public int maxIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return this.f5245n == IntrinsicSize.Min ? nVar.minIntrinsicWidth(i10) : nVar.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.a0
    public int minIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return this.f5245n == IntrinsicSize.Min ? nVar.minIntrinsicWidth(i10) : nVar.maxIntrinsicWidth(i10);
    }

    public void setEnforceIncoming(boolean z10) {
        this.f5246o = z10;
    }

    public final void setWidth(@NotNull IntrinsicSize intrinsicSize) {
        this.f5245n = intrinsicSize;
    }
}
