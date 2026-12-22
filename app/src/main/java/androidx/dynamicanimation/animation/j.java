package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.b;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements h {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f13671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f13672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f13674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f13675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f13676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f13677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f13678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f13679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b.p f13680j;

    public j() {
        this.f13671a = Math.sqrt(1500.0d);
        this.f13672b = 0.5d;
        this.f13673c = false;
        this.f13679i = Double.MAX_VALUE;
        this.f13680j = new b.p();
    }

    public final void a() {
        if (this.f13673c) {
            return;
        }
        if (this.f13679i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f13672b;
        if (d10 > 1.0d) {
            double d11 = this.f13671a;
            this.f13676f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f13672b;
            double d13 = this.f13671a;
            this.f13677g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE && d10 < 1.0d) {
            this.f13678h = this.f13671a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f13673c = true;
    }

    public void b(double d10) {
        double dAbs = Math.abs(d10);
        this.f13674d = dAbs;
        this.f13675e = dAbs * 62.5d;
    }

    public b.p c(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        a();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f13679i;
        double d14 = this.f13672b;
        if (d14 > 1.0d) {
            double d15 = this.f13677g;
            double d16 = this.f13676f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f13676f * d12) * d18);
            double d19 = this.f13677g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f13676f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f13671a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f13671a) * d12);
            double d24 = this.f13671a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f13678h;
            double d26 = this.f13671a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f13678h * d12) * d13) + (Math.sin(this.f13678h * d12) * d27));
            double d28 = this.f13671a;
            double d29 = this.f13672b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f13678h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f13678h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        b.p pVar = this.f13680j;
        pVar.f13664a = (float) (dPow + this.f13679i);
        pVar.f13665b = (float) dCos;
        return pVar;
    }

    @Override // androidx.dynamicanimation.animation.h
    public float getAcceleration(float f10, float f11) {
        float finalPosition = f10 - getFinalPosition();
        double d10 = this.f13671a;
        return (float) (((-(d10 * d10)) * ((double) finalPosition)) - (((d10 * 2.0d) * this.f13672b) * ((double) f11)));
    }

    public float getDampingRatio() {
        return (float) this.f13672b;
    }

    public float getFinalPosition() {
        return (float) this.f13679i;
    }

    public float getStiffness() {
        double d10 = this.f13671a;
        return (float) (d10 * d10);
    }

    @Override // androidx.dynamicanimation.animation.h
    public boolean isAtEquilibrium(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f13675e && ((double) Math.abs(f10 - getFinalPosition())) < this.f13674d;
    }

    public j setDampingRatio(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f13672b = f10;
        this.f13673c = false;
        return this;
    }

    public j setFinalPosition(float f10) {
        this.f13679i = f10;
        return this;
    }

    public j setStiffness(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f13671a = Math.sqrt(f10);
        this.f13673c = false;
        return this;
    }

    public j(float f10) {
        this.f13671a = Math.sqrt(1500.0d);
        this.f13672b = 0.5d;
        this.f13673c = false;
        this.f13679i = Double.MAX_VALUE;
        this.f13680j = new b.p();
        this.f13679i = f10;
    }
}
