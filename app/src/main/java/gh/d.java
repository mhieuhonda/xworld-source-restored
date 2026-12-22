package gh;

import hh.h;
import hh.n;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f25339a = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, SQLiteDatabase.CREATE_IF_NECESSARY};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f25340b = {-1424848535, -487721339, 580428573, 1745064566, -770181698, 1036971123, 461123738, -1582065343, 1268693629, -889041821, -731974758, 43769659, 0, 0, 0, 16777216};

    public static boolean a(byte[] bArr, int[] iArr) {
        b(bArr, iArr);
        return !h.gte(iArr, f25339a);
    }

    public static void b(byte[] bArr, int[] iArr) {
        a.d(bArr, 0, iArr, 0, 8);
    }

    public static void c(int i10, byte[] bArr) {
        g.a(f25339a, i10, bArr);
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        h.mul128(iArr, iArr2, iArr4);
        if (iArr2[3] < 0) {
            h.addTo(f25339a, 0, iArr4, 4, 0);
            h.subFrom(iArr, 0, iArr4, 4, 0);
        }
        byte[] bArr = new byte[48];
        a.g(iArr4, 0, 12, bArr, 0);
        b(e(bArr), iArr3);
    }

    public static byte[] e(byte[] bArr) {
        long jC = ((long) a.c(bArr, 0)) & 4294967295L;
        long jB = ((long) (a.b(bArr, 4) << 4)) & 4294967295L;
        long jC2 = ((long) a.c(bArr, 7)) & 4294967295L;
        long jB2 = ((long) (a.b(bArr, 11) << 4)) & 4294967295L;
        long jC3 = ((long) a.c(bArr, 14)) & 4294967295L;
        long jB3 = ((long) (a.b(bArr, 18) << 4)) & 4294967295L;
        long jC4 = ((long) a.c(bArr, 21)) & 4294967295L;
        long jB4 = ((long) (a.b(bArr, 25) << 4)) & 4294967295L;
        long jC5 = ((long) a.c(bArr, 28)) & 4294967295L;
        long jB5 = a.b(bArr, 32) << 4;
        long jC6 = a.c(bArr, 35);
        long j10 = jC6 & 4294967295L;
        long jB6 = a.b(bArr, 39) << 4;
        long j11 = jB6 & 4294967295L;
        long jC7 = a.c(bArr, 42);
        long jA = (((long) (a.a(bArr, 46) << 4)) & 4294967295L) + ((jC7 & 4294967295L) >> 28);
        long j12 = jC5 - (jA * 5343);
        long j13 = (jC7 & 268435455) + (j11 >> 28);
        long j14 = (jC3 - (jA * (-50998291))) - (j13 * 19280294);
        long j15 = (jB3 - (jA * 19280294)) - (j13 * 127719000);
        long j16 = (jC4 - (jA * 127719000)) - (j13 * (-6428113));
        long j17 = (jB4 - (jA * (-6428113))) - (j13 * 5343);
        long j18 = (jB6 & 268435455) + (j10 >> 28);
        long j19 = jC2 - (j18 * (-50998291));
        long j20 = (jB2 - (j13 * (-50998291))) - (j18 * 19280294);
        long j21 = j14 - (j18 * 127719000);
        long j22 = j15 - (j18 * (-6428113));
        long j23 = j16 - (j18 * 5343);
        long j24 = (jC6 & 268435455) + ((jB5 & 4294967295L) >> 28);
        long j25 = jB5 & 268435455;
        long j26 = jB - (j24 * (-50998291));
        long j27 = j19 - (j24 * 19280294);
        long j28 = j20 - (j24 * 127719000);
        long j29 = j21 - (j24 * (-6428113));
        long j30 = j22 - (j24 * 5343);
        long j31 = j12 + (j17 >> 28);
        long j32 = j17 & 268435455;
        long j33 = j25 + (j31 >> 28);
        long j34 = j31 & 268435455;
        long j35 = j34 >>> 27;
        long j36 = j33 + j35;
        long j37 = jC - (j36 * (-50998291));
        long j38 = j27 - (j36 * 127719000);
        long j39 = j28 - (j36 * (-6428113));
        long j40 = j29 - (j36 * 5343);
        long j41 = (j26 - (j36 * 19280294)) + (j37 >> 28);
        long j42 = j37 & 268435455;
        long j43 = j38 + (j41 >> 28);
        long j44 = j39 + (j43 >> 28);
        long j45 = j40 + (j44 >> 28);
        long j46 = j30 + (j45 >> 28);
        long j47 = j23 + (j46 >> 28);
        long j48 = j32 + (j47 >> 28);
        long j49 = j34 + (j48 >> 28);
        long j50 = (j49 >> 28) - j35;
        long j51 = j42 + (j50 & (-50998291));
        long j52 = (j41 & 268435455) + (j50 & 19280294) + (j51 >> 28);
        long j53 = j51 & 268435455;
        long j54 = (j43 & 268435455) + (j50 & 127719000) + (j52 >> 28);
        long j55 = (j44 & 268435455) + (j50 & (-6428113)) + (j54 >> 28);
        long j56 = (j45 & 268435455) + (j50 & 5343) + (j55 >> 28);
        long j57 = (j46 & 268435455) + (j56 >> 28);
        long j58 = (j47 & 268435455) + (j57 >> 28);
        long j59 = (j48 & 268435455) + (j58 >> 28);
        byte[] bArr2 = new byte[64];
        a.h(j53 | ((j52 & 268435455) << 28), bArr2, 0);
        a.h((j54 & 268435455) | ((j55 & 268435455) << 28), bArr2, 7);
        a.h((j56 & 268435455) | ((j57 & 268435455) << 28), bArr2, 14);
        a.h(((j59 & 268435455) << 28) | (j58 & 268435455), bArr2, 21);
        a.f((int) ((j49 & 268435455) + (j59 >> 28)), bArr2, 28);
        return bArr2;
    }

    public static byte[] f(byte[] bArr) {
        long jC = ((long) a.c(bArr, 0)) & 4294967295L;
        long jB = ((long) (a.b(bArr, 4) << 4)) & 4294967295L;
        long jC2 = ((long) a.c(bArr, 7)) & 4294967295L;
        long jB2 = ((long) (a.b(bArr, 11) << 4)) & 4294967295L;
        long jC3 = ((long) a.c(bArr, 14)) & 4294967295L;
        long jB3 = ((long) (a.b(bArr, 18) << 4)) & 4294967295L;
        long jC4 = ((long) a.c(bArr, 21)) & 4294967295L;
        long jB4 = ((long) (a.b(bArr, 25) << 4)) & 4294967295L;
        long jC5 = ((long) a.c(bArr, 28)) & 4294967295L;
        long jB5 = ((long) (a.b(bArr, 32) << 4)) & 4294967295L;
        long jC6 = ((long) a.c(bArr, 35)) & 4294967295L;
        long jB6 = ((long) (a.b(bArr, 39) << 4)) & 4294967295L;
        long jC7 = ((long) a.c(bArr, 42)) & 4294967295L;
        long jB7 = ((long) (a.b(bArr, 46) << 4)) & 4294967295L;
        long jC8 = a.c(bArr, 49);
        long j10 = jC8 & 4294967295L;
        long jB8 = ((long) (a.b(bArr, 53) << 4)) & 4294967295L;
        long jC9 = a.c(bArr, 56);
        long jB9 = ((long) (a.b(bArr, 60) << 4)) & 4294967295L;
        long j11 = ((long) bArr[63]) & 255;
        long j12 = jB9 + ((jC9 & 4294967295L) >> 28);
        long j13 = jC9 & 268435455;
        long j14 = jC5 - (j12 * (-50998291));
        long j15 = (jB5 - (j11 * (-50998291))) - (j12 * 19280294);
        long j16 = (jC7 - (j11 * (-6428113))) - (j12 * 5343);
        long j17 = ((jB6 - (j11 * 127719000)) - (j12 * (-6428113))) - (j13 * 5343);
        long j18 = jB8 + (j10 >> 28);
        long j19 = jC8 & 268435455;
        long j20 = (((jC6 - (j11 * 19280294)) - (j12 * 127719000)) - (j13 * (-6428113))) - (j18 * 5343);
        long j21 = ((j15 - (j13 * 127719000)) - (j18 * (-6428113))) - (j19 * 5343);
        long j22 = (jB7 - (j11 * 5343)) + (j16 >> 28);
        long j23 = jC3 - (j22 * (-50998291));
        long j24 = (jB3 - (j19 * (-50998291))) - (j22 * 19280294);
        long j25 = ((jC4 - (j18 * (-50998291))) - (j19 * 19280294)) - (j22 * 127719000);
        long j26 = (((jB4 - (j13 * (-50998291))) - (j18 * 19280294)) - (j19 * 127719000)) - (j22 * (-6428113));
        long j27 = (((j14 - (j13 * 19280294)) - (j18 * 127719000)) - (j19 * (-6428113))) - (j22 * 5343);
        long j28 = (j16 & 268435455) + (j17 >> 28);
        long j29 = j26 - (j28 * 5343);
        long j30 = (j17 & 268435455) + (j20 >> 28);
        long j31 = (jB2 - (j28 * (-50998291))) - (j30 * 19280294);
        long j32 = (j23 - (j28 * 19280294)) - (j30 * 127719000);
        long j33 = (j24 - (j28 * 127719000)) - (j30 * (-6428113));
        long j34 = (j25 - (j28 * (-6428113))) - (j30 * 5343);
        long j35 = (j20 & 268435455) + (j21 >> 28);
        long j36 = jB - (j35 * (-50998291));
        long j37 = (jC2 - (j30 * (-50998291))) - (j35 * 19280294);
        long j38 = j31 - (j35 * 127719000);
        long j39 = j32 - (j35 * (-6428113));
        long j40 = j33 - (j35 * 5343);
        long j41 = j27 + (j29 >> 28);
        long j42 = (j21 & 268435455) + (j41 >> 28);
        long j43 = j41 & 268435455;
        long j44 = j43 >>> 27;
        long j45 = j42 + j44;
        long j46 = jC - (j45 * (-50998291));
        long j47 = (j36 - (j45 * 19280294)) + (j46 >> 28);
        long j48 = (j37 - (j45 * 127719000)) + (j47 >> 28);
        long j49 = (j38 - (j45 * (-6428113))) + (j48 >> 28);
        long j50 = (j39 - (j45 * 5343)) + (j49 >> 28);
        long j51 = j40 + (j50 >> 28);
        long j52 = j34 + (j51 >> 28);
        long j53 = (j29 & 268435455) + (j52 >> 28);
        long j54 = j43 + (j53 >> 28);
        long j55 = (j54 >> 28) - j44;
        long j56 = (j46 & 268435455) + (j55 & (-50998291));
        long j57 = (j47 & 268435455) + (j55 & 19280294) + (j56 >> 28);
        long j58 = (j48 & 268435455) + (j55 & 127719000) + (j57 >> 28);
        long j59 = (j49 & 268435455) + (j55 & (-6428113)) + (j58 >> 28);
        long j60 = (j50 & 268435455) + (j55 & 5343) + (j59 >> 28);
        long j61 = (j51 & 268435455) + (j60 >> 28);
        long j62 = (j52 & 268435455) + (j61 >> 28);
        long j63 = (j53 & 268435455) + (j62 >> 28);
        byte[] bArr2 = new byte[32];
        a.h((j56 & 268435455) | ((j57 & 268435455) << 28), bArr2, 0);
        a.h((j58 & 268435455) | ((j59 & 268435455) << 28), bArr2, 7);
        a.h((j60 & 268435455) | ((j61 & 268435455) << 28), bArr2, 14);
        a.h((j62 & 268435455) | ((j63 & 268435455) << 28), bArr2, 21);
        a.f((int) ((j54 & 268435455) + (j63 >> 28)), bArr2, 28);
        return bArr2;
    }

    public static boolean g(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        System.arraycopy(f25340b, 0, iArr4, 0, 16);
        int[] iArr5 = new int[16];
        h.square(iArr, iArr5);
        iArr5[0] = iArr5[0] + 1;
        int[] iArr6 = new int[16];
        int[] iArr7 = f25339a;
        h.mul(iArr7, iArr, iArr6);
        int[] iArr8 = new int[16];
        int[] iArr9 = new int[4];
        System.arraycopy(iArr7, 0, iArr9, 0, 4);
        int[] iArr10 = new int[4];
        System.arraycopy(iArr, 0, iArr10, 0, 4);
        int[] iArr11 = new int[4];
        iArr11[0] = 1;
        int i10 = 1016;
        int[] iArr12 = iArr11;
        int[] iArr13 = new int[4];
        int[] iArr14 = iArr9;
        int[] iArr15 = iArr10;
        int i11 = 15;
        int iD = f.d(15, iArr5);
        int[] iArr16 = iArr4;
        int[] iArr17 = iArr5;
        while (iD > 254) {
            i10--;
            if (i10 < 0) {
                return false;
            }
            int iC = f.c(i11, iArr6) - iD;
            int i12 = iC & (~(iC >> 31));
            if (iArr6[i11] < 0) {
                f.a(i11, i12, iArr16, iArr17, iArr6, iArr8);
                f.b(3, i12, iArr14, iArr13, iArr15, iArr12);
            } else {
                f.f(i11, i12, iArr16, iArr17, iArr6, iArr8);
                f.g(3, i12, iArr14, iArr13, iArr15, iArr12);
            }
            int[] iArr18 = iArr15;
            int[] iArr19 = iArr12;
            if (f.e(i11, iArr16, iArr17)) {
                int i13 = iD >>> 5;
                int iD2 = f.d(i13, iArr16);
                int[] iArr20 = iArr17;
                iArr17 = iArr16;
                iArr16 = iArr20;
                i11 = i13;
                iD = iD2;
                iArr15 = iArr14;
                iArr12 = iArr13;
                iArr13 = iArr19;
                iArr14 = iArr18;
            } else {
                iArr12 = iArr19;
                iArr15 = iArr18;
            }
        }
        System.arraycopy(iArr15, 0, iArr2, 0, 4);
        System.arraycopy(iArr12, 0, iArr3, 0, 4);
        return true;
    }

    public static void h(int i10, int[] iArr) {
        n.caddTo(8, (~iArr[0]) & 1, f25339a, iArr);
        n.shiftDownBit(8, iArr, 1);
    }
}
