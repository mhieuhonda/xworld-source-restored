package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37009a = {-21389, -2, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37010b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f37011c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.d.add(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && tl.d.gte(iArr3, f37009a))) {
            tl.m.add33To(5, 21389, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && tl.m.gte(10, iArr3, f37010b))) {
            int[] iArr4 = f37011c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && tl.d.gte(iArr2, f37009a))) {
            tl.m.add33To(5, 21389, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.d.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[4] == -1) {
            int[] iArr = f37009a;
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
            tl.m.shiftDownBit(5, iArr2, tl.d.add(iArr, f37009a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.d.createExt();
        tl.d.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.d.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && tl.m.gte(10, iArr3, f37010b))) {
            int[] iArr4 = f37011c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.d.isZero(iArr)) {
            tl.d.zero(iArr2);
        } else {
            tl.d.sub(f37009a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (tl.d.mul33DWordAdd(21389, tl.d.mul33Add(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && tl.d.gte(iArr2, f37009a))) {
            tl.m.add33To(5, 21389, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || tl.d.mul33WordAdd(21389, i10, iArr, 0) == 0) && !(iArr[4] == -1 && tl.d.gte(iArr, f37009a))) {
            return;
        }
        tl.m.add33To(5, 21389, iArr);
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
            tl.m.sub33From(5, 21389, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f37011c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && tl.d.gte(iArr2, f37009a))) {
            tl.m.add33To(5, 21389, iArr2);
        }
    }
}
