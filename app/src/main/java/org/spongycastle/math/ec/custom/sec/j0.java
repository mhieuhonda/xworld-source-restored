package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37005a = {-1, -1, -1, 0, 0, 0, 1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37006b = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    public static void a(int[] iArr) {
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
        long j14 = j11 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + ((((long) iArr[6]) & 4294967295L) - 1);
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + (4294967295L & ((long) iArr[7])) + 1);
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.g.add(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && tl.g.gte(iArr3, f37005a))) {
            a(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(16, iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && tl.m.gte(16, iArr3, f37006b))) {
            tl.m.subFrom(16, f37006b, iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && tl.g.gte(iArr2, f37005a))) {
            a(iArr2);
        }
    }

    public static void b(int[] iArr) {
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
        long j14 = j11 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + (((long) iArr[6]) & 4294967295L) + 1;
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + ((4294967295L & ((long) iArr[7])) - 1));
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.g.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[7] == -1) {
            int[] iArr = f37005a;
            if (tl.g.gte(iArrFromBigInteger, iArr)) {
                tl.g.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            tl.m.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            tl.m.shiftDownBit(8, iArr2, tl.g.add(iArr, f37005a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.g.createExt();
        tl.g.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.g.mulAddTo(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && tl.m.gte(16, iArr3, f37006b))) {
            tl.m.subFrom(16, f37006b, iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.g.isZero(iArr)) {
            tl.g.zero(iArr2);
        } else {
            tl.g.sub(f37005a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[8]) & 4294967295L;
        long j11 = ((long) iArr[9]) & 4294967295L;
        long j12 = ((long) iArr[10]) & 4294967295L;
        long j13 = ((long) iArr[11]) & 4294967295L;
        long j14 = ((long) iArr[12]) & 4294967295L;
        long j15 = ((long) iArr[13]) & 4294967295L;
        long j16 = ((long) iArr[14]) & 4294967295L;
        long j17 = ((long) iArr[15]) & 4294967295L;
        long j18 = j10 - 6;
        long j19 = j18 + j11;
        long j20 = j11 + j12;
        long j21 = (j12 + j13) - j17;
        long j22 = j13 + j14;
        long j23 = j14 + j15;
        long j24 = j15 + j16;
        long j25 = j16 + j17;
        long j26 = j24 - j19;
        long j27 = ((((long) iArr[0]) & 4294967295L) - j22) - j26;
        iArr2[0] = (int) j27;
        long j28 = (j27 >> 32) + ((((((long) iArr[1]) & 4294967295L) + j20) - j23) - j25);
        iArr2[1] = (int) j28;
        long j29 = (j28 >> 32) + (((((long) iArr[2]) & 4294967295L) + j21) - j24);
        iArr2[2] = (int) j29;
        long j30 = (j29 >> 32) + ((((((long) iArr[3]) & 4294967295L) + (j22 << 1)) + j26) - j25);
        iArr2[3] = (int) j30;
        long j31 = (j30 >> 32) + ((((((long) iArr[4]) & 4294967295L) + (j23 << 1)) + j16) - j20);
        iArr2[4] = (int) j31;
        long j32 = (j31 >> 32) + (((((long) iArr[5]) & 4294967295L) + (j24 << 1)) - j21);
        iArr2[5] = (int) j32;
        long j33 = (j32 >> 32) + (((long) iArr[6]) & 4294967295L) + (j25 << 1) + j26;
        iArr2[6] = (int) j33;
        long j34 = (j33 >> 32) + (((((((long) iArr[7]) & 4294967295L) + (j17 << 1)) + j18) - j21) - j23);
        iArr2[7] = (int) j34;
        reduce32((int) ((j34 >> 32) + 6), iArr2);
    }

    public static void reduce32(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + ((((long) iArr[3]) & 4294967295L) - j11);
            iArr[3] = (int) j16;
            long j17 = j16 >> 32;
            if (j17 != 0) {
                long j18 = j17 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j18;
                long j19 = (j18 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j19;
                j17 = j19 >> 32;
            }
            long j20 = j17 + ((((long) iArr[6]) & 4294967295L) - j11);
            iArr[6] = (int) j20;
            long j21 = (j20 >> 32) + (4294967295L & ((long) iArr[7])) + j11;
            iArr[7] = (int) j21;
            j10 = j21 >> 32;
        } else {
            j10 = 0;
        }
        if (j10 != 0 || (iArr[7] == -1 && tl.g.gte(iArr, f37005a))) {
            a(iArr);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = tl.g.createExt();
        tl.g.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = tl.g.createExt();
        tl.g.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            tl.g.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.g.sub(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(16, iArr, iArr2, iArr3) != 0) {
            tl.m.addTo(16, f37006b, iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && tl.g.gte(iArr2, f37005a))) {
            a(iArr2);
        }
    }
}
