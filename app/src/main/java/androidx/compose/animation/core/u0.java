package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4515a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f4518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f4519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f4520f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f4516b = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4521g = 1.0f;

    public u0(float f10) {
        this.f4515a = f10;
    }

    public final void a() {
        if (this.f4517c) {
            return;
        }
        if (this.f4515a == v0.getUNSET()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f10 = this.f4521g;
        double d10 = ((double) f10) * ((double) f10);
        if (f10 > 1.0f) {
            double d11 = this.f4516b;
            double d12 = d10 - ((double) 1);
            this.f4518d = (((double) (-f10)) * d11) + (d11 * Math.sqrt(d12));
            double d13 = -this.f4521g;
            double d14 = this.f4516b;
            this.f4519e = (d13 * d14) - (d14 * Math.sqrt(d12));
        } else if (f10 >= 0.0f && f10 < 1.0f) {
            this.f4520f = this.f4516b * Math.sqrt(((double) 1) - d10);
        }
        this.f4517c = true;
    }

    public final float getAcceleration(float f10, float f11) {
        float f12 = f10 - this.f4515a;
        double d10 = this.f4516b;
        return (float) (((-(d10 * d10)) * ((double) f12)) - (((d10 * 2.0d) * ((double) this.f4521g)) * ((double) f11)));
    }

    public final float getDampingRatio() {
        return this.f4521g;
    }

    public final float getFinalPosition() {
        return this.f4515a;
    }

    public final float getStiffness() {
        double d10 = this.f4516b;
        return (float) (d10 * d10);
    }

    public final void setDampingRatio(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f4521g = f10;
        this.f4517c = false;
    }

    public final void setFinalPosition(float f10) {
        this.f4515a = f10;
    }

    public final void setStiffness(float f10) {
        if (getStiffness() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f4516b = Math.sqrt(f10);
        this.f4517c = false;
    }

    /* JADX INFO: renamed from: updateValues-IJZedt4$animation_core_release, reason: not valid java name */
    public final long m266updateValuesIJZedt4$animation_core_release(float f10, float f11, long j10) {
        double dCos;
        double dExp;
        a();
        float f12 = f10 - this.f4515a;
        double d10 = j10 / 1000.0d;
        float f13 = this.f4521g;
        if (f13 > 1.0f) {
            double d11 = f12;
            double d12 = this.f4519e;
            double d13 = f11;
            double d14 = this.f4518d;
            double d15 = d11 - (((d12 * d11) - d13) / (d12 - d14));
            double d16 = ((d11 * d12) - d13) / (d12 - d14);
            dExp = (Math.exp(d12 * d10) * d15) + (Math.exp(this.f4518d * d10) * d16);
            double d17 = this.f4519e;
            double dExp2 = d15 * d17 * Math.exp(d17 * d10);
            double d18 = this.f4518d;
            dCos = dExp2 + (d16 * d18 * Math.exp(d18 * d10));
        } else if (f13 == 1.0f) {
            double d19 = this.f4516b;
            double d20 = f12;
            double d21 = ((double) f11) + (d19 * d20);
            double d22 = d20 + (d21 * d10);
            double dExp3 = Math.exp((-d19) * d10) * d22;
            double dExp4 = d22 * Math.exp((-this.f4516b) * d10);
            double d23 = this.f4516b;
            dCos = (dExp4 * (-d23)) + (d21 * Math.exp((-d23) * d10));
            dExp = dExp3;
        } else {
            double d24 = ((double) 1) / this.f4520f;
            double d25 = this.f4516b;
            double d26 = f12;
            double d27 = d24 * ((((double) f13) * d25 * d26) + ((double) f11));
            double dExp5 = Math.exp(((double) (-f13)) * d25 * d10) * ((Math.cos(this.f4520f * d10) * d26) + (Math.sin(this.f4520f * d10) * d27));
            double d28 = this.f4516b;
            float f14 = this.f4521g;
            double d29 = (-d28) * dExp5 * ((double) f14);
            double dExp6 = Math.exp(((double) (-f14)) * d28 * d10);
            double d30 = this.f4520f;
            double dSin = (-d30) * d26 * Math.sin(d30 * d10);
            double d31 = this.f4520f;
            dCos = d29 + (dExp6 * (dSin + (d27 * d31 * Math.cos(d31 * d10))));
            dExp = dExp5;
        }
        return v0.Motion((float) (dExp + ((double) this.f4515a)), (float) dCos);
    }
}
