package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f36999a = {Integer.MAX_VALUE, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37000b = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f37001c = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.d.add(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && tl.d.gte(iArr3, f36999a))) {
            tl.m.addWordTo(5, -2147483647, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && tl.m.gte(10, iArr3, f37000b))) {
            int[] iArr4 = f37001c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && tl.d.gte(iArr2, f36999a))) {
            tl.m.addWordTo(5, -2147483647, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.d.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[4] == -1) {
            int[] iArr = f36999a;
            if (tl.d.gte(iArrFromBigInteger, iArr)) {
                tl.d.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            tl.m.shiftDownBit(5, iArr, 0, iArr2);
        } else {
            tl.m.shiftDownBit(5, iArr2, tl.d.add(iArr, f36999a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.d.createExt();
        tl.d.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.d.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && tl.m.gte(10, iArr3, f37000b))) {
            int[] iArr4 = f37001c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.d.isZero(iArr)) {
            tl.d.zero(iArr2);
        } else {
            tl.d.sub(f36999a, iArr, iArr2);
        }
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
        if ((i10 == 0 || tl.d.mulWordsAdd(-2147483647, i10, iArr, 0) == 0) && !(iArr[4] == -1 && tl.d.gte(iArr, f36999a))) {
            return;
        }
        tl.m.addWordTo(5, -2147483647, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = tl.d.createExt();
        tl.d.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = tl.d.createExt();
        tl.d.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            tl.d.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.d.sub(iArr, iArr2, iArr3) != 0) {
            tl.m.subWordFrom(5, -2147483647, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f37001c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && tl.d.gte(iArr2, f36999a))) {
            tl.m.addWordTo(5, -2147483647, iArr2);
        }
    }
}
