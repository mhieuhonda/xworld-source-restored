package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11154b;
    protected androidx.constraintlayout.core.motion.utils.b mCurveFit;
    protected int[] mTimePoints = new int[10];
    protected float[] mValues = new float[10];

    public static class a extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f11155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11156d;

        public a(String str, long j10) {
            this.f11155c = str;
            this.f11156d = j10;
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setProperty(x xVar, float f10) {
            xVar.setValue(xVar.getId(this.f11155c), get(f10));
        }
    }

    public static class b extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f11157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public h f11158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f11159e;

        public b(String str, h hVar) {
            this.f11157c = str.split(",")[1];
            this.f11158d = hVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setPoint(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setProperty(androidx.constraintlayout.core.state.k kVar, float f10) {
            this.mCurveFit.getPos(f10, this.f11159e);
            kVar.setCustomValue(this.f11158d.valueAt(0), this.f11159e);
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setup(int i10) {
            int size = this.f11158d.size();
            int iNumberOfInterpolatedValues = this.f11158d.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.f11159e = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f11158d.keyAt(i11);
                CustomAttribute customAttributeValueAt = this.f11158d.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                customAttributeValueAt.getValuesToInterpolate(this.f11159e);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f11159e.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.mCurveFit = androidx.constraintlayout.core.motion.utils.b.get(i10, dArr, dArr2);
        }

        public void setPoint(int i10, CustomAttribute customAttribute) {
            this.f11158d.append(i10, customAttribute);
        }
    }

    public static class c extends p {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f11160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public i f11161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float[] f11162e;

        public c(String str, i iVar) {
            this.f11160c = str.split(",")[1];
            this.f11161d = iVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setPoint(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setProperty(x xVar, float f10) {
            setProperty((r4.e) xVar, f10);
        }

        @Override // androidx.constraintlayout.core.motion.utils.p
        public void setup(int i10) {
            int size = this.f11161d.size();
            int iNumberOfInterpolatedValues = this.f11161d.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.f11162e = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f11161d.keyAt(i11);
                r4.a aVarValueAt = this.f11161d.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.getValuesToInterpolate(this.f11162e);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f11162e.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.mCurveFit = androidx.constraintlayout.core.motion.utils.b.get(i10, dArr, dArr2);
        }

        public void setPoint(int i10, r4.a aVar) {
            this.f11161d.append(i10, aVar);
        }

        public void setProperty(r4.e eVar, float f10) {
            this.mCurveFit.getPos(f10, this.f11162e);
            this.f11161d.valueAt(0).setInterpolatedValue(eVar, this.f11162e);
        }
    }

    public static class d {
        public static void a(int[] iArr, float[] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iB = b(iArr, fArr, i13, i15);
                    iArr2[i14] = iB - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iB + 1;
                } else {
                    i12 = i14;
                }
            }
        }

        public static int b(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, i13, i11);
            return i13;
        }

        public static void c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    public static p makeCustomSpline(String str, h hVar) {
        return new b(str, hVar);
    }

    public static p makeCustomSplineSet(String str, i iVar) {
        return new c(str, iVar);
    }

    public static p makeSpline(String str, long j10) {
        return new a(str, j10);
    }

    public float get(float f10) {
        return (float) this.mCurveFit.getPos(f10, 0);
    }

    public androidx.constraintlayout.core.motion.utils.b getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float f10) {
        return (float) this.mCurveFit.getSlope(f10, 0);
    }

    public void setPoint(int i10, float f10) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.f11153a + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.mTimePoints;
        int i11 = this.f11153a;
        iArr2[i11] = i10;
        this.mValues[i11] = f10;
        this.f11153a = i11 + 1;
    }

    public void setProperty(x xVar, float f10) {
        xVar.setValue(w.a(this.f11154b), get(f10));
    }

    public void setType(String str) {
        this.f11154b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setup(int r10) {
        /*
            r9 = this;
            int r0 = r9.f11153a
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r9.mTimePoints
            float[] r2 = r9.mValues
            r3 = 1
            int r0 = r0 - r3
            r4 = 0
            androidx.constraintlayout.core.motion.utils.p.d.a(r1, r2, r4, r0)
            r0 = r3
            r1 = r0
        L11:
            int r2 = r9.f11153a
            if (r0 >= r2) goto L24
            int[] r2 = r9.mTimePoints
            int r5 = r0 + (-1)
            r5 = r2[r5]
            r2 = r2[r0]
            if (r5 == r2) goto L21
            int r1 = r1 + 1
        L21:
            int r0 = r0 + 1
            goto L11
        L24:
            double[] r0 = new double[r1]
            r2 = 2
            int[] r2 = new int[r2]
            r2[r3] = r3
            r2[r4] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            double[][] r1 = (double[][]) r1
            r2 = r4
            r3 = r2
        L37:
            int r5 = r9.f11153a
            if (r2 >= r5) goto L63
            if (r2 <= 0) goto L48
            int[] r5 = r9.mTimePoints
            r6 = r5[r2]
            int r7 = r2 + (-1)
            r5 = r5[r7]
            if (r6 != r5) goto L48
            goto L60
        L48:
            int[] r5 = r9.mTimePoints
            r5 = r5[r2]
            double r5 = (double) r5
            r7 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r5 = r5 * r7
            r0[r3] = r5
            r5 = r1[r3]
            float[] r6 = r9.mValues
            r6 = r6[r2]
            double r6 = (double) r6
            r5[r4] = r6
            int r3 = r3 + 1
        L60:
            int r2 = r2 + 1
            goto L37
        L63:
            androidx.constraintlayout.core.motion.utils.b r10 = androidx.constraintlayout.core.motion.utils.b.get(r10, r0, r1)
            r9.mCurveFit = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.p.setup(int):void");
    }

    public String toString() {
        String str = this.f11154b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f11153a; i10++) {
            str = str + "[" + this.mTimePoints[i10] + " , " + decimalFormat.format(this.mValues[i10]) + "] ";
        }
        return str;
    }
}
