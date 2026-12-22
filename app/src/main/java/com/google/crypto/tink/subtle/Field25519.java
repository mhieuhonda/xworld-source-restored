package com.google.crypto.tink.subtle;

import com.google.crypto.tink.annotations.Alpha;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Alpha
final class Field25519 {
    static final int FIELD_LEN = 32;
    static final int LIMB_CNT = 10;
    private static final long TWO_TO_25 = 33554432;
    private static final long TWO_TO_26 = 67108864;
    private static final int[] EXPAND_START = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    private static final int[] EXPAND_SHIFT = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    private static final int[] MASK = {67108863, 33554431};
    private static final int[] SHIFT = {26, 25};

    private Field25519() {
    }

    public static byte[] contract(long[] jArr) {
        int i10;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i11 = 0;
        while (true) {
            if (i11 >= 2) {
                break;
            }
            int i12 = 0;
            while (i12 < 9) {
                long j10 = jArrCopyOf[i12];
                int i13 = SHIFT[i12 & 1];
                int i14 = -((int) (((j10 >> 31) & j10) >> i13));
                jArrCopyOf[i12] = j10 + ((long) (i14 << i13));
                i12++;
                jArrCopyOf[i12] = jArrCopyOf[i12] - ((long) i14);
            }
            long j11 = jArrCopyOf[9];
            int i15 = -((int) (((j11 >> 31) & j11) >> 25));
            jArrCopyOf[9] = j11 + ((long) (i15 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - ((long) (i15 * 19));
            i11++;
        }
        long j12 = jArrCopyOf[0];
        int i16 = -((int) (((j12 >> 31) & j12) >> 26));
        jArrCopyOf[0] = j12 + ((long) (i16 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i16);
        for (int i17 = 0; i17 < 2; i17++) {
            int i18 = 0;
            while (i18 < 9) {
                long j13 = jArrCopyOf[i18];
                int i19 = i18 & 1;
                int i20 = (int) (j13 >> SHIFT[i19]);
                jArrCopyOf[i18] = j13 & ((long) MASK[i19]);
                i18++;
                jArrCopyOf[i18] = jArrCopyOf[i18] + ((long) i20);
            }
        }
        long j14 = jArrCopyOf[9];
        jArrCopyOf[9] = j14 & 33554431;
        long j15 = jArrCopyOf[0] + ((long) (((int) (j14 >> 25)) * 19));
        jArrCopyOf[0] = j15;
        int iGte = gte((int) j15, 67108845);
        for (int i21 = 1; i21 < 10; i21++) {
            iGte &= eq((int) jArrCopyOf[i21], MASK[i21 & 1]);
        }
        jArrCopyOf[0] = jArrCopyOf[0] - ((long) (67108845 & iGte));
        long j16 = 33554431 & iGte;
        jArrCopyOf[1] = jArrCopyOf[1] - j16;
        for (i10 = 2; i10 < 10; i10 += 2) {
            jArrCopyOf[i10] = jArrCopyOf[i10] - ((long) (67108863 & iGte));
            int i22 = i10 + 1;
            jArrCopyOf[i22] = jArrCopyOf[i22] - j16;
        }
        for (int i23 = 0; i23 < 10; i23++) {
            jArrCopyOf[i23] = jArrCopyOf[i23] << EXPAND_SHIFT[i23];
        }
        byte[] bArr = new byte[32];
        for (int i24 = 0; i24 < 10; i24++) {
            int i25 = EXPAND_START[i24];
            long j17 = bArr[i25];
            long j18 = jArrCopyOf[i24];
            bArr[i25] = (byte) (j17 | (j18 & 255));
            bArr[i25 + 1] = (byte) (((long) bArr[r4]) | ((j18 >> 8) & 255));
            bArr[i25 + 2] = (byte) (((long) bArr[r4]) | ((j18 >> 16) & 255));
            bArr[i25 + 3] = (byte) (((long) bArr[r3]) | ((j18 >> 24) & 255));
        }
        return bArr;
    }

    private static int eq(int i10, int i11) {
        int i12 = ~(i10 ^ i11);
        int i13 = i12 & (i12 << 16);
        int i14 = i13 & (i13 << 8);
        int i15 = i14 & (i14 << 4);
        int i16 = i15 & (i15 << 2);
        return (i16 & (i16 << 1)) >> 31;
    }

    public static long[] expand(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = EXPAND_START[i10];
            jArr[i10] = ((((((long) (bArr[i11] & 255)) | (((long) (bArr[i11 + 1] & 255)) << 8)) | (((long) (bArr[i11 + 2] & 255)) << 16)) | (((long) (bArr[i11 + 3] & 255)) << 24)) >> EXPAND_SHIFT[i10]) & ((long) MASK[i10 & 1]);
        }
        return jArr;
    }

    private static int gte(int i10, int i11) {
        return ~((i10 - i11) >> 31);
    }

    public static void inverse(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        square(jArr3, jArr2);
        square(jArr12, jArr3);
        square(jArr11, jArr12);
        mult(jArr4, jArr11, jArr2);
        mult(jArr5, jArr4, jArr3);
        square(jArr11, jArr5);
        mult(jArr6, jArr11, jArr4);
        square(jArr11, jArr6);
        square(jArr12, jArr11);
        square(jArr11, jArr12);
        square(jArr12, jArr11);
        square(jArr11, jArr12);
        mult(jArr7, jArr11, jArr6);
        square(jArr11, jArr7);
        square(jArr12, jArr11);
        for (int i10 = 2; i10 < 10; i10 += 2) {
            square(jArr11, jArr12);
            square(jArr12, jArr11);
        }
        mult(jArr8, jArr12, jArr7);
        square(jArr11, jArr8);
        square(jArr12, jArr11);
        for (int i11 = 2; i11 < 20; i11 += 2) {
            square(jArr11, jArr12);
            square(jArr12, jArr11);
        }
        mult(jArr11, jArr12, jArr8);
        square(jArr12, jArr11);
        square(jArr11, jArr12);
        for (int i12 = 2; i12 < 10; i12 += 2) {
            square(jArr12, jArr11);
            square(jArr11, jArr12);
        }
        mult(jArr9, jArr11, jArr7);
        square(jArr11, jArr9);
        square(jArr12, jArr11);
        for (int i13 = 2; i13 < 50; i13 += 2) {
            square(jArr11, jArr12);
            square(jArr12, jArr11);
        }
        mult(jArr10, jArr12, jArr9);
        square(jArr12, jArr10);
        square(jArr11, jArr12);
        for (int i14 = 2; i14 < 100; i14 += 2) {
            square(jArr12, jArr11);
            square(jArr11, jArr12);
        }
        mult(jArr12, jArr11, jArr10);
        square(jArr11, jArr12);
        square(jArr12, jArr11);
        for (int i15 = 2; i15 < 50; i15 += 2) {
            square(jArr11, jArr12);
            square(jArr12, jArr11);
        }
        mult(jArr11, jArr12, jArr9);
        square(jArr12, jArr11);
        square(jArr11, jArr12);
        square(jArr12, jArr11);
        square(jArr11, jArr12);
        square(jArr12, jArr11);
        mult(jArr, jArr12, jArr5);
    }

    public static void mult(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        product(jArr4, jArr2, jArr3);
        reduce(jArr4, jArr);
    }

    public static void product(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j10 = jArr2[0];
        long j11 = jArr3[1] * j10;
        long j12 = jArr2[1];
        long j13 = jArr3[0];
        jArr[1] = j11 + (j12 * j13);
        long j14 = jArr2[1];
        long j15 = jArr3[1];
        jArr[2] = (j14 * 2 * j15) + (jArr3[2] * j10) + (jArr2[2] * j13);
        long j16 = jArr3[2];
        long j17 = jArr2[2];
        jArr[3] = (j14 * j16) + (j17 * j15) + (jArr3[3] * j10) + (jArr2[3] * j13);
        long j18 = jArr3[3];
        long j19 = jArr2[3];
        jArr[4] = (j17 * j16) + (((j14 * j18) + (j19 * j15)) * 2) + (jArr3[4] * j10) + (jArr2[4] * j13);
        long j20 = jArr3[4];
        long j21 = jArr2[4];
        jArr[5] = (j17 * j18) + (j19 * j16) + (j14 * j20) + (j21 * j15) + (jArr3[5] * j10) + (jArr2[5] * j13);
        long j22 = jArr3[5];
        long j23 = jArr2[5];
        jArr[6] = (((j19 * j18) + (j14 * j22) + (j23 * j15)) * 2) + (j17 * j20) + (j21 * j16) + (jArr3[6] * j10) + (jArr2[6] * j13);
        long j24 = jArr3[6];
        long j25 = jArr2[6];
        jArr[7] = (j19 * j20) + (j21 * j18) + (j17 * j22) + (j23 * j16) + (j14 * j24) + (j25 * j15) + (jArr3[7] * j10) + (jArr2[7] * j13);
        long j26 = jArr3[7];
        long j27 = jArr2[7];
        jArr[8] = (j21 * j20) + (((j19 * j22) + (j23 * j18) + (j14 * j26) + (j27 * j15)) * 2) + (j17 * j24) + (j25 * j16) + (jArr3[8] * j10) + (jArr2[8] * j13);
        long j28 = jArr3[8];
        long j29 = jArr2[8];
        jArr[9] = (j21 * j22) + (j23 * j20) + (j19 * j24) + (j25 * j18) + (j17 * j26) + (j27 * j16) + (j14 * j28) + (j29 * j15) + (j10 * jArr3[9]) + (jArr2[9] * j13);
        long j30 = jArr3[9];
        long j31 = jArr2[9];
        jArr[10] = (((j23 * j22) + (j19 * j26) + (j27 * j18) + (j14 * j30) + (j15 * j31)) * 2) + (j21 * j24) + (j25 * j20) + (j17 * j28) + (j29 * j16);
        jArr[11] = (j23 * j24) + (j25 * j22) + (j21 * j26) + (j27 * j20) + (j19 * j28) + (j29 * j18) + (j17 * j30) + (j16 * j31);
        jArr[12] = (j25 * j24) + (((j23 * j26) + (j27 * j22) + (j19 * j30) + (j18 * j31)) * 2) + (j21 * j28) + (j29 * j20);
        jArr[13] = (j25 * j26) + (j27 * j24) + (j23 * j28) + (j29 * j22) + (j21 * j30) + (j20 * j31);
        jArr[14] = (((j27 * j26) + (j23 * j30) + (j22 * j31)) * 2) + (j25 * j28) + (j29 * j24);
        jArr[15] = (j27 * j28) + (j29 * j26) + (j25 * j30) + (j24 * j31);
        jArr[16] = (j29 * j28) + (((j27 * j30) + (j26 * j31)) * 2);
        jArr[17] = (j29 * j30) + (j28 * j31);
        jArr[18] = j31 * 2 * j30;
    }

    public static void reduce(long[] jArr, long[] jArr2) {
        if (jArr.length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
            jArr = jArr3;
        }
        reduceSizeByModularReduction(jArr);
        reduceCoefficients(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static void reduceCoefficients(long[] jArr) {
        jArr[10] = 0;
        int i10 = 0;
        while (i10 < 10) {
            long j10 = jArr[i10];
            long j11 = j10 / TWO_TO_26;
            jArr[i10] = j10 - (j11 << 26);
            int i11 = i10 + 1;
            long j12 = jArr[i11] + j11;
            jArr[i11] = j12;
            long j13 = j12 / TWO_TO_25;
            jArr[i11] = j12 - (j13 << 25);
            i10 += 2;
            jArr[i10] = jArr[i10] + j13;
        }
        long j14 = jArr[0];
        long j15 = jArr[10];
        long j16 = j14 + (j15 << 4);
        jArr[0] = j16;
        long j17 = j16 + (j15 << 1);
        jArr[0] = j17;
        long j18 = j17 + j15;
        jArr[0] = j18;
        jArr[10] = 0;
        long j19 = j18 / TWO_TO_26;
        jArr[0] = j18 - (j19 << 26);
        jArr[1] = jArr[1] + j19;
    }

    public static void reduceSizeByModularReduction(long[] jArr) {
        long j10 = jArr[8];
        long j11 = jArr[18];
        long j12 = j10 + (j11 << 4);
        jArr[8] = j12;
        long j13 = j12 + (j11 << 1);
        jArr[8] = j13;
        jArr[8] = j13 + j11;
        long j14 = jArr[7];
        long j15 = jArr[17];
        long j16 = j14 + (j15 << 4);
        jArr[7] = j16;
        long j17 = j16 + (j15 << 1);
        jArr[7] = j17;
        jArr[7] = j17 + j15;
        long j18 = jArr[6];
        long j19 = jArr[16];
        long j20 = j18 + (j19 << 4);
        jArr[6] = j20;
        long j21 = j20 + (j19 << 1);
        jArr[6] = j21;
        jArr[6] = j21 + j19;
        long j22 = jArr[5];
        long j23 = jArr[15];
        long j24 = j22 + (j23 << 4);
        jArr[5] = j24;
        long j25 = j24 + (j23 << 1);
        jArr[5] = j25;
        jArr[5] = j25 + j23;
        long j26 = jArr[4];
        long j27 = jArr[14];
        long j28 = j26 + (j27 << 4);
        jArr[4] = j28;
        long j29 = j28 + (j27 << 1);
        jArr[4] = j29;
        jArr[4] = j29 + j27;
        long j30 = jArr[3];
        long j31 = jArr[13];
        long j32 = j30 + (j31 << 4);
        jArr[3] = j32;
        long j33 = j32 + (j31 << 1);
        jArr[3] = j33;
        jArr[3] = j33 + j31;
        long j34 = jArr[2];
        long j35 = jArr[12];
        long j36 = j34 + (j35 << 4);
        jArr[2] = j36;
        long j37 = j36 + (j35 << 1);
        jArr[2] = j37;
        jArr[2] = j37 + j35;
        long j38 = jArr[1];
        long j39 = jArr[11];
        long j40 = j38 + (j39 << 4);
        jArr[1] = j40;
        long j41 = j40 + (j39 << 1);
        jArr[1] = j41;
        jArr[1] = j41 + j39;
        long j42 = jArr[0];
        long j43 = jArr[10];
        long j44 = j42 + (j43 << 4);
        jArr[0] = j44;
        long j45 = j44 + (j43 << 1);
        jArr[0] = j45;
        jArr[0] = j45 + j43;
    }

    public static void scalarProduct(long[] jArr, long[] jArr2, long j10) {
        for (int i10 = 0; i10 < 10; i10++) {
            jArr[i10] = jArr2[i10] * j10;
        }
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[19];
        squareInner(jArr3, jArr2);
        reduce(jArr3, jArr);
    }

    private static void squareInner(long[] jArr, long[] jArr2) {
        long j10 = jArr2[0];
        jArr[0] = j10 * j10;
        long j11 = jArr2[0];
        jArr[1] = j11 * 2 * jArr2[1];
        long j12 = jArr2[1];
        jArr[2] = ((j12 * j12) + (jArr2[2] * j11)) * 2;
        long j13 = jArr2[2];
        jArr[3] = ((j12 * j13) + (jArr2[3] * j11)) * 2;
        long j14 = jArr2[3];
        jArr[4] = (j13 * j13) + (j12 * 4 * j14) + (j11 * 2 * jArr2[4]);
        long j15 = jArr2[4];
        jArr[5] = ((j13 * j14) + (j12 * j15) + (jArr2[5] * j11)) * 2;
        long j16 = (j14 * j14) + (j13 * j15) + (jArr2[6] * j11);
        long j17 = jArr2[5];
        jArr[6] = (j16 + (j12 * 2 * j17)) * 2;
        long j18 = jArr2[6];
        jArr[7] = ((j14 * j15) + (j13 * j17) + (j12 * j18) + (jArr2[7] * j11)) * 2;
        long j19 = (j13 * j18) + (jArr2[8] * j11);
        long j20 = jArr2[7];
        jArr[8] = (j15 * j15) + ((j19 + (((j12 * j20) + (j14 * j17)) * 2)) * 2);
        long j21 = jArr2[8];
        jArr[9] = ((j15 * j17) + (j14 * j18) + (j13 * j20) + (j12 * j21) + (j11 * jArr2[9])) * 2;
        long j22 = jArr2[9];
        jArr[10] = ((j17 * j17) + (j15 * j18) + (j13 * j21) + (((j14 * j20) + (j12 * j22)) * 2)) * 2;
        jArr[11] = ((j17 * j18) + (j15 * j20) + (j14 * j21) + (j13 * j22)) * 2;
        jArr[12] = (j18 * j18) + (((j15 * j21) + (((j17 * j20) + (j14 * j22)) * 2)) * 2);
        jArr[13] = ((j18 * j20) + (j17 * j21) + (j15 * j22)) * 2;
        jArr[14] = ((j20 * j20) + (j18 * j21) + (j17 * 2 * j22)) * 2;
        jArr[15] = ((j20 * j21) + (j18 * j22)) * 2;
        jArr[16] = (j21 * j21) + (j20 * 4 * j22);
        jArr[17] = j21 * 2 * j22;
        jArr[18] = 2 * j22 * j22;
    }

    public static void sub(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            jArr[i10] = jArr2[i10] - jArr3[i10];
        }
    }

    public static void sum(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            jArr[i10] = jArr2[i10] + jArr3[i10];
        }
    }

    public static void sub(long[] jArr, long[] jArr2) {
        sub(jArr, jArr2, jArr);
    }

    public static void sum(long[] jArr, long[] jArr2) {
        sum(jArr, jArr, jArr2);
    }
}
