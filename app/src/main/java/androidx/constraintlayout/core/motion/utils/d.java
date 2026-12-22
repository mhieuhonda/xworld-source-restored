package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11084a = org.apache.http.protocol.e.IDENTITY_CODING;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f11083b = new d();
    public static String[] NAMED_EASING = {"standard", "accelerate", "decelerate", "linear"};

    public static d getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new r(str);
        }
        if (str.startsWith("Schlick")) {
            return new o(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
                return f11083b;
        }
    }

    public double get(double d10) {
        return d10;
    }

    public double getDiff(double d10) {
        return 1.0d;
    }

    public String toString() {
        return this.f11084a;
    }

    public static class a extends d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static double f11085g = 0.01d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static double f11086h = 1.0E-4d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f11087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f11088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f11089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f11090f;

        public a(String str) {
            this.f11084a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f11087c = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f11088d = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.f11089e = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f11090f = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        public final double a(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f11087c * d11 * d12 * d10) + (this.f11089e * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        public final double b(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f11088d * d11 * d12 * d10) + (this.f11090f * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        public void c(double d10, double d11, double d12, double d13) {
            this.f11087c = d10;
            this.f11088d = d11;
            this.f11089e = d12;
            this.f11090f = d13;
        }

        @Override // androidx.constraintlayout.core.motion.utils.d
        public double get(double d10) {
            if (d10 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f11085g) {
                d11 *= 0.5d;
                d12 = a(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double dA = a(d13);
            double d14 = d12 + d11;
            double dA2 = a(d14);
            double dB = b(d13);
            return (((b(d14) - dB) * (d10 - dA)) / (dA2 - dA)) + dB;
        }

        @Override // androidx.constraintlayout.core.motion.utils.d
        public double getDiff(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f11086h) {
                d11 *= 0.5d;
                d12 = a(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (b(d14) - b(d13)) / (a(d14) - a(d13));
        }

        public a(double d10, double d11, double d12, double d13) {
            c(d10, d11, d12, d13);
        }
    }
}
