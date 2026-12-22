package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int CUSTOM = 7;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f11145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f11147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11148f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f11143a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f11144b = new double[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f11149g = 6.283185307179586d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11150h = false;

    public double a(double d10) {
        if (d10 <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            d10 = 1.0E-5d;
        } else if (d10 >= 1.0d) {
            d10 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f11144b, d10);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.f11143a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.f11144b;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return (d10 * d13) + (((double) f11) - (d13 * d12));
    }

    public void addPoint(double d10, float f10) {
        int length = this.f11143a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f11144b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f11144b = Arrays.copyOf(this.f11144b, length);
        this.f11143a = Arrays.copyOf(this.f11143a, length);
        this.f11145c = new double[length];
        double[] dArr = this.f11144b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f11144b[iBinarySearch] = d10;
        this.f11143a[iBinarySearch] = f10;
        this.f11150h = false;
    }

    public double b(double d10) {
        if (d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            d10 = 0.0d;
        } else if (d10 > 1.0d) {
            d10 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f11144b, d10);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.f11143a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.f11144b;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return this.f11145c[i12] + ((((double) f11) - (d13 * d12)) * (d10 - d12)) + ((d13 * ((d10 * d10) - (d12 * d12))) / 2.0d);
    }

    public double getSlope(double d10, double d11, double d12) {
        double dB = d11 + b(d10);
        double dA = a(d10) + d12;
        switch (this.f11148f) {
            case 1:
                return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            case 2:
                return dA * 4.0d * Math.signum((((dB * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dA * 2.0d;
            case 4:
                return (-dA) * 2.0d;
            case 5:
                double d13 = this.f11149g;
                return (-d13) * dA * Math.sin(d13 * dB);
            case 6:
                return dA * 4.0d * ((((dB * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f11147e.getSlope(dB % 1.0d, 0);
            default:
                double d14 = this.f11149g;
                return dA * d14 * Math.cos(d14 * dB);
        }
    }

    public double getValue(double d10, double d11) {
        double dAbs;
        double dB = b(d10) + d11;
        switch (this.f11148f) {
            case 1:
                return Math.signum(0.5d - (dB % 1.0d));
            case 2:
                dAbs = Math.abs((((dB * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dB * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dB * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f11149g * (d11 + dB));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dB * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f11147e.getPos(dB % 1.0d, 0);
            default:
                return Math.sin(this.f11149g * dB);
        }
        return 1.0d - dAbs;
    }

    public void normalize() {
        double d10 = 0.0d;
        int i10 = 0;
        while (true) {
            float[] fArr = this.f11143a;
            if (i10 >= fArr.length) {
                break;
            }
            d10 += (double) fArr[i10];
            i10++;
        }
        double d11 = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr2 = this.f11143a;
            if (i11 >= fArr2.length) {
                break;
            }
            int i12 = i11 - 1;
            float f10 = (fArr2[i12] + fArr2[i11]) / 2.0f;
            double[] dArr = this.f11144b;
            d11 += (dArr[i11] - dArr[i12]) * ((double) f10);
            i11++;
        }
        int i13 = 0;
        while (true) {
            float[] fArr3 = this.f11143a;
            if (i13 >= fArr3.length) {
                break;
            }
            fArr3[i13] = (float) (((double) fArr3[i13]) * (d10 / d11));
            i13++;
        }
        this.f11145c[0] = 0.0d;
        int i14 = 1;
        while (true) {
            float[] fArr4 = this.f11143a;
            if (i14 >= fArr4.length) {
                this.f11150h = true;
                return;
            }
            int i15 = i14 - 1;
            float f11 = (fArr4[i15] + fArr4[i14]) / 2.0f;
            double[] dArr2 = this.f11144b;
            double d12 = dArr2[i14] - dArr2[i15];
            double[] dArr3 = this.f11145c;
            dArr3[i14] = dArr3[i15] + (d12 * ((double) f11));
            i14++;
        }
    }

    public void setType(int i10, String str) {
        this.f11148f = i10;
        this.f11146d = str;
        if (str != null) {
            this.f11147e = l.buildWave(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f11144b) + " period=" + Arrays.toString(this.f11143a);
    }
}
