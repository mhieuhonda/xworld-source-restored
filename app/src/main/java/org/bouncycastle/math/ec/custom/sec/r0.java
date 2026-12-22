package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes7.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35692a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, UnixStat.DEFAULT_LINK_PERM};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int iAdd = hh.n.add(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iAdd > 511 || (iAdd == 511 && hh.n.eq(16, iArr3, f35692a))) {
            iAdd = (iAdd + hh.n.inc(16, iArr3)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr3[16] = iAdd;
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        int iInc = hh.n.inc(16, iArr, iArr2) + iArr[16];
        if (iInc > 511 || (iInc == 511 && hh.n.eq(16, iArr2, f35692a))) {
            iInc = (iInc + hh.n.inc(16, iArr2)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr2[16] = iInc;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = hh.n.fromBigInteger(521, bigInteger);
        if (hh.n.eq(17, iArrFromBigInteger, f35692a)) {
            hh.n.zero(17, iArrFromBigInteger);
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (hh.n.shiftDownBit(16, iArr, i10, iArr2) >>> 23) | (i10 >>> 1);
    }

    public static void implMultiply(int[] iArr, int[] iArr2, int[] iArr3) {
        hh.l.mul(iArr, iArr2, iArr3);
        int i10 = iArr[16];
        int i11 = iArr2[16];
        iArr3[32] = hh.n.mul31BothAdd(16, i10, iArr2, i11, iArr, iArr3, 16) + (i10 * i11);
    }

    public static void implSquare(int[] iArr, int[] iArr2) {
        hh.l.square(iArr, iArr2);
        int i10 = iArr[16];
        iArr2[32] = hh.n.mulWordAddTo(16, i10 << 1, iArr, 0, iArr2, 16) + (i10 * i10);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35692a, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 17; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = hh.n.create(33);
        implMultiply(iArr, iArr2, iArrCreate);
        reduce(iArrCreate, iArr3);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            hh.n.sub(17, f35692a, iArr, iArr2);
        } else {
            int[] iArr3 = f35692a;
            hh.n.sub(17, iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[68];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 17);
            iArr[16] = iArr[16] & UnixStat.DEFAULT_LINK_PERM;
        } while (hh.n.lessThan(17, iArr, f35692a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i10 = iArr[32];
        int iShiftDownBits = (hh.n.shiftDownBits(16, iArr, 16, 9, i10, iArr2, 0) >>> 23) + (i10 >>> 9) + hh.n.addTo(16, iArr, iArr2);
        if (iShiftDownBits > 511 || (iShiftDownBits == 511 && hh.n.eq(16, iArr2, f35692a))) {
            iShiftDownBits = (iShiftDownBits + hh.n.inc(16, iArr2)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr2[16] = iShiftDownBits;
    }

    public static void reduce23(int[] iArr) {
        int i10 = iArr[16];
        int iAddWordTo = hh.n.addWordTo(16, i10 >>> 9, iArr) + (i10 & UnixStat.DEFAULT_LINK_PERM);
        if (iAddWordTo > 511 || (iAddWordTo == 511 && hh.n.eq(16, iArr, f35692a))) {
            iAddWordTo = (iAddWordTo + hh.n.inc(16, iArr)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr[16] = iAddWordTo;
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreate = hh.n.create(33);
        implSquare(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreate = hh.n.create(33);
        implSquare(iArr, iArrCreate);
        while (true) {
            reduce(iArrCreate, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                implSquare(iArr2, iArrCreate);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        int iSub = (hh.n.sub(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iSub < 0) {
            iSub = (iSub + hh.n.dec(16, iArr3)) & UnixStat.DEFAULT_LINK_PERM;
        }
        iArr3[16] = iSub;
    }

    public static void twice(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (hh.n.shiftUpBit(16, iArr, i10 << 23, iArr2) | (i10 << 1)) & UnixStat.DEFAULT_LINK_PERM;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        implMultiply(iArr, iArr2, iArr4);
        reduce(iArr4, iArr3);
    }

    public static void square(int[] iArr, int[] iArr2, int[] iArr3) {
        implSquare(iArr, iArr3);
        reduce(iArr3, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        implSquare(iArr, iArr3);
        while (true) {
            reduce(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                implSquare(iArr2, iArr3);
            }
        }
    }
}
