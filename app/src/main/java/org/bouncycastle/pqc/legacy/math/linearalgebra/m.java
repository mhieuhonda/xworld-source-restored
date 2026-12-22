package org.bouncycastle.pqc.legacy.math.linearalgebra;

import java.security.SecureRandom;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public class m {
    public static final char RANDOM_IRREDUCIBLE_POLYNOMIAL = 'I';

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f36301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f36303c;

    public m(e eVar) {
        this.f36301a = eVar;
        this.f36302b = -1;
        this.f36303c = new int[1];
    }

    public static int b(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public static int g(int[] iArr) {
        int iB = b(iArr);
        if (iB == -1) {
            return 0;
        }
        return iArr[iB];
    }

    public static boolean h(int[] iArr, int[] iArr2) {
        int iB = b(iArr);
        if (iB != b(iArr2)) {
            return false;
        }
        for (int i10 = 0; i10 <= iB; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] n(int[] iArr, int i10) {
        int iB = b(iArr);
        if (iB == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[iB + i10 + 1];
        System.arraycopy(iArr, 0, iArr2, i10, iB + 1);
        return iArr2;
    }

    public static int[] p(int[] iArr) {
        int iB = b(iArr);
        if (iB == -1) {
            return new int[1];
        }
        int i10 = iB + 1;
        if (iArr.length == i10) {
            return h.clone(iArr);
        }
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    public final int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.f36301a.add(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    public m add(m mVar) {
        return new m(this.f36301a, a(this.f36303c, mVar.f36303c));
    }

    public m addMonomial(int i10) {
        int[] iArr = new int[i10 + 1];
        iArr[i10] = 1;
        return new m(this.f36301a, a(this.f36303c, iArr));
    }

    public void addToThis(m mVar) {
        this.f36303c = a(this.f36303c, mVar.f36303c);
        c();
    }

    public final void c() {
        int length = this.f36303c.length;
        do {
            this.f36302b = length - 1;
            length = this.f36302b;
            if (length < 0) {
                return;
            }
        } while (this.f36303c[length] == 0);
    }

    public final int[] d(int i10, SecureRandom secureRandom) {
        int[] iArr = new int[i10 + 1];
        iArr[i10] = 1;
        iArr[0] = this.f36301a.getRandomNonZeroElement(secureRandom);
        for (int i11 = 1; i11 < i10; i11++) {
            iArr[i11] = this.f36301a.getRandomElement(secureRandom);
        }
        while (!i(iArr)) {
            int iA = p.a(secureRandom, i10);
            if (iA == 0) {
                iArr[0] = this.f36301a.getRandomNonZeroElement(secureRandom);
            } else {
                iArr[iA] = this.f36301a.getRandomElement(secureRandom);
            }
        }
        return iArr;
    }

    public m[] div(m mVar) {
        int[][] iArrE = e(this.f36303c, mVar.f36303c);
        return new m[]{new m(this.f36301a, iArrE[0]), new m(this.f36301a, iArrE[1])};
    }

    public final int[][] e(int[] iArr, int[] iArr2) {
        int iB = b(iArr2);
        int iB2 = b(iArr) + 1;
        if (iB == -1) {
            throw new ArithmeticException("Division by zero.");
        }
        int[][] iArr3 = {new int[1], new int[iB2]};
        int iInverse = this.f36301a.inverse(g(iArr2));
        iArr3[0][0] = 0;
        int[] iArr4 = iArr3[1];
        System.arraycopy(iArr, 0, iArr4, 0, iArr4.length);
        while (iB <= b(iArr3[1])) {
            int[] iArr5 = {this.f36301a.mult(g(iArr3[1]), iInverse)};
            int[] iArrM = m(iArr2, iArr5[0]);
            int iB3 = b(iArr3[1]) - iB;
            int[] iArrN = n(iArrM, iB3);
            iArr3[0] = a(n(iArr5, iB3), iArr3[0]);
            iArr3[1] = a(iArrN, iArr3[1]);
        }
        return iArr3;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof m)) {
            m mVar = (m) obj;
            if (this.f36301a.equals(mVar.f36301a) && this.f36302b == mVar.f36302b && h(this.f36303c, mVar.f36303c)) {
                return true;
            }
        }
        return false;
    }

    public int evaluateAt(int i10) {
        int[] iArr = this.f36303c;
        int i11 = this.f36302b;
        int iMult = iArr[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            iMult = this.f36301a.mult(iMult, i10) ^ this.f36303c[i12];
        }
        return iMult;
    }

    public final int[] f(int[] iArr, int[] iArr2) {
        if (b(iArr) == -1) {
            return iArr2;
        }
        while (b(iArr2) != -1) {
            int[] iArrJ = j(iArr, iArr2);
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            int length2 = iArrJ.length;
            int[] iArr4 = new int[length2];
            System.arraycopy(iArrJ, 0, iArr4, 0, length2);
            iArr2 = iArr4;
            iArr = iArr3;
        }
        return m(iArr, this.f36301a.inverse(g(iArr)));
    }

    public m gcd(m mVar) {
        return new m(this.f36301a, f(this.f36303c, mVar.f36303c));
    }

    public int getCoefficient(int i10) {
        if (i10 < 0 || i10 > this.f36302b) {
            return 0;
        }
        return this.f36303c[i10];
    }

    public int getDegree() {
        int[] iArr = this.f36303c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public byte[] getEncoded() {
        int i10 = 8;
        int i11 = 1;
        while (this.f36301a.getDegree() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.f36303c.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f36303c.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f36303c[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public int getHeadCoefficient() {
        int i10 = this.f36302b;
        if (i10 == -1) {
            return 0;
        }
        return this.f36303c[i10];
    }

    public int hashCode() {
        int iHashCode = this.f36301a.hashCode();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f36303c;
            if (i10 >= iArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iArr[i10];
            i10++;
        }
    }

    public final boolean i(int[] iArr) {
        if (iArr[0] == 0) {
            return false;
        }
        int iB = b(iArr) >> 1;
        int[] iArrP = {0, 1};
        int[] iArr2 = {0, 1};
        int degree = this.f36301a.getDegree();
        for (int i10 = 0; i10 < iB; i10++) {
            for (int i11 = degree - 1; i11 >= 0; i11--) {
                iArrP = l(iArrP, iArrP, iArr);
            }
            iArrP = p(iArrP);
            if (b(f(a(iArrP, iArr2), iArr)) != 0) {
                return false;
            }
        }
        return true;
    }

    public final int[] j(int[] iArr, int[] iArr2) {
        int iB = b(iArr2);
        if (iB == -1) {
            throw new ArithmeticException("Division by zero");
        }
        int length = iArr.length;
        int[] iArrA = new int[length];
        int iInverse = this.f36301a.inverse(g(iArr2));
        System.arraycopy(iArr, 0, iArrA, 0, length);
        while (iB <= b(iArrA)) {
            iArrA = a(m(n(iArr2, b(iArrA) - iB), this.f36301a.mult(g(iArrA), iInverse)), iArrA);
        }
        return iArrA;
    }

    public final int[] k(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrP = p(iArr3);
        int[] iArrJ = j(iArr2, iArr3);
        int[] iArrP2 = {0};
        int[] iArrJ2 = j(iArr, iArr3);
        while (b(iArrJ) != -1) {
            int[][] iArrE = e(iArrP, iArrJ);
            int[] iArrP3 = p(iArrJ);
            int[] iArrP4 = p(iArrE[1]);
            int[] iArrA = a(iArrP2, l(iArrE[0], iArrJ2, iArr3));
            iArrP2 = p(iArrJ2);
            iArrJ2 = p(iArrA);
            iArrP = iArrP3;
            iArrJ = iArrP4;
        }
        return m(iArrP2, this.f36301a.inverse(g(iArrP)));
    }

    public final int[] l(int[] iArr, int[] iArr2, int[] iArr3) {
        return j(o(iArr, iArr2), iArr3);
    }

    public final int[] m(int[] iArr, int i10) {
        int iB = b(iArr);
        if (iB == -1 || i10 == 0) {
            return new int[1];
        }
        if (i10 == 1) {
            return h.clone(iArr);
        }
        int[] iArr2 = new int[iB + 1];
        while (iB >= 0) {
            iArr2[iB] = this.f36301a.mult(iArr[iB], i10);
            iB--;
        }
        return iArr2;
    }

    public m mod(m mVar) {
        return new m(this.f36301a, j(this.f36303c, mVar.f36303c));
    }

    public m modDiv(m mVar, m mVar2) {
        return new m(this.f36301a, k(this.f36303c, mVar.f36303c, mVar2.f36303c));
    }

    public m modInverse(m mVar) {
        return new m(this.f36301a, k(new int[]{1}, this.f36303c, mVar.f36303c));
    }

    public m modMultiply(m mVar, m mVar2) {
        return new m(this.f36301a, l(this.f36303c, mVar.f36303c, mVar2.f36303c));
    }

    public m[] modPolynomialToFracton(m mVar) {
        int i10 = mVar.f36302b >> 1;
        int[] iArrP = p(mVar.f36303c);
        int[] iArrJ = j(this.f36303c, mVar.f36303c);
        int[] iArr = {0};
        int[] iArr2 = {1};
        while (b(iArrJ) > i10) {
            int[][] iArrE = e(iArrP, iArrJ);
            int[] iArr3 = iArrE[1];
            int[] iArrA = a(iArr, l(iArrE[0], iArr2, mVar.f36303c));
            iArr = iArr2;
            iArr2 = iArrA;
            iArrP = iArrJ;
            iArrJ = iArr3;
        }
        return new m[]{new m(this.f36301a, iArrJ), new m(this.f36301a, iArr2)};
    }

    public m modSquareMatrix(m[] mVarArr) {
        int length = mVarArr.length;
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        int i10 = 0;
        while (true) {
            int[] iArr3 = this.f36303c;
            if (i10 >= iArr3.length) {
                break;
            }
            e eVar = this.f36301a;
            int i11 = iArr3[i10];
            iArr2[i10] = eVar.mult(i11, i11);
            i10++;
        }
        for (int i12 = 0; i12 < length; i12++) {
            for (int i13 = 0; i13 < length; i13++) {
                int[] iArr4 = mVarArr[i13].f36303c;
                if (i12 < iArr4.length) {
                    iArr[i12] = this.f36301a.add(iArr[i12], this.f36301a.mult(iArr4[i12], iArr2[i13]));
                }
            }
        }
        return new m(this.f36301a, iArr);
    }

    public m modSquareRoot(m mVar) {
        int[] iArrClone = h.clone(this.f36303c);
        int[] iArrL = l(iArrClone, iArrClone, mVar.f36303c);
        while (!h(iArrL, this.f36303c)) {
            iArrClone = p(iArrL);
            iArrL = l(iArrClone, iArrClone, mVar.f36303c);
        }
        return new m(this.f36301a, iArrClone);
    }

    public m modSquareRootMatrix(m[] mVarArr) {
        int length = mVarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = mVarArr[i11].f36303c;
                if (i10 < iArr2.length) {
                    int[] iArr3 = this.f36303c;
                    if (i11 < iArr3.length) {
                        iArr[i10] = this.f36301a.add(iArr[i10], this.f36301a.mult(iArr2[i10], iArr3[i11]));
                    }
                }
            }
        }
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f36301a.sqRoot(iArr[i12]);
        }
        return new m(this.f36301a, iArr);
    }

    public void multThisWithElement(int i10) {
        if (!this.f36301a.isElementOfThisField(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        this.f36303c = m(this.f36303c, i10);
        c();
    }

    public m multWithElement(int i10) {
        if (!this.f36301a.isElementOfThisField(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        return new m(this.f36301a, m(this.f36303c, i10));
    }

    public m multWithMonomial(int i10) {
        return new m(this.f36301a, n(this.f36303c, i10));
    }

    public m multiply(m mVar) {
        return new m(this.f36301a, o(this.f36303c, mVar.f36303c));
    }

    public final int[] o(int[] iArr, int[] iArr2) {
        if (b(iArr) < b(iArr2)) {
            iArr2 = iArr;
            iArr = iArr2;
        }
        int[] iArrP = p(iArr);
        int[] iArrP2 = p(iArr2);
        if (iArrP2.length == 1) {
            return m(iArrP, iArrP2[0]);
        }
        int length = iArrP.length;
        int length2 = iArrP2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        if (length2 != length) {
            int[] iArr4 = new int[length2];
            int i10 = length - length2;
            int[] iArr5 = new int[i10];
            System.arraycopy(iArrP, 0, iArr4, 0, length2);
            System.arraycopy(iArrP, length2, iArr5, 0, i10);
            return a(o(iArr4, iArrP2), n(o(iArr5, iArrP2), length2));
        }
        int i11 = (length + 1) >>> 1;
        int i12 = length - i11;
        int[] iArr6 = new int[i11];
        int[] iArr7 = new int[i11];
        int[] iArr8 = new int[i12];
        int[] iArr9 = new int[i12];
        System.arraycopy(iArrP, 0, iArr6, 0, i11);
        System.arraycopy(iArrP, i11, iArr8, 0, i12);
        System.arraycopy(iArrP2, 0, iArr7, 0, i11);
        System.arraycopy(iArrP2, i11, iArr9, 0, i12);
        int[] iArrA = a(iArr6, iArr8);
        int[] iArrA2 = a(iArr7, iArr9);
        int[] iArrO = o(iArr6, iArr7);
        int[] iArrO2 = o(iArrA, iArrA2);
        int[] iArrO3 = o(iArr8, iArr9);
        return a(n(a(a(a(iArrO2, iArrO), iArrO3), n(iArrO3, i11)), i11), iArrO);
    }

    public String toString() {
        String str = " Polynomial over " + this.f36301a.toString() + ": \n";
        for (int i10 = 0; i10 < this.f36303c.length; i10++) {
            str = str + this.f36301a.elementToStr(this.f36303c[i10]) + "Y^" + i10 + Marker.ANY_NON_NULL_MARKER;
        }
        return str + ";";
    }

    public m(e eVar, int i10) {
        this.f36301a = eVar;
        this.f36302b = i10;
        int[] iArr = new int[i10 + 1];
        this.f36303c = iArr;
        iArr[i10] = 1;
    }

    public m(e eVar, int i10, char c10, SecureRandom secureRandom) {
        this.f36301a = eVar;
        if (c10 == 'I') {
            this.f36303c = d(i10, secureRandom);
            c();
        } else {
            throw new IllegalArgumentException(" Error: type " + c10 + " is not defined for GF2smallmPolynomial");
        }
    }

    public m(e eVar, byte[] bArr) {
        this.f36301a = eVar;
        int i10 = 8;
        int i11 = 1;
        while (eVar.getDegree() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.f36303c = new int[bArr.length / i11];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f36303c;
            if (i12 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                c();
                return;
            }
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr2 = this.f36303c;
                iArr2[i12] = ((bArr[i13] & 255) << i14) ^ iArr2[i12];
                i14 += 8;
                i13++;
            }
            if (!this.f36301a.isElementOfThisField(this.f36303c[i12])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i12++;
        }
    }

    public m(e eVar, int[] iArr) {
        this.f36301a = eVar;
        this.f36303c = p(iArr);
        c();
    }

    public m(f fVar) {
        this(fVar.getField(), fVar.getIntArrayForm());
    }

    public m(m mVar) {
        this.f36301a = mVar.f36301a;
        this.f36302b = mVar.f36302b;
        this.f36303c = h.clone(mVar.f36303c);
    }
}
