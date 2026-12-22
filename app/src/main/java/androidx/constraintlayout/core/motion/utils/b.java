package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final int CONSTANT = 2;
    public static final int LINEAR = 1;
    public static final int SPLINE = 0;

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f11075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f11076b;

        public a(double d10, double[] dArr) {
            this.f11075a = d10;
            this.f11076b = dArr;
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public void getPos(double d10, double[] dArr) {
            double[] dArr2 = this.f11076b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public double getSlope(double d10, int i10) {
            return androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public double[] getTimePoints() {
            return new double[]{this.f11075a};
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public void getPos(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f11076b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public void getSlope(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.f11076b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.b
        public double getPos(double d10, int i10) {
            return this.f11076b[i10];
        }
    }

    public static b get(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        return i10 != 0 ? i10 != 2 ? new k(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new l(dArr, dArr2);
    }

    public static b getArc(int[] iArr, double[] dArr, double[][] dArr2) {
        return new androidx.constraintlayout.core.motion.utils.a(iArr, dArr, dArr2);
    }

    public abstract double getPos(double d10, int i10);

    public abstract void getPos(double d10, double[] dArr);

    public abstract void getPos(double d10, float[] fArr);

    public abstract double getSlope(double d10, int i10);

    public abstract void getSlope(double d10, double[] dArr);

    public abstract double[] getTimePoints();
}
