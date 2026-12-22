package gh;

import org.apache.http.message.r;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static void a(int i10, int i11, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i12 = i10;
        int[] iArr5 = iArr3;
        char c10 = r.SP;
        int i13 = 0;
        long j10 = 4294967295L;
        long j11 = 0;
        if (i11 == 0) {
            long j12 = 0;
            while (i13 <= i12) {
                long j13 = ((long) iArr5[i13]) & 4294967295L;
                long j14 = j11 + (((long) iArr[i13]) & 4294967295L) + j13;
                long j15 = j12 + j13 + (((long) iArr2[i13]) & 4294967295L);
                int i14 = (int) j15;
                j12 = j15 >>> 32;
                iArr5[i13] = i14;
                long j16 = j14 + (((long) i14) & 4294967295L);
                iArr[i13] = (int) j16;
                j11 = j16 >>> 32;
                i13++;
            }
            return;
        }
        if (i11 < 32) {
            int i15 = 0;
            long j17 = 0;
            long j18 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i13 <= i12) {
                int i18 = iArr5[i13];
                char c11 = c10;
                int i19 = -i11;
                long j19 = j10;
                long j20 = j17 + (((long) iArr[i13]) & j19) + (((long) ((i15 >>> i19) | (i18 << i11))) & j19);
                int i20 = iArr2[i13];
                long j21 = j18 + (((long) i18) & j19) + (((long) ((i20 << i11) | (i16 >>> i19))) & j19);
                int i21 = (int) j21;
                j18 = j21 >>> c11;
                iArr5[i13] = i21;
                long j22 = j20 + (((long) ((i17 >>> i19) | (i21 << i11))) & j19);
                iArr[i13] = (int) j22;
                j17 = j22 >>> c11;
                i13++;
                i16 = i20;
                i17 = i21;
                i15 = i18;
                c10 = c11;
                j10 = j19;
            }
            return;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, i12);
        int i22 = i11 >>> 5;
        int i23 = i11 & 31;
        if (i23 == 0) {
            long j23 = 0;
            for (int i24 = i22; i24 <= i12; i24++) {
                int i25 = i24 - i22;
                long j24 = j11 + (((long) iArr[i24]) & 4294967295L) + (((long) iArr4[i25]) & 4294967295L);
                long j25 = j23 + (((long) iArr5[i24]) & 4294967295L) + (((long) iArr2[i25]) & 4294967295L);
                iArr5[i24] = (int) j25;
                j23 = j25 >>> 32;
                long j26 = j24 + (((long) iArr5[i25]) & 4294967295L);
                iArr[i24] = (int) j26;
                j11 = j26 >>> 32;
            }
            return;
        }
        int i26 = i22;
        int i27 = 0;
        int i28 = 0;
        long j27 = 0;
        while (i26 <= i12) {
            int i29 = i26 - i22;
            int i30 = iArr4[i29];
            int i31 = -i23;
            int i32 = i23;
            long j28 = j11 + (((long) iArr[i26]) & 4294967295L) + (((long) ((i13 >>> i31) | (i30 << i23))) & 4294967295L);
            int i33 = iArr2[i29];
            long j29 = j27 + (((long) iArr5[i26]) & 4294967295L) + (((long) ((i33 << i32) | (i27 >>> i31))) & 4294967295L);
            iArr3[i26] = (int) j29;
            j27 = j29 >>> 32;
            int i34 = iArr3[i29];
            long j30 = j28 + (((long) ((i34 << i32) | (i28 >>> i31))) & 4294967295L);
            iArr[i26] = (int) j30;
            j11 = j30 >>> 32;
            i26++;
            i23 = i32;
            iArr5 = iArr3;
            i28 = i34;
            i27 = i33;
            i13 = i30;
            i12 = i10;
        }
    }

    public static void b(int i10, int i11, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i12 = i11 >>> 5;
        int i13 = i11 & 31;
        char c10 = r.SP;
        long j10 = 4294967295L;
        long j11 = 0;
        if (i13 == 0) {
            long j12 = 0;
            for (int i14 = i12; i14 <= i10; i14++) {
                long j13 = j11 + (((long) iArr[i14]) & 4294967295L);
                long j14 = j12 + (((long) iArr2[i14]) & 4294967295L);
                int i15 = i14 - i12;
                long j15 = j13 + (((long) iArr3[i15]) & 4294967295L);
                long j16 = j14 + (((long) iArr4[i15]) & 4294967295L);
                iArr[i14] = (int) j15;
                j11 = j15 >>> 32;
                iArr2[i14] = (int) j16;
                j12 = j16 >>> 32;
            }
            return;
        }
        int i16 = i12;
        int i17 = 0;
        int i18 = 0;
        long j17 = 0;
        while (i16 <= i10) {
            int i19 = i16 - i12;
            int i20 = iArr3[i19];
            int i21 = iArr4[i19];
            char c11 = c10;
            int i22 = -i13;
            long j18 = j10;
            long j19 = j11 + (((long) iArr[i16]) & j18);
            long j20 = j19 + (((long) ((i17 >>> i22) | (i20 << i13))) & j18);
            long j21 = j17 + (((long) iArr2[i16]) & j18) + (((long) ((i18 >>> i22) | (i21 << i13))) & j18);
            iArr[i16] = (int) j20;
            j11 = j20 >>> c11;
            iArr2[i16] = (int) j21;
            j17 = j21 >>> c11;
            i16++;
            c10 = c11;
            i18 = i21;
            i17 = i20;
            j10 = j18;
        }
    }

    public static int c(int i10, int[] iArr) {
        int i11 = iArr[i10] >> 31;
        while (i10 > 0 && iArr[i10] == i11) {
            i10--;
        }
        return ((i10 * 32) + 32) - i.numberOfLeadingZeros(iArr[i10] ^ i11);
    }

    public static int d(int i10, int[] iArr) {
        while (i10 > 0 && iArr[i10] == 0) {
            i10--;
        }
        return ((i10 * 32) + 32) - i.numberOfLeadingZeros(iArr[i10]);
    }

    public static boolean e(int i10, int[] iArr, int[] iArr2) {
        do {
            int i11 = iArr[i10] - Integer.MIN_VALUE;
            int i12 = iArr2[i10] - Integer.MIN_VALUE;
            if (i11 < i12) {
                return true;
            }
            if (i11 > i12) {
                return false;
            }
            i10--;
        } while (i10 >= 0);
        return false;
    }

    public static void f(int i10, int i11, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i12 = i10;
        int[] iArr5 = iArr3;
        char c10 = r.SP;
        int i13 = 0;
        long j10 = 4294967295L;
        long j11 = 0;
        if (i11 == 0) {
            long j12 = 0;
            while (i13 <= i12) {
                long j13 = ((long) iArr5[i13]) & 4294967295L;
                long j14 = (j11 + (((long) iArr[i13]) & 4294967295L)) - j13;
                long j15 = (j12 + j13) - (((long) iArr2[i13]) & 4294967295L);
                int i14 = (int) j15;
                j12 = j15 >> 32;
                iArr5[i13] = i14;
                long j16 = j14 - (((long) i14) & 4294967295L);
                iArr[i13] = (int) j16;
                j11 = j16 >> 32;
                i13++;
            }
            return;
        }
        if (i11 < 32) {
            int i15 = 0;
            long j17 = 0;
            long j18 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i13 <= i12) {
                int i18 = iArr5[i13];
                char c11 = c10;
                int i19 = -i11;
                long j19 = j10;
                long j20 = (j17 + (((long) iArr[i13]) & j19)) - (((long) ((i15 >>> i19) | (i18 << i11))) & j19);
                int i20 = iArr2[i13];
                long j21 = (j18 + (((long) i18) & j19)) - (((long) ((i20 << i11) | (i16 >>> i19))) & j19);
                int i21 = (int) j21;
                j18 = j21 >> c11;
                iArr5[i13] = i21;
                long j22 = j20 - (((long) ((i17 >>> i19) | (i21 << i11))) & j19);
                iArr[i13] = (int) j22;
                j17 = j22 >> c11;
                i13++;
                i16 = i20;
                i17 = i21;
                i15 = i18;
                c10 = c11;
                j10 = j19;
            }
            return;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, i12);
        int i22 = i11 >>> 5;
        int i23 = i11 & 31;
        if (i23 == 0) {
            long j23 = 0;
            for (int i24 = i22; i24 <= i12; i24++) {
                int i25 = i24 - i22;
                long j24 = (j11 + (((long) iArr[i24]) & 4294967295L)) - (((long) iArr4[i25]) & 4294967295L);
                long j25 = (j23 + (((long) iArr5[i24]) & 4294967295L)) - (((long) iArr2[i25]) & 4294967295L);
                iArr5[i24] = (int) j25;
                j23 = j25 >> 32;
                long j26 = j24 - (((long) iArr5[i25]) & 4294967295L);
                iArr[i24] = (int) j26;
                j11 = j26 >> 32;
            }
            return;
        }
        int i26 = i22;
        int i27 = 0;
        int i28 = 0;
        long j27 = 0;
        while (i26 <= i12) {
            int i29 = i26 - i22;
            int i30 = iArr4[i29];
            int i31 = -i23;
            int i32 = i23;
            long j28 = (j11 + (((long) iArr[i26]) & 4294967295L)) - (((long) ((i13 >>> i31) | (i30 << i23))) & 4294967295L);
            int i33 = iArr2[i29];
            long j29 = (j27 + (((long) iArr5[i26]) & 4294967295L)) - (((long) ((i33 << i32) | (i27 >>> i31))) & 4294967295L);
            iArr3[i26] = (int) j29;
            j27 = j29 >> 32;
            int i34 = iArr3[i29];
            long j30 = j28 - (((long) ((i34 << i32) | (i28 >>> i31))) & 4294967295L);
            iArr[i26] = (int) j30;
            j11 = j30 >> 32;
            i26++;
            i23 = i32;
            iArr5 = iArr3;
            i28 = i34;
            i27 = i33;
            i13 = i30;
            i12 = i10;
        }
    }

    public static void g(int i10, int i11, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i12 = i11 >>> 5;
        int i13 = i11 & 31;
        char c10 = r.SP;
        long j10 = 4294967295L;
        long j11 = 0;
        if (i13 == 0) {
            long j12 = 0;
            for (int i14 = i12; i14 <= i10; i14++) {
                long j13 = j11 + (((long) iArr[i14]) & 4294967295L);
                long j14 = j12 + (((long) iArr2[i14]) & 4294967295L);
                int i15 = i14 - i12;
                long j15 = j13 - (((long) iArr3[i15]) & 4294967295L);
                long j16 = j14 - (((long) iArr4[i15]) & 4294967295L);
                iArr[i14] = (int) j15;
                j11 = j15 >> 32;
                iArr2[i14] = (int) j16;
                j12 = j16 >> 32;
            }
            return;
        }
        int i16 = i12;
        int i17 = 0;
        int i18 = 0;
        long j17 = 0;
        while (i16 <= i10) {
            int i19 = i16 - i12;
            int i20 = iArr3[i19];
            int i21 = iArr4[i19];
            char c11 = c10;
            int i22 = -i13;
            long j18 = j10;
            long j19 = j11 + (((long) iArr[i16]) & j18);
            long j20 = j19 - (((long) ((i17 >>> i22) | (i20 << i13))) & j18);
            long j21 = (j17 + (((long) iArr2[i16]) & j18)) - (((long) ((i18 >>> i22) | (i21 << i13))) & j18);
            iArr[i16] = (int) j20;
            j11 = j20 >> c11;
            iArr2[i16] = (int) j21;
            j17 = j21 >> c11;
            i16++;
            c10 = c11;
            i18 = i21;
            i17 = i20;
            j10 = j18;
        }
    }
}
