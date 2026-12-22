package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11185k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11188n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11186l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11189o = false;

    public final float a(float f10) {
        this.f11189o = false;
        float f11 = this.f11178d;
        if (f10 <= f11) {
            float f12 = this.f11175a;
            return (f12 * f10) + ((((this.f11176b - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.f11184j;
        if (i10 == 1) {
            return this.f11181g;
        }
        float f13 = f10 - f11;
        float f14 = this.f11179e;
        if (f13 < f14) {
            float f15 = this.f11181g;
            float f16 = this.f11176b;
            return f15 + (f16 * f13) + ((((this.f11177c - f16) * f13) * f13) / (f14 * 2.0f));
        }
        if (i10 == 2) {
            return this.f11182h;
        }
        float f17 = f13 - f14;
        float f18 = this.f11180f;
        if (f17 > f18) {
            this.f11189o = true;
            return this.f11183i;
        }
        float f19 = this.f11182h;
        float f20 = this.f11177c;
        return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    public final void b(float f10, float f11, float f12, float f13, float f14) {
        this.f11189o = false;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        this.f11175a = f10;
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f11185k = "backward accelerate, decelerate";
                this.f11184j = 2;
                this.f11175a = f10;
                this.f11176b = fSqrt;
                this.f11177c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f11178d = f17;
                this.f11179e = fSqrt / f12;
                this.f11181g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f11182h = f11;
                this.f11183i = f11;
                return;
            }
            this.f11185k = "backward accelerate cruse decelerate";
            this.f11184j = 3;
            this.f11175a = f10;
            this.f11176b = f13;
            this.f11177c = f13;
            float f18 = (f13 - f10) / f12;
            this.f11178d = f18;
            float f19 = f13 / f12;
            this.f11180f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f11179e = ((f11 - f20) - f21) / f13;
            this.f11181g = f20;
            this.f11182h = f11 - f21;
            this.f11183i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f11185k = "hard stop";
            this.f11184j = 1;
            this.f11175a = f10;
            this.f11176b = 0.0f;
            this.f11181g = f11;
            this.f11178d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f11185k = "cruse decelerate";
            this.f11184j = 2;
            this.f11175a = f10;
            this.f11176b = f10;
            this.f11177c = 0.0f;
            this.f11181g = f22;
            this.f11182h = f11;
            this.f11178d = f23;
            this.f11179e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f12 * f11) + ((f10 * f10) / 2.0f));
        float f24 = (fSqrt2 - f10) / f12;
        this.f11178d = f24;
        float f25 = fSqrt2 / f12;
        this.f11179e = f25;
        if (fSqrt2 < f13) {
            this.f11185k = "accelerate decelerate";
            this.f11184j = 2;
            this.f11175a = f10;
            this.f11176b = fSqrt2;
            this.f11177c = 0.0f;
            this.f11178d = f24;
            this.f11179e = f25;
            this.f11181g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f11182h = f11;
            return;
        }
        this.f11185k = "accelerate cruse decelerate";
        this.f11184j = 3;
        this.f11175a = f10;
        this.f11176b = f13;
        this.f11177c = f13;
        float f26 = (f13 - f10) / f12;
        this.f11178d = f26;
        float f27 = f13 / f12;
        this.f11180f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f11179e = ((f11 - f28) - f29) / f13;
        this.f11181g = f28;
        this.f11182h = f11 - f29;
        this.f11183i = f11;
    }

    public void config(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f11189o = false;
        this.f11187m = f10;
        boolean z10 = f10 > f11;
        this.f11186l = z10;
        if (z10) {
            b(-f12, f10 - f11, f14, f15, f13);
        } else {
            b(f12, f11 - f10, f14, f15, f13);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public String debug(String str, float f10) {
        String str2 = str + " ===== " + this.f11185k + he.f.LINE_SEPARATOR_UNIX;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(str);
        sb2.append(this.f11186l ? "backwards" : "forward ");
        sb2.append(" time = ");
        sb2.append(f10);
        sb2.append("  stages ");
        sb2.append(this.f11184j);
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        String str3 = sb2.toString() + str + " dur " + this.f11178d + " vel " + this.f11175a + " pos " + this.f11181g + he.f.LINE_SEPARATOR_UNIX;
        if (this.f11184j > 1) {
            str3 = str3 + str + " dur " + this.f11179e + " vel " + this.f11176b + " pos " + this.f11182h + he.f.LINE_SEPARATOR_UNIX;
        }
        if (this.f11184j > 2) {
            str3 = str3 + str + " dur " + this.f11180f + " vel " + this.f11177c + " pos " + this.f11183i + he.f.LINE_SEPARATOR_UNIX;
        }
        float f11 = this.f11178d;
        if (f10 <= f11) {
            return str3 + str + "stage 0\n";
        }
        int i10 = this.f11184j;
        if (i10 == 1) {
            return str3 + str + "end stage 0\n";
        }
        float f12 = f10 - f11;
        float f13 = this.f11179e;
        if (f12 < f13) {
            return str3 + str + " stage 1\n";
        }
        if (i10 == 2) {
            return str3 + str + "end stage 1\n";
        }
        if (f12 - f13 < this.f11180f) {
            return str3 + str + " stage 2\n";
        }
        return str3 + str + " end stage 2\n";
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getInterpolation(float f10) {
        float fA = a(f10);
        this.f11188n = f10;
        return this.f11186l ? this.f11187m - fA : this.f11187m + fA;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getVelocity(float f10) {
        float f11 = this.f11178d;
        if (f10 <= f11) {
            float f12 = this.f11175a;
            return f12 + (((this.f11176b - f12) * f10) / f11);
        }
        int i10 = this.f11184j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f11179e;
        if (f13 < f14) {
            float f15 = this.f11176b;
            return f15 + (((this.f11177c - f15) * f13) / f14);
        }
        if (i10 == 2) {
            return this.f11182h;
        }
        float f16 = f13 - f14;
        float f17 = this.f11180f;
        if (f16 >= f17) {
            return this.f11183i;
        }
        float f18 = this.f11177c;
        return f18 - ((f16 * f18) / f17);
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public boolean isStopped() {
        return getVelocity() < 1.0E-5f && Math.abs(this.f11183i - this.f11188n) < 1.0E-5f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.s
    public float getVelocity() {
        return this.f11186l ? -getVelocity(this.f11188n) : getVelocity(this.f11188n);
    }
}
