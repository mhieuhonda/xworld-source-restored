package fh;

import com.google.common.base.Ascii;
import com.xiao.nicevideoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final int SIZE = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f24893a = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    public static void a(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        int i17 = iArr[i10 + 5];
        int i18 = iArr[i10 + 6];
        iArr2[i11] = i12 & 268435455;
        iArr2[i11 + 1] = ((i12 >>> 28) | (i13 << 4)) & 268435455;
        iArr2[i11 + 2] = ((i13 >>> 24) | (i14 << 8)) & 268435455;
        iArr2[i11 + 3] = ((i14 >>> 20) | (i15 << 12)) & 268435455;
        iArr2[i11 + 4] = ((i15 >>> 16) | (i16 << 16)) & 268435455;
        iArr2[i11 + 5] = ((i16 >>> 12) | (i17 << 20)) & 268435455;
        iArr2[i11 + 6] = 268435455 & ((i17 >>> 8) | (i18 << 24));
        iArr2[i11 + 7] = i18 >>> 4;
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 16; i10++) {
            iArr3[i10] = iArr[i10] + iArr2[i10];
        }
    }

    public static void addOne(int[] iArr) {
        iArr[0] = iArr[0] + 1;
    }

    public static int areEqual(int[] iArr, int[] iArr2) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            i10 |= iArr[i11] ^ iArr2[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean areEqualVar(int[] iArr, int[] iArr2) {
        return areEqual(iArr, iArr2) != 0;
    }

    public static int b(byte[] bArr, int i10) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    public static int c(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << Ascii.CAN) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void carry(int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = i11 + (i10 >>> 28);
        int i25 = i15 + (i14 >>> 28);
        int i26 = i19 + (i18 >>> 28);
        int i27 = i23 + (i22 >>> 28);
        int i28 = i12 + (i24 >>> 28);
        int i29 = i16 + (i25 >>> 28);
        int i30 = i20 + (i26 >>> 28);
        int i31 = iArr[14] + (i27 >>> 28);
        int i32 = i13 + (i28 >>> 28);
        int i33 = i17 + (i29 >>> 28);
        int i34 = i21 + (i30 >>> 28);
        int i35 = iArr[15] + (i31 >>> 28);
        int i36 = i35 >>> 28;
        int i37 = (i10 & 268435455) + i36;
        int i38 = (i14 & 268435455) + (i32 >>> 28);
        int i39 = (i18 & 268435455) + i36 + (i33 >>> 28);
        int i40 = (i22 & 268435455) + (i34 >>> 28);
        iArr[0] = i37 & 268435455;
        iArr[1] = (i24 & 268435455) + (i37 >>> 28);
        iArr[2] = i28 & 268435455;
        iArr[3] = i32 & 268435455;
        iArr[4] = i38 & 268435455;
        iArr[5] = (i25 & 268435455) + (i38 >>> 28);
        iArr[6] = i29 & 268435455;
        iArr[7] = i33 & 268435455;
        iArr[8] = i39 & 268435455;
        iArr[9] = (i26 & 268435455) + (i39 >>> 28);
        iArr[10] = i30 & 268435455;
        iArr[11] = i34 & 268435455;
        iArr[12] = i40 & 268435455;
        iArr[13] = (i27 & 268435455) + (i40 >>> 28);
        iArr[14] = i31 & 268435455;
        iArr[15] = i35 & 268435455;
    }

    public static void cmov(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = i12 + i13;
            int i15 = iArr2[i14];
            iArr2[i14] = i15 ^ ((iArr[i11 + i13] ^ i15) & i10);
        }
    }

    public static void cnegate(int i10, int[] iArr) {
        int[] iArrCreate = create();
        sub(iArrCreate, iArr, iArrCreate);
        cmov(-i10, iArrCreate, 0, iArr, 0);
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < 16; i12++) {
            iArr2[i11 + i12] = iArr[i10 + i12];
        }
    }

    public static int[] create() {
        return new int[16];
    }

    public static int[] createTable(int i10) {
        return new int[i10 * 16];
    }

    public static void cswap(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 16; i12++) {
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = (i13 ^ i14) & i11;
            iArr[i12] = i13 ^ i15;
            iArr2[i12] = i14 ^ i15;
        }
    }

    public static void d(byte[] bArr, int i10, int[] iArr, int i11) {
        int iC = c(bArr, i10);
        int iB = b(bArr, i10 + 4);
        iArr[i11] = 268435455 & iC;
        iArr[i11 + 1] = (iB << 4) | (iC >>> 28);
    }

    public static void decode(byte[] bArr, int i10, int[] iArr) {
        d(bArr, i10, iArr, 0);
        d(bArr, i10 + 7, iArr, 2);
        d(bArr, i10 + 14, iArr, 4);
        d(bArr, i10 + 21, iArr, 6);
        d(bArr, i10 + 28, iArr, 8);
        d(bArr, i10 + 35, iArr, 10);
        d(bArr, i10 + 42, iArr, 12);
        d(bArr, i10 + 49, iArr, 14);
    }

    public static void e(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        int i17 = iArr[i10 + 5];
        int i18 = iArr[i10 + 6];
        int i19 = iArr[i10 + 7];
        iArr2[i11] = (i13 << 28) | i12;
        iArr2[i11 + 1] = (i13 >>> 4) | (i14 << 24);
        iArr2[i11 + 2] = (i14 >>> 8) | (i15 << 20);
        iArr2[i11 + 3] = (i15 >>> 12) | (i16 << 16);
        iArr2[i11 + 4] = (i16 >>> 16) | (i17 << 12);
        iArr2[i11 + 5] = (i17 >>> 20) | (i18 << 8);
        iArr2[i11 + 6] = (i19 << 4) | (i18 >>> 24);
    }

    public static void encode(int[] iArr, int i10, byte[] bArr, int i11) {
        h(iArr, i10, bArr, i11);
        h(iArr, i10 + 2, bArr, i11 + 7);
        h(iArr, i10 + 4, bArr, i11 + 14);
        h(iArr, i10 + 6, bArr, i11 + 21);
        h(iArr, i10 + 8, bArr, i11 + 28);
        h(iArr, i10 + 10, bArr, i11 + 35);
        h(iArr, i10 + 12, bArr, i11 + 42);
        h(iArr, i10 + 14, bArr, i11 + 49);
    }

    public static void f(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
    }

    public static void g(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static void h(int[] iArr, int i10, byte[] bArr, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        g((i13 << 28) | i12, bArr, i11);
        f(i13 >>> 4, bArr, i11 + 4);
    }

    public static void i(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        sqr(iArr, iArrCreate);
        mul(iArr, iArrCreate, iArrCreate);
        int[] iArrCreate2 = create();
        sqr(iArrCreate, iArrCreate2);
        mul(iArr, iArrCreate2, iArrCreate2);
        int[] iArrCreate3 = create();
        sqr(iArrCreate2, 3, iArrCreate3);
        mul(iArrCreate2, iArrCreate3, iArrCreate3);
        int[] iArrCreate4 = create();
        sqr(iArrCreate3, 3, iArrCreate4);
        mul(iArrCreate2, iArrCreate4, iArrCreate4);
        int[] iArrCreate5 = create();
        sqr(iArrCreate4, 9, iArrCreate5);
        mul(iArrCreate4, iArrCreate5, iArrCreate5);
        int[] iArrCreate6 = create();
        sqr(iArrCreate5, iArrCreate6);
        mul(iArr, iArrCreate6, iArrCreate6);
        int[] iArrCreate7 = create();
        sqr(iArrCreate6, 18, iArrCreate7);
        mul(iArrCreate5, iArrCreate7, iArrCreate7);
        int[] iArrCreate8 = create();
        sqr(iArrCreate7, 37, iArrCreate8);
        mul(iArrCreate7, iArrCreate8, iArrCreate8);
        int[] iArrCreate9 = create();
        sqr(iArrCreate8, 37, iArrCreate9);
        mul(iArrCreate7, iArrCreate9, iArrCreate9);
        int[] iArrCreate10 = create();
        sqr(iArrCreate9, NiceVideoPlayer.TYPE_IJK, iArrCreate10);
        mul(iArrCreate9, iArrCreate10, iArrCreate10);
        int[] iArrCreate11 = create();
        sqr(iArrCreate10, iArrCreate11);
        mul(iArr, iArrCreate11, iArrCreate11);
        int[] iArrCreate12 = create();
        sqr(iArrCreate11, 223, iArrCreate12);
        mul(iArrCreate12, iArrCreate10, iArr2);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[14];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        hh.c.modOddInverse(f24893a, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    public static void invVar(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[14];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        hh.c.modOddInverseVar(f24893a, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    public static int isOne(int[] iArr) {
        int i10 = iArr[0] ^ 1;
        for (int i11 = 1; i11 < 16; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean isOneVar(int[] iArr) {
        return isOne(iArr) != 0;
    }

    public static int isZero(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static boolean isZeroVar(int[] iArr) {
        return isZero(iArr) != 0;
    }

    public static void j(int[] iArr, int i10) {
        int i11;
        int i12 = iArr[15];
        int i13 = i12 & 268435455;
        long j10 = (i12 >>> 28) + i10;
        int i14 = 0;
        long j11 = j10;
        while (true) {
            if (i14 >= 8) {
                break;
            }
            long j12 = j11 + (4294967295L & ((long) iArr[i14]));
            iArr[i14] = ((int) j12) & 268435455;
            j11 = j12 >> 28;
            i14++;
        }
        long j13 = j11 + j10;
        for (i11 = 8; i11 < 15; i11++) {
            long j14 = j13 + (((long) iArr[i11]) & 4294967295L);
            iArr[i11] = ((int) j14) & 268435455;
            j13 = j14 >> 28;
        }
        iArr[15] = i13 + ((int) j13);
    }

    public static void mul(int[] iArr, int i10, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i20 = iArr[9];
        int i21 = iArr[10];
        int i22 = iArr[11];
        int i23 = iArr[12];
        int i24 = iArr[13];
        int i25 = iArr[14];
        int i26 = iArr[15];
        long j10 = i10;
        long j11 = ((long) i12) * j10;
        int i27 = ((int) j11) & 268435455;
        long j12 = j11 >>> 28;
        long j13 = ((long) i16) * j10;
        int i28 = ((int) j13) & 268435455;
        long j14 = j13 >>> 28;
        long j15 = ((long) i20) * j10;
        int i29 = ((int) j15) & 268435455;
        long j16 = j15 >>> 28;
        long j17 = ((long) i24) * j10;
        int i30 = ((int) j17) & 268435455;
        long j18 = j17 >>> 28;
        long j19 = j12 + (((long) i13) * j10);
        iArr2[2] = ((int) j19) & 268435455;
        long j20 = j19 >>> 28;
        long j21 = j14 + (((long) i17) * j10);
        iArr2[6] = ((int) j21) & 268435455;
        long j22 = j21 >>> 28;
        long j23 = j16 + (((long) i21) * j10);
        iArr2[10] = ((int) j23) & 268435455;
        long j24 = j18 + (((long) i25) * j10);
        iArr2[14] = ((int) j24) & 268435455;
        long j25 = j24 >>> 28;
        long j26 = j20 + (((long) i14) * j10);
        iArr2[3] = ((int) j26) & 268435455;
        long j27 = j22 + (((long) i18) * j10);
        iArr2[7] = ((int) j27) & 268435455;
        long j28 = (j23 >>> 28) + (((long) i22) * j10);
        iArr2[11] = ((int) j28) & 268435455;
        long j29 = j25 + (((long) i26) * j10);
        iArr2[15] = ((int) j29) & 268435455;
        long j30 = j29 >>> 28;
        long j31 = (j26 >>> 28) + (((long) i15) * j10);
        iArr2[4] = ((int) j31) & 268435455;
        long j32 = (j27 >>> 28) + j30 + (((long) i19) * j10);
        iArr2[8] = ((int) j32) & 268435455;
        long j33 = (j28 >>> 28) + (((long) i23) * j10);
        iArr2[12] = ((int) j33) & 268435455;
        long j34 = j30 + (((long) i11) * j10);
        iArr2[0] = ((int) j34) & 268435455;
        iArr2[1] = i27 + ((int) (j34 >>> 28));
        iArr2[5] = i28 + ((int) (j31 >>> 28));
        iArr2[9] = i29 + ((int) (j32 >>> 28));
        iArr2[13] = i30 + ((int) (j33 >>> 28));
    }

    public static void negate(int[] iArr, int[] iArr2) {
        sub(create(), iArr, iArr2);
    }

    public static void normalize(int[] iArr) {
        j(iArr, 1);
        j(iArr, -1);
    }

    public static void one(int[] iArr) {
        iArr[0] = 1;
        for (int i10 = 1; i10 < 16; i10++) {
            iArr[i10] = 0;
        }
    }

    public static void sqr(int[] iArr, int i10, int[] iArr2) {
        sqr(iArr, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                sqr(iArr2, iArr2);
            }
        }
    }

    public static boolean sqrtRatioVar(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = create();
        int[] iArrCreate2 = create();
        sqr(iArr, iArrCreate);
        mul(iArrCreate, iArr2, iArrCreate);
        sqr(iArrCreate, iArrCreate2);
        mul(iArrCreate, iArr, iArrCreate);
        mul(iArrCreate2, iArr, iArrCreate2);
        mul(iArrCreate2, iArr2, iArrCreate2);
        int[] iArrCreate3 = create();
        i(iArrCreate2, iArrCreate3);
        mul(iArrCreate3, iArrCreate, iArrCreate3);
        int[] iArrCreate4 = create();
        sqr(iArrCreate3, iArrCreate4);
        mul(iArrCreate4, iArr2, iArrCreate4);
        sub(iArr, iArrCreate4, iArrCreate4);
        normalize(iArrCreate4);
        if (!isZeroVar(iArrCreate4)) {
            return false;
        }
        copy(iArrCreate3, 0, iArr3, 0);
        return true;
    }

    public static void sub(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = iArr[15];
        int i26 = iArr2[0];
        int i27 = iArr2[1];
        int i28 = iArr2[2];
        int i29 = iArr2[3];
        int i30 = iArr2[4];
        int i31 = iArr2[5];
        int i32 = iArr2[6];
        int i33 = iArr2[7];
        int i34 = iArr2[8];
        int i35 = iArr2[9];
        int i36 = iArr2[10];
        int i37 = iArr2[11];
        int i38 = iArr2[12];
        int i39 = iArr2[13];
        int i40 = (i11 + 536870910) - i27;
        int i41 = (i15 + 536870910) - i31;
        int i42 = (i19 + 536870910) - i35;
        int i43 = (i23 + 536870910) - i39;
        int i44 = ((i12 + 536870910) - i28) + (i40 >>> 28);
        int i45 = ((i16 + 536870910) - i32) + (i41 >>> 28);
        int i46 = ((i20 + 536870910) - i36) + (i42 >>> 28);
        int i47 = ((i24 + 536870910) - iArr2[14]) + (i43 >>> 28);
        int i48 = ((i13 + 536870910) - i29) + (i44 >>> 28);
        int i49 = ((i17 + 536870910) - i33) + (i45 >>> 28);
        int i50 = ((i21 + 536870910) - i37) + (i46 >>> 28);
        int i51 = ((i25 + 536870910) - iArr2[15]) + (i47 >>> 28);
        int i52 = i51 >>> 28;
        int i53 = ((i10 + 536870910) - i26) + i52;
        int i54 = ((i14 + 536870910) - i30) + (i48 >>> 28);
        int i55 = ((i18 + 536870908) - i34) + i52 + (i49 >>> 28);
        int i56 = ((i22 + 536870910) - i38) + (i50 >>> 28);
        iArr3[0] = i53 & 268435455;
        iArr3[1] = (i40 & 268435455) + (i53 >>> 28);
        iArr3[2] = i44 & 268435455;
        iArr3[3] = i48 & 268435455;
        iArr3[4] = i54 & 268435455;
        iArr3[5] = (i41 & 268435455) + (i54 >>> 28);
        iArr3[6] = i45 & 268435455;
        iArr3[7] = i49 & 268435455;
        iArr3[8] = i55 & 268435455;
        iArr3[9] = (i42 & 268435455) + (i55 >>> 28);
        iArr3[10] = i46 & 268435455;
        iArr3[11] = i50 & 268435455;
        iArr3[12] = i56 & 268435455;
        iArr3[13] = (i43 & 268435455) + (i56 >>> 28);
        iArr3[14] = i47 & 268435455;
        iArr3[15] = i51 & 268435455;
    }

    public static void subOne(int[] iArr) {
        int[] iArrCreate = create();
        iArrCreate[0] = 1;
        sub(iArr, iArrCreate, iArr);
    }

    public static void zero(int[] iArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            iArr[i10] = 0;
        }
    }

    public static void addOne(int[] iArr, int i10) {
        iArr[i10] = iArr[i10] + 1;
    }

    public static void decode(byte[] bArr, int i10, int[] iArr, int i11) {
        d(bArr, i10, iArr, i11);
        d(bArr, i10 + 7, iArr, i11 + 2);
        d(bArr, i10 + 14, iArr, i11 + 4);
        d(bArr, i10 + 21, iArr, i11 + 6);
        d(bArr, i10 + 28, iArr, i11 + 8);
        d(bArr, i10 + 35, iArr, i11 + 10);
        d(bArr, i10 + 42, iArr, i11 + 12);
        d(bArr, i10 + 49, iArr, i11 + 14);
    }

    public static void encode(int[] iArr, byte[] bArr) {
        h(iArr, 0, bArr, 0);
        h(iArr, 2, bArr, 7);
        h(iArr, 4, bArr, 14);
        h(iArr, 6, bArr, 21);
        h(iArr, 8, bArr, 28);
        h(iArr, 10, bArr, 35);
        h(iArr, 12, bArr, 42);
        h(iArr, 14, bArr, 49);
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = iArr[15];
        int i26 = iArr2[0];
        int i27 = iArr2[1];
        int i28 = iArr2[2];
        int i29 = iArr2[3];
        int i30 = iArr2[4];
        int i31 = iArr2[5];
        int i32 = iArr2[6];
        int i33 = iArr2[7];
        int i34 = iArr2[8];
        int i35 = iArr2[9];
        int i36 = iArr2[10];
        int i37 = iArr2[11];
        int i38 = iArr2[12];
        int i39 = iArr2[13];
        int i40 = iArr2[14];
        int i41 = iArr2[15];
        int i42 = i10 + i18;
        int i43 = i11 + i19;
        int i44 = i12 + i20;
        int i45 = i13 + i21;
        int i46 = i14 + i22;
        int i47 = i15 + i23;
        int i48 = i16 + i24;
        int i49 = i17 + i25;
        int i50 = i26 + i34;
        int i51 = i27 + i35;
        int i52 = i28 + i36;
        int i53 = i29 + i37;
        int i54 = i30 + i38;
        int i55 = i31 + i39;
        int i56 = i32 + i40;
        int i57 = i33 + i41;
        long j10 = i10;
        long j11 = i26;
        long j12 = j10 * j11;
        long j13 = i17;
        long j14 = i27;
        long j15 = j13 * j14;
        long j16 = i16;
        long j17 = i28;
        long j18 = j15 + (j16 * j17);
        long j19 = i15;
        long j20 = i29;
        long j21 = i14;
        long j22 = i30;
        long j23 = i13;
        long j24 = i31;
        long j25 = i12;
        long j26 = i32;
        long j27 = j18 + (j19 * j20) + (j21 * j22) + (j23 * j24) + (j25 * j26);
        long j28 = i11;
        long j29 = i33;
        long j30 = j27 + (j28 * j29);
        long j31 = i18;
        long j32 = i34;
        long j33 = j31 * j32;
        long j34 = i25;
        long j35 = i35;
        long j36 = j34 * j35;
        long j37 = i24;
        long j38 = i36;
        long j39 = j36 + (j37 * j38);
        long j40 = i23;
        long j41 = i37;
        long j42 = j39 + (j40 * j41);
        long j43 = i22;
        long j44 = i38;
        long j45 = j42 + (j43 * j44);
        long j46 = i21;
        long j47 = i39;
        long j48 = j45 + (j46 * j47);
        long j49 = i20;
        long j50 = i40;
        long j51 = j48 + (j49 * j50);
        long j52 = i19;
        long j53 = i41;
        long j54 = j51 + (j52 * j53);
        long j55 = i42;
        long j56 = i50;
        long j57 = j55 * j56;
        long j58 = i49;
        long j59 = i51;
        long j60 = j58 * j59;
        long j61 = i48;
        long j62 = i52;
        long j63 = j60 + (j61 * j62);
        long j64 = i47;
        long j65 = i53;
        long j66 = j63 + (j64 * j65);
        long j67 = i46;
        long j68 = i54;
        long j69 = j66 + (j67 * j68);
        long j70 = i45;
        long j71 = i55;
        long j72 = j69 + (j70 * j71);
        long j73 = i44;
        long j74 = i56;
        long j75 = j72 + (j73 * j74);
        long j76 = i43;
        long j77 = i57;
        long j78 = j75 + (j76 * j77);
        long j79 = ((j12 + j33) + j78) - j30;
        int i58 = ((int) j79) & 268435455;
        long j80 = ((j54 + j57) - j12) + j78;
        int i59 = ((int) j80) & 268435455;
        long j81 = j80 >>> 28;
        long j82 = (j28 * j11) + (j10 * j14);
        long j83 = (j34 * j38) + (j37 * j41) + (j40 * j44) + (j43 * j47) + (j46 * j50) + (j49 * j53);
        long j84 = (j76 * j56) + (j55 * j59);
        long j85 = (j58 * j62) + (j61 * j65) + (j64 * j68) + (j67 * j71) + (j70 * j74) + (j73 * j77);
        long j86 = (j79 >>> 28) + (((j82 + ((j52 * j32) + (j31 * j35))) + j85) - ((((((j13 * j17) + (j16 * j20)) + (j19 * j22)) + (j21 * j24)) + (j23 * j26)) + (j25 * j29)));
        int i60 = ((int) j86) & 268435455;
        long j87 = j86 >>> 28;
        long j88 = j81 + ((j83 + j84) - j82) + j85;
        int i61 = ((int) j88) & 268435455;
        long j89 = j88 >>> 28;
        long j90 = (j25 * j11) + (j28 * j14) + (j10 * j17);
        long j91 = (j34 * j41) + (j37 * j44) + (j40 * j47) + (j43 * j50) + (j46 * j53);
        long j92 = (j73 * j56) + (j76 * j59) + (j55 * j62);
        long j93 = (j58 * j65) + (j61 * j68) + (j64 * j71) + (j67 * j74) + (j70 * j77);
        long j94 = j87 + (((j90 + (((j49 * j32) + (j52 * j35)) + (j31 * j38))) + j93) - (((((j13 * j20) + (j16 * j22)) + (j19 * j24)) + (j21 * j26)) + (j23 * j29)));
        int i62 = ((int) j94) & 268435455;
        long j95 = j94 >>> 28;
        long j96 = j89 + ((j91 + j92) - j90) + j93;
        int i63 = ((int) j96) & 268435455;
        long j97 = j96 >>> 28;
        long j98 = (j23 * j11) + (j25 * j14) + (j28 * j17) + (j10 * j20);
        long j99 = (j34 * j44) + (j37 * j47) + (j40 * j50) + (j43 * j53);
        long j100 = (j70 * j56) + (j73 * j59) + (j76 * j62) + (j55 * j65);
        long j101 = (j58 * j68) + (j61 * j71) + (j64 * j74) + (j67 * j77);
        long j102 = j95 + (((j98 + ((((j46 * j32) + (j49 * j35)) + (j52 * j38)) + (j31 * j41))) + j101) - ((((j13 * j22) + (j16 * j24)) + (j19 * j26)) + (j21 * j29)));
        int i64 = ((int) j102) & 268435455;
        long j103 = j102 >>> 28;
        long j104 = j97 + ((j99 + j100) - j98) + j101;
        int i65 = ((int) j104) & 268435455;
        long j105 = j104 >>> 28;
        long j106 = (j21 * j11) + (j23 * j14) + (j25 * j17) + (j28 * j20) + (j10 * j22);
        long j107 = (j34 * j47) + (j37 * j50) + (j40 * j53);
        long j108 = (j67 * j56) + (j70 * j59) + (j73 * j62) + (j76 * j65) + (j55 * j68);
        long j109 = (j58 * j71) + (j61 * j74) + (j64 * j77);
        long j110 = j103 + (((j106 + (((((j43 * j32) + (j46 * j35)) + (j49 * j38)) + (j52 * j41)) + (j31 * j44))) + j109) - (((j13 * j24) + (j16 * j26)) + (j19 * j29)));
        int i66 = ((int) j110) & 268435455;
        long j111 = j110 >>> 28;
        long j112 = j105 + ((j107 + j108) - j106) + j109;
        int i67 = ((int) j112) & 268435455;
        long j113 = j112 >>> 28;
        long j114 = (j19 * j11) + (j21 * j14) + (j23 * j17) + (j25 * j20) + (j28 * j22) + (j10 * j24);
        long j115 = (j34 * j50) + (j37 * j53);
        long j116 = (j64 * j56) + (j67 * j59) + (j70 * j62) + (j73 * j65) + (j76 * j68) + (j55 * j71);
        long j117 = (j58 * j74) + (j61 * j77);
        long j118 = j111 + (((j114 + ((((((j40 * j32) + (j43 * j35)) + (j46 * j38)) + (j49 * j41)) + (j52 * j44)) + (j31 * j47))) + j117) - ((j13 * j26) + (j16 * j29)));
        int i68 = ((int) j118) & 268435455;
        long j119 = j118 >>> 28;
        long j120 = j113 + ((j115 + j116) - j114) + j117;
        int i69 = ((int) j120) & 268435455;
        long j121 = j120 >>> 28;
        long j122 = (j16 * j11) + (j19 * j14) + (j21 * j17) + (j23 * j20) + (j25 * j22) + (j28 * j24) + (j10 * j26);
        long j123 = j34 * j53;
        long j124 = (j61 * j56) + (j64 * j59) + (j67 * j62) + (j70 * j65) + (j73 * j68) + (j76 * j71) + (j55 * j74);
        long j125 = j58 * j77;
        long j126 = j119 + (((j122 + (((((((j37 * j32) + (j40 * j35)) + (j43 * j38)) + (j46 * j41)) + (j49 * j44)) + (j52 * j47)) + (j31 * j50))) + j125) - (j13 * j29));
        int i70 = ((int) j126) & 268435455;
        long j127 = j126 >>> 28;
        long j128 = j121 + ((j123 + j124) - j122) + j125;
        int i71 = ((int) j128) & 268435455;
        long j129 = (j11 * j13) + (j16 * j14) + (j19 * j17) + (j21 * j20) + (j23 * j22) + (j25 * j24) + (j28 * j26) + (j10 * j29);
        long j130 = j127 + j129 + (j34 * j32) + (j37 * j35) + (j40 * j38) + (j43 * j41) + (j46 * j44) + (j49 * j47) + (j52 * j50) + (j31 * j53);
        int i72 = ((int) j130) & 268435455;
        long j131 = (j128 >>> 28) + (((((((((j58 * j56) + (j61 * j59)) + (j64 * j62)) + (j67 * j65)) + (j70 * j68)) + (j73 * j71)) + (j76 * j74)) + (j55 * j77)) - j129);
        int i73 = ((int) j131) & 268435455;
        long j132 = j131 >>> 28;
        long j133 = (j130 >>> 28) + j132 + ((long) i59);
        long j134 = j132 + ((long) i58);
        iArr3[0] = ((int) j134) & 268435455;
        iArr3[1] = i60 + ((int) (j134 >>> 28));
        iArr3[2] = i62;
        iArr3[3] = i64;
        iArr3[4] = i66;
        iArr3[5] = i68;
        iArr3[6] = i70;
        iArr3[7] = i72;
        iArr3[8] = ((int) j133) & 268435455;
        iArr3[9] = i61 + ((int) (j133 >>> 28));
        iArr3[10] = i63;
        iArr3[11] = i65;
        iArr3[12] = i67;
        iArr3[13] = i69;
        iArr3[14] = i71;
        iArr3[15] = i73;
    }

    public static void sqr(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i20 = iArr[10];
        int i21 = iArr[11];
        int i22 = iArr[12];
        int i23 = iArr[13];
        int i24 = iArr[14];
        int i25 = iArr[15];
        int i26 = i10 * 2;
        int i27 = i11 * 2;
        int i28 = i14 * 2;
        int i29 = i15 * 2;
        int i30 = i16 * 2;
        int i31 = i18 * 2;
        int i32 = i20 * 2;
        int i33 = i21 * 2;
        int i34 = i22 * 2;
        int i35 = i10 + i18;
        int i36 = i11 + i19;
        int i37 = i12 + i20;
        int i38 = i13 + i21;
        int i39 = i14 + i22;
        int i40 = i15 + i23;
        int i41 = i16 + i24;
        int i42 = i35 * 2;
        int i43 = i36 * 2;
        int i44 = i37 * 2;
        int i45 = i38 * 2;
        long j10 = i10;
        long j11 = j10 * j10;
        long j12 = i17;
        long j13 = i27;
        long j14 = j12 * j13;
        long j15 = i16;
        long j16 = i12 * 2;
        long j17 = j14 + (j15 * j16);
        long j18 = i15;
        long j19 = i13 * 2;
        long j20 = j17 + (j18 * j19);
        long j21 = i14;
        long j22 = i18;
        long j23 = j22 * j22;
        long j24 = i25;
        long j25 = i19 * 2;
        long j26 = i24;
        long j27 = i32;
        long j28 = i23;
        long j29 = i33;
        long j30 = (j24 * j25) + (j26 * j27) + (j28 * j29);
        long j31 = i22;
        long j32 = j30 + (j31 * j31);
        long j33 = i35;
        long j34 = j33 * j33;
        long j35 = i17 + i25;
        long j36 = ((long) i43) & 4294967295L;
        long j37 = j35 * j36;
        long j38 = i41;
        long j39 = ((long) i44) & 4294967295L;
        long j40 = j37 + (j38 * j39);
        long j41 = i40;
        long j42 = ((long) i45) & 4294967295L;
        long j43 = j40 + (j41 * j42);
        long j44 = i39;
        long j45 = j43 + (j44 * j44);
        long j46 = ((j11 + j23) + j45) - (j20 + (j21 * j21));
        int i46 = ((int) j46) & 268435455;
        long j47 = j46 >>> 28;
        long j48 = ((j32 + j34) - j11) + j45;
        int i47 = ((int) j48) & 268435455;
        long j49 = j48 >>> 28;
        long j50 = i11;
        long j51 = i26;
        long j52 = j50 * j51;
        long j53 = i28;
        long j54 = (j12 * j16) + (j15 * j19) + (j18 * j53);
        long j55 = i19;
        long j56 = i31;
        long j57 = j55 * j56;
        long j58 = i34;
        long j59 = (j24 * j27) + (j26 * j29) + (j28 * j58);
        long j60 = i36;
        long j61 = ((long) i42) & 4294967295L;
        long j62 = j60 * j61;
        long j63 = (j35 * j39) + (j38 * j42);
        long j64 = ((long) (i39 * 2)) & 4294967295L;
        long j65 = j63 + (j41 * j64);
        long j66 = j47 + (((j52 + j57) + j65) - j54);
        int i48 = ((int) j66) & 268435455;
        long j67 = j66 >>> 28;
        long j68 = j49 + ((j59 + j62) - j52) + j65;
        int i49 = ((int) j68) & 268435455;
        long j69 = j68 >>> 28;
        long j70 = i12;
        long j71 = (j70 * j51) + (j50 * j50);
        long j72 = (j12 * j19) + (j15 * j53) + (j18 * j18);
        long j73 = i20;
        long j74 = (j73 * j56) + (j55 * j55);
        long j75 = (j24 * j29) + (j26 * j58) + (j28 * j28);
        long j76 = i37;
        long j77 = (j76 * j61) + (j60 * j60);
        long j78 = (j35 * j42) + (j38 * j64) + (j41 * j41);
        long j79 = j67 + (((j71 + j74) + j78) - j72);
        int i50 = ((int) j79) & 268435455;
        long j80 = j79 >>> 28;
        long j81 = j69 + ((j75 + j77) - j71) + j78;
        int i51 = ((int) j81) & 268435455;
        long j82 = j81 >>> 28;
        long j83 = i13;
        long j84 = (j83 * j51) + (j70 * j13);
        long j85 = j12 * j53;
        long j86 = i29;
        long j87 = j85 + (j15 * j86);
        long j88 = i21;
        long j89 = (j88 * j56) + (j73 * j25);
        long j90 = j24 * j58;
        long j91 = i23 * 2;
        long j92 = j90 + (j26 * j91);
        long j93 = i38;
        long j94 = (j93 * j61) + (j76 * j36);
        long j95 = j64 * j35;
        long j96 = ((long) (i40 * 2)) & 4294967295L;
        long j97 = j95 + (j38 * j96);
        long j98 = j80 + (((j84 + j89) + j97) - j87);
        int i52 = ((int) j98) & 268435455;
        long j99 = j98 >>> 28;
        long j100 = j82 + ((j92 + j94) - j84) + j97;
        int i53 = ((int) j100) & 268435455;
        long j101 = j100 >>> 28;
        long j102 = (j21 * j51) + (j83 * j13) + (j70 * j70);
        long j103 = (j91 * j24) + (j26 * j26);
        long j104 = (j44 * j61) + (j93 * j36) + (j76 * j76);
        long j105 = (j35 * j96) + (j38 * j38);
        long j106 = j99 + (((j102 + (((j31 * j56) + (j88 * j25)) + (j73 * j73))) + j105) - ((j12 * j86) + (j15 * j15)));
        int i54 = ((int) j106) & 268435455;
        long j107 = j106 >>> 28;
        long j108 = j101 + ((j103 + j104) - j102) + j105;
        int i55 = ((int) j108) & 268435455;
        long j109 = j108 >>> 28;
        long j110 = (j18 * j51) + (j21 * j13) + (j83 * j16);
        long j111 = (j28 * j56) + (j31 * j25) + (j88 * j27);
        long j112 = (j41 * j61) + (j44 * j36) + (j93 * j39);
        long j113 = (((long) (i41 * 2)) & 4294967295L) * j35;
        long j114 = j107 + (((j110 + j111) + j113) - (((long) i30) * j12));
        int i56 = ((int) j114) & 268435455;
        long j115 = j114 >>> 28;
        long j116 = j109 + (((((long) (i24 * 2)) * j24) + j112) - j110) + j113;
        int i57 = ((int) j116) & 268435455;
        long j117 = j116 >>> 28;
        long j118 = (j15 * j51) + (j18 * j13) + (j21 * j16) + (j83 * j83);
        long j119 = (j38 * j61) + (j41 * j36) + (j44 * j39) + (j93 * j93);
        long j120 = j35 * j35;
        long j121 = j115 + (((j118 + ((((j26 * j56) + (j28 * j25)) + (j31 * j27)) + (j88 * j88))) + j120) - (j12 * j12));
        int i58 = ((int) j121) & 268435455;
        long j122 = j121 >>> 28;
        long j123 = j117 + (((j24 * j24) + j119) - j118) + j120;
        int i59 = ((int) j123) & 268435455;
        long j124 = (j12 * j51) + (j15 * j13) + (j18 * j16) + (j19 * j21);
        long j125 = j122 + j124 + (j24 * j56) + (j26 * j25) + (j28 * j27) + (j31 * j29);
        int i60 = ((int) j125) & 268435455;
        long j126 = (j123 >>> 28) + (((((j35 * j61) + (j38 * j36)) + (j41 * j39)) + (j44 * j42)) - j124);
        int i61 = ((int) j126) & 268435455;
        long j127 = j126 >>> 28;
        long j128 = (j125 >>> 28) + j127 + ((long) i47);
        long j129 = j127 + ((long) i46);
        iArr2[0] = ((int) j129) & 268435455;
        iArr2[1] = i48 + ((int) (j129 >>> 28));
        iArr2[2] = i50;
        iArr2[3] = i52;
        iArr2[4] = i54;
        iArr2[5] = i56;
        iArr2[6] = i58;
        iArr2[7] = i60;
        iArr2[8] = ((int) j128) & 268435455;
        iArr2[9] = i49 + ((int) (j128 >>> 28));
        iArr2[10] = i51;
        iArr2[11] = i53;
        iArr2[12] = i55;
        iArr2[13] = i57;
        iArr2[14] = i59;
        iArr2[15] = i61;
    }

    public static void decode(byte[] bArr, int[] iArr) {
        d(bArr, 0, iArr, 0);
        d(bArr, 7, iArr, 2);
        d(bArr, 14, iArr, 4);
        d(bArr, 21, iArr, 6);
        d(bArr, 28, iArr, 8);
        d(bArr, 35, iArr, 10);
        d(bArr, 42, iArr, 12);
        d(bArr, 49, iArr, 14);
    }

    public static void encode(int[] iArr, byte[] bArr, int i10) {
        h(iArr, 0, bArr, i10);
        h(iArr, 2, bArr, i10 + 7);
        h(iArr, 4, bArr, i10 + 14);
        h(iArr, 6, bArr, i10 + 21);
        h(iArr, 8, bArr, i10 + 28);
        h(iArr, 10, bArr, i10 + 35);
        h(iArr, 12, bArr, i10 + 42);
        h(iArr, 14, bArr, i10 + 49);
    }

    public static void decode(int[] iArr, int i10, int[] iArr2) {
        a(iArr, i10, iArr2, 0);
        a(iArr, i10 + 7, iArr2, 8);
    }

    public static void encode(int[] iArr, int[] iArr2, int i10) {
        e(iArr, 0, iArr2, i10);
        e(iArr, 8, iArr2, i10 + 7);
    }
}
