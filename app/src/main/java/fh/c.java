package fh;

import com.google.common.base.Ascii;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final int POINT_SIZE = 56;
    public static final int SCALAR_SIZE = 56;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24892a = new a();
    }

    public static int a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << Ascii.CAN) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void b(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 14; i11++) {
            iArr[i11] = a(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & (-4);
        iArr[13] = iArr[13] | Integer.MIN_VALUE;
    }

    public static void c(int[] iArr, int[] iArr2) {
        int[] iArrCreate = d.create();
        int[] iArrCreate2 = d.create();
        d.add(iArr, iArr2, iArrCreate);
        d.sub(iArr, iArr2, iArrCreate2);
        d.sqr(iArrCreate, iArrCreate);
        d.sqr(iArrCreate2, iArrCreate2);
        d.mul(iArrCreate, iArrCreate2, iArr);
        d.sub(iArrCreate, iArrCreate2, iArrCreate);
        d.mul(iArrCreate, 39082, iArr2);
        d.add(iArr2, iArrCreate2, iArr2);
        d.mul(iArr2, iArrCreate, iArr2);
    }

    public static boolean calculateAgreement(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        scalarMult(bArr, i10, bArr2, i11, bArr3, i12);
        return !org.bouncycastle.util.a.areAllZeroes(bArr3, i12, 56);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 56) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 252);
        bArr[55] = (byte) (bArr[55] | 128);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        scalarMultBase(bArr, i10, bArr2, i11);
    }

    public static void precompute() {
        gh.c.precompute();
    }

    public static void scalarMult(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[14];
        b(bArr, i10, iArr);
        int[] iArrCreate = d.create();
        d.decode(bArr2, i11, iArrCreate);
        int[] iArrCreate2 = d.create();
        d.copy(iArrCreate, 0, iArrCreate2, 0);
        int[] iArrCreate3 = d.create();
        iArrCreate3[0] = 1;
        int[] iArrCreate4 = d.create();
        iArrCreate4[0] = 1;
        int[] iArrCreate5 = d.create();
        int[] iArrCreate6 = d.create();
        int[] iArrCreate7 = d.create();
        int i13 = 447;
        int i14 = 1;
        while (true) {
            d.add(iArrCreate4, iArrCreate5, iArrCreate6);
            d.sub(iArrCreate4, iArrCreate5, iArrCreate4);
            d.add(iArrCreate2, iArrCreate3, iArrCreate5);
            d.sub(iArrCreate2, iArrCreate3, iArrCreate2);
            d.mul(iArrCreate6, iArrCreate2, iArrCreate6);
            d.mul(iArrCreate4, iArrCreate5, iArrCreate4);
            d.sqr(iArrCreate5, iArrCreate5);
            d.sqr(iArrCreate2, iArrCreate2);
            d.sub(iArrCreate5, iArrCreate2, iArrCreate7);
            d.mul(iArrCreate7, 39082, iArrCreate3);
            d.add(iArrCreate3, iArrCreate2, iArrCreate3);
            d.mul(iArrCreate3, iArrCreate7, iArrCreate3);
            d.mul(iArrCreate2, iArrCreate5, iArrCreate2);
            d.sub(iArrCreate6, iArrCreate4, iArrCreate5);
            d.add(iArrCreate6, iArrCreate4, iArrCreate4);
            d.sqr(iArrCreate4, iArrCreate4);
            d.sqr(iArrCreate5, iArrCreate5);
            d.mul(iArrCreate5, iArrCreate, iArrCreate5);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            d.cswap(i16, iArrCreate2, iArrCreate4);
            d.cswap(i16, iArrCreate3, iArrCreate5);
            if (i13 < 2) {
                break;
            } else {
                i14 = i15;
            }
        }
        for (int i17 = 0; i17 < 2; i17++) {
            c(iArrCreate2, iArrCreate3);
        }
        d.inv(iArrCreate3, iArrCreate3);
        d.mul(iArrCreate2, iArrCreate3, iArrCreate2);
        d.normalize(iArrCreate2);
        d.encode(iArrCreate2, bArr3, i12);
    }

    public static void scalarMultBase(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArrCreate = d.create();
        int[] iArrCreate2 = d.create();
        gh.c.scalarMultBaseXY(a.f24892a, bArr, i10, iArrCreate, iArrCreate2);
        d.inv(iArrCreate, iArrCreate);
        d.mul(iArrCreate, iArrCreate2, iArrCreate);
        d.sqr(iArrCreate, iArrCreate);
        d.normalize(iArrCreate);
        d.encode(iArrCreate, bArr2, i11);
    }
}
