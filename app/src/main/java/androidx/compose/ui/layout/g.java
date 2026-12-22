package androidx.compose.ui.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9388a;

    public g(float f10) {
        this.f9388a = f10;
    }

    public static /* synthetic */ g copy$default(g gVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gVar.f9388a;
        }
        return gVar.copy(f10);
    }

    public final float component1() {
        return this.f9388a;
    }

    @Override // androidx.compose.ui.layout.c
    /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
    public long mo2992computeScaleFactorH7hwNQA(long j10, long j11) {
        float f10 = this.f9388a;
        return m1.ScaleFactor(f10, f10);
    }

    @NotNull
    public final g copy(float f10) {
        return new g(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f9388a, ((g) obj).f9388a) == 0;
    }

    public final float getValue() {
        return this.f9388a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f9388a);
    }

    @NotNull
    public String toString() {
        return "FixedScale(value=" + this.f9388a + ')';
    }
}
