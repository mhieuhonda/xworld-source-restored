package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35733a = {-6803, -2, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35734b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35735c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.g.add(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && hh.g.gte(iArr3, f35733a))) {
            hh.n.add33To(7, 6803, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.add(14, iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && hh.n.gte(14, iArr3, f35734b))) {
            int[] iArr4 = f35735c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (hh.n.inc(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && hh.g.gte(iArr2, f35733a))) {
            hh.n.add33To(7, 6803, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = hh.g.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[6] == -1 && hh.g.gte(iArrFromBigInteger, f35733a)) {
            hh.n.add33To(7, 6803, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            hh.n.shiftDownBit(7, iArr, 0, iArr2);
        } else {
            hh.n.shiftDownBit(7, iArr2, hh.g.add(iArr, f35733a, iArr2));
        }
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35733a, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = hh.g.createExt();
        hh.g.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.g.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && hh.n.gte(14, iArr3, f35734b))) {
            int[] iArr4 = f35735c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            hh.g.sub(f35733a, iArr, iArr2);
        } else {
            int[] iArr3 = f35733a;
            hh.g.sub(iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 7);
        } while (hh.n.lessThan(7, iArr, f35733a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (hh.g.mul33DWordAdd(6803, hh.g.mul33Add(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && hh.g.gte(iArr2, f35733a))) {
            hh.n.add33To(7, 6803, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || hh.g.mul33WordAdd(6803, i10, iArr, 0) == 0) && !(iArr[6] == -1 && hh.g.gte(iArr, f35733a))) {
            return;
        }
        hh.n.add33To(7, 6803, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = hh.g.createExt();
        hh.g.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = hh.g.createExt();
        hh.g.square(iArr, iArrCreateExt);
        while (true) {
            reduce(iArrCreateExt, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                hh.g.square(iArr2, iArrCreateExt);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.g.sub(iArr, iArr2, iArr3) != 0) {
            hh.n.sub33From(7, 6803, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.sub(14, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f35735c;
            if (hh.n.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.decAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (hh.n.shiftUpBit(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && hh.g.gte(iArr2, f35733a))) {
            hh.n.add33To(7, 6803, iArr2);
        }
    }
}
