package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static final double a(r rVar, double d10, double d11, double d12) {
        double d13 = d12;
        double real = rVar.getReal();
        double d14 = real * d10;
        double d15 = d11 - d14;
        double dLog = Math.log(Math.abs(d13 / d10)) / real;
        double dLog2 = Math.log(Math.abs(d13 / d15));
        double dLog3 = dLog2;
        for (int i10 = 0; i10 < 6; i10++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / real));
        }
        double d16 = dLog3 / real;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d16;
        } else if ((Double.isInfinite(d16) || Double.isNaN(d16)) ? false : true) {
            dLog = Math.max(dLog, d16);
        }
        double d17 = (-(d14 + d15)) / (real * d15);
        double d18 = real * d17;
        double dExp = (Math.exp(d18) * d10) + (d15 * d17 * Math.exp(d18));
        if (Double.isNaN(d17) || d17 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            d13 = -d13;
        } else if (d17 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || (-dExp) >= d13) {
            dLog = (-(2.0d / real)) - (d10 / d15);
        } else {
            if (d15 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE && d10 > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                dLog = 0.0d;
            }
            d13 = -d13;
        }
        double dAbs = Double.MAX_VALUE;
        int i11 = 0;
        while (dAbs > 0.001d && i11 < 100) {
            i11++;
            double d19 = real * dLog;
            double d20 = d13;
            double dExp2 = dLog - ((((d10 + (d15 * dLog)) * Math.exp(d19)) + d13) / ((((((double) 1) + d19) * d15) + d14) * Math.exp(d19)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d13 = d20;
        }
        return dLog;
    }

    public static final long b(r rVar, r rVar2, double d10, double d11, double d12, double d13) {
        if (d12 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE && d11 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return 0L;
        }
        if (d12 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            d11 = -d11;
        }
        double d14 = d11;
        double dAbs = Math.abs(d12);
        return (long) ((d10 > 1.0d ? c(rVar, rVar2, dAbs, d14, d13) : d10 < 1.0d ? e(rVar, dAbs, d14, d13) : a(rVar, dAbs, d14, d13)) * 1000.0d);
    }

    public static final double c(r rVar, r rVar2, double d10, double d11, double d12) {
        double d13 = d12;
        double real = rVar.getReal();
        double real2 = rVar2.getReal();
        double d14 = real - real2;
        double d15 = ((real * d10) - d11) / d14;
        double d16 = d10 - d15;
        double dLog = Math.log(Math.abs(d13 / d16)) / real;
        double dLog2 = Math.log(Math.abs(d13 / d15)) / real2;
        if ((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true) {
            if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
                dLog = Math.max(dLog, dLog2);
            }
            dLog2 = dLog;
        }
        double d17 = d16 * real;
        double dLog3 = Math.log(d17 / ((-d15) * real2)) / (real2 - real);
        if (Double.isNaN(dLog3) || dLog3 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            d13 = -d13;
        } else if (dLog3 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || (-d(d16, real, dLog3, d15, real2)) >= d13) {
            dLog2 = Math.log((-((d15 * real2) * real2)) / (d17 * real)) / d14;
        } else {
            if (d15 > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE && d16 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                dLog2 = 0.0d;
            }
            d13 = -d13;
        }
        double d18 = d15 * real2;
        if (Math.abs((Math.exp(real * dLog2) * d17) + (Math.exp(real2 * dLog2) * d18)) < 1.0E-4d) {
            return dLog2;
        }
        double d19 = Double.MAX_VALUE;
        double d20 = d13;
        int i10 = 0;
        while (d19 > 0.001d && i10 < 100) {
            i10++;
            double d21 = real * dLog2;
            double d22 = real2 * dLog2;
            double dExp = dLog2 - ((((Math.exp(d21) * d16) + (Math.exp(d22) * d15)) + d20) / ((Math.exp(d21) * d17) + (Math.exp(d22) * d18)));
            double dAbs = Math.abs(dLog2 - dExp);
            dLog2 = dExp;
            d19 = dAbs;
        }
        return dLog2;
    }

    public static final double d(double d10, double d11, double d12, double d13, double d14) {
        return (d10 * Math.exp(d11 * d12)) + (d13 * Math.exp(d14 * d12));
    }

    public static final double e(r rVar, double d10, double d11, double d12) {
        double real = rVar.getReal();
        double imaginary = (d11 - (real * d10)) / rVar.getImaginary();
        return Math.log(d12 / Math.sqrt((d10 * d10) + (imaginary * imaginary))) / real;
    }

    public static final long estimateAnimationDurationMillis(float f10, float f11, float f12, float f13, float f14) {
        return estimateAnimationDurationMillis(f10, f11, f12, f13, f14);
    }

    public static final long estimateAnimationDurationMillis(double d10, double d11, double d12, double d13, double d14) {
        double dSqrt = 2.0d * d11 * Math.sqrt(d10);
        double d15 = (dSqrt * dSqrt) - (d10 * 4.0d);
        double d16 = -dSqrt;
        r rVarComplexSqrt = s.complexSqrt(d15);
        rVarComplexSqrt.f4480a += d16;
        rVarComplexSqrt.f4480a *= 0.5d;
        rVarComplexSqrt.f4481b *= 0.5d;
        r rVarComplexSqrt2 = s.complexSqrt(d15);
        double d17 = -1;
        rVarComplexSqrt2.f4480a *= d17;
        rVarComplexSqrt2.f4481b *= d17;
        rVarComplexSqrt2.f4480a += d16;
        rVarComplexSqrt2.f4480a *= 0.5d;
        rVarComplexSqrt2.f4481b *= 0.5d;
        return b(rVarComplexSqrt, rVarComplexSqrt2, d11, d12, d13, d14);
    }

    public static final long estimateAnimationDurationMillis(double d10, double d11, double d12, double d13, double d14, double d15) {
        double dSqrt = d11 / (Math.sqrt(d10 * d12) * 2.0d);
        double d16 = (d11 * d11) - ((4.0d * d12) * d10);
        double d17 = 1.0d / (2.0d * d12);
        double d18 = -d11;
        r rVarComplexSqrt = s.complexSqrt(d16);
        rVarComplexSqrt.f4480a += d18;
        rVarComplexSqrt.f4480a *= d17;
        rVarComplexSqrt.f4481b *= d17;
        r rVarComplexSqrt2 = s.complexSqrt(d16);
        double d19 = -1;
        rVarComplexSqrt2.f4480a *= d19;
        rVarComplexSqrt2.f4481b *= d19;
        rVarComplexSqrt2.f4480a += d18;
        rVarComplexSqrt2.f4480a *= d17;
        rVarComplexSqrt2.f4481b *= d17;
        return b(rVarComplexSqrt, rVarComplexSqrt2, dSqrt, d13, d14, d15);
    }
}
