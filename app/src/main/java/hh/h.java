package hh;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {
    public static int add(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & 4294967295L) + (((long) iArr2[i11]) & 4294967295L);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & 4294967295L) + (((long) iArr2[i11 + 1]) & 4294967295L);
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & 4294967295L) + (((long) iArr2[i11 + 2]) & 4294967295L);
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & 4294967295L) + (((long) iArr2[i11 + 3]) & 4294967295L);
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & 4294967295L) + (((long) iArr2[i11 + 4]) & 4294967295L);
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & 4294967295L) + (((long) iArr2[i11 + 5]) & 4294967295L);
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & 4294967295L) + (((long) iArr2[i11 + 6]) & 4294967295L);
        iArr3[i12 + 6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & 4294967295L) + (((long) iArr2[i11 + 7]) & 4294967295L);
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & 4294967295L) + (((long) iArr2[i11]) & 4294967295L) + (((long) iArr3[i12]) & 4294967295L);
        iArr3[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & 4294967295L) + (((long) iArr2[i11 + 1]) & 4294967295L) + (((long) iArr3[i13]) & 4294967295L);
        iArr3[i13] = (int) j11;
        int i14 = i12 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & 4294967295L) + (((long) iArr2[i11 + 2]) & 4294967295L) + (((long) iArr3[i14]) & 4294967295L);
        iArr3[i14] = (int) j12;
        int i15 = i12 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & 4294967295L) + (((long) iArr2[i11 + 3]) & 4294967295L) + (((long) iArr3[i15]) & 4294967295L);
        iArr3[i15] = (int) j13;
        int i16 = i12 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & 4294967295L) + (((long) iArr2[i11 + 4]) & 4294967295L) + (((long) iArr3[i16]) & 4294967295L);
        iArr3[i16] = (int) j14;
        int i17 = i12 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & 4294967295L) + (((long) iArr2[i11 + 5]) & 4294967295L) + (((long) iArr3[i17]) & 4294967295L);
        iArr3[i17] = (int) j15;
        int i18 = i12 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & 4294967295L) + (((long) iArr2[i11 + 6]) & 4294967295L) + (((long) iArr3[i18]) & 4294967295L);
        iArr3[i18] = (int) j16;
        int i19 = i12 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & 4294967295L) + (((long) iArr2[i11 + 7]) & 4294967295L) + (((long) iArr3[i19]) & 4294967295L);
        iArr3[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & 4294967295L) + (((long) iArr[i10]) & 4294967295L) + (((long) iArr2[i11]) & 4294967295L);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i10 + 1]) & 4294967295L) + (((long) iArr2[i13]) & 4294967295L);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10 + 2]) & 4294967295L) + (((long) iArr2[i14]) & 4294967295L);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i10 + 3]) & 4294967295L) + (((long) iArr2[i15]) & 4294967295L);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i10 + 4]) & 4294967295L) + (((long) iArr2[i16]) & 4294967295L);
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i10 + 5]) & 4294967295L) + (((long) iArr2[i17]) & 4294967295L);
        iArr2[i17] = (int) j15;
        int i18 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & 4294967295L) + (((long) iArr2[i18]) & 4294967295L);
        iArr2[i18] = (int) j16;
        int i19 = i11 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i10 + 7]) & 4294967295L) + (4294967295L & ((long) iArr2[i19]));
        iArr2[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & 4294967295L) + (((long) iArr2[i11]) & 4294967295L);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (j10 >>> 32) + (((long) iArr[i13]) & 4294967295L) + (((long) iArr2[i14]) & 4294967295L);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & 4294967295L) + (((long) iArr2[i17]) & 4294967295L);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & 4294967295L) + (((long) iArr2[i20]) & 4294967295L);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (j13 >>> 32) + (((long) iArr[i22]) & 4294967295L) + (((long) iArr2[i23]) & 4294967295L);
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i10 + 5;
        int i26 = i11 + 5;
        long j15 = (j14 >>> 32) + (((long) iArr[i25]) & 4294967295L) + (((long) iArr2[i26]) & 4294967295L);
        int i27 = (int) j15;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i10 + 6;
        int i29 = i11 + 6;
        long j16 = (j15 >>> 32) + (((long) iArr[i28]) & 4294967295L) + (((long) iArr2[i29]) & 4294967295L);
        int i30 = (int) j16;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        int i31 = i10 + 7;
        int i32 = i11 + 7;
        long j17 = (j16 >>> 32) + (((long) iArr[i31]) & 4294967295L) + (4294967295L & ((long) iArr2[i32]));
        int i33 = (int) j17;
        iArr[i31] = i33;
        iArr2[i32] = i33;
        return (int) (j17 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
        iArr2[i11 + 6] = iArr[i10 + 6];
        iArr2[i11 + 7] = iArr[i10 + 7];
    }

    public static void copy64(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
        jArr2[i11 + 2] = jArr[i10 + 2];
        jArr2[i11 + 3] = jArr[i10 + 3];
    }

    public static int[] create() {
        return new int[8];
    }

    public static long[] create64() {
        return new long[4];
    }

    public static int[] createExt() {
        return new int[16];
    }

    public static long[] createExt64() {
        return new long[8];
    }

    public static boolean diff(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        boolean zGte = gte(iArr, i10, iArr2, i11);
        if (zGte) {
            sub(iArr, i10, iArr2, i11, iArr3, i12);
            return zGte;
        }
        sub(iArr2, i11, iArr, i10, iArr3, i12);
        return zGte;
    }

    public static boolean eq(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 8; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        long[] jArrCreate64 = create64();
        for (int i10 = 0; i10 < 4; i10++) {
            jArrCreate64[i10] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArrCreate64;
    }

    public static int getBit(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            if ((i10 & 255) != i10) {
                return 0;
            }
            i11 = iArr[i10 >>> 5] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 7; i12 >= 0; i12--) {
            int i13 = iArr[i10 + i12] ^ Integer.MIN_VALUE;
            int i14 = Integer.MIN_VALUE ^ iArr2[i11 + i12];
            if (i13 < i14) {
                return false;
            }
            if (i13 > i14) {
                return true;
            }
        }
        return true;
    }

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & 4294967295L;
        long j11 = ((long) iArr2[i11 + 1]) & 4294967295L;
        long j12 = ((long) iArr2[i11 + 2]) & 4294967295L;
        long j13 = ((long) iArr2[i11 + 3]) & 4294967295L;
        long j14 = ((long) iArr2[i11 + 4]) & 4294967295L;
        long j15 = ((long) iArr2[i11 + 5]) & 4294967295L;
        long j16 = ((long) iArr2[i11 + 6]) & 4294967295L;
        long j17 = ((long) iArr2[i11 + 7]) & 4294967295L;
        long j18 = ((long) iArr[i10]) & 4294967295L;
        long j19 = j18 * j10;
        iArr3[i12] = (int) j19;
        long j20 = (j19 >>> 32) + (j18 * j11);
        iArr3[i12 + 1] = (int) j20;
        long j21 = (j20 >>> 32) + (j18 * j12);
        iArr3[i12 + 2] = (int) j21;
        long j22 = (j21 >>> 32) + (j18 * j13);
        iArr3[i12 + 3] = (int) j22;
        long j23 = (j22 >>> 32) + (j18 * j14);
        iArr3[i12 + 4] = (int) j23;
        long j24 = (j23 >>> 32) + (j18 * j15);
        iArr3[i12 + 5] = (int) j24;
        long j25 = (j24 >>> 32) + (j18 * j16);
        iArr3[i12 + 6] = (int) j25;
        long j26 = (j25 >>> 32) + (j18 * j17);
        iArr3[i12 + 7] = (int) j26;
        iArr3[i12 + 8] = (int) (j26 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 8) {
            int i15 = i14 + 1;
            int i16 = i14;
            long j27 = ((long) iArr[i10 + i13]) & 4294967295L;
            long j28 = (j27 * j10) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j28;
            int i17 = i16 + 2;
            long j29 = (j28 >>> 32) + (j27 * j11) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j29;
            int i18 = i16 + 3;
            long j30 = (j29 >>> 32) + (j27 * j12) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j30;
            int i19 = i16 + 4;
            long j31 = (j30 >>> 32) + (j27 * j13) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j31;
            int i20 = i16 + 5;
            long j32 = (j31 >>> 32) + (j27 * j14) + (((long) iArr3[i20]) & 4294967295L);
            iArr3[i20] = (int) j32;
            int i21 = i16 + 6;
            long j33 = (j32 >>> 32) + (j27 * j15) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j33;
            int i22 = i16 + 7;
            long j34 = (j33 >>> 32) + (j27 * j16) + (((long) iArr3[i22]) & 4294967295L);
            iArr3[i22] = (int) j34;
            int i23 = i16 + 8;
            long j35 = (j34 >>> 32) + (j27 * j17) + (((long) iArr3[i23]) & 4294967295L);
            iArr3[i23] = (int) j35;
            iArr3[i16 + 9] = (int) (j35 >>> 32);
            i13++;
            i14 = i15;
        }
    }

    public static void mul128(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        long j11 = ((long) iArr[1]) & 4294967295L;
        long j12 = ((long) iArr[2]) & 4294967295L;
        long j13 = ((long) iArr[3]) & 4294967295L;
        long j14 = ((long) iArr[4]) & 4294967295L;
        long j15 = ((long) iArr[5]) & 4294967295L;
        long j16 = ((long) iArr[6]) & 4294967295L;
        long j17 = ((long) iArr[7]) & 4294967295L;
        long j18 = ((long) iArr2[0]) & 4294967295L;
        long j19 = j18 * j10;
        iArr3[0] = (int) j19;
        long j20 = (j19 >>> 32) + (j18 * j11);
        iArr3[1] = (int) j20;
        long j21 = (j20 >>> 32) + (j18 * j12);
        iArr3[2] = (int) j21;
        long j22 = (j21 >>> 32) + (j18 * j13);
        iArr3[3] = (int) j22;
        long j23 = (j22 >>> 32) + (j18 * j14);
        iArr3[4] = (int) j23;
        long j24 = (j23 >>> 32) + (j18 * j15);
        iArr3[5] = (int) j24;
        long j25 = (j24 >>> 32) + (j18 * j16);
        iArr3[6] = (int) j25;
        long j26 = (j25 >>> 32) + (j18 * j17);
        iArr3[7] = (int) j26;
        iArr3[8] = (int) (j26 >>> 32);
        int i10 = 1;
        for (int i11 = 4; i10 < i11; i11 = 4) {
            long j27 = ((long) iArr2[i10]) & 4294967295L;
            long j28 = (j27 * j10) + (((long) iArr3[i10]) & 4294967295L);
            iArr3[i10] = (int) j28;
            int i12 = i10 + 1;
            long j29 = j14;
            long j30 = (j28 >>> 32) + (j27 * j11) + (((long) iArr3[i12]) & 4294967295L);
            iArr3[i12] = (int) j30;
            int i13 = i10 + 2;
            long j31 = (j30 >>> 32) + (j27 * j12) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j31;
            int i14 = i10 + 3;
            long j32 = (j31 >>> 32) + (j27 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j32;
            int i15 = i10 + 4;
            long j33 = (j32 >>> 32) + (j27 * j29) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j33;
            int i16 = i10 + 5;
            long j34 = (j33 >>> 32) + (j27 * j15) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j34;
            int i17 = i10 + 6;
            long j35 = (j34 >>> 32) + (j27 * j16) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j35;
            int i18 = i10 + 7;
            long j36 = (j35 >>> 32) + (j27 * j17) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j36;
            iArr3[i10 + 8] = (int) (j36 >>> 32);
            i10 = i12;
            j14 = j29;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((long) iArr[i11]) & 4294967295L;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & 4294967295L);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & 4294967295L;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & 4294967295L);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & 4294967295L;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & 4294967295L);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & 4294967295L;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (((long) iArr2[i12 + 3]) & 4294967295L);
        iArr3[i13 + 3] = (int) j19;
        long j20 = ((long) iArr[i11 + 4]) & 4294967295L;
        long j21 = (j19 >>> 32) + (j10 * j20) + j18 + (((long) iArr2[i12 + 4]) & 4294967295L);
        iArr3[i13 + 4] = (int) j21;
        long j22 = ((long) iArr[i11 + 5]) & 4294967295L;
        long j23 = (j21 >>> 32) + (j10 * j22) + j20 + (((long) iArr2[i12 + 5]) & 4294967295L);
        iArr3[i13 + 5] = (int) j23;
        long j24 = ((long) iArr[i11 + 6]) & 4294967295L;
        long j25 = (j23 >>> 32) + (j10 * j24) + j22 + (((long) iArr2[i12 + 6]) & 4294967295L);
        iArr3[i13 + 6] = (int) j25;
        long j26 = ((long) iArr[i11 + 7]) & 4294967295L;
        long j27 = (j25 >>> 32) + (j10 * j26) + j24 + (4294967295L & ((long) iArr2[i12 + 7]));
        iArr3[i13 + 7] = (int) j27;
        return (j27 >>> 32) + j26;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & 4294967295L;
        long j12 = j10 & 4294967295L;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & 4294967295L);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & 4294967295L);
        iArr[i13] = (int) j17;
        long j18 = j17 >>> 32;
        int i14 = i11 + 3;
        long j19 = j18 + (4294967295L & ((long) iArr[i14]));
        iArr[i14] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return n.incAt(8, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((long) i11) & 4294967295L;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & 4294967295L);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (4294967295L & ((long) iArr[i14]));
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return n.incAt(8, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & 4294967295L;
        long j11 = ((long) iArr2[i11 + 1]) & 4294967295L;
        long j12 = ((long) iArr2[i11 + 2]) & 4294967295L;
        long j13 = ((long) iArr2[i11 + 3]) & 4294967295L;
        long j14 = ((long) iArr2[i11 + 4]) & 4294967295L;
        long j15 = ((long) iArr2[i11 + 5]) & 4294967295L;
        long j16 = ((long) iArr2[i11 + 6]) & 4294967295L;
        long j17 = ((long) iArr2[i11 + 7]) & 4294967295L;
        int i13 = i12;
        int i14 = 0;
        long j18 = 0;
        while (i14 < 8) {
            long j19 = j11;
            long j20 = ((long) iArr[i10 + i14]) & 4294967295L;
            long j21 = (j20 * j10) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j21;
            int i15 = i13 + 1;
            long j22 = (j21 >>> 32) + (j20 * j19) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j22;
            int i16 = i13 + 2;
            int i17 = i14;
            long j23 = (j22 >>> 32) + (j20 * j12) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j23;
            int i18 = i13 + 3;
            long j24 = (j23 >>> 32) + (j20 * j13) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j24;
            int i19 = i13 + 4;
            long j25 = (j24 >>> 32) + (j20 * j14) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j25;
            int i20 = i13 + 5;
            long j26 = (j25 >>> 32) + (j20 * j15) + (((long) iArr3[i20]) & 4294967295L);
            iArr3[i20] = (int) j26;
            int i21 = i13 + 6;
            long j27 = (j26 >>> 32) + (j20 * j16) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j27;
            int i22 = i13 + 7;
            long j28 = (j27 >>> 32) + (j20 * j17) + (((long) iArr3[i22]) & 4294967295L);
            iArr3[i22] = (int) j28;
            int i23 = i13 + 8;
            long j29 = j18 + (j28 >>> 32) + (((long) iArr3[i23]) & 4294967295L);
            iArr3[i23] = (int) j29;
            j18 = j29 >>> 32;
            i14 = i17 + 1;
            j11 = j19;
            i13 = i15;
        }
        return (int) j18;
    }

    public static int mulByWord(int i10, int[] iArr) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = (((long) iArr[0]) & 4294967295L) * j10;
        iArr[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr[1]) & 4294967295L) * j10);
        iArr[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr[2]) & 4294967295L) * j10);
        iArr[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr[3]) & 4294967295L) * j10);
        iArr[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr[4]) & 4294967295L) * j10);
        iArr[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr[5]) & 4294967295L) * j10);
        iArr[5] = (int) j16;
        long j17 = (j16 >>> 32) + ((((long) iArr[6]) & 4294967295L) * j10);
        iArr[6] = (int) j17;
        long j18 = (j17 >>> 32) + (j10 * (4294967295L & ((long) iArr[7])));
        iArr[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulByWordAddTo(int i10, int[] iArr, int[] iArr2) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((((long) iArr2[0]) & 4294967295L) * j10) + (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr2[1]) & 4294967295L) * j10) + (((long) iArr[1]) & 4294967295L);
        iArr2[1] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[2]) & 4294967295L) * j10) + (((long) iArr[2]) & 4294967295L);
        iArr2[2] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr2[3]) & 4294967295L) * j10) + (((long) iArr[3]) & 4294967295L);
        iArr2[3] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr2[4]) & 4294967295L) * j10) + (((long) iArr[4]) & 4294967295L);
        iArr2[4] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr2[5]) & 4294967295L) * j10) + (((long) iArr[5]) & 4294967295L);
        iArr2[5] = (int) j16;
        long j17 = (j16 >>> 32) + ((((long) iArr2[6]) & 4294967295L) * j10) + (((long) iArr[6]) & 4294967295L);
        iArr2[6] = (int) j17;
        long j18 = (j17 >>> 32) + (j10 * (((long) iArr2[7]) & 4294967295L)) + (4294967295L & ((long) iArr[7]));
        iArr2[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = j11 + ((((long) iArr[i12]) & 4294967295L) * j10);
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 8);
        return (int) j11;
    }

    public static int mulWordAddTo(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((((long) iArr[i11]) & 4294967295L) * j10) + (((long) iArr2[i12]) & 4294967295L);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = (j11 >>> 32) + ((((long) iArr[i11 + 1]) & 4294967295L) * j10) + (((long) iArr2[i13]) & 4294967295L);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = (j12 >>> 32) + ((((long) iArr[i11 + 2]) & 4294967295L) * j10) + (((long) iArr2[i14]) & 4294967295L);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = (j13 >>> 32) + ((((long) iArr[i11 + 3]) & 4294967295L) * j10) + (((long) iArr2[i15]) & 4294967295L);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = (j14 >>> 32) + ((((long) iArr[i11 + 4]) & 4294967295L) * j10) + (((long) iArr2[i16]) & 4294967295L);
        iArr2[i16] = (int) j15;
        int i17 = i12 + 5;
        long j16 = (j15 >>> 32) + ((((long) iArr[i11 + 5]) & 4294967295L) * j10) + (((long) iArr2[i17]) & 4294967295L);
        iArr2[i17] = (int) j16;
        int i18 = i12 + 6;
        long j17 = (j16 >>> 32) + ((((long) iArr[i11 + 6]) & 4294967295L) * j10) + (((long) iArr2[i18]) & 4294967295L);
        iArr2[i18] = (int) j17;
        int i19 = i12 + 7;
        long j18 = (j17 >>> 32) + (j10 * (((long) iArr[i11 + 7]) & 4294967295L)) + (((long) iArr2[i19]) & 4294967295L);
        iArr2[i19] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & 4294967295L;
        long j12 = ((j10 & 4294967295L) * j11) + (((long) iArr[i11]) & 4294967295L);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = (j12 >>> 32) + j13 + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j14;
        int i13 = i11 + 2;
        long j15 = (j14 >>> 32) + (4294967295L & ((long) iArr[i13]));
        iArr[i13] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return n.incAt(8, iArr, i11, 3);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & 4294967295L;
        int i12 = 0;
        int i13 = 16;
        int i14 = 7;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & 4294967295L;
            long j12 = j11 * j11;
            iArr2[i11 + (i13 - 1)] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & 4294967295L);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & 4294967295L;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & 4294967295L;
                long j17 = j14 + (j15 * j10);
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                int i19 = i18 >>> 31;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & 4294967295L;
                int i20 = i11 + 3;
                long j20 = ((long) iArr2[i20]) & 4294967295L;
                int i21 = i11 + 4;
                long j21 = ((long) iArr2[i21]) & 4294967295L;
                long j22 = j18 + (j19 * j10);
                int i22 = (int) j22;
                iArr2[i17] = (i22 << 1) | i19;
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = ((long) iArr[i10 + 3]) & 4294967295L;
                int i23 = i11 + 5;
                long j26 = (((long) iArr2[i23]) & 4294967295L) + (j24 >>> 32);
                int i24 = i11 + 6;
                long j27 = (((long) iArr2[i24]) & 4294967295L) + (j26 >>> 32);
                long j28 = j26 & 4294967295L;
                long j29 = (j23 & 4294967295L) + (j25 * j10);
                int i25 = (int) j29;
                iArr2[i20] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j30 = (j24 & 4294967295L) + (j29 >>> 32) + (j25 * j15);
                long j31 = j28 + (j30 >>> 32) + (j25 * j19);
                long j32 = j27 + (j31 >>> 32);
                long j33 = ((long) iArr[i10 + 4]) & 4294967295L;
                int i27 = i11 + 7;
                long j34 = (((long) iArr2[i27]) & 4294967295L) + (j32 >>> 32);
                int i28 = i11 + 8;
                long j35 = (((long) iArr2[i28]) & 4294967295L) + (j34 >>> 32);
                long j36 = j34 & 4294967295L;
                long j37 = (j30 & 4294967295L) + (j33 * j10);
                int i29 = (int) j37;
                iArr2[i21] = (i29 << 1) | i26;
                int i30 = i29 >>> 31;
                long j38 = (j31 & 4294967295L) + (j37 >>> 32) + (j33 * j15);
                long j39 = (j32 & 4294967295L) + (j38 >>> 32) + (j33 * j19);
                long j40 = j38 & 4294967295L;
                long j41 = j36 + (j39 >>> 32) + (j33 * j25);
                long j42 = j35 + (j41 >>> 32);
                long j43 = ((long) iArr[i10 + 5]) & 4294967295L;
                int i31 = i11 + 9;
                long j44 = (((long) iArr2[i31]) & 4294967295L) + (j42 >>> 32);
                int i32 = i11 + 10;
                long j45 = (((long) iArr2[i32]) & 4294967295L) + (j44 >>> 32);
                long j46 = j44 & 4294967295L;
                long j47 = j40 + (j43 * j10);
                int i33 = (int) j47;
                iArr2[i23] = (i33 << 1) | i30;
                int i34 = i33 >>> 31;
                long j48 = (j39 & 4294967295L) + (j47 >>> 32) + (j43 * j15);
                long j49 = (j41 & 4294967295L) + (j48 >>> 32) + (j43 * j19);
                long j50 = j48 & 4294967295L;
                long j51 = (j42 & 4294967295L) + (j49 >>> 32) + (j43 * j25);
                long j52 = j49 & 4294967295L;
                long j53 = j46 + (j51 >>> 32) + (j43 * j33);
                long j54 = j45 + (j53 >>> 32);
                long j55 = ((long) iArr[i10 + 6]) & 4294967295L;
                int i35 = i11 + 11;
                long j56 = (((long) iArr2[i35]) & 4294967295L) + (j54 >>> 32);
                int i36 = i11 + 12;
                long j57 = (((long) iArr2[i36]) & 4294967295L) + (j56 >>> 32);
                long j58 = j56 & 4294967295L;
                long j59 = j50 + (j55 * j10);
                int i37 = (int) j59;
                iArr2[i24] = (i37 << 1) | i34;
                int i38 = i37 >>> 31;
                long j60 = j52 + (j59 >>> 32) + (j55 * j15);
                long j61 = (j51 & 4294967295L) + (j60 >>> 32) + (j55 * j19);
                long j62 = j60 & 4294967295L;
                long j63 = (j53 & 4294967295L) + (j61 >>> 32) + (j55 * j25);
                long j64 = j61 & 4294967295L;
                long j65 = (j54 & 4294967295L) + (j63 >>> 32) + (j55 * j33);
                long j66 = j63 & 4294967295L;
                long j67 = j58 + (j65 >>> 32) + (j55 * j43);
                long j68 = j57 + (j67 >>> 32);
                long j69 = ((long) iArr[i10 + 7]) & 4294967295L;
                int i39 = i11 + 13;
                long j70 = (((long) iArr2[i39]) & 4294967295L) + (j68 >>> 32);
                int i40 = i11 + 14;
                long j71 = (((long) iArr2[i40]) & 4294967295L) + (j70 >>> 32);
                long j72 = j70 & 4294967295L;
                long j73 = j62 + (j10 * j69);
                int i41 = (int) j73;
                iArr2[i27] = (i41 << 1) | i38;
                long j74 = j64 + (j73 >>> 32) + (j15 * j69);
                long j75 = j66 + (j74 >>> 32) + (j69 * j19);
                long j76 = (j65 & 4294967295L) + (j75 >>> 32) + (j69 * j25);
                long j77 = (j67 & 4294967295L) + (j76 >>> 32) + (j69 * j33);
                long j78 = (j68 & 4294967295L) + (j77 >>> 32) + (j69 * j43);
                long j79 = j72 + (j78 >>> 32) + (j69 * j55);
                long j80 = j71 + (j79 >>> 32);
                int i42 = (int) j74;
                iArr2[i28] = (i41 >>> 31) | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j75;
                iArr2[i31] = i43 | (i44 << 1);
                int i45 = (int) j76;
                iArr2[i32] = (i45 << 1) | (i44 >>> 31);
                int i46 = (int) j77;
                iArr2[i35] = (i45 >>> 31) | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = (int) j78;
                iArr2[i36] = i47 | (i48 << 1);
                int i49 = i48 >>> 31;
                int i50 = (int) j79;
                iArr2[i39] = i49 | (i50 << 1);
                int i51 = i50 >>> 31;
                int i52 = (int) j80;
                iArr2[i40] = i51 | (i52 << 1);
                int i53 = i52 >>> 31;
                int i54 = i11 + 15;
                iArr2[i54] = i53 | ((iArr2[i54] + ((int) (j80 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & 4294967295L) - (((long) iArr2[i11]) & 4294967295L);
        iArr3[i12] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i10 + 1]) & 4294967295L) - (((long) iArr2[i11 + 1]) & 4294967295L));
        iArr3[i12 + 1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i10 + 2]) & 4294967295L) - (((long) iArr2[i11 + 2]) & 4294967295L));
        iArr3[i12 + 2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i10 + 3]) & 4294967295L) - (((long) iArr2[i11 + 3]) & 4294967295L));
        iArr3[i12 + 3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i10 + 4]) & 4294967295L) - (((long) iArr2[i11 + 4]) & 4294967295L));
        iArr3[i12 + 4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[i10 + 5]) & 4294967295L) - (((long) iArr2[i11 + 5]) & 4294967295L));
        iArr3[i12 + 5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[i10 + 6]) & 4294967295L) - (((long) iArr2[i11 + 6]) & 4294967295L));
        iArr3[i12 + 6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[i10 + 7]) & 4294967295L) - (((long) iArr2[i11 + 7]) & 4294967295L));
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L)) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) - (((long) iArr2[1]) & 4294967295L));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) - (((long) iArr2[2]) & 4294967295L));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) - (((long) iArr2[3]) & 4294967295L));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + (((((long) iArr3[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) - (((long) iArr2[4]) & 4294967295L));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + (((((long) iArr3[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) - (((long) iArr2[5]) & 4294967295L));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + (((((long) iArr3[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) - (((long) iArr2[6]) & 4294967295L));
        iArr3[6] = (int) j16;
        long j17 = (j16 >> 32) + (((((long) iArr3[7]) & 4294967295L) - (((long) iArr[7]) & 4294967295L)) - (((long) iArr2[7]) & 4294967295L));
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & 4294967295L) - (((long) iArr[i10]) & 4294967295L);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & 4294967295L) - (((long) iArr[i10 + 1]) & 4294967295L));
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & 4294967295L) - (((long) iArr[i10 + 2]) & 4294967295L));
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & 4294967295L) - (((long) iArr[i10 + 3]) & 4294967295L));
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = (j13 >> 32) + ((((long) iArr2[i15]) & 4294967295L) - (((long) iArr[i10 + 4]) & 4294967295L));
        iArr2[i15] = (int) j14;
        int i16 = i11 + 5;
        long j15 = (j14 >> 32) + ((((long) iArr2[i16]) & 4294967295L) - (((long) iArr[i10 + 5]) & 4294967295L));
        iArr2[i16] = (int) j15;
        int i17 = i11 + 6;
        long j16 = (j15 >> 32) + ((((long) iArr2[i17]) & 4294967295L) - (((long) iArr[i10 + 6]) & 4294967295L));
        iArr2[i17] = (int) j16;
        int i18 = i11 + 7;
        long j17 = (j16 >> 32) + ((((long) iArr2[i18]) & 4294967295L) - (((long) iArr[i10 + 7]) & 4294967295L));
        iArr2[i18] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                org.bouncycastle.util.n.intToBigEndian(i11, bArr, (7 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 4; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                org.bouncycastle.util.n.longToBigEndian(j10, bArr, (3 - i10) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
    }

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L);
        iArr3[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L);
        iArr3[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (((long) iArr3[7]) & 4294967295L);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr2[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L);
        iArr2[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L);
        iArr2[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & 4294967295L) + (4294967295L & ((long) iArr2[7]));
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
        iArr2[7] = iArr[7];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & 4294967295L;
        long j11 = ((long) iArr2[1]) & 4294967295L;
        long j12 = ((long) iArr2[2]) & 4294967295L;
        long j13 = ((long) iArr2[3]) & 4294967295L;
        long j14 = ((long) iArr2[4]) & 4294967295L;
        long j15 = ((long) iArr2[5]) & 4294967295L;
        long j16 = ((long) iArr2[6]) & 4294967295L;
        long j17 = ((long) iArr2[7]) & 4294967295L;
        long j18 = ((long) iArr[0]) & 4294967295L;
        long j19 = j18 * j10;
        iArr3[0] = (int) j19;
        long j20 = (j19 >>> 32) + (j18 * j11);
        iArr3[1] = (int) j20;
        long j21 = (j20 >>> 32) + (j18 * j12);
        iArr3[2] = (int) j21;
        long j22 = (j21 >>> 32) + (j18 * j13);
        iArr3[3] = (int) j22;
        long j23 = (j22 >>> 32) + (j18 * j14);
        iArr3[4] = (int) j23;
        long j24 = (j23 >>> 32) + (j18 * j15);
        iArr3[5] = (int) j24;
        long j25 = (j24 >>> 32) + (j18 * j16);
        iArr3[6] = (int) j25;
        long j26 = (j25 >>> 32) + (j18 * j17);
        iArr3[7] = (int) j26;
        iArr3[8] = (int) (j26 >>> 32);
        int i10 = 1;
        for (int i11 = 8; i10 < i11; i11 = 8) {
            long j27 = ((long) iArr[i10]) & 4294967295L;
            long j28 = (j27 * j10) + (((long) iArr3[i10]) & 4294967295L);
            iArr3[i10] = (int) j28;
            int i12 = i10 + 1;
            long j29 = j14;
            long j30 = (j28 >>> 32) + (j27 * j11) + (((long) iArr3[i12]) & 4294967295L);
            iArr3[i12] = (int) j30;
            int i13 = i10 + 2;
            long j31 = (j30 >>> 32) + (j27 * j12) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j31;
            int i14 = i10 + 3;
            long j32 = (j31 >>> 32) + (j27 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j32;
            int i15 = i10 + 4;
            long j33 = (j32 >>> 32) + (j27 * j29) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j33;
            int i16 = i10 + 5;
            long j34 = (j33 >>> 32) + (j27 * j15) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j34;
            int i17 = i10 + 6;
            long j35 = (j34 >>> 32) + (j27 * j16) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j35;
            int i18 = i10 + 7;
            long j36 = (j35 >>> 32) + (j27 * j17) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j36;
            iArr3[i10 + 8] = (int) (j36 >>> 32);
            i10 = i12;
            j14 = j29;
        }
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & 4294967295L;
        long j11 = ((long) iArr2[1]) & 4294967295L;
        long j12 = ((long) iArr2[2]) & 4294967295L;
        long j13 = ((long) iArr2[3]) & 4294967295L;
        long j14 = ((long) iArr2[4]) & 4294967295L;
        long j15 = ((long) iArr2[5]) & 4294967295L;
        long j16 = ((long) iArr2[6]) & 4294967295L;
        long j17 = ((long) iArr2[7]) & 4294967295L;
        long j18 = 0;
        int i10 = 0;
        while (i10 < 8) {
            long j19 = ((long) iArr[i10]) & 4294967295L;
            int i11 = i10;
            long j20 = (j19 * j10) + (((long) iArr3[i11]) & 4294967295L);
            iArr3[i11] = (int) j20;
            int i12 = i11 + 1;
            long j21 = (j20 >>> 32) + (j19 * j11) + (((long) iArr3[i12]) & 4294967295L);
            iArr3[i12] = (int) j21;
            int i13 = i11 + 2;
            long j22 = (j21 >>> 32) + (j19 * j12) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j22;
            int i14 = i11 + 3;
            long j23 = (j22 >>> 32) + (j19 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j23;
            int i15 = i11 + 4;
            long j24 = (j23 >>> 32) + (j19 * j14) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j24;
            int i16 = i11 + 5;
            long j25 = (j24 >>> 32) + (j19 * j15) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j25;
            int i17 = i11 + 6;
            long j26 = (j25 >>> 32) + (j19 * j16) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j26;
            int i18 = i11 + 7;
            long j27 = (j26 >>> 32) + (j19 * j17) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j27;
            int i19 = i11 + 8;
            long j28 = j18 + (j27 >>> 32) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j28;
            j18 = j28 >>> 32;
            i10 = i12;
        }
        return (int) j18;
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int i10 = 16;
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & 4294967295L;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & 4294967295L);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & 4294967295L;
                long j16 = ((long) iArr2[2]) & 4294967295L;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & 4294967295L;
                long j20 = ((long) iArr2[3]) & 4294967295L;
                long j21 = ((long) iArr2[4]) & 4294967295L;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = ((long) iArr[3]) & 4294967295L;
                long j26 = (((long) iArr2[5]) & 4294967295L) + (j24 >>> 32);
                long j27 = (((long) iArr2[6]) & 4294967295L) + (j26 >>> 32);
                long j28 = (j23 & 4294967295L) + (j25 * j10);
                int i16 = (int) j28;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j29 = (j24 & 4294967295L) + (j28 >>> 32) + (j25 * j15);
                long j30 = (j26 & 4294967295L) + (j29 >>> 32) + (j25 * j19);
                long j31 = j29 & 4294967295L;
                long j32 = j27 + (j30 >>> 32);
                long j33 = j30 & 4294967295L;
                long j34 = ((long) iArr[4]) & 4294967295L;
                long j35 = (((long) iArr2[7]) & 4294967295L) + (j32 >>> 32);
                long j36 = (((long) iArr2[8]) & 4294967295L) + (j35 >>> 32);
                long j37 = j31 + (j34 * j10);
                int i18 = (int) j37;
                iArr2[4] = (i18 << 1) | i17;
                int i19 = i18 >>> 31;
                long j38 = j33 + (j37 >>> 32) + (j34 * j15);
                long j39 = (j32 & 4294967295L) + (j38 >>> 32) + (j34 * j19);
                long j40 = j38 & 4294967295L;
                long j41 = (j35 & 4294967295L) + (j39 >>> 32) + (j34 * j25);
                long j42 = j39 & 4294967295L;
                long j43 = j36 + (j41 >>> 32);
                long j44 = j41 & 4294967295L;
                long j45 = ((long) iArr[5]) & 4294967295L;
                long j46 = (((long) iArr2[9]) & 4294967295L) + (j43 >>> 32);
                long j47 = j43 & 4294967295L;
                long j48 = (((long) iArr2[10]) & 4294967295L) + (j46 >>> 32);
                long j49 = j40 + (j45 * j10);
                int i20 = (int) j49;
                iArr2[5] = (i20 << 1) | i19;
                int i21 = i20 >>> 31;
                long j50 = j42 + (j49 >>> 32) + (j45 * j15);
                long j51 = j44 + (j50 >>> 32) + (j45 * j19);
                long j52 = j50 & 4294967295L;
                long j53 = j47 + (j51 >>> 32) + (j45 * j25);
                long j54 = j51 & 4294967295L;
                long j55 = (j46 & 4294967295L) + (j53 >>> 32) + (j45 * j34);
                long j56 = j53 & 4294967295L;
                long j57 = j48 + (j55 >>> 32);
                long j58 = j55 & 4294967295L;
                long j59 = ((long) iArr[6]) & 4294967295L;
                long j60 = (((long) iArr2[11]) & 4294967295L) + (j57 >>> 32);
                long j61 = j57 & 4294967295L;
                long j62 = (((long) iArr2[12]) & 4294967295L) + (j60 >>> 32);
                long j63 = j52 + (j59 * j10);
                int i22 = (int) j63;
                iArr2[6] = (i22 << 1) | i21;
                int i23 = i22 >>> 31;
                long j64 = j54 + (j63 >>> 32) + (j59 * j15);
                long j65 = j56 + (j64 >>> 32) + (j59 * j19);
                long j66 = j64 & 4294967295L;
                long j67 = j58 + (j65 >>> 32) + (j59 * j25);
                long j68 = j65 & 4294967295L;
                long j69 = j61 + (j67 >>> 32) + (j59 * j34);
                long j70 = j67 & 4294967295L;
                long j71 = (j60 & 4294967295L) + (j69 >>> 32) + (j59 * j45);
                long j72 = j69 & 4294967295L;
                long j73 = j62 + (j71 >>> 32);
                long j74 = j71 & 4294967295L;
                long j75 = ((long) iArr[7]) & 4294967295L;
                long j76 = (((long) iArr2[13]) & 4294967295L) + (j73 >>> 32);
                long j77 = j73 & 4294967295L;
                long j78 = (((long) iArr2[14]) & 4294967295L) + (j76 >>> 32);
                long j79 = j66 + (j10 * j75);
                int i24 = (int) j79;
                iArr2[7] = (i24 << 1) | i23;
                int i25 = i24 >>> 31;
                long j80 = j68 + (j79 >>> 32) + (j75 * j15);
                long j81 = j70 + (j80 >>> 32) + (j75 * j19);
                long j82 = j72 + (j81 >>> 32) + (j75 * j25);
                long j83 = j74 + (j82 >>> 32) + (j75 * j34);
                long j84 = j77 + (j83 >>> 32) + (j45 * j75);
                long j85 = (j76 & 4294967295L) + (j84 >>> 32) + (j75 * j59);
                long j86 = j78 + (j85 >>> 32);
                int i26 = (int) j80;
                iArr2[8] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j81;
                iArr2[9] = i27 | (i28 << 1);
                int i29 = (int) j82;
                iArr2[10] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j83;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j84;
                iArr2[12] = i32 | (i33 << 1);
                int i34 = i33 >>> 31;
                int i35 = (int) j85;
                iArr2[13] = i34 | (i35 << 1);
                int i36 = i35 >>> 31;
                int i37 = (int) j86;
                iArr2[14] = i36 | (i37 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j86 >>> 32))) << 1) | (i37 >>> 31);
                return;
            }
            i12 = i13;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L));
        iArr3[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L));
        iArr3[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L));
        iArr3[6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[7]) & 4294967295L) - (((long) iArr2[7]) & 4294967295L));
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) i12) & 4294967295L) + ((((long) iArr2[i11]) & 4294967295L) - (((long) iArr[i10]) & 4294967295L));
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (j10 >> 32) + ((((long) iArr2[i13]) & 4294967295L) - (((long) iArr[i10 + 1]) & 4294967295L));
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (j11 >> 32) + ((((long) iArr2[i14]) & 4294967295L) - (((long) iArr[i10 + 2]) & 4294967295L));
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (j12 >> 32) + ((((long) iArr2[i15]) & 4294967295L) - (((long) iArr[i10 + 3]) & 4294967295L));
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (j13 >> 32) + ((((long) iArr2[i16]) & 4294967295L) - (((long) iArr[i10 + 4]) & 4294967295L));
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (j14 >> 32) + ((((long) iArr2[i17]) & 4294967295L) - (((long) iArr[i10 + 5]) & 4294967295L));
        iArr2[i17] = (int) j15;
        int i18 = i11 + 6;
        long j16 = (j15 >> 32) + ((((long) iArr2[i18]) & 4294967295L) - (((long) iArr[i10 + 6]) & 4294967295L));
        iArr2[i18] = (int) j16;
        int i19 = i11 + 7;
        long j17 = (j16 >> 32) + ((((long) iArr2[i19]) & 4294967295L) - (((long) iArr[i10 + 7]) & 4294967295L));
        iArr2[i19] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2, int i10) {
        long j10 = (((long) i10) & 4294967295L) + (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr2[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr2[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr2[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr2[4] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L);
        iArr2[5] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L);
        iArr2[6] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[7]) & 4294967295L) + (4294967295L & ((long) iArr2[7]));
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L));
        iArr2[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L));
        iArr2[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L));
        iArr2[6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr2[7]) & 4294967295L) - (4294967295L & ((long) iArr[7])));
        iArr2[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2, int i10) {
        long j10 = (((long) i10) & 4294967295L) + ((((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L));
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L));
        iArr2[4] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L));
        iArr2[5] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L));
        iArr2[6] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr2[7]) & 4294967295L) - (4294967295L & ((long) iArr[7])));
        iArr2[7] = (int) j17;
        return (int) (j17 >> 32);
    }
}
