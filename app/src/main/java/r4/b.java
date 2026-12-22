package r4;

import androidx.constraintlayout.core.motion.key.f;
import androidx.constraintlayout.core.motion.utils.b0;
import androidx.constraintlayout.core.motion.utils.d0;
import androidx.constraintlayout.core.motion.utils.g;
import androidx.constraintlayout.core.motion.utils.i;
import androidx.constraintlayout.core.motion.utils.n;
import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.motion.utils.x;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class b implements x {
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
    public HashMap A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public f[] f44971B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f44976b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b[] f44982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b f44983i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f44987m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f44988n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f44989o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f44990p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f44991q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String[] f44992r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f44993s;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap f44999y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public HashMap f45000z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f44975a = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f44977c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f44978d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f44979e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f44980f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f44981g = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f44984j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f44985k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f44986l = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f44994t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f44995u = new float[4];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f44996v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float[] f44997w = new float[1];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList f44998x = new ArrayList();
    public int C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f44972D = -1;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public e f44973E = null;
    public int F = -1;
    public float G = Float.NaN;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.c f44974H = null;
    public boolean I = false;

    public static class a implements androidx.constraintlayout.core.motion.utils.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f45001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f45002b;

        public a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f45002b = dVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.c
        public float getInterpolation(float f10) {
            this.f45001a = f10;
            return (float) this.f45002b.get(f10);
        }

        @Override // androidx.constraintlayout.core.motion.utils.c
        public float getVelocity() {
            return (float) this.f45002b.getDiff(this.f45001a);
        }
    }

    public b(e eVar) {
        setView(eVar);
    }

    public static androidx.constraintlayout.core.motion.utils.c b(int i10, String str, int i11) {
        if (i10 != -1) {
            return null;
        }
        return new a(androidx.constraintlayout.core.motion.utils.d.getInterpolator(str));
    }

    public final float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f44986l;
            if (f12 != 1.0d) {
                float f13 = this.f44985k;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f44978d.f45031a;
        float f14 = Float.NaN;
        for (d dVar2 : this.f44996v) {
            androidx.constraintlayout.core.motion.utils.d dVar3 = dVar2.f45031a;
            if (dVar3 != null) {
                float f15 = dVar2.f45033c;
                if (f15 < f10) {
                    dVar = dVar3;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = dVar2.f45033c;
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

    public void addKey(androidx.constraintlayout.core.motion.key.a aVar) {
        this.f44998x.add(aVar);
    }

    public int buildKeyFrames(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.f44982h[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.f44996v.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                iArr[i10] = ((d) it.next()).f45046p;
                i10++;
            }
        }
        if (iArr2 != null) {
            Iterator it2 = this.f44996v.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                iArr2[i11] = (int) (((d) it2.next()).f45034d * 100.0f);
                i11++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < timePoints.length; i13++) {
            this.f44982h[0].getPos(timePoints[i13], this.f44990p);
            this.f44978d.d(timePoints[i13], this.f44989o, this.f44990p, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    public void buildPath(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap map = this.f45000z;
        p pVar = map == null ? null : (p) map.get("translationX");
        HashMap map2 = this.f45000z;
        p pVar2 = map2 == null ? null : (p) map2.get("translationY");
        HashMap map3 = this.A;
        g gVar = map3 == null ? null : (g) map3.get("translationX");
        HashMap map4 = this.A;
        g gVar2 = map4 != null ? (g) map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.f44986l;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.f44985k;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double d10 = fMin;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f44978d.f45031a;
            float f15 = Float.NaN;
            for (d dVar2 : this.f44996v) {
                androidx.constraintlayout.core.motion.utils.d dVar3 = dVar2.f45031a;
                if (dVar3 != null) {
                    float f16 = dVar2.f45033c;
                    if (f16 < fMin) {
                        f13 = f16;
                        dVar = dVar3;
                    } else if (Float.isNaN(f15)) {
                        f15 = dVar2.f45033c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                d10 = (((float) dVar.get((fMin - f13) / r16)) * (f15 - f13)) + f13;
            }
            this.f44982h[0].getPos(d10, this.f44990p);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f44983i;
            if (bVar != null) {
                double[] dArr = this.f44990p;
                if (dArr.length > 0) {
                    bVar.getPos(d10, dArr);
                }
            }
            int i13 = i12 * 2;
            this.f44978d.d(d10, this.f44989o, this.f44990p, fArr, i13);
            if (gVar != null) {
                fArr[i13] = fArr[i13] + gVar.get(fMin);
            } else if (pVar != null) {
                fArr[i13] = fArr[i13] + pVar.get(fMin);
            }
            if (gVar2 != null) {
                int i14 = i13 + 1;
                fArr[i14] = fArr[i14] + gVar2.get(fMin);
            } else if (pVar2 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + pVar2.get(fMin);
            }
            i12++;
            i11 = i10;
            f10 = 1.0f;
        }
    }

    public void buildRect(float f10, float[] fArr, int i10) {
        this.f44982h[0].getPos(a(f10, null), this.f44990p);
        this.f44978d.h(this.f44989o, this.f44990p, fArr, i10);
    }

    public double[] c(double d10) {
        this.f44982h[0].getPos(d10, this.f44990p);
        androidx.constraintlayout.core.motion.utils.b bVar = this.f44983i;
        if (bVar != null) {
            double[] dArr = this.f44990p;
            if (dArr.length > 0) {
                bVar.getPos(d10, dArr);
            }
        }
        return this.f44990p;
    }

    public final float d() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double d12 = f11;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f44978d.f45031a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (d dVar2 : this.f44996v) {
                androidx.constraintlayout.core.motion.utils.d dVar3 = dVar2.f45031a;
                float f14 = f10;
                if (dVar3 != null) {
                    float f15 = dVar2.f45033c;
                    if (f15 < f11) {
                        f13 = f15;
                        dVar = dVar3;
                    } else if (Float.isNaN(f12)) {
                        f12 = dVar2.f45033c;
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
            this.f44982h[0].getPos(d12, this.f44990p);
            int i11 = i10;
            float f17 = fHypot;
            this.f44978d.d(d12, this.f44989o, this.f44990p, fArr, 0);
            fHypot = i11 > 0 ? (float) (((double) f17) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]))) : f17;
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    public final void e(d dVar) {
        d dVar2 = null;
        for (d dVar3 : this.f44996v) {
            if (dVar.f45034d == dVar3.f45034d) {
                dVar2 = dVar3;
            }
        }
        if (dVar2 != null) {
            this.f44996v.remove(dVar2);
        }
        if (Collections.binarySearch(this.f44996v, dVar) == 0) {
            b0.loge("MotionController", " KeyPath position \"" + dVar.f45034d + "\" outside of range");
        }
        this.f44996v.add((-r0) - 1, dVar);
    }

    public final void f(d dVar) {
        dVar.n(this.f44976b.getX(), this.f44976b.getY(), this.f44976b.getWidth(), this.f44976b.getHeight());
    }

    public int getAnimateRelativeTo() {
        return this.f44978d.f45042l;
    }

    public void getCenter(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f44982h[0].getPos(d10, dArr);
        this.f44982h[0].getSlope(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f44978d.e(d10, this.f44989o, dArr, fArr, dArr2, fArr2);
    }

    public float getCenterX() {
        return this.f44987m;
    }

    public float getCenterY() {
        return this.f44988n;
    }

    public int getDrawPath() {
        int iMax = this.f44978d.f45032b;
        Iterator it = this.f44996v.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((d) it.next()).f45032b);
        }
        return Math.max(iMax, this.f44979e.f45032b);
    }

    public float getFinalHeight() {
        return this.f44979e.f45038h;
    }

    public float getFinalWidth() {
        return this.f44979e.f45037g;
    }

    public float getFinalX() {
        return this.f44979e.f45035e;
    }

    public float getFinalY() {
        return this.f44979e.f45036f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public int getId(String str) {
        return 0;
    }

    public d getKeyFrame(int i10) {
        return (d) this.f44996v.get(i10);
    }

    public int getKeyFrameInfo(int i10, int[] iArr) {
        float[] fArr = new float[2];
        int i11 = 0;
        int i12 = 0;
        for (androidx.constraintlayout.core.motion.key.a aVar : this.f44998x) {
            int i13 = aVar.mType;
            if (i13 == i10 || i10 != -1) {
                iArr[i12] = 0;
                iArr[i12 + 1] = i13;
                int i14 = aVar.mFramePosition;
                iArr[i12 + 2] = i14;
                double d10 = i14 / 100.0f;
                this.f44982h[0].getPos(d10, this.f44990p);
                this.f44978d.d(d10, this.f44989o, this.f44990p, fArr, 0);
                iArr[i12 + 3] = Float.floatToIntBits(fArr[0]);
                int i15 = i12 + 4;
                iArr[i15] = Float.floatToIntBits(fArr[1]);
                if (aVar instanceof androidx.constraintlayout.core.motion.key.d) {
                    androidx.constraintlayout.core.motion.key.d dVar = (androidx.constraintlayout.core.motion.key.d) aVar;
                    iArr[i12 + 5] = dVar.mPositionType;
                    iArr[i12 + 6] = Float.floatToIntBits(dVar.mPercentX);
                    i15 = i12 + 7;
                    iArr[i15] = Float.floatToIntBits(dVar.mPercentY);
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
        for (androidx.constraintlayout.core.motion.key.a aVar : this.f44998x) {
            int i12 = aVar.mFramePosition;
            iArr[i10] = (aVar.mType * 1000) + i12;
            double d10 = i12 / 100.0f;
            this.f44982h[0].getPos(d10, this.f44990p);
            this.f44978d.d(d10, this.f44989o, this.f44990p, fArr, i11);
            i11 += 2;
            i10++;
        }
        return i10;
    }

    public float getStartHeight() {
        return this.f44978d.f45038h;
    }

    public float getStartWidth() {
        return this.f44978d.f45037g;
    }

    public float getStartX() {
        return this.f44978d.f45035e;
    }

    public float getStartY() {
        return this.f44978d.f45036f;
    }

    public int getTransformPivotTarget() {
        return this.f44972D;
    }

    public e getView() {
        return this.f44976b;
    }

    public boolean interpolate(e eVar, float f10, long j10, androidx.constraintlayout.core.motion.utils.f fVar) {
        e eVar2 = eVar;
        float fA = a(f10, null);
        int i10 = this.F;
        if (i10 != -1) {
            float f11 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fA / f11)) * f11;
            float f12 = (fA % f11) / f11;
            if (!Float.isNaN(this.G)) {
                f12 = (f12 + this.G) % 1.0f;
            }
            androidx.constraintlayout.core.motion.utils.c cVar = this.f44974H;
            fA = ((cVar != null ? cVar.getInterpolation(f12) : ((double) f12) > 0.5d ? 1.0f : 0.0f) * f11) + fFloor;
        }
        float f13 = fA;
        HashMap map = this.f45000z;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((p) it.next()).setProperty(eVar2, f13);
            }
        }
        androidx.constraintlayout.core.motion.utils.b[] bVarArr = this.f44982h;
        if (bVarArr != null) {
            double d10 = f13;
            bVarArr[0].getPos(d10, this.f44990p);
            this.f44982h[0].getSlope(d10, this.f44991q);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f44983i;
            if (bVar != null) {
                double[] dArr = this.f44990p;
                if (dArr.length > 0) {
                    bVar.getPos(d10, dArr);
                    this.f44983i.getSlope(d10, this.f44991q);
                }
            }
            if (!this.I) {
                this.f44978d.o(f13, eVar2, this.f44989o, this.f44990p, this.f44991q, null);
                f13 = f13;
                eVar2 = eVar2;
            }
            if (this.f44972D != -1) {
                if (this.f44973E == null) {
                    this.f44973E = eVar2.getParent().findViewById(this.f44972D);
                }
                if (this.f44973E != null) {
                    float top = (r1.getTop() + this.f44973E.getBottom()) / 2.0f;
                    float left = (this.f44973E.getLeft() + this.f44973E.getRight()) / 2.0f;
                    if (eVar2.getRight() - eVar2.getLeft() > 0 && eVar2.getBottom() - eVar2.getTop() > 0) {
                        eVar2.setPivotX(left - eVar2.getLeft());
                        eVar2.setPivotY(top - eVar2.getTop());
                    }
                }
            }
            int i11 = 1;
            while (true) {
                androidx.constraintlayout.core.motion.utils.b[] bVarArr2 = this.f44982h;
                if (i11 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i11].getPos(d10, this.f44995u);
                ((r4.a) this.f44978d.f45045o.get(this.f44992r[i11 - 1])).setInterpolatedValue(eVar2, this.f44995u);
                i11++;
            }
            c cVar2 = this.f44980f;
            if (cVar2.f45005b == 0) {
                if (f13 <= 0.0f) {
                    eVar2.setVisibility(cVar2.f45006c);
                } else if (f13 >= 1.0f) {
                    eVar2.setVisibility(this.f44981g.f45006c);
                } else if (this.f44981g.f45006c != cVar2.f45006c) {
                    eVar2.setVisibility(4);
                }
            }
            if (this.f44971B != null) {
                int i12 = 0;
                while (true) {
                    f[] fVarArr = this.f44971B;
                    if (i12 >= fVarArr.length) {
                        break;
                    }
                    fVarArr[i12].conditionallyFire(f13, eVar2);
                    i12++;
                }
            }
        } else {
            d dVar = this.f44978d;
            float f14 = dVar.f45035e;
            d dVar2 = this.f44979e;
            float f15 = f14 + ((dVar2.f45035e - f14) * f13);
            float f16 = dVar.f45036f;
            float f17 = f16 + ((dVar2.f45036f - f16) * f13);
            float f18 = dVar.f45037g;
            float f19 = f18 + ((dVar2.f45037g - f18) * f13);
            float f20 = dVar.f45038h;
            float f21 = f15 + 0.5f;
            float f22 = f17 + 0.5f;
            eVar2.layout((int) f21, (int) f22, (int) (f21 + f19), (int) (f22 + f20 + ((dVar2.f45038h - f20) * f13)));
        }
        HashMap map2 = this.A;
        if (map2 != null) {
            for (g gVar : map2.values()) {
                if (gVar instanceof g.d) {
                    double[] dArr2 = this.f44991q;
                    ((g.d) gVar).setPathRotate(eVar2, f13, dArr2[0], dArr2[1]);
                } else {
                    gVar.setProperty(eVar2, f13);
                }
            }
        }
        return false;
    }

    public void setDrawPath(int i10) {
        this.f44978d.f45032b = i10;
    }

    public void setEnd(e eVar) {
        d dVar = this.f44979e;
        dVar.f45033c = 1.0f;
        dVar.f45034d = 1.0f;
        f(dVar);
        this.f44979e.n(eVar.getLeft(), eVar.getTop(), eVar.getWidth(), eVar.getHeight());
        this.f44979e.applyParameters(eVar);
        this.f44981g.setState(eVar);
    }

    public void setPathMotionArc(int i10) {
        this.C = i10;
    }

    public void setStart(e eVar) {
        d dVar = this.f44978d;
        dVar.f45033c = 0.0f;
        dVar.f45034d = 0.0f;
        dVar.n(eVar.getX(), eVar.getY(), eVar.getWidth(), eVar.getHeight());
        this.f44978d.applyParameters(eVar);
        this.f44980f.setState(eVar);
    }

    public void setStartState(d0 d0Var, e eVar, int i10, int i11, int i12) {
        d dVar = this.f44978d;
        dVar.f45033c = 0.0f;
        dVar.f45034d = 0.0f;
        n nVar = new n();
        if (i10 == 1) {
            int i13 = d0Var.left + d0Var.right;
            nVar.left = ((d0Var.top + d0Var.bottom) - d0Var.width()) / 2;
            nVar.top = i11 - ((i13 + d0Var.height()) / 2);
            nVar.right = nVar.left + d0Var.width();
            nVar.bottom = nVar.top + d0Var.height();
        } else if (i10 == 2) {
            int i14 = d0Var.left + d0Var.right;
            nVar.left = i12 - (((d0Var.top + d0Var.bottom) + d0Var.width()) / 2);
            nVar.top = (i14 - d0Var.height()) / 2;
            nVar.right = nVar.left + d0Var.width();
            nVar.bottom = nVar.top + d0Var.height();
        }
        this.f44978d.n(nVar.left, nVar.top, nVar.width(), nVar.height());
        this.f44980f.setState(nVar, eVar, i10, d0Var.rotation);
    }

    public void setTransformPivotTarget(int i10) {
        this.f44972D = i10;
        this.f44973E = null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, int i11) {
        if (i10 != 509) {
            return i10 == 704;
        }
        setPathMotionArc(i11);
        return true;
    }

    public void setView(e eVar) {
        this.f44976b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setup(int i10, int i11, float f10, long j10) {
        ArrayList arrayList;
        int i12;
        String[] strArr;
        int i13;
        int i14;
        r4.a aVar;
        p pVarMakeSpline;
        r4.a aVar2;
        Integer num;
        int i15;
        p pVarMakeSpline2;
        r4.a aVar3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i16 = this.C;
        if (i16 != -1) {
            this.f44978d.f45041k = i16;
        }
        this.f44980f.b(this.f44981g, hashSet2);
        ArrayList<androidx.constraintlayout.core.motion.key.a> arrayList2 = this.f44998x;
        if (arrayList2 != null) {
            arrayList = null;
            for (androidx.constraintlayout.core.motion.key.a aVar4 : arrayList2) {
                if (aVar4 instanceof androidx.constraintlayout.core.motion.key.d) {
                    androidx.constraintlayout.core.motion.key.d dVar = (androidx.constraintlayout.core.motion.key.d) aVar4;
                    e(new d(i10, i11, dVar, this.f44978d, this.f44979e));
                    int i17 = dVar.mCurveFit;
                    if (i17 != -1) {
                        this.f44977c = i17;
                    }
                } else if (aVar4 instanceof androidx.constraintlayout.core.motion.key.c) {
                    aVar4.getAttributeNames(hashSet3);
                } else if (aVar4 instanceof androidx.constraintlayout.core.motion.key.e) {
                    aVar4.getAttributeNames(hashSet);
                } else if (aVar4 instanceof f) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((f) aVar4);
                } else {
                    aVar4.setInterpolation(map);
                    aVar4.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f44971B = (f[]) arrayList.toArray(new f[0]);
        }
        int i18 = 1;
        if (hashSet2.isEmpty()) {
            i12 = 1;
        } else {
            this.f45000z = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    i iVar = new i();
                    String str2 = str.split(",")[i18];
                    i15 = i18;
                    for (androidx.constraintlayout.core.motion.key.a aVar5 : this.f44998x) {
                        HashMap<String, r4.a> map2 = aVar5.mCustom;
                        if (map2 != null && (aVar3 = map2.get(str2)) != null) {
                            iVar.append(aVar5.mFramePosition, aVar3);
                        }
                    }
                    pVarMakeSpline2 = p.makeCustomSplineSet(str, iVar);
                } else {
                    i15 = i18;
                    pVarMakeSpline2 = p.makeSpline(str, j10);
                }
                if (pVarMakeSpline2 != null) {
                    pVarMakeSpline2.setType(str);
                    this.f45000z.put(str, pVarMakeSpline2);
                }
                i18 = i15;
            }
            i12 = i18;
            ArrayList<androidx.constraintlayout.core.motion.key.a> arrayList3 = this.f44998x;
            if (arrayList3 != null) {
                for (androidx.constraintlayout.core.motion.key.a aVar6 : arrayList3) {
                    if (aVar6 instanceof androidx.constraintlayout.core.motion.key.b) {
                        aVar6.addValues(this.f45000z);
                    }
                }
            }
            this.f44980f.addValues(this.f45000z, 0);
            this.f44981g.addValues(this.f45000z, 100);
            for (String str3 : this.f45000z.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                p pVar = (p) this.f45000z.get(str3);
                if (pVar != null) {
                    pVar.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f44999y == null) {
                this.f44999y = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.f44999y.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        i iVar2 = new i();
                        String str5 = str4.split(",")[i12];
                        for (androidx.constraintlayout.core.motion.key.a aVar7 : this.f44998x) {
                            HashMap<String, r4.a> map3 = aVar7.mCustom;
                            if (map3 != null && (aVar2 = map3.get(str5)) != null) {
                                iVar2.append(aVar7.mFramePosition, aVar2);
                            }
                        }
                        pVarMakeSpline = p.makeCustomSplineSet(str4, iVar2);
                    } else {
                        pVarMakeSpline = p.makeSpline(str4, j10);
                    }
                    if (pVarMakeSpline != null) {
                        pVarMakeSpline.setType(str4);
                    }
                }
            }
            ArrayList<androidx.constraintlayout.core.motion.key.a> arrayList4 = this.f44998x;
            if (arrayList4 != null) {
                for (androidx.constraintlayout.core.motion.key.a aVar8 : arrayList4) {
                    if (aVar8 instanceof androidx.constraintlayout.core.motion.key.e) {
                        ((androidx.constraintlayout.core.motion.key.e) aVar8).addTimeValues(this.f44999y);
                    }
                }
            }
            for (String str6 : this.f44999y.keySet()) {
                ((u) this.f44999y.get(str6)).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.f44996v.size();
        int i19 = size + 2;
        d[] dVarArr = new d[i19];
        dVarArr[0] = this.f44978d;
        dVarArr[size + 1] = this.f44979e;
        if (this.f44996v.size() > 0 && this.f44977c == androidx.constraintlayout.core.motion.key.a.UNSET) {
            this.f44977c = 0;
        }
        Iterator it = this.f44996v.iterator();
        int i20 = i12;
        while (it.hasNext()) {
            dVarArr[i20] = (d) it.next();
            i20++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f44979e.f45045o.keySet()) {
            if (this.f44978d.f45045o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f44992r = strArr2;
        this.f44993s = new int[strArr2.length];
        int i21 = 0;
        while (true) {
            strArr = this.f44992r;
            if (i21 >= strArr.length) {
                break;
            }
            String str8 = strArr[i21];
            this.f44993s[i21] = 0;
            int i22 = 0;
            while (true) {
                if (i22 >= i19) {
                    break;
                }
                if (dVarArr[i22].f45045o.containsKey(str8) && (aVar = (r4.a) dVarArr[i22].f45045o.get(str8)) != null) {
                    int[] iArr = this.f44993s;
                    iArr[i21] = iArr[i21] + aVar.numberOfInterpolatedValues();
                    break;
                }
                i22++;
            }
            i21++;
        }
        boolean z10 = dVarArr[0].f45041k != -1 ? i12 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i23 = i12; i23 < i19; i23++) {
            dVarArr[i23].b(dVarArr[i23 - 1], zArr, this.f44992r, z10);
        }
        int i24 = 0;
        for (int i25 = i12; i25 < length; i25++) {
            if (zArr[i25]) {
                i24++;
            }
        }
        this.f44989o = new int[i24];
        int i26 = 2;
        int iMax = Math.max(2, i24);
        this.f44990p = new double[iMax];
        this.f44991q = new double[iMax];
        int i27 = 0;
        for (int i28 = i12; i28 < length; i28++) {
            if (zArr[i28]) {
                this.f44989o[i27] = i28;
                i27++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i12] = this.f44989o.length;
        iArr2[0] = i19;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i19];
        for (int i29 = 0; i29 < i19; i29++) {
            dVarArr[i29].c(dArr[i29], this.f44989o);
            dArr2[i29] = dVarArr[i29].f45033c;
        }
        int i30 = 0;
        while (true) {
            int[] iArr3 = this.f44989o;
            if (i30 >= iArr3.length) {
                break;
            }
            if (iArr3[i30] < d.f45030t.length) {
                String str9 = d.f45030t[this.f44989o[i30]] + " [";
                for (int i31 = 0; i31 < i19; i31++) {
                    str9 = str9 + dArr[i31][i30];
                }
            }
            i30++;
        }
        this.f44982h = new androidx.constraintlayout.core.motion.utils.b[this.f44992r.length + 1];
        int i32 = 0;
        while (true) {
            String[] strArr3 = this.f44992r;
            if (i32 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i32];
            int i33 = 0;
            int i34 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i33 < i19) {
                if (dVarArr[i33].i(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i19];
                        int[] iArr4 = new int[i26];
                        iArr4[i12] = dVarArr[i33].g(str10);
                        i14 = 0;
                        iArr4[0] = i19;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i14 = 0;
                    }
                    d dVar2 = dVarArr[i33];
                    i13 = i32;
                    dArr3[i34] = dVar2.f45033c;
                    dVar2.f(str10, dArr4[i34], i14);
                    i34++;
                } else {
                    i13 = i32;
                }
                i33++;
                i32 = i13;
                i26 = 2;
            }
            int i35 = i32 + 1;
            this.f44982h[i35] = androidx.constraintlayout.core.motion.utils.b.get(this.f44977c, Arrays.copyOf(dArr3, i34), (double[][]) Arrays.copyOf(dArr4, i34));
            i32 = i35;
            i26 = 2;
        }
        this.f44982h[0] = androidx.constraintlayout.core.motion.utils.b.get(this.f44977c, dArr2, dArr);
        if (dVarArr[0].f45041k != -1) {
            int[] iArr5 = new int[i19];
            double[] dArr5 = new double[i19];
            int[] iArr6 = new int[2];
            iArr6[i12] = 2;
            iArr6[0] = i19;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i36 = 0; i36 < i19; i36++) {
                iArr5[i36] = dVarArr[i36].f45041k;
                dArr5[i36] = r7.f45033c;
                double[] dArr7 = dArr6[i36];
                dArr7[0] = r7.f45035e;
                dArr7[i12] = r7.f45036f;
            }
            this.f44983i = androidx.constraintlayout.core.motion.utils.b.getArc(iArr5, dArr5, dArr6);
        }
        this.A = new HashMap();
        if (this.f44998x != null) {
            float fD = Float.NaN;
            for (String str11 : hashSet3) {
                g gVarMakeWidgetCycle = g.makeWidgetCycle(str11);
                if (gVarMakeWidgetCycle != null) {
                    if (gVarMakeWidgetCycle.variesByPath() && Float.isNaN(fD)) {
                        fD = d();
                    }
                    gVarMakeWidgetCycle.setType(str11);
                    this.A.put(str11, gVarMakeWidgetCycle);
                }
            }
            for (androidx.constraintlayout.core.motion.key.a aVar9 : this.f44998x) {
                if (aVar9 instanceof androidx.constraintlayout.core.motion.key.c) {
                    ((androidx.constraintlayout.core.motion.key.c) aVar9).addCycleValues(this.A);
                }
            }
            Iterator it2 = this.A.values().iterator();
            while (it2.hasNext()) {
                ((g) it2.next()).setup(fD);
            }
        }
    }

    public void setupRelative(b bVar) {
        this.f44978d.setupRelative(bVar, bVar.f44978d);
        this.f44979e.setupRelative(bVar, bVar.f44979e);
    }

    public String toString() {
        return " start: x: " + this.f44978d.f45035e + " y: " + this.f44978d.f45036f + " end: x: " + this.f44979e.f45035e + " y: " + this.f44979e.f45036f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, float f10) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, String str) {
        if (705 == i10) {
            System.out.println("TYPE_INTERPOLATOR  " + str);
            this.f44974H = b(-1, str, 0);
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.x
    public boolean setValue(int i10, boolean z10) {
        return false;
    }
}
