package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37031a = {-1, -1, -2, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37032b = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f37033c = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void a(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            j11 = j12 >> 32;
        }
        long j13 = j11 + (4294967295L & ((long) iArr[2])) + 1;
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            tl.m.incAt(6, iArr, 3);
        }
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.e.add(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && tl.e.gte(iArr3, f37031a))) {
            a(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && tl.m.gte(12, iArr3, f37032b))) {
            int[] iArr4 = f37033c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && tl.e.gte(iArr2, f37031a))) {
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
            j11 = j12 >> 32;
        }
        long j13 = j11 + ((4294967295L & ((long) iArr[2])) - 1);
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            tl.m.decAt(6, iArr, 3);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.e.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[5] == -1) {
            int[] iArr = f37031a;
            if (tl.e.gte(iArrFromBigInteger, iArr)) {
                tl.e.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            tl.m.shiftDownBit(6, iArr, 0, iArr2);
        } else {
            tl.m.shiftDownBit(6, iArr2, tl.e.add(iArr, f37031a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.e.createExt();
        tl.e.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.e.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && tl.m.gte(12, iArr3, f37032b))) {
            int[] iArr4 = f37033c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.e.isZero(iArr)) {
            tl.e.zero(iArr2);
        } else {
            tl.e.sub(f37031a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[6]) & 4294967295L;
        long j11 = ((long) iArr[7]) & 4294967295L;
        long j12 = ((long) iArr[8]) & 4294967295L;
        long j13 = ((long) iArr[9]) & 4294967295L;
        long j14 = (((long) iArr[10]) & 4294967295L) + j10;
        long j15 = (((long) iArr[11]) & 4294967295L) + j11;
        long j16 = (((long) iArr[0]) & 4294967295L) + j14;
        int i10 = (int) j16;
        long j17 = (j16 >> 32) + (((long) iArr[1]) & 4294967295L) + j15;
        int i11 = (int) j17;
        iArr2[1] = i11;
        long j18 = j14 + j12;
        long j19 = j15 + j13;
        long j20 = (j17 >> 32) + (((long) iArr[2]) & 4294967295L) + j18;
        long j21 = j20 & 4294967295L;
        long j22 = (j20 >> 32) + (((long) iArr[3]) & 4294967295L) + j19;
        iArr2[3] = (int) j22;
        long j23 = (j22 >> 32) + (((long) iArr[4]) & 4294967295L) + (j18 - j10);
        iArr2[4] = (int) j23;
        long j24 = (j23 >> 32) + (((long) iArr[5]) & 4294967295L) + (j19 - j11);
        iArr2[5] = (int) j24;
        long j25 = j24 >> 32;
        long j26 = j21 + j25;
        long j27 = j25 + (((long) i10) & 4294967295L);
        iArr2[0] = (int) j27;
        long j28 = j27 >> 32;
        if (j28 != 0) {
            long j29 = j28 + (((long) i11) & 4294967295L);
            iArr2[1] = (int) j29;
            j26 += j29 >> 32;
        }
        iArr2[2] = (int) j26;
        if (((j26 >> 32) == 0 || tl.m.incAt(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && tl.e.gte(iArr2, f37031a))) {
            return;
        }
        a(iArr2);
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
                j13 = j14 >> 32;
            }
            long j15 = j13 + (4294967295L & ((long) iArr[2])) + j11;
            iArr[2] = (int) j15;
            j10 = j15 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 == 0 || tl.m.incAt(6, iArr, 3) == 0) && !(iArr[5] == -1 && tl.e.gte(iArr, f37031a))) {
            return;
        }
        a(iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = tl.e.createExt();
        tl.e.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = tl.e.createExt();
        tl.e.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            tl.e.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.e.sub(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(12, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f37033c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && tl.e.gte(iArr2, f37031a))) {
            a(iArr2);
        }
    }
}
