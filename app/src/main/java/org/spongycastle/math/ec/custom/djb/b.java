package org.spongycastle.math.ec.custom.djb;

import java.math.BigInteger;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import tl.g;
import tl.m;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f36968a = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f36969b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};

    public static int a(int[] iArr) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = f36969b;
        long j11 = j10 + (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j11;
        long jIncAt = j11 >> 32;
        if (jIncAt != 0) {
            jIncAt = m.incAt(8, iArr, 1);
        }
        long j12 = jIncAt + ((((long) iArr[8]) & 4294967295L) - 19);
        iArr[8] = (int) j12;
        long jDecAt = j12 >> 32;
        if (jDecAt != 0) {
            jDecAt = m.decAt(15, iArr, 9);
        }
        long j13 = jDecAt + (((long) iArr[15]) & 4294967295L) + (4294967295L & ((long) (iArr2[15] + 1)));
        iArr[15] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        g.add(iArr, iArr2, iArr3);
        if (g.gte(iArr3, f36968a)) {
            d(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        m.add(16, iArr, iArr2, iArr3);
        if (m.gte(16, iArr3, f36969b)) {
            c(iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        m.inc(8, iArr, iArr2);
        if (g.gte(iArr2, f36968a)) {
            d(iArr2);
        }
    }

    public static int b(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 19;
        iArr[0] = (int) j10;
        long jDecAt = j10 >> 32;
        if (jDecAt != 0) {
            jDecAt = m.decAt(7, iArr, 1);
        }
        long j11 = jDecAt + (4294967295L & ((long) iArr[7])) + IjkMediaMeta.AV_CH_WIDE_LEFT;
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int c(int[] iArr) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = f36969b;
        long j11 = j10 - (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j11;
        long jDecAt = j11 >> 32;
        if (jDecAt != 0) {
            jDecAt = m.decAt(8, iArr, 1);
        }
        long j12 = jDecAt + (((long) iArr[8]) & 4294967295L) + 19;
        iArr[8] = (int) j12;
        long jIncAt = j12 >> 32;
        if (jIncAt != 0) {
            jIncAt = m.incAt(15, iArr, 9);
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
            jIncAt = m.incAt(7, iArr, 1);
        }
        long j11 = jIncAt + ((4294967295L & ((long) iArr[7])) - IjkMediaMeta.AV_CH_WIDE_LEFT);
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = g.fromBigInteger(bigInteger);
        while (true) {
            int[] iArr = f36968a;
            if (!g.gte(iArrFromBigInteger, iArr)) {
                return iArrFromBigInteger;
            }
            g.subFrom(iArr, iArrFromBigInteger);
        }
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            m.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            g.add(iArr, f36968a, iArr2);
            m.shiftDownBit(8, iArr2, 0);
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = g.createExt();
        g.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        g.mulAddTo(iArr, iArr2, iArr3);
        if (m.gte(16, iArr3, f36969b)) {
            c(iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (g.isZero(iArr)) {
            g.zero(iArr2);
        } else {
            g.sub(f36968a, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i10 = iArr[7];
        m.shiftUpBit(8, iArr, 8, i10, iArr2, 0);
        int iMulByWordAddTo = g.mulByWordAddTo(19, iArr, iArr2) << 1;
        int i11 = iArr2[7];
        iArr2[7] = (i11 & Integer.MAX_VALUE) + m.addWordTo(7, (iMulByWordAddTo + ((i11 >>> 31) - (i10 >>> 31))) * 19, iArr2);
        if (g.gte(iArr2, f36968a)) {
            d(iArr2);
        }
    }

    public static void reduce27(int i10, int[] iArr) {
        int i11 = iArr[7];
        iArr[7] = (i11 & Integer.MAX_VALUE) + m.addWordTo(7, ((i10 << 1) | (i11 >>> 31)) * 19, iArr);
        if (g.gte(iArr, f36968a)) {
            d(iArr);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = g.createExt();
        g.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i10, int[] iArr2) {
        int[] iArrCreateExt = g.createExt();
        g.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            }
            g.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.sub(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (m.sub(16, iArr, iArr2, iArr3) != 0) {
            a(iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        m.shiftUpBit(8, iArr, 0, iArr2);
        if (g.gte(iArr2, f36968a)) {
            d(iArr2);
        }
    }
}
