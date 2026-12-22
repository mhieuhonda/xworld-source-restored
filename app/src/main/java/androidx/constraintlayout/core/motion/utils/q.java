package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public class q implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11172j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f11163a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11164b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11173k = 0;

    public final void a(double d10) {
        double d11 = this.f11165c;
        double d12 = this.f11163a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f11171i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f10 = this.f11169g;
            double d14 = this.f11166d;
            float f11 = this.f11170h;
            double d15 = d11;
            double d16 = ((-d11) * (((double) f10) - d14)) - (((double) f11) * d12);
            float f12 = this.f11171i;
            double d17 = d12;
            double d18 = ((double) f11) + (((d16 / ((double) f12)) * d13) / 2.0d);
            double d19 = ((((-((((double) f10) + ((d13 * d18) / 2.0d)) - d14)) * d15) - (d18 * d17)) / ((double) f12)) * d13;
            float f13 = (float) (((double) f11) + d19);
            this.f11170h = f13;
            float f14 = (float) (((double) f10) + ((((double) f11) + (d19 / 2.0d)) * d13));
            this.f11169g = f14;
            int i11 = this.f11173k;
            if (i11 > 0) {
                if (f14 < 0.0f && (i11 & 1) == 1) {
                    this.f11169g = -f14;
                    this.f11170h = -f13;
                }
                float f15 = this.f11169g;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.f11169g = 2.0f - f15;
                    this.f11170h = -this.f11170h;
                }
            }
            i10++;
            d11 = d15;
            d12 = d17;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public String debug(String str, float f10) {
        return null;
    }

    public float getAcceleration() {
        double d10 = this.f11165c;
        return ((float) (((-d10) * (((double) this.f11169g) - this.f11166d)) - (this.f11163a * ((double) this.f11170h)))) / this.f11171i;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getInterpolation(float f10) {
        a(f10 - this.f11168f);
        this.f11168f = f10;
        return this.f11169g;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getVelocity() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public boolean isStopped() {
        double d10 = ((double) this.f11169g) - this.f11166d;
        double d11 = this.f11165c;
        double d12 = this.f11170h;
        return Math.sqrt((((d12 * d12) * ((double) this.f11171i)) + ((d11 * d10) * d10)) / d11) <= ((double) this.f11172j);
    }

    public void springConfig(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.f11166d = f11;
        this.f11163a = f15;
        this.f11164b = false;
        this.f11169g = f10;
        this.f11167e = f12;
        this.f11165c = f14;
        this.f11171i = f13;
        this.f11172j = f16;
        this.f11173k = i10;
        this.f11168f = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getVelocity(float f10) {
        return this.f11170h;
    }
}
