package androidx.compose.ui;

import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import o4.r;
import o4.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8483b;

    public static final class a implements c.b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f8484a;

        public a(float f10) {
            this.f8484a = f10;
        }

        public static /* synthetic */ a copy$default(a aVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f8484a;
            }
            return aVar.copy(f10);
        }

        @Override // androidx.compose.ui.c.b
        public int align(int i10, int i11, @NotNull LayoutDirection layoutDirection) {
            return vb.d.roundToInt(((i11 - i10) / 2.0f) * (1 + (layoutDirection == LayoutDirection.Ltr ? this.f8484a : (-1) * this.f8484a)));
        }

        @NotNull
        public final a copy(float f10) {
            return new a(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f8484a, ((a) obj).f8484a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f8484a);
        }

        @NotNull
        public String toString() {
            return "Horizontal(bias=" + this.f8484a + ')';
        }
    }

    public static final class b implements c.InterfaceC0137c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f8485a;

        public b(float f10) {
            this.f8485a = f10;
        }

        public static /* synthetic */ b copy$default(b bVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = bVar.f8485a;
            }
            return bVar.copy(f10);
        }

        @Override // androidx.compose.ui.c.InterfaceC0137c
        public int align(int i10, int i11) {
            return vb.d.roundToInt(((i11 - i10) / 2.0f) * (1 + this.f8485a));
        }

        @NotNull
        public final b copy(float f10) {
            return new b(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f8485a, ((b) obj).f8485a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f8485a);
        }

        @NotNull
        public String toString() {
            return "Vertical(bias=" + this.f8485a + ')';
        }
    }

    public e(float f10, float f11) {
        this.f8482a = f10;
        this.f8483b = f11;
    }

    public static /* synthetic */ e copy$default(e eVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = eVar.f8482a;
        }
        if ((i10 & 2) != 0) {
            f11 = eVar.f8483b;
        }
        return eVar.copy(f10, f11);
    }

    @Override // androidx.compose.ui.c
    /* JADX INFO: renamed from: align-KFBX0sM */
    public long mo2212alignKFBX0sM(long j10, long j11, @NotNull LayoutDirection layoutDirection) {
        float fM5762getWidthimpl = (u.m5762getWidthimpl(j11) - u.m5762getWidthimpl(j10)) / 2.0f;
        float fM5761getHeightimpl = (u.m5761getHeightimpl(j11) - u.m5761getHeightimpl(j10)) / 2.0f;
        float f10 = 1;
        return r.IntOffset(vb.d.roundToInt(fM5762getWidthimpl * ((layoutDirection == LayoutDirection.Ltr ? this.f8482a : (-1) * this.f8482a) + f10)), vb.d.roundToInt(fM5761getHeightimpl * (f10 + this.f8483b)));
    }

    public final float component1() {
        return this.f8482a;
    }

    public final float component2() {
        return this.f8483b;
    }

    @NotNull
    public final e copy(float f10, float f11) {
        return new e(f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f8482a, eVar.f8482a) == 0 && Float.compare(this.f8483b, eVar.f8483b) == 0;
    }

    public final float getHorizontalBias() {
        return this.f8482a;
    }

    public final float getVerticalBias() {
        return this.f8483b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f8482a) * 31) + Float.floatToIntBits(this.f8483b);
    }

    @NotNull
    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.f8482a + ", verticalBias=" + this.f8483b + ')';
    }
}
