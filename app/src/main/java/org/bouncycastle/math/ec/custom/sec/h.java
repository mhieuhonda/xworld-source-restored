package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35616a = {Integer.MAX_VALUE, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35617b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35618c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.e.add(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && hh.e.gte(iArr3, f35616a))) {
            hh.n.addWordTo(5, -2147483647, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.add(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && hh.n.gte(10, iArr3, f35617b))) {
            int[] iArr4 = f35618c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (hh.n.inc(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && hh.e.gte(iArr2, f35616a))) {
            hh.n.addWordTo(5, -2147483647, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = hh.e.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[4] == -1) {
            int[] iArr = f35616a;
            if (hh.e.gte(iArrFromBigInteger, iArr)) {
                hh.e.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            hh.n.shiftDownBit(5, iArr, 0, iArr2);
        } else {
            hh.n.shiftDownBit(5, iArr2, hh.e.add(iArr, f35616a, iArr2));
        }
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35616a, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = hh.e.createExt();
        hh.e.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.e.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && hh.n.gte(10, iArr3, f35617b))) {
            int[] iArr4 = f35618c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            hh.e.sub(f35616a, iArr, iArr2);
        } else {
            int[] iArr3 = f35616a;
            hh.e.sub(iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[20];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 5);
        } while (hh.n.lessThan(5, iArr, f35616a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[5]) & 4294967295L;
        long j11 = ((long) iArr[6]) & 4294967295L;
        long j12 = ((long) iArr[7]) & 4294967295L;
        long j13 = ((long) iArr[8]) & 4294967295L;
        long j14 = ((long) iArr[9]) & 4294967295L;
        long j15 = (((long) iArr[0]) & 4294967295L) + j10 + (j10 << 31);
        iArr2[0] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[1]) & 4294967295L) + j11 + (j11 << 31);
        iArr2[1] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[2]) & 4294967295L) + j12 + (j12 << 31);
        iArr2[2] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[3]) & 4294967295L) + j13 + (j13 << 31);
        iArr2[3] = (int) j18;
        long j19 = (j18 >>> 32) + (4294967295L & ((long) iArr[4])) + j14 + (j14 << 31);
        iArr2[4] = (int) j19;
        reduce32((int) (j19 >>> 32), iArr2);
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || hh.e.mulWordsAdd(-2147483647, i10, iArr, 0) == 0) && !(iArr[4] == -1 && hh.e.gte(iArr, f35616a))) {
            return;
        }
        hh.n.addWordTo(5, -2147483647, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = hh.e.createExt();
        hh.e.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = hh.e.createExt();
        hh.e.square(iArr, iArrCreateExt);
        while (true) {
            reduce(iArrCreateExt, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                hh.e.square(iArr2, iArrCreateExt);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.e.sub(iArr, iArr2, iArr3) != 0) {
            hh.n.subWordFrom(5, -2147483647, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.sub(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f35618c;
            if (hh.n.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.decAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (hh.n.shiftUpBit(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && hh.e.gte(iArr2, f35616a))) {
            hh.n.addWordTo(5, -2147483647, iArr2);
        }
    }
}
