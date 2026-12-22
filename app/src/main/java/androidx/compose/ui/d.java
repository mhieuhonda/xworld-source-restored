package androidx.compose.ui;

import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import o4.r;
import o4.u;
import o4.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8443b;

    public static final class a implements c.b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f8444a;

        public a(float f10) {
            this.f8444a = f10;
        }

        public static /* synthetic */ a copy$default(a aVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f8444a;
            }
            return aVar.copy(f10);
        }

        @Override // androidx.compose.ui.c.b
        public int align(int i10, int i11, @NotNull LayoutDirection layoutDirection) {
            return vb.d.roundToInt(((i11 - i10) / 2.0f) * (1 + this.f8444a));
        }

        @NotNull
        public final a copy(float f10) {
            return new a(f10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f8444a, ((a) obj).f8444a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f8444a);
        }

        @NotNull
        public String toString() {
            return "Horizontal(bias=" + this.f8444a + ')';
        }
    }

    public d(float f10, float f11) {
        this.f8442a = f10;
        this.f8443b = f11;
    }

    public static /* synthetic */ d copy$default(d dVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = dVar.f8442a;
        }
        if ((i10 & 2) != 0) {
            f11 = dVar.f8443b;
        }
        return dVar.copy(f10, f11);
    }

    @Override // androidx.compose.ui.c
    /* JADX INFO: renamed from: align-KFBX0sM */
    public long mo2212alignKFBX0sM(long j10, long j11, @NotNull LayoutDirection layoutDirection) {
        long jIntSize = v.IntSize(u.m5762getWidthimpl(j11) - u.m5762getWidthimpl(j10), u.m5761getHeightimpl(j11) - u.m5761getHeightimpl(j10));
        float f10 = 1;
        return r.IntOffset(vb.d.roundToInt((u.m5762getWidthimpl(jIntSize) / 2.0f) * (this.f8442a + f10)), vb.d.roundToInt((u.m5761getHeightimpl(jIntSize) / 2.0f) * (f10 + this.f8443b)));
    }

    @NotNull
    public final d copy(float f10, float f11) {
        return new d(f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f8442a, dVar.f8442a) == 0 && Float.compare(this.f8443b, dVar.f8443b) == 0;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f8442a) * 31) + Float.floatToIntBits(this.f8443b);
    }

    @NotNull
    public String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f8442a + ", verticalBias=" + this.f8443b + ')';
    }
}
