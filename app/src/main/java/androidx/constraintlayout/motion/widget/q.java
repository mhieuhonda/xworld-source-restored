package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.b;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class q implements Comparable {
    public static final boolean DEBUG = false;
    public static final boolean OLD_WAY = false;
    public static final String TAG = "MotionPaths";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String[] f11765t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.d f11766a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11773h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n f11779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedHashMap f11780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double[] f11783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double[] f11784s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11767b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11774i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11775j = Float.NaN;

    public q() {
        int i10 = e.UNSET;
        this.f11776k = i10;
        this.f11777l = i10;
        this.f11778m = Float.NaN;
        this.f11779n = null;
        this.f11780o = new LinkedHashMap();
        this.f11781p = 0;
        this.f11783r = new double[18];
        this.f11784s = new double[18];
    }

    public final boolean a(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void applyParameters(b.a aVar) {
        this.f11766a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(aVar.motion.mTransitionEasing);
        b.c cVar = aVar.motion;
        this.f11776k = cVar.mPathMotionArc;
        this.f11777l = cVar.mAnimateRelativeTo;
        this.f11774i = cVar.mPathRotate;
        this.f11767b = cVar.mDrawPath;
        this.f11782q = cVar.mAnimateCircleAngleTo;
        this.f11775j = aVar.propertySet.mProgress;
        this.f11778m = aVar.layout.circleAngle;
        for (String str : aVar.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.mCustomConstraints.get(str);
            if (constraintAttribute != null && constraintAttribute.isContinuous()) {
                this.f11780o.put(str, constraintAttribute);
            }
        }
    }

    public void b(q qVar, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zA = a(this.f11770e, qVar.f11770e);
        boolean zA2 = a(this.f11771f, qVar.f11771f);
        zArr[0] = zArr[0] | a(this.f11769d, qVar.f11769d);
        boolean z11 = zA | zA2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | a(this.f11772g, qVar.f11772g);
        zArr[4] = a(this.f11773h, qVar.f11773h) | zArr[4];
    }

    public void c(double[] dArr, int[] iArr) {
        float[] fArr = {this.f11769d, this.f11770e, this.f11771f, this.f11772g, this.f11773h, this.f11774i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[r1];
                i10++;
            }
        }
    }

    public void configureRelativeTo(n nVar) {
        nVar.m(this.f11775j);
    }

    public void d(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.f11770e;
        float fCos = this.f11771f;
        float f10 = this.f11772g;
        float f11 = this.f11773h;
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
        n nVar = this.f11779n;
        if (nVar != null) {
            float[] fArr2 = new float[2];
            nVar.getCenter(d10, fArr2, new float[2]);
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
        float fSin = this.f11770e;
        float fCos = this.f11771f;
        float f11 = this.f11772g;
        float f12 = this.f11773h;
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
        n nVar = this.f11779n;
        if (nVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            nVar.getCenter(d10, fArr3, fArr4);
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
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11780o.get(str);
        int i11 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.numberOfInterpolatedValues() == 1) {
            dArr[i10] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = constraintAttribute.numberOfInterpolatedValues();
        constraintAttribute.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        while (i11 < iNumberOfInterpolatedValues) {
            dArr[i10] = r2[i11];
            i11++;
            i10++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int g(String str) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f11780o.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.numberOfInterpolatedValues();
    }

    public void h(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f11770e;
        float fCos = this.f11771f;
        float f11 = this.f11772g;
        float f12 = this.f11773h;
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
        n nVar = this.f11779n;
        if (nVar != null) {
            float centerX = nVar.getCenterX();
            float centerY = this.f11779n.getCenterY();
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
        return this.f11780o.containsKey(str);
    }

    public void j(i iVar, q qVar, q qVar2) {
        float f10 = iVar.f11607a / 100.0f;
        this.f11768c = f10;
        this.f11767b = iVar.f11654h;
        float f11 = Float.isNaN(iVar.f11655i) ? f10 : iVar.f11655i;
        float f12 = Float.isNaN(iVar.f11656j) ? f10 : iVar.f11656j;
        float f13 = qVar2.f11772g;
        float f14 = qVar.f11772g;
        float f15 = qVar2.f11773h;
        float f16 = qVar.f11773h;
        this.f11769d = this.f11768c;
        float f17 = qVar.f11770e;
        float f18 = qVar.f11771f;
        float f19 = f10;
        float f20 = (qVar2.f11770e + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (qVar2.f11771f + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = ((f13 - f14) * f11) / 2.0f;
        this.f11770e = (int) ((f17 + (f20 * f19)) - f22);
        float f23 = ((f15 - f16) * f12) / 2.0f;
        this.f11771f = (int) ((f18 + (f21 * f19)) - f23);
        this.f11772g = (int) (f14 + r9);
        this.f11773h = (int) (f16 + r12);
        float f24 = Float.isNaN(iVar.f11657k) ? f19 : iVar.f11657k;
        float f25 = Float.isNaN(iVar.f11660n) ? 0.0f : iVar.f11660n;
        if (!Float.isNaN(iVar.f11658l)) {
            f19 = iVar.f11658l;
        }
        float f26 = Float.isNaN(iVar.f11659m) ? 0.0f : iVar.f11659m;
        this.f11781p = 0;
        this.f11770e = (int) (((qVar.f11770e + (f24 * f20)) + (f26 * f21)) - f22);
        this.f11771f = (int) (((qVar.f11771f + (f20 * f25)) + (f21 * f19)) - f23);
        this.f11766a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(iVar.f11652f);
        this.f11776k = iVar.f11653g;
    }

    public void k(i iVar, q qVar, q qVar2) {
        float f10 = iVar.f11607a / 100.0f;
        this.f11768c = f10;
        this.f11767b = iVar.f11654h;
        float f11 = Float.isNaN(iVar.f11655i) ? f10 : iVar.f11655i;
        float f12 = Float.isNaN(iVar.f11656j) ? f10 : iVar.f11656j;
        float f13 = qVar2.f11772g - qVar.f11772g;
        float f14 = qVar2.f11773h - qVar.f11773h;
        this.f11769d = this.f11768c;
        if (!Float.isNaN(iVar.f11657k)) {
            f10 = iVar.f11657k;
        }
        float f15 = qVar.f11770e;
        float f16 = qVar.f11772g;
        float f17 = qVar.f11771f;
        float f18 = qVar.f11773h;
        float f19 = f10;
        float f20 = (qVar2.f11770e + (qVar2.f11772g / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (qVar2.f11771f + (qVar2.f11773h / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = (f13 * f11) / 2.0f;
        this.f11770e = (int) ((f15 + f22) - f23);
        float f24 = f21 * f19;
        float f25 = (f14 * f12) / 2.0f;
        this.f11771f = (int) ((f17 + f24) - f25);
        this.f11772g = (int) (f16 + r7);
        this.f11773h = (int) (f18 + r8);
        float f26 = Float.isNaN(iVar.f11658l) ? 0.0f : iVar.f11658l;
        this.f11781p = 1;
        float f27 = (int) ((qVar.f11770e + f22) - f23);
        float f28 = (int) ((qVar.f11771f + f24) - f25);
        this.f11770e = f27 + ((-f21) * f26);
        this.f11771f = f28 + (f20 * f26);
        this.f11777l = this.f11777l;
        this.f11766a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(iVar.f11652f);
        this.f11776k = iVar.f11653g;
    }

    public void l(int i10, int i11, i iVar, q qVar, q qVar2) {
        float fMin;
        float f10;
        float f11 = iVar.f11607a / 100.0f;
        this.f11768c = f11;
        this.f11767b = iVar.f11654h;
        this.f11781p = iVar.f11661o;
        float f12 = Float.isNaN(iVar.f11655i) ? f11 : iVar.f11655i;
        float f13 = Float.isNaN(iVar.f11656j) ? f11 : iVar.f11656j;
        float f14 = qVar2.f11772g;
        float f15 = qVar.f11772g;
        float f16 = qVar2.f11773h;
        float f17 = qVar.f11773h;
        this.f11769d = this.f11768c;
        this.f11772g = (int) (f15 + ((f14 - f15) * f12));
        this.f11773h = (int) (f17 + ((f16 - f17) * f13));
        int i12 = iVar.f11661o;
        if (i12 == 1) {
            float f18 = Float.isNaN(iVar.f11657k) ? f11 : iVar.f11657k;
            float f19 = qVar2.f11770e;
            float f20 = qVar.f11770e;
            this.f11770e = (f18 * (f19 - f20)) + f20;
            if (!Float.isNaN(iVar.f11658l)) {
                f11 = iVar.f11658l;
            }
            float f21 = qVar2.f11771f;
            float f22 = qVar.f11771f;
            this.f11771f = (f11 * (f21 - f22)) + f22;
        } else if (i12 != 2) {
            float f23 = Float.isNaN(iVar.f11657k) ? f11 : iVar.f11657k;
            float f24 = qVar2.f11770e;
            float f25 = qVar.f11770e;
            this.f11770e = (f23 * (f24 - f25)) + f25;
            if (!Float.isNaN(iVar.f11658l)) {
                f11 = iVar.f11658l;
            }
            float f26 = qVar2.f11771f;
            float f27 = qVar.f11771f;
            this.f11771f = (f11 * (f26 - f27)) + f27;
        } else {
            if (Float.isNaN(iVar.f11657k)) {
                float f28 = qVar2.f11770e;
                float f29 = qVar.f11770e;
                fMin = ((f28 - f29) * f11) + f29;
            } else {
                fMin = Math.min(f13, f12) * iVar.f11657k;
            }
            this.f11770e = fMin;
            if (Float.isNaN(iVar.f11658l)) {
                float f30 = qVar2.f11771f;
                float f31 = qVar.f11771f;
                f10 = (f11 * (f30 - f31)) + f31;
            } else {
                f10 = iVar.f11658l;
            }
            this.f11771f = f10;
        }
        this.f11777l = qVar.f11777l;
        this.f11766a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(iVar.f11652f);
        this.f11776k = iVar.f11653g;
    }

    public void m(int i10, int i11, i iVar, q qVar, q qVar2) {
        float f10 = iVar.f11607a / 100.0f;
        this.f11768c = f10;
        this.f11767b = iVar.f11654h;
        float f11 = Float.isNaN(iVar.f11655i) ? f10 : iVar.f11655i;
        float f12 = Float.isNaN(iVar.f11656j) ? f10 : iVar.f11656j;
        float f13 = qVar2.f11772g;
        float f14 = qVar.f11772g;
        float f15 = qVar2.f11773h;
        float f16 = qVar.f11773h;
        this.f11769d = this.f11768c;
        float f17 = qVar.f11770e;
        float f18 = qVar.f11771f;
        float f19 = qVar2.f11770e + (f13 / 2.0f);
        float f20 = qVar2.f11771f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f11770e = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.f11771f = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.f11772g = (int) (f14 + f21);
        this.f11773h = (int) (f16 + f22);
        this.f11781p = 2;
        if (!Float.isNaN(iVar.f11657k)) {
            this.f11770e = (int) (iVar.f11657k * ((int) (i10 - this.f11772g)));
        }
        if (!Float.isNaN(iVar.f11658l)) {
            this.f11771f = (int) (iVar.f11658l * ((int) (i11 - this.f11773h)));
        }
        this.f11777l = this.f11777l;
        this.f11766a = androidx.constraintlayout.core.motion.utils.d.getInterpolator(iVar.f11652f);
        this.f11776k = iVar.f11653g;
    }

    public void n(float f10, float f11, float f12, float f13) {
        this.f11770e = f10;
        this.f11771f = f11;
        this.f11772g = f12;
        this.f11773h = f13;
    }

    public void o(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + 0.0f;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float fSin = this.f11770e;
        float fCos = this.f11771f;
        float f12 = this.f11772g;
        float f13 = this.f11773h;
        if (iArr.length != 0 && this.f11783r.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f11783r = new double[i10];
            this.f11784s = new double[i10];
        }
        Arrays.fill(this.f11783r, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f11783r;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f11784s[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.f11783r;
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
                if (!Double.isNaN(this.f11783r[i13])) {
                    d10 = this.f11783r[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.f11784s[i13];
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
        n nVar = this.f11779n;
        if (nVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            nVar.getCenter(f10, fArr, fArr2);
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
                view.setRotation((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, f26))));
            }
        } else if (!Float.isNaN(f21)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f21) + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
        }
        if (view instanceof d) {
            ((d) view).layout(fSin, fCos, f12 + fSin, f13 + fCos);
            return;
        }
        float f27 = fSin + 0.5f;
        int i14 = (int) f27;
        float f28 = fCos + 0.5f;
        int i15 = (int) f28;
        int i16 = (int) (f27 + f12);
        int i17 = (int) (f28 + f13);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }

    public void setupRelative(n nVar, q qVar) {
        double d10 = ((this.f11770e + (this.f11772g / 2.0f)) - qVar.f11770e) - (qVar.f11772g / 2.0f);
        double d11 = ((this.f11771f + (this.f11773h / 2.0f)) - qVar.f11771f) - (qVar.f11773h / 2.0f);
        this.f11779n = nVar;
        this.f11770e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f11778m)) {
            this.f11771f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f11771f = (float) Math.toRadians(this.f11778m);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull q qVar) {
        return Float.compare(this.f11769d, qVar.f11769d);
    }

    public q(int i10, int i11, i iVar, q qVar, q qVar2) {
        int i12 = e.UNSET;
        this.f11776k = i12;
        this.f11777l = i12;
        this.f11778m = Float.NaN;
        this.f11779n = null;
        this.f11780o = new LinkedHashMap();
        this.f11781p = 0;
        this.f11783r = new double[18];
        this.f11784s = new double[18];
        if (qVar.f11777l != e.UNSET) {
            l(i10, i11, iVar, qVar, qVar2);
            return;
        }
        int i13 = iVar.f11661o;
        if (i13 == 1) {
            k(iVar, qVar, qVar2);
        } else if (i13 != 2) {
            j(iVar, qVar, qVar2);
        } else {
            m(i10, i11, iVar, qVar, qVar2);
        }
    }
}
