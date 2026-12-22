package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37040a = {-6803, -2, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f37041b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f37042c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.f.add(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && tl.f.gte(iArr3, f37040a))) {
            tl.m.add33To(7, 6803, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.add(14, iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && tl.m.gte(14, iArr3, f37041b))) {
            int[] iArr4 = f37042c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (tl.m.inc(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && tl.f.gte(iArr2, f37040a))) {
            tl.m.add33To(7, 6803, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.f.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[6] == -1 && tl.f.gte(iArrFromBigInteger, f37040a)) {
            tl.m.add33To(7, 6803, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            tl.m.shiftDownBit(7, iArr, 0, iArr2);
        } else {
            tl.m.shiftDownBit(7, iArr2, tl.f.add(iArr, f37040a, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = tl.f.createExt();
        tl.f.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.f.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && tl.m.gte(14, iArr3, f37041b))) {
            int[] iArr4 = f37042c;
            if (tl.m.addTo(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.incAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.f.isZero(iArr)) {
            tl.f.zero(iArr2);
        } else {
            tl.f.sub(f37040a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        if (tl.f.mul33DWordAdd(6803, tl.f.mul33Add(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && tl.f.gte(iArr2, f37040a))) {
            tl.m.add33To(7, 6803, iArr2);
        }
    }

    public static void reduce32(int i10, int[] iArr) {
        if ((i10 == 0 || tl.f.mul33WordAdd(6803, i10, iArr, 0) == 0) && !(iArr[6] == -1 && tl.f.gte(iArr, f37040a))) {
            return;
        }
        tl.m.add33To(7, 6803, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = tl.f.createExt();
        tl.f.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = tl.f.createExt();
        tl.f.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            tl.f.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.f.sub(iArr, iArr2, iArr3) != 0) {
            tl.m.sub33From(7, 6803, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (tl.m.sub(14, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f37042c;
            if (tl.m.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                tl.m.decAt(14, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (tl.m.shiftUpBit(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && tl.f.gte(iArr2, f37040a))) {
            tl.m.add33To(7, 6803, iArr2);
        }
    }
}
