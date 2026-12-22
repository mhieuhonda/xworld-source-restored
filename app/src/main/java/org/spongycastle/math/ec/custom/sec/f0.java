package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f36992a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f36993b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f36994c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.g.add(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && tl.g.gte(iArr3, f36992a))) {
            tl.m.add33To(8, 977, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(16, iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && tl.m.gte(16, iArr3, f36993b))) {
            int[] iArr4 = f36994c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && tl.g.gte(iArr2, f36992a))) {
            tl.m.add33To(8, 977, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.g.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[7] == -1) {
            int[] iArr = f36992a;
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
            tl.m.shiftDownBit(8, iArr2, tl.g.add(iArr, f36992a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.g.createExt();
        tl.g.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.g.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && tl.m.gte(16, iArr3, f36993b))) {
            int[] iArr4 = f36994c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.g.isZero(iArr)) {
            tl.g.zero(iArr2);
        } else {
            tl.g.sub(f36992a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (tl.g.mul33DWordAdd(977, tl.g.mul33Add(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && tl.g.gte(iArr2, f36992a))) {
            tl.m.add33To(8, 977, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || tl.g.mul33WordAdd(977, i10, iArr, 0) == 0) && !(iArr[7] == -1 && tl.g.gte(iArr, f36992a))) {
            return;
        }
        tl.m.add33To(8, 977, iArr);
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
            tl.m.sub33From(8, 977, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(16, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f36994c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(16, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && tl.g.gte(iArr2, f36992a))) {
            tl.m.add33To(8, 977, iArr2);
        }
    }
}
