package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37020a = {-4553, -2, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37021b = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f37022c = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.e.add(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && tl.e.gte(iArr3, f37020a))) {
            tl.m.add33To(6, 4553, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && tl.m.gte(12, iArr3, f37021b))) {
            int[] iArr4 = f37022c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && tl.e.gte(iArr2, f37020a))) {
            tl.m.add33To(6, 4553, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.e.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[5] == -1) {
            int[] iArr = f37020a;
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
            tl.m.shiftDownBit(6, iArr2, tl.e.add(iArr, f37020a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.e.createExt();
        tl.e.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.e.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && tl.m.gte(12, iArr3, f37021b))) {
            int[] iArr4 = f37022c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.e.isZero(iArr)) {
            tl.e.zero(iArr2);
        } else {
            tl.e.sub(f37020a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (tl.e.mul33DWordAdd(4553, tl.e.mul33Add(4553, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && tl.e.gte(iArr2, f37020a))) {
            tl.m.add33To(6, 4553, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || tl.e.mul33WordAdd(4553, i10, iArr, 0) == 0) && !(iArr[5] == -1 && tl.e.gte(iArr, f37020a))) {
            return;
        }
        tl.m.add33To(6, 4553, iArr);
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
            tl.m.sub33From(6, 4553, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(12, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f37022c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && tl.e.gte(iArr2, f37020a))) {
            tl.m.add33To(6, 4553, iArr2);
        }
    }
}
