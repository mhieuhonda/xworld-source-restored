package gl;

import il.c0;
import org.spongycastle.crypto.digests.h;
import org.spongycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i10) {
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, 16);
        int length = iArr.length >>> 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i10 * 2; i13 > 0; i13--) {
            h(iArr2, iArr, i11, iArr3);
            org.spongycastle.crypto.engines.b.salsaCore(8, iArr3, iArr2);
            System.arraycopy(iArr2, 0, iArr4, i12, 16);
            i12 = (length + i11) - i12;
            i11 += 16;
        }
        System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
    }

    public static void b(byte[] bArr) {
        if (bArr != null) {
            org.spongycastle.util.a.fill(bArr, (byte) 0);
        }
    }

    public static void c(int[] iArr) {
        if (iArr != null) {
            org.spongycastle.util.a.fill(iArr, 0);
        }
    }

    public static void d(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            c(iArr2);
        }
    }

    public static byte[] e(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        int i14 = i11 * 128;
        byte[] bArrG = g(bArr, bArr2, i12 * i14);
        int[] iArr = null;
        try {
            int length = bArrG.length >>> 2;
            iArr = new int[length];
            i.littleEndianToInt(bArrG, 0, iArr);
            int i15 = i14 >>> 2;
            for (int i16 = 0; i16 < length; i16 += i15) {
                f(iArr, i16, i10, i11);
            }
            i.intToLittleEndian(iArr, bArrG, 0);
            byte[] bArrG2 = g(bArr, bArrG, i13);
            b(bArrG);
            c(iArr);
            return bArrG2;
        } catch (Throwable th2) {
            b(bArrG);
            c(iArr);
            throw th2;
        }
    }

    public static void f(int[] iArr, int i10, int i11, int i12) throws Throwable {
        char c10;
        char c11;
        int i13 = i12 * 32;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[i13];
        int[] iArr5 = new int[i13];
        int[][] iArr6 = new int[i11][];
        try {
            System.arraycopy(iArr, i10, iArr5, 0, i13);
            for (int i14 = 0; i14 < i11; i14++) {
                iArr6[i14] = org.spongycastle.util.a.clone(iArr5);
                a(iArr5, iArr2, iArr3, iArr4, i12);
            }
            int i15 = i11 - 1;
            c10 = 3;
            for (int i16 = 0; i16 < i11; i16++) {
                try {
                    c11 = 2;
                    try {
                        h(iArr5, iArr6[iArr5[i13 - 16] & i15], 0, iArr5);
                        a(iArr5, iArr2, iArr3, iArr4, i12);
                    } catch (Throwable th2) {
                        th = th2;
                        d(iArr6);
                        int[][] iArr7 = new int[4][];
                        iArr7[0] = iArr5;
                        iArr7[1] = iArr2;
                        iArr7[c11] = iArr3;
                        iArr7[c10] = iArr4;
                        d(iArr7);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c11 = 2;
                    d(iArr6);
                    int[][] iArr72 = new int[4][];
                    iArr72[0] = iArr5;
                    iArr72[1] = iArr2;
                    iArr72[c11] = iArr3;
                    iArr72[c10] = iArr4;
                    d(iArr72);
                    throw th;
                }
            }
            c11 = 2;
            System.arraycopy(iArr5, 0, iArr, i10, i13);
            d(iArr6);
            d(new int[][]{iArr5, iArr2, iArr3, iArr4});
        } catch (Throwable th4) {
            th = th4;
            c10 = 3;
        }
    }

    public static byte[] g(byte[] bArr, byte[] bArr2, int i10) {
        b bVar = new b(new h());
        bVar.init(bArr, bArr2, 1);
        return ((c0) bVar.generateDerivedMacParameters(i10 * 8)).getKey();
    }

    public static byte[] generate(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase P must be provided.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Salt S must be provided.");
        }
        if (i10 <= 1) {
            throw new IllegalArgumentException("Cost parameter N must be > 1.");
        }
        if (i11 == 1 && i10 > 65536) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and < 65536.");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("Block size r must be >= 1.");
        }
        int i14 = Integer.MAX_VALUE / (i11 * 1024);
        if (i12 >= 1 && i12 <= i14) {
            if (i13 >= 1) {
                return e(bArr, bArr2, i10, i11, i12, i13);
            }
            throw new IllegalArgumentException("Generated key length dkLen must be >= 1.");
        }
        throw new IllegalArgumentException("Parallelisation parameter p must be >= 1 and <= " + i14 + " (based on block size r of " + i11 + ")");
    }

    public static void h(int[] iArr, int[] iArr2, int i10, int[] iArr3) {
        for (int length = iArr3.length - 1; length >= 0; length--) {
            iArr3[length] = iArr[length] ^ iArr2[i10 + length];
        }
    }
}
