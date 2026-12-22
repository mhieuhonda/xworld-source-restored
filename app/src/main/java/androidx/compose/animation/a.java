package androidx.compose.animation;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable;

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f4277b;

    /* JADX INFO: renamed from: androidx.compose.animation.a$a, reason: collision with other inner class name */
    public static final class C0033a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f4278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f4279b;

        public C0033a(float f10, float f11) {
            this.f4278a = f10;
            this.f4279b = f11;
        }

        public static /* synthetic */ C0033a copy$default(C0033a c0033a, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = c0033a.f4278a;
            }
            if ((i10 & 2) != 0) {
                f11 = c0033a.f4279b;
            }
            return c0033a.copy(f10, f11);
        }

        public final float component1() {
            return this.f4278a;
        }

        public final float component2() {
            return this.f4279b;
        }

        @NotNull
        public final C0033a copy(float f10, float f11) {
            return new C0033a(f10, f11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0033a)) {
                return false;
            }
            C0033a c0033a = (C0033a) obj;
            return Float.compare(this.f4278a, c0033a.f4278a) == 0 && Float.compare(this.f4279b, c0033a.f4279b) == 0;
        }

        public final float getDistanceCoefficient() {
            return this.f4278a;
        }

        public final float getVelocityCoefficient() {
            return this.f4279b;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f4278a) * 31) + Float.floatToIntBits(this.f4279b);
        }

        @NotNull
        public String toString() {
            return "FlingResult(distanceCoefficient=" + this.f4278a + ", velocityCoefficient=" + this.f4279b + ')';
        }
    }

    static {
        float[] fArr = new float[101];
        f4276a = fArr;
        float[] fArr2 = new float[101];
        f4277b = fArr2;
        b0.a(fArr, fArr2, 100);
        $stable = 8;
    }

    public final double deceleration(float f10, float f11) {
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) f11));
    }

    @NotNull
    public final C0033a flingPosition(float f10) {
        float f11;
        float f12;
        float f13 = 100;
        int i10 = (int) (f13 * f10);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f4276a;
            float f16 = fArr[i10];
            f12 = (fArr[i11] - f16) / (f15 - f14);
            f11 = f16 + ((f10 - f14) * f12);
        } else {
            f11 = 1.0f;
            f12 = 0.0f;
        }
        return new C0033a(f11, f12);
    }
}
