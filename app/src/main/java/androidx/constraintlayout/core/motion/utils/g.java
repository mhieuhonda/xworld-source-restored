package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b f11092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f11093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11095d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11096e = null;
    public int mVariesBy = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f11097f = new ArrayList();

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(e eVar, e eVar2) {
            return Integer.compare(eVar.f11119a, eVar2.f11119a);
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f11099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11100h;

        public b(String str) {
            this.f11099g = str;
            this.f11100h = y.a(str);
        }

        @Override // androidx.constraintlayout.core.motion.utils.g
        public void setProperty(r4.e eVar, float f10) {
            eVar.setValue(this.f11100h, get(f10));
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f11102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float[] f11106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double[] f11107g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float[] f11108h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float[] f11109i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float[] f11110j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float[] f11111k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f11112l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public androidx.constraintlayout.core.motion.utils.b f11113m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double[] f11114n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double[] f11115o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f11116p;

        public c(int i10, String str, int i11, int i12) {
            m mVar = new m();
            this.f11102b = mVar;
            this.f11103c = 0;
            this.f11104d = 1;
            this.f11105e = 2;
            this.f11112l = i10;
            this.f11101a = i11;
            mVar.setType(i10, str);
            this.f11106f = new float[i12];
            this.f11107g = new double[i12];
            this.f11108h = new float[i12];
            this.f11109i = new float[i12];
            this.f11110j = new float[i12];
            this.f11111k = new float[i12];
        }

        public double getLastPhase() {
            return this.f11114n[1];
        }

        public double getSlope(float f10) {
            androidx.constraintlayout.core.motion.utils.b bVar = this.f11113m;
            if (bVar != null) {
                double d10 = f10;
                bVar.getSlope(d10, this.f11115o);
                this.f11113m.getPos(d10, this.f11114n);
            } else {
                double[] dArr = this.f11115o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = f10;
            double value = this.f11102b.getValue(d11, this.f11114n[1]);
            double slope = this.f11102b.getSlope(d11, this.f11114n[1], this.f11115o[1]);
            double[] dArr2 = this.f11115o;
            return dArr2[0] + (value * dArr2[2]) + (slope * this.f11114n[2]);
        }

        public double getValues(float f10) {
            androidx.constraintlayout.core.motion.utils.b bVar = this.f11113m;
            if (bVar != null) {
                bVar.getPos(f10, this.f11114n);
            } else {
                double[] dArr = this.f11114n;
                dArr[0] = this.f11109i[0];
                dArr[1] = this.f11110j[0];
                dArr[2] = this.f11106f[0];
            }
            double[] dArr2 = this.f11114n;
            return dArr2[0] + (this.f11102b.getValue(f10, dArr2[1]) * this.f11114n[2]);
        }

        public void setPoint(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f11107g[i10] = ((double) i11) / 100.0d;
            this.f11108h[i10] = f10;
            this.f11109i[i10] = f11;
            this.f11110j[i10] = f12;
            this.f11106f[i10] = f13;
        }

        public void setup(float f10) {
            this.f11116p = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f11107g.length, 3);
            float[] fArr = this.f11106f;
            this.f11114n = new double[fArr.length + 2];
            this.f11115o = new double[fArr.length + 2];
            if (this.f11107g[0] > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                this.f11102b.addPoint(androidx.camera.video.b.AUDIO_AMPLITUDE_NONE, this.f11108h[0]);
            }
            double[] dArr2 = this.f11107g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f11102b.addPoint(1.0d, this.f11108h[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.f11109i[i10];
                dArr3[1] = this.f11110j[i10];
                dArr3[2] = this.f11106f[i10];
                this.f11102b.addPoint(this.f11107g[i10], this.f11108h[i10]);
            }
            this.f11102b.normalize();
            double[] dArr4 = this.f11107g;
            if (dArr4.length > 1) {
                this.f11113m = androidx.constraintlayout.core.motion.utils.b.get(0, dArr4, dArr);
            } else {
                this.f11113m = null;
            }
        }
    }

    public static class d extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f11117g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11118h;

        public d(String str) {
            this.f11117g = str;
            this.f11118h = y.a(str);
        }

        public void setPathRotate(r4.e eVar, float f10, double d10, double d11) {
            eVar.setRotationZ(get(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // androidx.constraintlayout.core.motion.utils.g
        public void setProperty(r4.e eVar, float f10) {
            eVar.setValue(this.f11118h, get(f10));
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f11122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f11123e;

        public e(int i10, float f10, float f11, float f12, float f13) {
            this.f11119a = i10;
            this.f11120b = f13;
            this.f11121c = f11;
            this.f11122d = f10;
            this.f11123e = f12;
        }
    }

    public static g makeWidgetCycle(String str) {
        return str.equals("pathRotate") ? new d(str) : new b(str);
    }

    public float get(float f10) {
        return (float) this.f11093b.getValues(f10);
    }

    public androidx.constraintlayout.core.motion.utils.b getCurveFit() {
        return this.f11092a;
    }

    public float getSlope(float f10) {
        return (float) this.f11093b.getSlope(f10);
    }

    public void setCustom(Object obj) {
    }

    public void setPoint(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        this.f11097f.add(new e(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.mVariesBy = i12;
        }
        this.f11095d = i11;
        setCustom(obj);
        this.f11096e = str;
    }

    public void setType(String str) {
        this.f11094c = str;
    }

    public void setup(float f10) {
        int size = this.f11097f.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f11097f, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f11093b = new c(this.f11095d, this.f11096e, this.mVariesBy, size);
        int i10 = 0;
        for (e eVar : this.f11097f) {
            float f11 = eVar.f11122d;
            dArr[i10] = ((double) f11) * 0.01d;
            double[] dArr3 = dArr2[i10];
            float f12 = eVar.f11120b;
            dArr3[0] = f12;
            float f13 = eVar.f11121c;
            dArr3[1] = f13;
            float f14 = eVar.f11123e;
            dArr3[2] = f14;
            this.f11093b.setPoint(i10, eVar.f11119a, f11, f13, f14, f12);
            i10++;
        }
        this.f11093b.setup(f10);
        this.f11092a = androidx.constraintlayout.core.motion.utils.b.get(0, dArr, dArr2);
    }

    public String toString() {
        String str = this.f11094c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it = this.f11097f.iterator();
        while (it.hasNext()) {
            str = str + "[" + ((e) it.next()).f11119a + " , " + decimalFormat.format(r3.f11120b) + "] ";
        }
        return str;
    }

    public boolean variesByPath() {
        return this.mVariesBy == 1;
    }

    public void setPoint(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        this.f11097f.add(new e(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.mVariesBy = i12;
        }
        this.f11095d = i11;
        this.f11096e = str;
    }

    public void setProperty(r4.e eVar, float f10) {
    }
}
