package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35571a = {1, 0, 0, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35572b = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35573c = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void a(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + (4294967295L & ((long) iArr[3])) + 1;
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            hh.n.incAt(7, iArr, 4);
        }
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.g.add(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && hh.g.gte(iArr3, f35571a))) {
            a(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.add(14, iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && hh.n.gte(14, iArr3, f35572b))) {
            int[] iArr4 = f35573c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (hh.n.inc(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && hh.g.gte(iArr2, f35571a))) {
            a(iArr2);
        }
    }

    public static void b(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + ((4294967295L & ((long) iArr[3])) - 1);
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            hh.n.decAt(7, iArr, 4);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = hh.g.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[6] == -1) {
            int[] iArr = f35571a;
            if (hh.g.gte(iArrFromBigInteger, iArr)) {
                hh.g.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            hh.n.shiftDownBit(7, iArr, 0, iArr2);
        } else {
            hh.n.shiftDownBit(7, iArr2, hh.g.add(iArr, f35571a, iArr2));
        }
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35571a, iArr, iArr2);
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
        if (hh.g.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && hh.n.gte(14, iArr3, f35572b))) {
            int[] iArr4 = f35573c;
            if (hh.n.addTo(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            hh.g.sub(f35571a, iArr, iArr2);
        } else {
            int[] iArr3 = f35571a;
            hh.g.sub(iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 7);
        } while (hh.n.lessThan(7, iArr, f35571a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[10]) & 4294967295L;
        long j11 = ((long) iArr[11]) & 4294967295L;
        long j12 = ((long) iArr[12]) & 4294967295L;
        long j13 = ((long) iArr[13]) & 4294967295L;
        long j14 = ((((long) iArr[7]) & 4294967295L) + j11) - 1;
        long j15 = (((long) iArr[8]) & 4294967295L) + j12;
        long j16 = (((long) iArr[9]) & 4294967295L) + j13;
        long j17 = (((long) iArr[0]) & 4294967295L) - j14;
        long j18 = j17 & 4294967295L;
        long j19 = (j17 >> 32) + ((((long) iArr[1]) & 4294967295L) - j15);
        int i10 = (int) j19;
        iArr2[1] = i10;
        long j20 = (j19 >> 32) + ((((long) iArr[2]) & 4294967295L) - j16);
        int i11 = (int) j20;
        iArr2[2] = i11;
        long j21 = (j20 >> 32) + (((((long) iArr[3]) & 4294967295L) + j14) - j10);
        long j22 = j21 & 4294967295L;
        long j23 = (j21 >> 32) + (((((long) iArr[4]) & 4294967295L) + j15) - j11);
        iArr2[4] = (int) j23;
        long j24 = (j23 >> 32) + (((((long) iArr[5]) & 4294967295L) + j16) - j12);
        iArr2[5] = (int) j24;
        long j25 = (j24 >> 32) + (((((long) iArr[6]) & 4294967295L) + j10) - j13);
        iArr2[6] = (int) j25;
        long j26 = (j25 >> 32) + 1;
        long j27 = j22 + j26;
        long j28 = j18 - j26;
        iArr2[0] = (int) j28;
        long j29 = j28 >> 32;
        if (j29 != 0) {
            long j30 = j29 + (((long) i10) & 4294967295L);
            iArr2[1] = (int) j30;
            long j31 = (j30 >> 32) + (((long) i11) & 4294967295L);
            iArr2[2] = (int) j31;
            j27 += j31 >> 32;
        }
        iArr2[3] = (int) j27;
        if (((j27 >> 32) == 0 || hh.n.incAt(7, iArr2, 4) == 0) && !(iArr2[6] == -1 && hh.g.gte(iArr2, f35571a))) {
            return;
        }
        a(iArr2);
    }

    public static void reduce32(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) - j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + (4294967295L & ((long) iArr[3])) + j11;
            iArr[3] = (int) j16;
            j10 = j16 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 == 0 || hh.n.incAt(7, iArr, 4) == 0) && !(iArr[6] == -1 && hh.g.gte(iArr, f35571a))) {
            return;
        }
        a(iArr);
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
            b(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (hh.n.sub(14, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f35573c;
            if (hh.n.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                hh.n.decAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (hh.n.shiftUpBit(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && hh.g.gte(iArr2, f35571a))) {
            a(iArr2);
        }
    }
}
