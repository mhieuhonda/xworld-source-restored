package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.c0;
import androidx.constraintlayout.motion.utils.c;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.motion.utils.f;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class n {
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    public static final int ROTATION_LEFT = 2;
    public static final int ROTATION_RIGHT = 1;
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public HashMap f11734B;
    public HashMap C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public HashMap f11735D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public l[] f11736E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public View f11737H;
    public int I;
    public float J;
    public Interpolator K;
    public boolean L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f11739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11740c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11742e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b[] f11748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b f11749l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f11755r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double[] f11756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double[] f11757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String[] f11758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int[] f11759v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f11738a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11741d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11743f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f11744g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f11745h = new q();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f11746i = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f11747j = new m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11750m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11751n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11752o = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11760w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float[] f11761x = new float[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f11762y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float[] f11763z = new float[1];
    public ArrayList A = new ArrayList();

    public class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f11764a;

        public a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f11764a = dVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f11764a.get(f10);
        }
    }

    public n(View view) {
        int i10 = e.UNSET;
        this.F = i10;
        this.G = i10;
        this.f11737H = null;
        this.I = i10;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        setView(view);
    }

    public static Interpolator j(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new a(androidx.constraintlayout.core.motion.utils.d.getInterpolator(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    public void a(ArrayList arrayList) {
        this.A.addAll(arrayList);
    }

    public void addKey(e eVar) {
        this.A.add(eVar);
    }

    public int b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.f11748k[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.f11762y.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = ((q) it.next()).f11781p;
                i10++;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < timePoints.length; i12++) {
            this.f11748k[0].getPos(timePoints[i12], this.f11756s);
            this.f11744g.d(timePoints[i12], this.f11755r, this.f11756s, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    public void c(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap map = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar = map == null ? null : (androidx.constraintlayout.core.motion.utils.p) map.get("translationX");
        HashMap map2 = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar2 = map2 == null ? null : (androidx.constraintlayout.core.motion.utils.p) map2.get("translationY");
        HashMap map3 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar = map3 == null ? null : (androidx.constraintlayout.motion.utils.c) map3.get("translationX");
        HashMap map4 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar2 = map4 != null ? (androidx.constraintlayout.motion.utils.c) map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f11752o;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f11751n;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double d10 = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f11744g.f11766a;
            float f15 = Float.NaN;
            for (q qVar : this.f11762y) {
                androidx.constraintlayout.core.motion.utils.d dVar2 = qVar.f11766a;
                if (dVar2 != null) {
                    float f16 = qVar.f11768c;
                    if (f16 < fMin) {
                        f13 = f16;
                        dVar = dVar2;
                    } else if (Float.isNaN(f15)) {
                        f15 = qVar.f11768c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                d10 = (((float) dVar.get((fMin - f13) / r16)) * (f15 - f13)) + f13;
            }
            this.f11748k[0].getPos(d10, this.f11756s);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f11749l;
            if (bVar != null) {
                double[] dArr = this.f11756s;
                if (dArr.length > 0) {
                    bVar.getPos(d10, dArr);
                }
            }
            int i13 = i12 * 2;
            this.f11744g.d(d10, this.f11755r, this.f11756s, fArr, i13);
            if (cVar != null) {
                fArr[i13] = fArr[i13] + cVar.get(fMin);
            } else if (pVar != null) {
                fArr[i13] = fArr[i13] + pVar.get(fMin);
            }
            if (cVar2 != null) {
                int i14 = i13 + 1;
                fArr[i14] = fArr[i14] + cVar2.get(fMin);
            } else if (pVar2 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + pVar2.get(fMin);
            }
            i12++;
            i11 = i10;
            f10 = 1.0f;
        }
    }

    public void d(float f10, float[] fArr, int i10) {
        this.f11748k[0].getPos(g(f10, null), this.f11756s);
        this.f11744g.h(this.f11755r, this.f11756s, fArr, i10);
    }

    public void e(float[] fArr, int i10) {
        float f10 = 1.0f / (i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11748k[0].getPos(g(i11 * f10, null), this.f11756s);
            this.f11744g.h(this.f11755r, this.f11756s, fArr, i11 * 8);
        }
    }

    public void f(boolean z10) {
        if (!"button".equals(b.getName(this.f11739b)) || this.f11736E == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            l[] lVarArr = this.f11736E;
            if (i10 >= lVarArr.length) {
                return;
            }
            lVarArr[i10].conditionallyFire(z10 ? -100.0f : 100.0f, this.f11739b);
            i10++;
        }
    }

    public final float g(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f11752o;
            if (f12 != 1.0d) {
                float f13 = this.f11751n;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f11744g.f11766a;
        float f14 = Float.NaN;
        for (q qVar : this.f11762y) {
            androidx.constraintlayout.core.motion.utils.d dVar2 = qVar.f11766a;
            if (dVar2 != null) {
                float f15 = qVar.f11768c;
                if (f15 < f10) {
                    dVar = dVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = qVar.f11768c;
                }
            }
        }
        if (dVar != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) dVar.get(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) dVar.getDiff(d10);
            }
        }
        return f10;
    }

    public int getAnimateRelativeTo() {
        return this.f11744g.f11777l;
    }

    public void getCenter(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f11748k[0].getPos(d10, dArr);
        this.f11748k[0].getSlope(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f11744g.e(d10, this.f11755r, dArr, fArr, dArr2, fArr2);
    }

    public float getCenterX() {
        return this.f11753p;
    }

    public float getCenterY() {
        return this.f11754q;
    }

    public int getDrawPath() {
        int iMax = this.f11744g.f11767b;
        Iterator it = this.f11762y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((q) it.next()).f11767b);
        }
        return Math.max(iMax, this.f11745h.f11767b);
    }

    public float getFinalHeight() {
        return this.f11745h.f11773h;
    }

    public float getFinalWidth() {
        return this.f11745h.f11772g;
    }

    public float getFinalX() {
        return this.f11745h.f11770e;
    }

    public float getFinalY() {
        return this.f11745h.f11771f;
    }

    public int getKeyFrameInfo(int i10, int[] iArr) {
        float[] fArr = new float[2];
        int i11 = 0;
        int i12 = 0;
        for (e eVar : this.A) {
            int i13 = eVar.mType;
            if (i13 == i10 || i10 != -1) {
                iArr[i12] = 0;
                iArr[i12 + 1] = i13;
                int i14 = eVar.f11607a;
                iArr[i12 + 2] = i14;
                double d10 = i14 / 100.0f;
                this.f11748k[0].getPos(d10, this.f11756s);
                this.f11744g.d(d10, this.f11755r, this.f11756s, fArr, 0);
                iArr[i12 + 3] = Float.floatToIntBits(fArr[0]);
                int i15 = i12 + 4;
                iArr[i15] = Float.floatToIntBits(fArr[1]);
                if (eVar instanceof i) {
                    i iVar = (i) eVar;
                    iArr[i12 + 5] = iVar.f11661o;
                    iArr[i12 + 6] = Float.floatToIntBits(iVar.f11657k);
                    i15 = i12 + 7;
                    iArr[i15] = Float.floatToIntBits(iVar.f11658l);
                }
                int i16 = i15 + 1;
                iArr[i12] = i16 - i12;
                i11++;
                i12 = i16;
            }
        }
        return i11;
    }

    public int getKeyFramePositions(int[] iArr, float[] fArr) {
        int i10 = 0;
        int i11 = 0;
        for (e eVar : this.A) {
            int i12 = eVar.f11607a;
            iArr[i10] = (eVar.mType * 1000) + i12;
            double d10 = i12 / 100.0f;
            this.f11748k[0].getPos(d10, this.f11756s);
            this.f11744g.d(d10, this.f11755r, this.f11756s, fArr, i11);
            i11 += 2;
            i10++;
        }
        return i10;
    }

    public float getStartHeight() {
        return this.f11744g.f11773h;
    }

    public float getStartWidth() {
        return this.f11744g.f11772g;
    }

    public float getStartX() {
        return this.f11744g.f11770e;
    }

    public float getStartY() {
        return this.f11744g.f11771f;
    }

    public int getTransformPivotTarget() {
        return this.G;
    }

    public View getView() {
        return this.f11739b;
    }

    public int h(String str, float[] fArr, int i10) {
        androidx.constraintlayout.core.motion.utils.p pVar = (androidx.constraintlayout.core.motion.utils.p) this.C.get(str);
        if (pVar == null) {
            return -1;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = pVar.get(i11 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void i(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fG = g(f10, this.f11763z);
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f11748k;
        int i10 = 0;
        if (bVarArr == null) {
            q qVar = this.f11745h;
            float f13 = qVar.f11770e;
            q qVar2 = this.f11744g;
            float f14 = f13 - qVar2.f11770e;
            float f15 = qVar.f11771f - qVar2.f11771f;
            float f16 = (qVar.f11772g - qVar2.f11772g) + f14;
            float f17 = (qVar.f11773h - qVar2.f11773h) + f15;
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            return;
        }
        double d10 = fG;
        bVarArr[0].getSlope(d10, this.f11757t);
        this.f11748k[0].getPos(d10, this.f11756s);
        float f18 = this.f11763z[0];
        while (true) {
            dArr = this.f11757t;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        androidx.constraintlayout.core.motion.utils.b bVar = this.f11749l;
        if (bVar == null) {
            this.f11744g.o(f11, f12, fArr, this.f11755r, dArr, this.f11756s);
            return;
        }
        double[] dArr2 = this.f11756s;
        if (dArr2.length > 0) {
            bVar.getPos(d10, dArr2);
            this.f11749l.getSlope(d10, this.f11757t);
            this.f11744g.o(f11, f12, fArr, this.f11755r, this.f11757t, this.f11756s);
        }
    }

    public q k(int i10) {
        return (q) this.f11762y.get(i10);
    }

    public float l(int i10, float f10, float f11) {
        q qVar = this.f11745h;
        float f12 = qVar.f11770e;
        q qVar2 = this.f11744g;
        float f13 = qVar2.f11770e;
        float f14 = f12 - f13;
        float f15 = qVar.f11771f;
        float f16 = qVar2.f11771f;
        float f17 = f15 - f16;
        float f18 = f13 + (qVar2.f11772g / 2.0f);
        float f19 = f16 + (qVar2.f11773h / 2.0f);
        float fHypot = (float) Math.hypot(f14, f17);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f20 = f10 - f18;
        float f21 = f11 - f19;
        if (((float) Math.hypot(f20, f21)) == 0.0f) {
            return 0.0f;
        }
        float f22 = (f20 * f14) + (f21 * f17);
        if (i10 == 0) {
            return f22 / fHypot;
        }
        if (i10 == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f22 * f22));
        }
        if (i10 == 2) {
            return f20 / f14;
        }
        if (i10 == 3) {
            return f21 / f14;
        }
        if (i10 == 4) {
            return f20 / f17;
        }
        if (i10 != 5) {
            return 0.0f;
        }
        return f21 / f17;
    }

    public double[] m(double d10) {
        this.f11748k[0].getPos(d10, this.f11756s);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f11749l;
        if (bVar != null) {
            double[] dArr = this.f11756s;
            if (dArr.length > 0) {
                bVar.getPos(d10, dArr);
            }
        }
        return this.f11756s;
    }

    public j n(int i10, int i11, float f10, float f11) {
        int i12;
        int i13;
        float f12;
        float f13;
        RectF rectF = new RectF();
        q qVar = this.f11744g;
        float f14 = qVar.f11770e;
        rectF.left = f14;
        float f15 = qVar.f11771f;
        rectF.top = f15;
        rectF.right = f14 + qVar.f11772g;
        rectF.bottom = f15 + qVar.f11773h;
        RectF rectF2 = new RectF();
        q qVar2 = this.f11745h;
        float f16 = qVar2.f11770e;
        rectF2.left = f16;
        float f17 = qVar2.f11771f;
        rectF2.top = f17;
        rectF2.right = f16 + qVar2.f11772g;
        rectF2.bottom = f17 + qVar2.f11773h;
        for (e eVar : this.A) {
            if (eVar instanceof j) {
                j jVar = (j) eVar;
                i12 = i10;
                i13 = i11;
                f12 = f10;
                f13 = f11;
                if (jVar.intersects(i12, i13, rectF, rectF2, f12, f13)) {
                    return jVar;
                }
            } else {
                i12 = i10;
                i13 = i11;
                f12 = f10;
                f13 = f11;
            }
            i10 = i12;
            i11 = i13;
            f10 = f12;
            f11 = f13;
        }
        return null;
    }

    public void o(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float fG = g(f10, this.f11763z);
        HashMap map = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar = map == null ? null : (androidx.constraintlayout.core.motion.utils.p) map.get("translationX");
        HashMap map2 = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar2 = map2 == null ? null : (androidx.constraintlayout.core.motion.utils.p) map2.get("translationY");
        HashMap map3 = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar3 = map3 == null ? null : (androidx.constraintlayout.core.motion.utils.p) map3.get("rotation");
        HashMap map4 = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar4 = map4 == null ? null : (androidx.constraintlayout.core.motion.utils.p) map4.get("scaleX");
        HashMap map5 = this.C;
        androidx.constraintlayout.core.motion.utils.p pVar5 = map5 == null ? null : (androidx.constraintlayout.core.motion.utils.p) map5.get("scaleY");
        HashMap map6 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar = map6 == null ? null : (androidx.constraintlayout.motion.utils.c) map6.get("translationX");
        HashMap map7 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar2 = map7 == null ? null : (androidx.constraintlayout.motion.utils.c) map7.get("translationY");
        HashMap map8 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar3 = map8 == null ? null : (androidx.constraintlayout.motion.utils.c) map8.get("rotation");
        HashMap map9 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar4 = map9 == null ? null : (androidx.constraintlayout.motion.utils.c) map9.get("scaleX");
        HashMap map10 = this.f11735D;
        androidx.constraintlayout.motion.utils.c cVar5 = map10 != null ? (androidx.constraintlayout.motion.utils.c) map10.get("scaleY") : null;
        c0 c0Var = new c0();
        c0Var.clear();
        c0Var.setRotationVelocity(pVar3, fG);
        c0Var.setTranslationVelocity(pVar, pVar2, fG);
        c0Var.setScaleVelocity(pVar4, pVar5, fG);
        c0Var.setRotationVelocity(cVar3, fG);
        c0Var.setTranslationVelocity(cVar, cVar2, fG);
        c0Var.setScaleVelocity(cVar4, cVar5, fG);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f11749l;
        if (bVar != null) {
            double[] dArr = this.f11756s;
            if (dArr.length > 0) {
                double d10 = fG;
                bVar.getPos(d10, dArr);
                this.f11749l.getSlope(d10, this.f11757t);
                this.f11744g.o(f11, f12, fArr, this.f11755r, this.f11757t, this.f11756s);
            }
            c0Var.applyTransform(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f11748k == null) {
            q qVar = this.f11745h;
            float f13 = qVar.f11770e;
            q qVar2 = this.f11744g;
            float f14 = f13 - qVar2.f11770e;
            float f15 = qVar.f11771f - qVar2.f11771f;
            float f16 = (qVar.f11772g - qVar2.f11772g) + f14;
            float f17 = f15 + (qVar.f11773h - qVar2.f11773h);
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            c0Var.clear();
            c0Var.setRotationVelocity(pVar3, fG);
            c0Var.setTranslationVelocity(pVar, pVar2, fG);
            c0Var.setScaleVelocity(pVar4, pVar5, fG);
            c0Var.setRotationVelocity(cVar3, fG);
            c0Var.setTranslationVelocity(cVar, cVar2, fG);
            c0Var.setScaleVelocity(cVar4, cVar5, fG);
            c0Var.applyTransform(f11, f12, i10, i11, fArr);
            return;
        }
        double dG = g(fG, this.f11763z);
        this.f11748k[0].getSlope(dG, this.f11757t);
        this.f11748k[0].getPos(dG, this.f11756s);
        float f18 = this.f11763z[0];
        while (true) {
            double[] dArr2 = this.f11757t;
            if (i12 >= dArr2.length) {
                this.f11744g.o(f11, f12, fArr, this.f11755r, dArr2, this.f11756s);
                c0Var.applyTransform(f11, f12, i10, i11, fArr);
                return;
            } else {
                dArr2[i12] = dArr2[i12] * ((double) f18);
                i12++;
            }
        }
    }

    public final float p() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double d12 = f11;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f11744g.f11766a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (q qVar : this.f11762y) {
                androidx.constraintlayout.core.motion.utils.d dVar2 = qVar.f11766a;
                float f14 = f10;
                if (dVar2 != null) {
                    float f15 = qVar.f11768c;
                    if (f15 < f11) {
                        f13 = f15;
                        dVar = dVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = qVar.f11768c;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (dVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                d12 = (((float) dVar.get((f11 - f13) / r16)) * (f12 - f13)) + f13;
            }
            this.f11748k[0].getPos(d12, this.f11756s);
            int i11 = i10;
            float f17 = fHypot;
            this.f11744g.d(d12, this.f11755r, this.f11756s, fArr, 0);
            fHypot = i11 > 0 ? (float) (((double) f17) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]))) : f17;
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    public final void q(q qVar) {
        if (Collections.binarySearch(this.f11762y, qVar) == 0) {
            Log.e("MotionController", " KeyPath position \"" + qVar.f11769d + "\" outside of range");
        }
        this.f11762y.add((-r0) - 1, qVar);
    }

    public boolean r(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
        f.d dVar;
        boolean pathRotate;
        View view2;
        View view3;
        float f11;
        float f12;
        double d10;
        View view4 = view;
        float fG = g(f10, null);
        int i10 = this.I;
        if (i10 != e.UNSET) {
            float f13 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fG / f13)) * f13;
            float f14 = (fG % f13) / f13;
            if (!Float.isNaN(this.J)) {
                f14 = (f14 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            fG = ((interpolator != null ? interpolator.getInterpolation(f14) : ((double) f14) > 0.5d ? 1.0f : 0.0f) * f13) + fFloor;
        }
        HashMap map = this.C;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((androidx.constraintlayout.motion.utils.d) it.next()).setProperty(view4, fG);
            }
        }
        HashMap map2 = this.f11734B;
        if (map2 != null) {
            f.d dVar2 = null;
            boolean property = false;
            for (androidx.constraintlayout.motion.utils.f fVar2 : map2.values()) {
                if (fVar2 instanceof f.d) {
                    dVar2 = (f.d) fVar2;
                } else {
                    property |= fVar2.setProperty(view4, fG, j10, fVar);
                    view4 = view;
                }
            }
            pathRotate = property;
            dVar = dVar2;
        } else {
            dVar = null;
            pathRotate = false;
        }
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f11748k;
        if (bVarArr != null) {
            double d11 = fG;
            bVarArr[0].getPos(d11, this.f11756s);
            this.f11748k[0].getSlope(d11, this.f11757t);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f11749l;
            if (bVar != null) {
                double[] dArr = this.f11756s;
                if (dArr.length > 0) {
                    bVar.getPos(d11, dArr);
                    this.f11749l.getSlope(d11, this.f11757t);
                }
            }
            if (this.L) {
                view3 = view;
                f11 = 1.0f;
                f12 = 0.0f;
                d10 = d11;
            } else {
                float f15 = fG;
                f11 = 1.0f;
                d10 = d11;
                f12 = 0.0f;
                this.f11744g.p(f15, view, this.f11755r, this.f11756s, this.f11757t, null, this.f11741d);
                fG = f15;
                view3 = view;
                this.f11741d = false;
            }
            if (this.G != e.UNSET) {
                if (this.f11737H == null) {
                    this.f11737H = ((View) view3.getParent()).findViewById(this.G);
                }
                if (this.f11737H != null) {
                    float top = (r1.getTop() + this.f11737H.getBottom()) / 2.0f;
                    float left = (this.f11737H.getLeft() + this.f11737H.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        view3.setPivotX(left - view3.getLeft());
                        view3.setPivotY(top - view3.getTop());
                    }
                }
            }
            HashMap map3 = this.C;
            if (map3 != null) {
                for (androidx.constraintlayout.core.motion.utils.p pVar : map3.values()) {
                    if (pVar instanceof d.C0165d) {
                        double[] dArr2 = this.f11757t;
                        if (dArr2.length > 1) {
                            ((d.C0165d) pVar).setPathRotate(view3, fG, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.f11757t;
                view2 = view;
                float f16 = fG;
                fG = f16;
                pathRotate |= dVar.setPathRotate(view2, fVar, f16, j10, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                androidx.constraintlayout.core.motion.utils.b[] bVarArr2 = this.f11748k;
                if (i11 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i11].getPos(d10, this.f11761x);
                androidx.constraintlayout.motion.utils.a.setInterpolatedValue((ConstraintAttribute) this.f11744g.f11780o.get(this.f11758u[i11 - 1]), view2, this.f11761x);
                i11++;
            }
            m mVar = this.f11746i;
            if (mVar.f11709b == 0) {
                if (fG <= f12) {
                    view2.setVisibility(mVar.f11710c);
                } else if (fG >= f11) {
                    view2.setVisibility(this.f11747j.f11710c);
                } else if (this.f11747j.f11710c != mVar.f11710c) {
                    view2.setVisibility(0);
                }
            }
            if (this.f11736E != null) {
                int i12 = 0;
                while (true) {
                    l[] lVarArr = this.f11736E;
                    if (i12 >= lVarArr.length) {
                        break;
                    }
                    lVarArr[i12].conditionallyFire(fG, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            q qVar = this.f11744g;
            float f17 = qVar.f11770e;
            q qVar2 = this.f11745h;
            float f18 = f17 + ((qVar2.f11770e - f17) * fG);
            float f19 = qVar.f11771f;
            float f20 = f19 + ((qVar2.f11771f - f19) * fG);
            float f21 = qVar.f11772g;
            float f22 = qVar2.f11772g;
            float f23 = qVar.f11773h;
            float f24 = qVar2.f11773h;
            float f25 = f18 + 0.5f;
            int i13 = (int) f25;
            float f26 = f20 + 0.5f;
            int i14 = (int) f26;
            int i15 = (int) (f25 + ((f22 - f21) * fG) + f21);
            int i16 = (int) (f26 + ((f24 - f23) * fG) + f23);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f22 != f21 || f24 != f23 || this.f11741d) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                this.f11741d = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap map4 = this.f11735D;
        if (map4 != null) {
            for (androidx.constraintlayout.motion.utils.c cVar : map4.values()) {
                if (cVar instanceof c.d) {
                    double[] dArr4 = this.f11757t;
                    ((c.d) cVar).setPathRotate(view2, fG, dArr4[0], dArr4[1]);
                } else {
                    cVar.setProperty(view2, fG);
                }
            }
        }
        return pathRotate;
    }

    public void remeasure() {
        this.f11741d = true;
    }

    public void s(View view, j jVar, float f10, float f11, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        q qVar = this.f11744g;
        float f12 = qVar.f11770e;
        rectF.left = f12;
        float f13 = qVar.f11771f;
        rectF.top = f13;
        rectF.right = f12 + qVar.f11772g;
        rectF.bottom = f13 + qVar.f11773h;
        RectF rectF2 = new RectF();
        q qVar2 = this.f11745h;
        float f14 = qVar2.f11770e;
        rectF2.left = f14;
        float f15 = qVar2.f11771f;
        rectF2.top = f15;
        rectF2.right = f14 + qVar2.f11772g;
        rectF2.bottom = f15 + qVar2.f11773h;
        jVar.positionAttributes(view, rectF, rectF2, f10, f11, strArr, fArr);
    }

    public void setDrawPath(int i10) {
        this.f11744g.f11767b = i10;
    }

    public void setPathMotionArc(int i10) {
        this.F = i10;
    }

    public void setStartState(androidx.constraintlayout.motion.utils.e eVar, View view, int i10, int i11, int i12) {
        q qVar = this.f11744g;
        qVar.f11768c = 0.0f;
        qVar.f11769d = 0.0f;
        Rect rect = new Rect();
        if (i10 == 1) {
            int i13 = eVar.left + eVar.right;
            rect.left = ((eVar.top + eVar.bottom) - eVar.width()) / 2;
            rect.top = i11 - ((i13 + eVar.height()) / 2);
            rect.right = rect.left + eVar.width();
            rect.bottom = rect.top + eVar.height();
        } else if (i10 == 2) {
            int i14 = eVar.left + eVar.right;
            rect.left = i12 - (((eVar.top + eVar.bottom) + eVar.width()) / 2);
            rect.top = (i14 - eVar.height()) / 2;
            rect.right = rect.left + eVar.width();
            rect.bottom = rect.top + eVar.height();
        }
        this.f11744g.n(rect.left, rect.top, rect.width(), rect.height());
        this.f11746i.setState(rect, view, i10, eVar.rotation);
    }

    public void setTransformPivotTarget(int i10) {
        this.G = i10;
        this.f11737H = null;
    }

    public void setView(View view) {
        this.f11739b = view;
        this.f11740c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f11742e = ((ConstraintLayout.b) layoutParams).getConstraintTag();
        }
    }

    public void setup(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        String[] strArr;
        q[] qVarArr;
        ConstraintAttribute constraintAttribute;
        androidx.constraintlayout.motion.utils.f fVarMakeSpline;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        androidx.constraintlayout.motion.utils.d dVarMakeSpline;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap<String, Integer> map = new HashMap<>();
        int i12 = this.F;
        if (i12 != e.UNSET) {
            this.f11744g.f11776k = i12;
        }
        this.f11746i.b(this.f11747j, hashSet2);
        ArrayList<e> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList = null;
            for (e eVar : arrayList2) {
                if (eVar instanceof i) {
                    i iVar = (i) eVar;
                    q(new q(i10, i11, iVar, this.f11744g, this.f11745h));
                    int i13 = iVar.f11665e;
                    if (i13 != e.UNSET) {
                        this.f11743f = i13;
                    }
                } else if (eVar instanceof g) {
                    eVar.getAttributeNames(hashSet3);
                } else if (eVar instanceof k) {
                    eVar.getAttributeNames(hashSet);
                } else if (eVar instanceof l) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((l) eVar);
                } else {
                    eVar.setInterpolation(map);
                    eVar.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        int i14 = 0;
        if (arrayList != null) {
            this.f11736E = (l[]) arrayList.toArray(new l[0]);
        }
        char c10 = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (e eVar2 : this.A) {
                        HashMap map2 = eVar2.f11610d;
                        if (map2 != null && (constraintAttribute3 = (ConstraintAttribute) map2.get(str2)) != null) {
                            sparseArray.append(eVar2.f11607a, constraintAttribute3);
                        }
                    }
                    dVarMakeSpline = androidx.constraintlayout.motion.utils.d.makeCustomSpline(str, (SparseArray<ConstraintAttribute>) sparseArray);
                } else {
                    dVarMakeSpline = androidx.constraintlayout.motion.utils.d.makeSpline(str);
                }
                if (dVarMakeSpline != null) {
                    dVarMakeSpline.setType(str);
                    this.C.put(str, dVarMakeSpline);
                }
            }
            ArrayList<e> arrayList3 = this.A;
            if (arrayList3 != null) {
                for (e eVar3 : arrayList3) {
                    if (eVar3 instanceof f) {
                        eVar3.addValues(this.C);
                    }
                }
            }
            this.f11746i.addValues(this.C, 0);
            this.f11747j.addValues(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                androidx.constraintlayout.core.motion.utils.p pVar = (androidx.constraintlayout.core.motion.utils.p) this.C.get(str3);
                if (pVar != null) {
                    pVar.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f11734B == null) {
                this.f11734B = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.f11734B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (e eVar4 : this.A) {
                            HashMap map3 = eVar4.f11610d;
                            if (map3 != null && (constraintAttribute2 = (ConstraintAttribute) map3.get(str5)) != null) {
                                sparseArray2.append(eVar4.f11607a, constraintAttribute2);
                            }
                        }
                        fVarMakeSpline = androidx.constraintlayout.motion.utils.f.makeCustomSpline(str4, sparseArray2);
                    } else {
                        fVarMakeSpline = androidx.constraintlayout.motion.utils.f.makeSpline(str4, j10);
                    }
                    if (fVarMakeSpline != null) {
                        fVarMakeSpline.setType(str4);
                        this.f11734B.put(str4, fVarMakeSpline);
                    }
                }
            }
            ArrayList<e> arrayList4 = this.A;
            if (arrayList4 != null) {
                for (e eVar5 : arrayList4) {
                    if (eVar5 instanceof k) {
                        ((k) eVar5).addTimeValues(this.f11734B);
                    }
                }
            }
            for (String str6 : this.f11734B.keySet()) {
                ((androidx.constraintlayout.motion.utils.f) this.f11734B.get(str6)).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.f11762y.size();
        int i15 = size + 2;
        q[] qVarArr2 = new q[i15];
        qVarArr2[0] = this.f11744g;
        qVarArr2[size + 1] = this.f11745h;
        if (this.f11762y.size() > 0 && this.f11743f == -1) {
            this.f11743f = 0;
        }
        Iterator it = this.f11762y.iterator();
        int i16 = 1;
        while (it.hasNext()) {
            qVarArr2[i16] = (q) it.next();
            i16++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f11745h.f11780o.keySet()) {
            if (this.f11744g.f11780o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f11758u = strArr2;
        this.f11759v = new int[strArr2.length];
        int i17 = 0;
        while (true) {
            strArr = this.f11758u;
            if (i17 >= strArr.length) {
                break;
            }
            String str8 = strArr[i17];
            this.f11759v[i17] = 0;
            int i18 = 0;
            while (true) {
                if (i18 >= i15) {
                    break;
                }
                if (qVarArr2[i18].f11780o.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) qVarArr2[i18].f11780o.get(str8)) != null) {
                    int[] iArr = this.f11759v;
                    iArr[i17] = iArr[i17] + constraintAttribute.numberOfInterpolatedValues();
                    break;
                }
                i18++;
            }
            i17++;
        }
        boolean z10 = qVarArr2[0].f11776k != e.UNSET;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i19 = 1; i19 < i15; i19++) {
            qVarArr2[i19].b(qVarArr2[i19 - 1], zArr, this.f11758u, z10);
        }
        int i20 = 0;
        for (int i21 = 1; i21 < length; i21++) {
            if (zArr[i21]) {
                i20++;
            }
        }
        this.f11755r = new int[i20];
        int i22 = 2;
        int iMax = Math.max(2, i20);
        this.f11756s = new double[iMax];
        this.f11757t = new double[iMax];
        int i23 = 0;
        for (int i24 = 1; i24 < length; i24++) {
            if (zArr[i24]) {
                this.f11755r[i23] = i24;
                i23++;
            }
        }
        int[] iArr2 = {i15, this.f11755r.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i15];
        for (int i25 = 0; i25 < i15; i25++) {
            qVarArr2[i25].c(dArr[i25], this.f11755r);
            dArr2[i25] = qVarArr2[i25].f11768c;
        }
        int i26 = 0;
        while (true) {
            int[] iArr3 = this.f11755r;
            if (i26 >= iArr3.length) {
                break;
            }
            if (iArr3[i26] < q.f11765t.length) {
                String str9 = q.f11765t[this.f11755r[i26]] + " [";
                for (int i27 = 0; i27 < i15; i27++) {
                    str9 = str9 + dArr[i27][i26];
                }
            }
            i26++;
        }
        this.f11748k = new androidx.constraintlayout.core.motion.utils.b[this.f11758u.length + 1];
        int i28 = 0;
        while (true) {
            String[] strArr3 = this.f11758u;
            if (i28 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i28];
            int i29 = i14;
            int i30 = i29;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i29 < i15) {
                char c11 = c10;
                if (qVarArr2[i29].i(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i15];
                        int[] iArr4 = new int[i22];
                        iArr4[c11] = qVarArr2[i29].g(str10);
                        iArr4[i14] = i15;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    q qVar = qVarArr2[i29];
                    qVarArr = qVarArr2;
                    dArr3[i30] = qVar.f11768c;
                    qVar.f(str10, dArr4[i30], 0);
                    i30++;
                } else {
                    qVarArr = qVarArr2;
                }
                i29++;
                c10 = c11;
                qVarArr2 = qVarArr;
                i22 = 2;
                i14 = 0;
            }
            i28++;
            this.f11748k[i28] = androidx.constraintlayout.core.motion.utils.b.get(this.f11743f, Arrays.copyOf(dArr3, i30), (double[][]) Arrays.copyOf(dArr4, i30));
            c10 = c10;
            qVarArr2 = qVarArr2;
            i22 = 2;
            i14 = 0;
        }
        q[] qVarArr3 = qVarArr2;
        char c12 = c10;
        this.f11748k[0] = androidx.constraintlayout.core.motion.utils.b.get(this.f11743f, dArr2, dArr);
        if (qVarArr3[0].f11776k != e.UNSET) {
            int[] iArr5 = new int[i15];
            double[] dArr5 = new double[i15];
            int[] iArr6 = new int[2];
            iArr6[c12] = 2;
            iArr6[0] = i15;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i31 = 0; i31 < i15; i31++) {
                iArr5[i31] = qVarArr3[i31].f11776k;
                dArr5[i31] = r7.f11768c;
                double[] dArr7 = dArr6[i31];
                dArr7[0] = r7.f11770e;
                dArr7[c12] = r7.f11771f;
            }
            this.f11749l = androidx.constraintlayout.core.motion.utils.b.getArc(iArr5, dArr5, dArr6);
        }
        this.f11735D = new HashMap();
        if (this.A != null) {
            float fP = Float.NaN;
            for (String str11 : hashSet3) {
                androidx.constraintlayout.motion.utils.c cVarMakeSpline = androidx.constraintlayout.motion.utils.c.makeSpline(str11);
                if (cVarMakeSpline != null) {
                    if (cVarMakeSpline.variesByPath() && Float.isNaN(fP)) {
                        fP = p();
                    }
                    cVarMakeSpline.setType(str11);
                    this.f11735D.put(str11, cVarMakeSpline);
                }
            }
            for (e eVar6 : this.A) {
                if (eVar6 instanceof g) {
                    ((g) eVar6).addCycleValues(this.f11735D);
                }
            }
            Iterator it2 = this.f11735D.values().iterator();
            while (it2.hasNext()) {
                ((androidx.constraintlayout.motion.utils.c) it2.next()).setup(fP);
            }
        }
    }

    public void setupRelative(n nVar) {
        this.f11744g.setupRelative(nVar, nVar.f11744g);
        this.f11745h.setupRelative(nVar, nVar.f11745h);
    }

    public final void t(q qVar) {
        qVar.n((int) this.f11739b.getX(), (int) this.f11739b.getY(), this.f11739b.getWidth(), this.f11739b.getHeight());
    }

    public String toString() {
        return " start: x: " + this.f11744g.f11770e + " y: " + this.f11744g.f11771f + " end: x: " + this.f11745h.f11770e + " y: " + this.f11745h.f11771f;
    }

    public void u(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((i13 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((i15 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    public void v(View view) {
        q qVar = this.f11744g;
        qVar.f11768c = 0.0f;
        qVar.f11769d = 0.0f;
        this.L = true;
        qVar.n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f11745h.n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f11746i.setState(view);
        this.f11747j.setState(view);
    }

    public void w(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        n nVar;
        int i12 = bVar.mRotate;
        if (i12 != 0) {
            nVar = this;
            nVar.u(rect, this.f11738a, i12, i10, i11);
            rect = nVar.f11738a;
        } else {
            nVar = this;
        }
        q qVar = nVar.f11745h;
        qVar.f11768c = 1.0f;
        qVar.f11769d = 1.0f;
        t(qVar);
        nVar.f11745h.n(rect.left, rect.top, rect.width(), rect.height());
        nVar.f11745h.applyParameters(bVar.getParameters(nVar.f11740c));
        nVar.f11747j.setState(rect, bVar, i12, nVar.f11740c);
    }

    public void x(View view) {
        q qVar = this.f11744g;
        qVar.f11768c = 0.0f;
        qVar.f11769d = 0.0f;
        qVar.n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f11746i.setState(view);
    }

    public void y(Rect rect, androidx.constraintlayout.widget.b bVar, int i10, int i11) {
        n nVar;
        Rect rect2;
        int i12 = bVar.mRotate;
        if (i12 != 0) {
            nVar = this;
            rect2 = rect;
            nVar.u(rect2, this.f11738a, i12, i10, i11);
        } else {
            nVar = this;
            rect2 = rect;
        }
        q qVar = nVar.f11744g;
        qVar.f11768c = 0.0f;
        qVar.f11769d = 0.0f;
        t(qVar);
        nVar.f11744g.n(rect2.left, rect2.top, rect2.width(), rect2.height());
        b.a parameters = bVar.getParameters(nVar.f11740c);
        nVar.f11744g.applyParameters(parameters);
        nVar.f11750m = parameters.motion.mMotionStagger;
        nVar.f11746i.setState(rect2, bVar, i12, nVar.f11740c);
        nVar.G = parameters.transform.transformPivotTarget;
        b.c cVar = parameters.motion;
        nVar.I = cVar.mQuantizeMotionSteps;
        nVar.J = cVar.mQuantizeMotionPhase;
        Context context = nVar.f11739b.getContext();
        b.c cVar2 = parameters.motion;
        nVar.K = j(context, cVar2.mQuantizeInterpolatorType, cVar2.mQuantizeInterpolatorString, cVar2.mQuantizeInterpolatorID);
    }
}
