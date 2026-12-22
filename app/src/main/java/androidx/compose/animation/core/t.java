package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class t implements z {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4504d;

    public t(float f10, float f11, float f12, float f13) {
        this.f4501a = f10;
        this.f4502b = f11;
        this.f4503c = f12;
        this.f4504d = f13;
        if (Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + he.e.EXTENSION_SEPARATOR).toString());
        }
    }

    public final float a(float f10, float f11, float f12) {
        float f13 = 3;
        float f14 = 1 - f12;
        return (f10 * f13 * f14 * f14 * f12) + (f13 * f11 * f14 * f12 * f12) + (f12 * f12 * f12);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f4501a == tVar.f4501a && this.f4502b == tVar.f4502b && this.f4503c == tVar.f4503c && this.f4504d == tVar.f4504d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f4501a) * 31) + Float.floatToIntBits(this.f4502b)) * 31) + Float.floatToIntBits(this.f4503c)) * 31) + Float.floatToIntBits(this.f4504d);
    }

    @Override // androidx.compose.animation.core.z
    public float transform(float f10) {
        float f11 = 0.0f;
        if (f10 > 0.0f) {
            float f12 = 1.0f;
            if (f10 < 1.0f) {
                while (true) {
                    float f13 = (f11 + f12) / 2;
                    float fA = a(this.f4501a, this.f4503c, f13);
                    if (Math.abs(f10 - fA) < 0.001f) {
                        return a(this.f4502b, this.f4504d, f13);
                    }
                    if (fA < f10) {
                        f11 = f13;
                    } else {
                        f12 = f13;
                    }
                }
            }
        }
        return f10;
    }
}
