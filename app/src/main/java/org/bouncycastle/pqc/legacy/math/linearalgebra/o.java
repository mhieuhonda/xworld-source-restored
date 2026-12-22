package org.bouncycastle.pqc.legacy.math.linearalgebra;

/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f36305b;
    protected m[] sqMatrix;
    protected m[] sqRootMatrix;

    public o(e eVar, m mVar) {
        this.f36304a = eVar;
        this.f36305b = mVar;
        b();
        a();
    }

    public static void c(m[] mVarArr, int i10, int i11) {
        m mVar = mVarArr[i10];
        mVarArr[i10] = mVarArr[i11];
        mVarArr[i11] = mVar;
    }

    public final void a() {
        int coefficient;
        int degree = this.f36305b.getDegree();
        m[] mVarArr = new m[degree];
        int i10 = degree - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            mVarArr[i11] = new m(this.sqMatrix[i11]);
        }
        this.sqRootMatrix = new m[degree];
        while (i10 >= 0) {
            this.sqRootMatrix[i10] = new m(this.f36304a, i10);
            i10--;
        }
        for (int i12 = 0; i12 < degree; i12++) {
            if (mVarArr[i12].getCoefficient(i12) == 0) {
                int i13 = i12 + 1;
                boolean z10 = false;
                while (i13 < degree) {
                    if (mVarArr[i13].getCoefficient(i12) != 0) {
                        c(mVarArr, i12, i13);
                        c(this.sqRootMatrix, i12, i13);
                        i13 = degree;
                        z10 = true;
                    }
                    i13++;
                }
                if (!z10) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iInverse = this.f36304a.inverse(mVarArr[i12].getCoefficient(i12));
            mVarArr[i12].multThisWithElement(iInverse);
            this.sqRootMatrix[i12].multThisWithElement(iInverse);
            for (int i14 = 0; i14 < degree; i14++) {
                if (i14 != i12 && (coefficient = mVarArr[i14].getCoefficient(i12)) != 0) {
                    m mVarMultWithElement = mVarArr[i12].multWithElement(coefficient);
                    m mVarMultWithElement2 = this.sqRootMatrix[i12].multWithElement(coefficient);
                    mVarArr[i14].addToThis(mVarMultWithElement);
                    this.sqRootMatrix[i14].addToThis(mVarMultWithElement2);
                }
            }
        }
    }

    public final void b() {
        int i10;
        int degree = this.f36305b.getDegree();
        this.sqMatrix = new m[degree];
        int i11 = 0;
        while (true) {
            i10 = degree >> 1;
            if (i11 >= i10) {
                break;
            }
            int i12 = i11 << 1;
            int[] iArr = new int[i12 + 1];
            iArr[i12] = 1;
            this.sqMatrix[i11] = new m(this.f36304a, iArr);
            i11++;
        }
        while (i10 < degree) {
            int i13 = i10 << 1;
            int[] iArr2 = new int[i13 + 1];
            iArr2[i13] = 1;
            this.sqMatrix[i10] = new m(this.f36304a, iArr2).mod(this.f36305b);
            i10++;
        }
    }

    public m[] getSquareRootMatrix() {
        return this.sqRootMatrix;
    }

    public m[] getSquaringMatrix() {
        return this.sqMatrix;
    }
}
