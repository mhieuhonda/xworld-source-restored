package org.bouncycastle.math.ec.custom.djb;

import hh.h;
import hh.n;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35545a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f35546b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};

    public static int a(int[] iArr) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = f35546b;
        long j11 = j10 + (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j11;
        long jIncAt = j11 >> 32;
        if (jIncAt != 0) {
            jIncAt = n.incAt(8, iArr, 1);
        }
        long j12 = jIncAt + ((((long) iArr[8]) & 4294967295L) - 19);
        iArr[8] = (int) j12;
        long jDecAt = j12 >> 32;
        if (jDecAt != 0) {
            jDecAt = n.decAt(15, iArr, 9);
        }
        long j13 = jDecAt + (((long) iArr[15]) & 4294967295L) + (4294967295L & ((long) (iArr2[15] + 1)));
        iArr[15] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        h.add(iArr, iArr2, iArr3);
        if (h.gte(iArr3, f35545a)) {
            d(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        n.add(16, iArr, iArr2, iArr3);
        if (n.gte(16, iArr3, f35546b)) {
            c(iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        n.inc(8, iArr, iArr2);
        if (h.gte(iArr2, f35545a)) {
            d(iArr2);
        }
    }

    public static int b(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 19;
        iArr[0] = (int) j10;
        long jDecAt = j10 >> 32;
        if (jDecAt != 0) {
            jDecAt = n.decAt(7, iArr, 1);
        }
        long j11 = jDecAt + (4294967295L & ((long) iArr[7])) + IjkMediaMeta.AV_CH_WIDE_LEFT;
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int c(int[] iArr) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = f35546b;
        long j11 = j10 - (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j11;
        long jDecAt = j11 >> 32;
        if (jDecAt != 0) {
            jDecAt = n.decAt(8, iArr, 1);
        }
        long j12 = jDecAt + (((long) iArr[8]) & 4294967295L) + 19;
        iArr[8] = (int) j12;
        long jIncAt = j12 >> 32;
        if (jIncAt != 0) {
            jIncAt = n.incAt(15, iArr, 9);
        }
        long j13 = jIncAt + ((((long) iArr[15]) & 4294967295L) - (4294967295L & ((long) (iArr2[15] + 1))));
        iArr[15] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int d(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j10;
        long jIncAt = j10 >> 32;
        if (jIncAt != 0) {
            jIncAt = n.incAt(7, iArr, 1);
        }
        long j11 = jIncAt + ((4294967295L & ((long) iArr[7])) - IjkMediaMeta.AV_CH_WIDE_LEFT);
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = h.fromBigInteger(bigInteger);
        while (true) {
            int[] iArr = f35545a;
            if (!h.gte(iArrFromBigInteger, iArr)) {
                return iArrFromBigInteger;
            }
            h.subFrom(iArr, iArrFromBigInteger);
        }
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            n.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            h.add(iArr, f35545a, iArr2);
            n.shiftDownBit(8, iArr2, 0);
        }
    }

    public static void inv(int[] iArr, int[] iArr2) {
        hh.c.checkedModOddInverse(f35545a, iArr, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = h.createExt();
        h.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        h.mulAddTo(iArr, iArr2, iArr3);
        if (n.gte(16, iArr3, f35546b)) {
            c(iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (isZero(iArr) == 0) {
            h.sub(f35545a, iArr, iArr2);
        } else {
            int[] iArr3 = f35545a;
            h.sub(iArr3, iArr3, iArr2);
        }
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.n.littleEndianToInt(bArr, 0, iArr, 0, 8);
            iArr[7] = iArr[7] & Integer.MAX_VALUE;
        } while (n.lessThan(8, iArr, f35545a) == 0);
    }

    public static void randomMult(SecureRandom secureRandom, int[] iArr) {
        do {
            random(secureRandom, iArr);
        } while (isZero(iArr) != 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i10 = iArr[7];
        n.shiftUpBit(8, iArr, 8, i10, iArr2, 0);
        int iMulByWordAddTo = h.mulByWordAddTo(19, iArr, iArr2) << 1;
        int i11 = iArr2[7];
        iArr2[7] = (i11 & Integer.MAX_VALUE) + n.addWordTo(7, (iMulByWordAddTo + ((i11 >>> 31) - (i10 >>> 31))) * 19, iArr2);
        if (h.gte(iArr2, f35545a)) {
            d(iArr2);
        }
    }

    public static void reduce27(int i10, int[] iArr) {
        int i11 = iArr[7];
        iArr[7] = (i11 & Integer.MAX_VALUE) + n.addWordTo(7, ((i10 << 1) | (i11 >>> 31)) * 19, iArr);
        if (h.gte(iArr, f35545a)) {
            d(iArr);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = h.createExt();
        h.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = h.createExt();
        h.square(iArr, iArrCreateExt);
        while (true) {
            reduce(iArrCreateExt, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                h.square(iArr2, iArrCreateExt);
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.sub(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (n.sub(16, iArr, iArr2, iArr3) != 0) {
            a(iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        n.shiftUpBit(8, iArr, 0, iArr2);
        if (h.gte(iArr2, f35545a)) {
            d(iArr2);
        }
    }
}
