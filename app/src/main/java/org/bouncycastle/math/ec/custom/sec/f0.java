package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35601a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35602b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35603c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.h.add(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && hh.h.gte(iArr3, f35601a))) {
            hh.n.add33To(8, 977, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.add(16, iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && hh.n.gte(16, iArr3, f35602b))) {
            int[] iArr4 = f35603c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (hh.n.inc(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && hh.h.gte(iArr2, f35601a))) {
            hh.n.add33To(8, 977, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = hh.h.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[7] == -1) {
            int[] iArr = f35601a;
            if (hh.h.gte(iArrFromBigInteger, iArr)) {
                hh.h.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            hh.n.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            hh.n.shiftDownBit(8, iArr2, hh.h.add(iArr, f35601a, iArr2));
        }
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35601a, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = hh.h.createExt();
        hh.h.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.h.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && hh.n.gte(16, iArr3, f35602b))) {
            int[] iArr4 = f35603c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            hh.h.sub(f35601a, iArr, iArr2);
        } else {
            int[] iArr3 = f35601a;
            hh.h.sub(iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 8);
        } while (hh.n.lessThan(8, iArr, f35601a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (hh.h.mul33DWordAdd(977, hh.h.mul33Add(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && hh.h.gte(iArr2, f35601a))) {
            hh.n.add33To(8, 977, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || hh.h.mul33WordAdd(977, i10, iArr, 0) == 0) && !(iArr[7] == -1 && hh.h.gte(iArr, f35601a))) {
            return;
        }
        hh.n.add33To(8, 977, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = hh.h.createExt();
        hh.h.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = hh.h.createExt();
        hh.h.square(iArr, iArrCreateExt);
        while (true) {
            reduce(iArrCreateExt, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                hh.h.square(iArr2, iArrCreateExt);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.h.sub(iArr, iArr2, iArr3) != 0) {
            hh.n.sub33From(8, 977, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.sub(16, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f35603c;
            if (hh.n.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.decAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (hh.n.shiftUpBit(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && hh.h.gte(iArr2, f35601a))) {
            hh.n.add33To(8, 977, iArr2);
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        hh.h.mul(iArr, iArr2, iArr4);
        reduce(iArr4, iArr3);
    }

    public static void square(int[] iArr, int[] iArr2, int[] iArr3) {
        hh.h.square(iArr, iArr3);
        reduce(iArr3, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        hh.h.square(iArr, iArr3);
        while (true) {
            reduce(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                hh.h.square(iArr2, iArr3);
            }
        }
    }
}
