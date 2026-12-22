package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IntrinsicMinMax f9384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IntrinsicWidthHeight f9385c;

    public e(@NotNull n nVar, @NotNull IntrinsicMinMax intrinsicMinMax, @NotNull IntrinsicWidthHeight intrinsicWidthHeight) {
        this.f9383a = nVar;
        this.f9384b = intrinsicMinMax;
        this.f9385c = intrinsicWidthHeight;
    }

    @NotNull
    public final n getMeasurable() {
        return this.f9383a;
    }

    @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public Object getParentData() {
        return this.f9383a.getParentData();
    }

    @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public int maxIntrinsicHeight(int i10) {
        return this.f9383a.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public int maxIntrinsicWidth(int i10) {
        return this.f9383a.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.ui.layout.j0
    @NotNull
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public h1 mo2969measureBRTryo0(long j10) {
        if (this.f9385c == IntrinsicWidthHeight.Width) {
            return new h(this.f9384b == IntrinsicMinMax.Max ? this.f9383a.maxIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10)) : this.f9383a.minIntrinsicWidth(o4.b.m5581getMaxHeightimpl(j10)), o4.b.m5581getMaxHeightimpl(j10));
        }
        return new h(o4.b.m5582getMaxWidthimpl(j10), this.f9384b == IntrinsicMinMax.Max ? this.f9383a.maxIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10)) : this.f9383a.minIntrinsicHeight(o4.b.m5582getMaxWidthimpl(j10)));
    }

    @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public int minIntrinsicHeight(int i10) {
        return this.f9383a.minIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.layout.j0, androidx.compose.ui.layout.n
    public int minIntrinsicWidth(int i10) {
        return this.f9383a.minIntrinsicWidth(i10);
    }
}
