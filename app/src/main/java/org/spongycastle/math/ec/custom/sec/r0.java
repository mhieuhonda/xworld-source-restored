package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes7.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37027a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, UnixStat.DEFAULT_LINK_PERM};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int iAdd = tl.m.add(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iAdd > 511 || (iAdd == 511 && tl.m.eq(16, iArr3, f37027a))) {
            iAdd = (iAdd + tl.m.inc(16, iArr3)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr3[16] = iAdd;
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        int iInc = tl.m.inc(16, iArr, iArr2) + iArr[16];
        if (iInc > 511 || (iInc == 511 && tl.m.eq(16, iArr2, f37027a))) {
            iInc = (iInc + tl.m.inc(16, iArr2)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr2[16] = iInc;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = tl.m.fromBigInteger(521, bigInteger);
        if (tl.m.eq(17, iArrFromBigInteger, f37027a)) {
            tl.m.zero(17, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (tl.m.shiftDownBit(16, iArr, i10, iArr2) >>> 23) | (i10 >>> 1);
    }

    public static void implMultiply(int[] iArr, int[] iArr2, int[] iArr3) {
        tl.k.mul(iArr, iArr2, iArr3);
        int i10 = iArr[16];
        int i11 = iArr2[16];
        iArr3[32] = tl.m.mul31BothAdd(16, i10, iArr2, i11, iArr, iArr3, 16) + (i10 * i11);
    }

    public static void implSquare(int[] iArr, int[] iArr2) {
        tl.k.square(iArr, iArr2);
        int i10 = iArr[16];
        iArr2[32] = tl.m.mulWordAddTo(16, i10 << 1, iArr, 0, iArr2, 16) + (i10 * i10);
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = tl.m.create(33);
        implMultiply(iArr, iArr2, iArrCreate);
        reduce(iArrCreate, iArr3);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (tl.m.isZero(17, iArr)) {
            tl.m.zero(17, iArr2);
        } else {
            tl.m.sub(17, f37027a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i10 = iArr[32];
        int iShiftDownBits = (tl.m.shiftDownBits(16, iArr, 16, 9, i10, iArr2, 0) >>> 23) + (i10 >>> 9) + tl.m.addTo(16, iArr, iArr2);
        if (iShiftDownBits > 511 || (iShiftDownBits == 511 && tl.m.eq(16, iArr2, f37027a))) {
            iShiftDownBits = (iShiftDownBits + tl.m.inc(16, iArr2)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr2[16] = iShiftDownBits;
    }

    public static void reduce23(int[] iArr) {
        int i10 = iArr[16];
        int iAddWordTo = tl.m.addWordTo(16, i10 >>> 9, iArr) + (i10 & UnixStat.DEFAULT_LINK_PERM);
        if (iAddWordTo > 511 || (iAddWordTo == 511 && tl.m.eq(16, iArr, f37027a))) {
            iAddWordTo = (iAddWordTo + tl.m.inc(16, iArr)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr[16] = iAddWordTo;
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreate = tl.m.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreate = tl.m.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            implSquare(iArr2, iArrCreate);
            reduce(iArrCreate, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        int iSub = (tl.m.sub(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iSub < 0) {
            iSub = (iSub + tl.m.dec(16, iArr3)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr3[16] = iSub;
    }

    public static void twice(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (tl.m.shiftUpBit(16, iArr, i10 << 23, iArr2) | (i10 << 1)) & UnixStat.DEFAULT_LINK_PERM;
    }
}
