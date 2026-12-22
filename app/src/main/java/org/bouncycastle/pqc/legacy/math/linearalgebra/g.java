package org.bouncycastle.pqc.legacy.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f36290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f36291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l f36292c;

        public a(c cVar, c cVar2, l lVar) {
            this.f36290a = cVar;
            this.f36291b = cVar2;
            this.f36292c = lVar;
        }

        public c getFirstMatrix() {
            return this.f36290a;
        }

        public l getPermutation() {
            return this.f36292c;
        }

        public c getSecondMatrix() {
            return this.f36291b;
        }
    }

    public static a computeSystematicForm(c cVar, SecureRandom secureRandom) {
        c cVar2;
        boolean z10;
        int numColumns = cVar.getNumColumns();
        c cVar3 = null;
        while (true) {
            l lVar = new l(numColumns, secureRandom);
            c cVar4 = (c) cVar.rightMultiply(lVar);
            c leftSubMatrix = cVar4.getLeftSubMatrix();
            try {
                cVar2 = (c) leftSubMatrix.computeInverse();
                z10 = true;
            } catch (ArithmeticException unused) {
                cVar2 = cVar3;
                z10 = false;
            }
            if (z10) {
                return new a(leftSubMatrix, ((c) cVar2.rightMultiply(cVar4)).getRightSubMatrix(), lVar);
            }
            cVar3 = cVar2;
        }
    }

    public static c createCanonicalCheckMatrix(e eVar, m mVar) {
        int degree = eVar.getDegree();
        int i10 = 1;
        int i11 = 1 << degree;
        int degree2 = mVar.getDegree();
        int i12 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, degree2, i11);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, degree2, i11);
        for (int i13 = 0; i13 < i11; i13++) {
            iArr2[0][i13] = eVar.inverse(mVar.evaluateAt(i13));
        }
        for (int i14 = 1; i14 < degree2; i14++) {
            for (int i15 = 0; i15 < i11; i15++) {
                iArr2[i14][i15] = eVar.mult(iArr2[i14 - 1][i15], i15);
            }
        }
        for (int i16 = 0; i16 < degree2; i16++) {
            for (int i17 = i12; i17 < i11; i17++) {
                int i18 = i12;
                while (i18 <= i16) {
                    int[] iArr3 = iArr[i16];
                    iArr3[i17] = eVar.add(iArr3[i17], eVar.mult(iArr2[i18][i17], mVar.getCoefficient((degree2 + i18) - i16)));
                    i18++;
                    i10 = i10;
                    i12 = i12;
                }
            }
        }
        int i19 = i10;
        int i20 = i12;
        int[] iArr4 = new int[2];
        iArr4[i19] = (i11 + 31) >>> 5;
        iArr4[i20] = degree2 * degree;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, iArr4);
        for (int i21 = i20; i21 < i11; i21++) {
            int i22 = i21 >>> 5;
            int i23 = i19 << (i21 & 31);
            for (int i24 = i20; i24 < degree2; i24++) {
                int i25 = iArr[i24][i21];
                for (int i26 = i20; i26 < degree; i26++) {
                    if (((i25 >>> i26) & 1) != 0) {
                        int[] iArr6 = iArr5[(((i24 + 1) * degree) - i26) - 1];
                        iArr6[i22] = iArr6[i22] ^ i23;
                    }
                }
            }
        }
        return new c(i11, iArr5);
    }

    public static d syndromeDecode(d dVar, e eVar, m mVar, m[] mVarArr) {
        int degree = 1 << eVar.getDegree();
        d dVar2 = new d(degree);
        if (!dVar.isZero()) {
            m[] mVarArrModPolynomialToFracton = new m(dVar.toExtensionFieldVector(eVar)).modInverse(mVar).addMonomial(1).modSquareRootMatrix(mVarArr).modPolynomialToFracton(mVar);
            m mVar2 = mVarArrModPolynomialToFracton[0];
            m mVarMultiply = mVar2.multiply(mVar2);
            m mVar3 = mVarArrModPolynomialToFracton[1];
            m mVarAdd = mVarMultiply.add(mVar3.multiply(mVar3).multWithMonomial(1));
            m mVarMultWithElement = mVarAdd.multWithElement(eVar.inverse(mVarAdd.getHeadCoefficient()));
            for (int i10 = 0; i10 < degree; i10++) {
                if (mVarMultWithElement.evaluateAt(i10) == 0) {
                    dVar2.setBit(i10);
                }
            }
        }
        return dVar2;
    }
}
