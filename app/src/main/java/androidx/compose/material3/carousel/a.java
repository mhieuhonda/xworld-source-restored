package androidx.compose.material3.carousel;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7374g;

    public a(float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13) {
        this.f7368a = f10;
        this.f7369b = f11;
        this.f7370c = f12;
        this.f7371d = z10;
        this.f7372e = z11;
        this.f7373f = z12;
        this.f7374g = f13;
    }

    public static /* synthetic */ a copy$default(a aVar, float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = aVar.f7368a;
        }
        if ((i10 & 2) != 0) {
            f11 = aVar.f7369b;
        }
        if ((i10 & 4) != 0) {
            f12 = aVar.f7370c;
        }
        if ((i10 & 8) != 0) {
            z10 = aVar.f7371d;
        }
        if ((i10 & 16) != 0) {
            z11 = aVar.f7372e;
        }
        if ((i10 & 32) != 0) {
            z12 = aVar.f7373f;
        }
        if ((i10 & 64) != 0) {
            f13 = aVar.f7374g;
        }
        boolean z13 = z12;
        float f14 = f13;
        boolean z14 = z11;
        float f15 = f12;
        return aVar.copy(f10, f11, f15, z10, z14, z13, f14);
    }

    public final float component1() {
        return this.f7368a;
    }

    public final float component2() {
        return this.f7369b;
    }

    public final float component3() {
        return this.f7370c;
    }

    public final boolean component4() {
        return this.f7371d;
    }

    public final boolean component5() {
        return this.f7372e;
    }

    public final boolean component6() {
        return this.f7373f;
    }

    public final float component7() {
        return this.f7374g;
    }

    @NotNull
    public final a copy(float f10, float f11, float f12, boolean z10, boolean z11, boolean z12, float f13) {
        return new a(f10, f11, f12, z10, z11, z12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f7368a, aVar.f7368a) == 0 && Float.compare(this.f7369b, aVar.f7369b) == 0 && Float.compare(this.f7370c, aVar.f7370c) == 0 && this.f7371d == aVar.f7371d && this.f7372e == aVar.f7372e && this.f7373f == aVar.f7373f && Float.compare(this.f7374g, aVar.f7374g) == 0;
    }

    public final float getCutoff() {
        return this.f7374g;
    }

    public final float getOffset() {
        return this.f7369b;
    }

    public final float getSize() {
        return this.f7368a;
    }

    public final float getUnadjustedOffset() {
        return this.f7370c;
    }

    public int hashCode() {
        return (((((((((((Float.floatToIntBits(this.f7368a) * 31) + Float.floatToIntBits(this.f7369b)) * 31) + Float.floatToIntBits(this.f7370c)) * 31) + androidx.compose.animation.f.a(this.f7371d)) * 31) + androidx.compose.animation.f.a(this.f7372e)) * 31) + androidx.compose.animation.f.a(this.f7373f)) * 31) + Float.floatToIntBits(this.f7374g);
    }

    public final boolean isAnchor() {
        return this.f7372e;
    }

    public final boolean isFocal() {
        return this.f7371d;
    }

    public final boolean isPivot() {
        return this.f7373f;
    }

    @NotNull
    public String toString() {
        return "Keyline(size=" + this.f7368a + ", offset=" + this.f7369b + ", unadjustedOffset=" + this.f7370c + ", isFocal=" + this.f7371d + ", isAnchor=" + this.f7372e + ", isPivot=" + this.f7373f + ", cutoff=" + this.f7374g + ')';
    }
}
