package r4;

import java.util.Arrays;
import java.util.HashMap;
import r4.e;

/* JADX INFO: loaded from: classes3.dex */
public class d implements Comparable {
    public static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    public static final boolean OLD_WAY = false;
    public static final int PERPENDICULAR = 1;
    public static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String[] f45030t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.d f45031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f45033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f45034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f45035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f45036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f45037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f45040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f45041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f45042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f45043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f45044n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap f45045o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f45046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f45047q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double[] f45048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double[] f45049s;

    public d() {
        this.f45032b = 0;
        this.f45039i = Float.NaN;
        this.f45040j = Float.NaN;
        this.f45041k = -1;
        this.f45042l = -1;
        this.f45043m = Float.NaN;
        this.f45044n = null;
        this.f45045o = new HashMap();
        this.f45046p = 0;
        this.f45048r = new double[18];
        this.f45049s = new double[18];
    }

    public final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void applyParameters(e eVar) {
        this.f45031a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(eVar.f45051b.mTransitionEasing);
        e.a aVar = eVar.f45051b;
        this.f45041k = aVar.mPathMotionArc;
        this.f45042l = aVar.mAnimateRelativeTo;
        this.f45039i = aVar.mPathRotate;
        this.f45032b = aVar.mDrawPath;
        this.f45047q = aVar.mAnimateCircleAngleTo;
        this.f45040j = eVar.f45052c.mProgress;
        this.f45043m = 0.0f;
        for (String str : eVar.getCustomAttributeNames()) {
            a customAttribute = eVar.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.f45045o.put(str, customAttribute);
            }
        }
    }

    public void b(d dVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zA = a(this.f45035e, dVar.f45035e);
        boolean zA2 = a(this.f45036f, dVar.f45036f);
        zArr[0] = zArr[0] | a(this.f45034d, dVar.f45034d);
        boolean z11 = zA | zA2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | a(this.f45037g, dVar.f45037g);
        zArr[4] = a(this.f45038h, dVar.f45038h) | zArr[4];
    }

    public void c(double[] dArr, int[] iArr) {
        float[] fArr = {this.f45034d, this.f45035e, this.f45036f, this.f45037g, this.f45038h, this.f45039i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[r1];
                i10++;
            }
        }
    }

    public void configureRelativeTo(b bVar) {
        bVar.c(this.f45040j);
    }

    public void d(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.f45035e;
        float fCos = this.f45036f;
        float f10 = this.f45037g;
        float f11 = this.f45038h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        b bVar = this.f45044n;
        if (bVar != null) {
            float[] fArr2 = new float[2];
            bVar.getCenter(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = f13;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (d12 * Math.cos(d13))) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = fSin + (f10 / 2.0f) + 0.0f;
        fArr[i10 + 1] = fCos + (f11 / 2.0f) + 0.0f;
    }

    public void e(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fSin = this.f45035e;
        float fCos = this.f45036f;
        float f11 = this.f45037g;
        float f12 = this.f45038h;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fCos2 = (f16 / 2.0f) + f15;
        b bVar = this.f45044n;
        if (bVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            bVar.getCenter(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((((double) f20) + (Math.sin(d12) * d11)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dSin = ((double) f22) + (Math.sin(d12) * d13);
            double d14 = f15;
            float fCos3 = (float) (dSin + (Math.cos(d12) * d14));
            fCos2 = (float) ((((double) f23) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f19 = fCos3;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = fSin + (f11 / f10) + 0.0f;
        fArr[1] = fCos + (f12 / f10) + 0.0f;
        fArr2[0] = f19;
        fArr2[1] = fCos2;
    }

    public int f(String str, double[] dArr, int i10) {
        a aVar = (a) this.f45045o.get(str);
        int i11 = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.numberOfInterpolatedValues() == 1) {
            dArr[i10] = aVar.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = aVar.numberOfInterpolatedValues();
        aVar.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        while (i11 < iNumberOfInterpolatedValues) {
            dArr[i10] = r2[i11];
            i11++;
            i10++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int g(String str) {
        a aVar = (a) this.f45045o.get(str);
        if (aVar == null) {
            return 0;
        }
        return aVar.numberOfInterpolatedValues();
    }

    public void h(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f45035e;
        float fCos = this.f45036f;
        float f11 = this.f45037g;
        float f12 = this.f45038h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f13 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        b bVar = this.f45044n;
        if (bVar != null) {
            float centerX = bVar.getCenterX();
            float centerY = this.f45044n.getCenterY();
            double d10 = f10;
            double d11 = fCos;
            float fSin = (float) ((((double) centerX) + (Math.sin(d11) * d10)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) centerY) - (d10 * Math.cos(d11))) - ((double) (f12 / 2.0f)));
            f10 = fSin;
        }
        float f14 = f11 + f10;
        float f15 = f12 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i10] = f10 + 0.0f;
        fArr[i10 + 1] = fCos + 0.0f;
        fArr[i10 + 2] = f14 + 0.0f;
        fArr[i10 + 3] = fCos + 0.0f;
        fArr[i10 + 4] = f14 + 0.0f;
        fArr[i10 + 5] = f15 + 0.0f;
        fArr[i10 + 6] = f10 + 0.0f;
        fArr[i10 + 7] = f15 + 0.0f;
    }

    public boolean i(String str) {
        return this.f45045o.containsKey(str);
    }

    public void j(androidx.constraintlayout.core.motion.key.d dVar, d dVar2, d dVar3) {
        float f10 = dVar.mFramePosition / 100.0f;
        this.f45033c = f10;
        this.f45032b = dVar.mDrawPath;
        float f11 = Float.isNaN(dVar.mPercentWidth) ? f10 : dVar.mPercentWidth;
        float f12 = Float.isNaN(dVar.mPercentHeight) ? f10 : dVar.mPercentHeight;
        float f13 = dVar3.f45037g;
        float f14 = dVar2.f45037g;
        float f15 = dVar3.f45038h;
        float f16 = dVar2.f45038h;
        this.f45034d = this.f45033c;
        float f17 = dVar2.f45035e;
        float f18 = dVar2.f45036f;
        float f19 = f10;
        float f20 = (dVar3.f45035e + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (dVar3.f45036f + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = ((f13 - f14) * f11) / 2.0f;
        this.f45035e = (int) ((f17 + (f20 * f19)) - f22);
        float f23 = ((f15 - f16) * f12) / 2.0f;
        this.f45036f = (int) ((f18 + (f21 * f19)) - f23);
        this.f45037g = (int) (f14 + r9);
        this.f45038h = (int) (f16 + r12);
        float f24 = Float.isNaN(dVar.mPercentX) ? f19 : dVar.mPercentX;
        float f25 = Float.isNaN(dVar.mAltPercentY) ? 0.0f : dVar.mAltPercentY;
        if (!Float.isNaN(dVar.mPercentY)) {
            f19 = dVar.mPercentY;
        }
        float f26 = Float.isNaN(dVar.mAltPercentX) ? 0.0f : dVar.mAltPercentX;
        this.f45046p = 0;
        this.f45035e = (int) (((dVar2.f45035e + (f24 * f20)) + (f26 * f21)) - f22);
        this.f45036f = (int) (((dVar2.f45036f + (f20 * f25)) + (f21 * f19)) - f23);
        this.f45031a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(dVar.mTransitionEasing);
        this.f45041k = dVar.mPathMotionArc;
    }

    public void k(androidx.constraintlayout.core.motion.key.d dVar, d dVar2, d dVar3) {
        float f10 = dVar.mFramePosition / 100.0f;
        this.f45033c = f10;
        this.f45032b = dVar.mDrawPath;
        float f11 = Float.isNaN(dVar.mPercentWidth) ? f10 : dVar.mPercentWidth;
        float f12 = Float.isNaN(dVar.mPercentHeight) ? f10 : dVar.mPercentHeight;
        float f13 = dVar3.f45037g - dVar2.f45037g;
        float f14 = dVar3.f45038h - dVar2.f45038h;
        this.f45034d = this.f45033c;
        if (!Float.isNaN(dVar.mPercentX)) {
            f10 = dVar.mPercentX;
        }
        float f15 = dVar2.f45035e;
        float f16 = dVar2.f45037g;
        float f17 = dVar2.f45036f;
        float f18 = dVar2.f45038h;
        float f19 = f10;
        float f20 = (dVar3.f45035e + (dVar3.f45037g / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (dVar3.f45036f + (dVar3.f45038h / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = (f13 * f11) / 2.0f;
        this.f45035e = (int) ((f15 + f22) - f23);
        float f24 = f21 * f19;
        float f25 = (f14 * f12) / 2.0f;
        this.f45036f = (int) ((f17 + f24) - f25);
        this.f45037g = (int) (f16 + r7);
        this.f45038h = (int) (f18 + r8);
        float f26 = Float.isNaN(dVar.mPercentY) ? 0.0f : dVar.mPercentY;
        this.f45046p = 1;
        float f27 = (int) ((dVar2.f45035e + f22) - f23);
        float f28 = (int) ((dVar2.f45036f + f24) - f25);
        this.f45035e = f27 + ((-f21) * f26);
        this.f45036f = f28 + (f20 * f26);
        this.f45042l = this.f45042l;
        this.f45031a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(dVar.mTransitionEasing);
        this.f45041k = dVar.mPathMotionArc;
    }

    public void l(int i10, int i11, androidx.constraintlayout.core.motion.key.d dVar, d dVar2, d dVar3) {
        float fMin;
        float f10;
        float f11 = dVar.mFramePosition / 100.0f;
        this.f45033c = f11;
        this.f45032b = dVar.mDrawPath;
        this.f45046p = dVar.mPositionType;
        float f12 = Float.isNaN(dVar.mPercentWidth) ? f11 : dVar.mPercentWidth;
        float f13 = Float.isNaN(dVar.mPercentHeight) ? f11 : dVar.mPercentHeight;
        float f14 = dVar3.f45037g;
        float f15 = dVar2.f45037g;
        float f16 = dVar3.f45038h;
        float f17 = dVar2.f45038h;
        this.f45034d = this.f45033c;
        this.f45037g = (int) (f15 + ((f14 - f15) * f12));
        this.f45038h = (int) (f17 + ((f16 - f17) * f13));
        int i12 = dVar.mPositionType;
        if (i12 == 1) {
            float f18 = Float.isNaN(dVar.mPercentX) ? f11 : dVar.mPercentX;
            float f19 = dVar3.f45035e;
            float f20 = dVar2.f45035e;
            this.f45035e = (f18 * (f19 - f20)) + f20;
            if (!Float.isNaN(dVar.mPercentY)) {
                f11 = dVar.mPercentY;
            }
            float f21 = dVar3.f45036f;
            float f22 = dVar2.f45036f;
            this.f45036f = (f11 * (f21 - f22)) + f22;
        } else if (i12 != 2) {
            float f23 = Float.isNaN(dVar.mPercentX) ? f11 : dVar.mPercentX;
            float f24 = dVar3.f45035e;
            float f25 = dVar2.f45035e;
            this.f45035e = (f23 * (f24 - f25)) + f25;
            if (!Float.isNaN(dVar.mPercentY)) {
                f11 = dVar.mPercentY;
            }
            float f26 = dVar3.f45036f;
            float f27 = dVar2.f45036f;
            this.f45036f = (f11 * (f26 - f27)) + f27;
        } else {
            if (Float.isNaN(dVar.mPercentX)) {
                float f28 = dVar3.f45035e;
                float f29 = dVar2.f45035e;
                fMin = ((f28 - f29) * f11) + f29;
            } else {
                fMin = Math.min(f13, f12) * dVar.mPercentX;
            }
            this.f45035e = fMin;
            if (Float.isNaN(dVar.mPercentY)) {
                float f30 = dVar3.f45036f;
                float f31 = dVar2.f45036f;
                f10 = (f11 * (f30 - f31)) + f31;
            } else {
                f10 = dVar.mPercentY;
            }
            this.f45036f = f10;
        }
        this.f45042l = dVar2.f45042l;
        this.f45031a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(dVar.mTransitionEasing);
        this.f45041k = dVar.mPathMotionArc;
    }

    public void m(int i10, int i11, androidx.constraintlayout.core.motion.key.d dVar, d dVar2, d dVar3) {
        float f10 = dVar.mFramePosition / 100.0f;
        this.f45033c = f10;
        this.f45032b = dVar.mDrawPath;
        float f11 = Float.isNaN(dVar.mPercentWidth) ? f10 : dVar.mPercentWidth;
        float f12 = Float.isNaN(dVar.mPercentHeight) ? f10 : dVar.mPercentHeight;
        float f13 = dVar3.f45037g;
        float f14 = dVar2.f45037g;
        float f15 = dVar3.f45038h;
        float f16 = dVar2.f45038h;
        this.f45034d = this.f45033c;
        float f17 = dVar2.f45035e;
        float f18 = dVar2.f45036f;
        float f19 = dVar3.f45035e + (f13 / 2.0f);
        float f20 = dVar3.f45036f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f45035e = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.f45036f = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.f45037g = (int) (f14 + f21);
        this.f45038h = (int) (f16 + f22);
        this.f45046p = 2;
        if (!Float.isNaN(dVar.mPercentX)) {
            this.f45035e = (int) (dVar.mPercentX * ((int) (i10 - this.f45037g)));
        }
        if (!Float.isNaN(dVar.mPercentY)) {
            this.f45036f = (int) (dVar.mPercentY * ((int) (i11 - this.f45038h)));
        }
        this.f45042l = this.f45042l;
        this.f45031a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(dVar.mTransitionEasing);
        this.f45041k = dVar.mPathMotionArc;
    }

    public void n(float f10, float f11, float f12, float f13) {
        this.f45035e = f10;
        this.f45036f = f11;
        this.f45037g = f12;
        this.f45038h = f13;
    }

    public void o(float f10, e eVar, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f11;
        float fSin = this.f45035e;
        float fCos = this.f45036f;
        float f12 = this.f45037g;
        float f13 = this.f45038h;
        if (iArr.length != 0 && this.f45048r.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f45048r = new double[i10];
            this.f45049s = new double[i10];
        }
        Arrays.fill(this.f45048r, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f45048r;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f45049s[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.f45048r;
            if (i13 >= dArr5.length) {
                break;
            }
            boolean zIsNaN = Double.isNaN(dArr5[i13]);
            double d10 = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            if (zIsNaN && (dArr3 == null || dArr3[i13] == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE)) {
                f11 = f14;
            } else {
                if (dArr3 != null) {
                    d10 = dArr3[i13];
                }
                if (!Double.isNaN(this.f45048r[i13])) {
                    d10 = this.f45048r[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.f45049s[i13];
                if (i13 == 1) {
                    f14 = f11;
                    f15 = f20;
                    fSin = f19;
                } else if (i13 == 2) {
                    f14 = f11;
                    f16 = f20;
                    fCos = f19;
                } else if (i13 == 3) {
                    f14 = f11;
                    f17 = f20;
                    f12 = f19;
                } else if (i13 == 4) {
                    f14 = f11;
                    f18 = f20;
                    f13 = f19;
                } else if (i13 == 5) {
                    f14 = f19;
                }
                i13++;
            }
            f14 = f11;
            i13++;
        }
        float f21 = f14;
        b bVar = this.f45044n;
        if (bVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            bVar.getCenter(f10, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            double d11 = f22;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) f23) - (Math.cos(d13) * d12)) - ((double) (f13 / 2.0f)));
            double d14 = f24;
            double d15 = f15;
            double dSin = d14 + (Math.sin(d13) * d15);
            double dCos = Math.cos(d13) * d12;
            double d16 = f16;
            float f26 = (float) (dSin + (dCos * d16));
            float fCos2 = (float) ((((double) f25) - (d15 * Math.cos(d13))) + (Math.sin(d13) * d12 * d16));
            if (dArr2.length >= 2) {
                dArr2[0] = f26;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f21)) {
                eVar.setRotationZ((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, f26))));
            }
        } else if (!Float.isNaN(f21)) {
            eVar.setRotationZ((float) (((double) 0.0f) + ((double) f21) + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
        }
        float f27 = fSin + 0.5f;
        float f28 = fCos + 0.5f;
        eVar.layout((int) f27, (int) f28, (int) (f27 + f12), (int) (f28 + f13));
    }

    public void setupRelative(b bVar, d dVar) {
        double d10 = ((this.f45035e + (this.f45037g / 2.0f)) - dVar.f45035e) - (dVar.f45037g / 2.0f);
        double d11 = ((this.f45036f + (this.f45038h / 2.0f)) - dVar.f45036f) - (dVar.f45038h / 2.0f);
        this.f45044n = bVar;
        this.f45035e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f45043m)) {
            this.f45036f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f45036f = (float) Math.toRadians(this.f45043m);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(d dVar) {
        return Float.compare(this.f45034d, dVar.f45034d);
    }

    public d(int i10, int i11, androidx.constraintlayout.core.motion.key.d dVar, d dVar2, d dVar3) {
        this.f45032b = 0;
        this.f45039i = Float.NaN;
        this.f45040j = Float.NaN;
        this.f45041k = -1;
        this.f45042l = -1;
        this.f45043m = Float.NaN;
        this.f45044n = null;
        this.f45045o = new HashMap();
        this.f45046p = 0;
        this.f45048r = new double[18];
        this.f45049s = new double[18];
        if (dVar2.f45042l != -1) {
            l(i10, i11, dVar, dVar2, dVar3);
            return;
        }
        int i12 = dVar.mPositionType;
        if (i12 == 1) {
            k(dVar, dVar2, dVar3);
        } else if (i12 != 2) {
            j(dVar, dVar2, dVar3);
        } else {
            m(i10, i11, dVar, dVar2, dVar3);
        }
    }
}
