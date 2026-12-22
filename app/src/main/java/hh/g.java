package hh;

import java.math.BigInteger;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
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
        return (int) (j16 >>> 32);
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
        return (int) (j16 >>> 32);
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
        long j16 = (j15 >>> 32) + (((long) iArr[i10 + 6]) & 4294967295L) + (4294967295L & ((long) iArr2[i18]));
        iArr2[i18] = (int) j16;
        return (int) (j16 >>> 32);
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
        long j16 = (j15 >>> 32) + (((long) iArr[i28]) & 4294967295L) + (4294967295L & ((long) iArr2[i29]));
        int i30 = (int) j16;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        return (int) (j16 >>> 32);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
        iArr2[i11 + 6] = iArr[i10 + 6];
    }

    public static int[] create() {
        return new int[7];
    }

    public static int[] createExt() {
        return new int[14];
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
        for (int i10 = 6; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 7; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static int getBit(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 7) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 6; i12 >= 0; i12--) {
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
        for (int i10 = 1; i10 < 7; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 7; i10++) {
            if (iArr[i10] != 0) {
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
        long j17 = ((long) iArr[i10]) & 4294967295L;
        long j18 = j17 * j10;
        iArr3[i12] = (int) j18;
        long j19 = (j18 >>> 32) + (j17 * j11);
        iArr3[i12 + 1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j12);
        iArr3[i12 + 2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j13);
        iArr3[i12 + 3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j14);
        iArr3[i12 + 4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j15);
        iArr3[i12 + 5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j16);
        iArr3[i12 + 6] = (int) j24;
        iArr3[i12 + 7] = (int) (j24 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 7) {
            int i15 = i14 + 1;
            int i16 = i14;
            long j25 = ((long) iArr[i10 + i13]) & 4294967295L;
            long j26 = (j25 * j10) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j26;
            int i17 = i16 + 2;
            long j27 = (j26 >>> 32) + (j25 * j11) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j27;
            int i18 = i16 + 3;
            long j28 = (j27 >>> 32) + (j25 * j12) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j28;
            int i19 = i16 + 4;
            long j29 = (j28 >>> 32) + (j25 * j13) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j29;
            int i20 = i16 + 5;
            long j30 = (j29 >>> 32) + (j25 * j14) + (((long) iArr3[i20]) & 4294967295L);
            iArr3[i20] = (int) j30;
            int i21 = i16 + 6;
            long j31 = (j30 >>> 32) + (j25 * j15) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j31;
            int i22 = i16 + 7;
            long j32 = (j31 >>> 32) + (j25 * j16) + (((long) iArr3[i22]) & 4294967295L);
            iArr3[i22] = (int) j32;
            iArr3[i16 + 8] = (int) (j32 >>> 32);
            i13++;
            i14 = i15;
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
        long j25 = (j23 >>> 32) + (j10 * j24) + j22 + (4294967295L & ((long) iArr2[i12 + 6]));
        iArr3[i13 + 6] = (int) j25;
        return (j25 >>> 32) + j24;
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
        return n.incAt(7, iArr, i11, 4);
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
        return n.incAt(7, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & 4294967295L;
        long j11 = ((long) iArr2[i11 + 1]) & 4294967295L;
        long j12 = ((long) iArr2[i11 + 2]) & 4294967295L;
        long j13 = ((long) iArr2[i11 + 3]) & 4294967295L;
        long j14 = ((long) iArr2[i11 + 4]) & 4294967295L;
        long j15 = ((long) iArr2[i11 + 5]) & 4294967295L;
        long j16 = ((long) iArr2[i11 + 6]) & 4294967295L;
        int i13 = 0;
        int i14 = i12;
        long j17 = 0;
        while (i13 < 7) {
            int i15 = i13;
            long j18 = ((long) iArr[i10 + i13]) & 4294967295L;
            long j19 = (j18 * j10) + (((long) iArr3[i14]) & 4294967295L);
            long j20 = j11;
            iArr3[i14] = (int) j19;
            int i16 = i14 + 1;
            long j21 = (j19 >>> 32) + (j18 * j20) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j21;
            int i17 = i14 + 2;
            long j22 = (j21 >>> 32) + (j18 * j12) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j22;
            int i18 = i14 + 3;
            long j23 = (j22 >>> 32) + (j18 * j13) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j23;
            int i19 = i14 + 4;
            long j24 = (j23 >>> 32) + (j18 * j14) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j24;
            int i20 = i14 + 5;
            long j25 = (j24 >>> 32) + (j18 * j15) + (((long) iArr3[i20]) & 4294967295L);
            iArr3[i20] = (int) j25;
            int i21 = i14 + 6;
            long j26 = (j25 >>> 32) + (j18 * j16) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j26;
            int i22 = i14 + 7;
            long j27 = j17 + (j26 >>> 32) + (((long) iArr3[i22]) & 4294967295L);
            iArr3[i22] = (int) j27;
            j17 = j27 >>> 32;
            i13 = i15 + 1;
            i14 = i16;
            j11 = j20;
        }
        return (int) j17;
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
        long j17 = (j16 >>> 32) + (j10 * (4294967295L & ((long) iArr[6])));
        iArr[6] = (int) j17;
        return (int) (j17 >>> 32);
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
        long j17 = (j16 >>> 32) + (j10 * (((long) iArr2[6]) & 4294967295L)) + (4294967295L & ((long) iArr[6]));
        iArr2[6] = (int) j17;
        return (int) (j17 >>> 32);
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
        } while (i12 < 7);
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
        long j17 = (j16 >>> 32) + (j10 * (((long) iArr[i11 + 6]) & 4294967295L)) + (((long) iArr2[i18]) & 4294967295L);
        iArr2[i18] = (int) j17;
        return (int) (j17 >>> 32);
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
        return n.incAt(7, iArr, i11, 3);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & 4294967295L;
        int i12 = 0;
        int i13 = 14;
        int i14 = 6;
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
                long j59 = j50 + (j10 * j55);
                int i37 = (int) j59;
                iArr2[i24] = (i37 << 1) | i34;
                long j60 = j52 + (j59 >>> 32) + (j55 * j15);
                long j61 = (j51 & 4294967295L) + (j60 >>> 32) + (j55 * j19);
                long j62 = (j53 & 4294967295L) + (j61 >>> 32) + (j55 * j25);
                long j63 = (j54 & 4294967295L) + (j62 >>> 32) + (j55 * j33);
                long j64 = j58 + (j63 >>> 32) + (j55 * j43);
                long j65 = j57 + (j64 >>> 32);
                int i38 = (int) j60;
                iArr2[i27] = (i37 >>> 31) | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = (int) j61;
                iArr2[i28] = i39 | (i40 << 1);
                int i41 = (int) j62;
                iArr2[i31] = (i41 << 1) | (i40 >>> 31);
                int i42 = (int) j63;
                iArr2[i32] = (i41 >>> 31) | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j64;
                iArr2[i35] = i43 | (i44 << 1);
                int i45 = i44 >>> 31;
                int i46 = (int) j65;
                iArr2[i36] = i45 | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = i11 + 13;
                iArr2[i48] = i47 | ((iArr2[i48] + ((int) (j65 >>> 32))) << 1);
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
        return (int) (j16 >> 32);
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
        return (int) (j16 >> 32);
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
        return (int) (j16 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i10 = 0; i10 < 7; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                org.bouncycastle.util.n.intToBigEndian(i11, bArr, (6 - i10) << 2);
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
        return (int) (j16 >>> 32);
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
        return (int) (j16 >>> 32);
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
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (4294967295L & ((long) iArr2[6]));
        iArr2[6] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 6; i10 >= 0; i10--) {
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
        long j17 = ((long) iArr[0]) & 4294967295L;
        long j18 = j17 * j10;
        iArr3[0] = (int) j18;
        char c10 = r.SP;
        long j19 = (j18 >>> 32) + (j17 * j11);
        iArr3[1] = (int) j19;
        long j20 = (j19 >>> 32) + (j17 * j12);
        iArr3[2] = (int) j20;
        long j21 = (j20 >>> 32) + (j17 * j13);
        iArr3[3] = (int) j21;
        long j22 = (j21 >>> 32) + (j17 * j14);
        iArr3[4] = (int) j22;
        long j23 = (j22 >>> 32) + (j17 * j15);
        iArr3[5] = (int) j23;
        long j24 = (j23 >>> 32) + (j17 * j16);
        iArr3[6] = (int) j24;
        iArr3[7] = (int) (j24 >>> 32);
        int i10 = 1;
        for (int i11 = 7; i10 < i11; i11 = 7) {
            long j25 = ((long) iArr[i10]) & 4294967295L;
            char c11 = c10;
            long j26 = j16;
            long j27 = (j25 * j10) + (((long) iArr3[i10]) & 4294967295L);
            iArr3[i10] = (int) j27;
            long j28 = j27 >>> c11;
            long j29 = j25 * j11;
            int i12 = i10 + 1;
            long j30 = j28 + j29 + (((long) iArr3[i12]) & 4294967295L);
            iArr3[i12] = (int) j30;
            int i13 = i10 + 2;
            long j31 = (j30 >>> c11) + (j25 * j12) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j31;
            int i14 = i10 + 3;
            long j32 = (j31 >>> c11) + (j25 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j32;
            int i15 = i10 + 4;
            long j33 = (j32 >>> c11) + (j25 * j14) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j33;
            int i16 = i10 + 5;
            long j34 = (j33 >>> c11) + (j25 * j15) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j34;
            int i17 = i10 + 6;
            long j35 = (j34 >>> c11) + (j25 * j26) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j35;
            iArr3[i10 + 7] = (int) (j35 >>> c11);
            c10 = c11;
            i10 = i12;
            j16 = j26;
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
        long j17 = 0;
        int i10 = 0;
        while (i10 < 7) {
            long j18 = j16;
            long j19 = ((long) iArr[i10]) & 4294967295L;
            long j20 = (((long) iArr3[i10]) & 4294967295L) + (j19 * j10);
            iArr3[i10] = (int) j20;
            int i11 = i10 + 1;
            long j21 = (j20 >>> 32) + (j19 * j11) + (((long) iArr3[i11]) & 4294967295L);
            iArr3[i11] = (int) j21;
            int i12 = i10 + 2;
            long j22 = (j21 >>> 32) + (j19 * j12) + (((long) iArr3[i12]) & 4294967295L);
            int i13 = i10;
            iArr3[i12] = (int) j22;
            int i14 = i13 + 3;
            long j23 = (j22 >>> 32) + (j19 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j23;
            int i15 = i13 + 4;
            long j24 = (j23 >>> 32) + (j19 * j14) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j24;
            int i16 = i13 + 5;
            long j25 = (j24 >>> 32) + (j19 * j15) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j25;
            int i17 = i13 + 6;
            long j26 = (j25 >>> 32) + (j19 * j18) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j26;
            int i18 = i13 + 7;
            long j27 = j17 + (j26 >>> 32) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j27;
            j17 = j27 >>> 32;
            i10 = i11;
            j16 = j18;
        }
        return (int) j17;
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int i10 = 14;
        int i11 = 0;
        int i12 = 6;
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
                long j44 = ((long) iArr[5]) & 4294967295L;
                long j45 = (((long) iArr2[9]) & 4294967295L) + (j43 >>> 32);
                long j46 = (((long) iArr2[10]) & 4294967295L) + (j45 >>> 32);
                long j47 = j40 + (j44 * j10);
                int i20 = (int) j47;
                iArr2[5] = (i20 << 1) | i19;
                int i21 = i20 >>> 31;
                long j48 = j42 + (j47 >>> 32) + (j44 * j15);
                long j49 = (j41 & 4294967295L) + (j48 >>> 32) + (j44 * j19);
                long j50 = j48 & 4294967295L;
                long j51 = (j43 & 4294967295L) + (j49 >>> 32) + (j44 * j25);
                long j52 = j49 & 4294967295L;
                long j53 = (j45 & 4294967295L) + (j51 >>> 32) + (j44 * j34);
                long j54 = j51 & 4294967295L;
                long j55 = j46 + (j53 >>> 32);
                long j56 = j53 & 4294967295L;
                long j57 = ((long) iArr[6]) & 4294967295L;
                long j58 = (((long) iArr2[11]) & 4294967295L) + (j55 >>> 32);
                long j59 = j55 & 4294967295L;
                long j60 = (((long) iArr2[12]) & 4294967295L) + (j58 >>> 32);
                long j61 = j50 + (j10 * j57);
                int i22 = (int) j61;
                iArr2[6] = (i22 << 1) | i21;
                int i23 = i22 >>> 31;
                long j62 = j52 + (j61 >>> 32) + (j15 * j57);
                long j63 = j54 + (j62 >>> 32) + (j19 * j57);
                long j64 = j56 + (j63 >>> 32) + (j57 * j25);
                long j65 = j59 + (j64 >>> 32) + (j57 * j34);
                long j66 = (j58 & 4294967295L) + (j65 >>> 32) + (j57 * j44);
                long j67 = j60 + (j66 >>> 32);
                int i24 = (int) j62;
                iArr2[7] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j63;
                iArr2[8] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j64;
                iArr2[9] = i27 | (i28 << 1);
                int i29 = (int) j65;
                iArr2[10] = (i28 >>> 31) | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) j66;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j67;
                iArr2[12] = i32 | (i33 << 1);
                iArr2[13] = ((iArr2[13] + ((int) (j67 >>> 32))) << 1) | (i33 >>> 31);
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
        return (int) (j16 >> 32);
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
        long j16 = (j15 >> 32) + ((((long) iArr2[6]) & 4294967295L) - (4294967295L & ((long) iArr[6])));
        iArr2[6] = (int) j16;
        return (int) (j16 >> 32);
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
        long j16 = (j15 >>> 32) + (((long) iArr[6]) & 4294967295L) + (4294967295L & ((long) iArr2[6]));
        iArr2[6] = (int) j16;
        return (int) (j16 >>> 32);
    }
}
