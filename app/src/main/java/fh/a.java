package fh;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final int POINT_SIZE = 32;
    public static final int SCALAR_SIZE = 32;

    /* JADX INFO: renamed from: fh.a$a, reason: collision with other inner class name */
    public static class C0375a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0375a f24889a = new C0375a();
    }

    public static int a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << Ascii.CAN) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static void b(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = a(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & (-8);
        int i12 = iArr[7] & Integer.MAX_VALUE;
        iArr[7] = i12;
        iArr[7] = i12 | 1073741824;
    }

    public static void c(int[] iArr, int[] iArr2) {
        int[] iArrCreate = b.create();
        int[] iArrCreate2 = b.create();
        b.apm(iArr, iArr2, iArrCreate, iArrCreate2);
        b.sqr(iArrCreate, iArrCreate);
        b.sqr(iArrCreate2, iArrCreate2);
        b.mul(iArrCreate, iArrCreate2, iArr);
        b.sub(iArrCreate, iArrCreate2, iArrCreate);
        b.mul(iArrCreate, 121666, iArr2);
        b.add(iArr2, iArrCreate2, iArr2);
        b.mul(iArr2, iArrCreate, iArr2);
    }

    public static boolean calculateAgreement(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        scalarMult(bArr, i10, bArr2, i11, bArr3, i12);
        return !org.bouncycastle.util.a.areAllZeroes(bArr3, i12, 32);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b10 = (byte) (bArr[31] & 127);
        bArr[31] = b10;
        bArr[31] = (byte) (b10 | SignedBytes.MAX_POWER_OF_TWO);
    }

    public static void generatePublicKey(byte[] bArr, int i10, byte[] bArr2, int i11) {
        scalarMultBase(bArr, i10, bArr2, i11);
    }

    public static void precompute() {
        gh.b.precompute();
    }

    public static void scalarMult(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[8];
        b(bArr, i10, iArr);
        int[] iArrCreate = b.create();
        b.decode(bArr2, i11, iArrCreate);
        int[] iArrCreate2 = b.create();
        b.copy(iArrCreate, 0, iArrCreate2, 0);
        int[] iArrCreate3 = b.create();
        iArrCreate3[0] = 1;
        int[] iArrCreate4 = b.create();
        iArrCreate4[0] = 1;
        int[] iArrCreate5 = b.create();
        int[] iArrCreate6 = b.create();
        int[] iArrCreate7 = b.create();
        int i13 = 254;
        int i14 = 1;
        while (true) {
            b.apm(iArrCreate4, iArrCreate5, iArrCreate6, iArrCreate4);
            b.apm(iArrCreate2, iArrCreate3, iArrCreate5, iArrCreate2);
            b.mul(iArrCreate6, iArrCreate2, iArrCreate6);
            b.mul(iArrCreate4, iArrCreate5, iArrCreate4);
            b.sqr(iArrCreate5, iArrCreate5);
            b.sqr(iArrCreate2, iArrCreate2);
            b.sub(iArrCreate5, iArrCreate2, iArrCreate7);
            b.mul(iArrCreate7, 121666, iArrCreate3);
            b.add(iArrCreate3, iArrCreate2, iArrCreate3);
            b.mul(iArrCreate3, iArrCreate7, iArrCreate3);
            b.mul(iArrCreate2, iArrCreate5, iArrCreate2);
            b.apm(iArrCreate6, iArrCreate4, iArrCreate4, iArrCreate5);
            b.sqr(iArrCreate4, iArrCreate4);
            b.sqr(iArrCreate5, iArrCreate5);
            b.mul(iArrCreate5, iArrCreate, iArrCreate5);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            b.cswap(i16, iArrCreate2, iArrCreate4);
            b.cswap(i16, iArrCreate3, iArrCreate5);
            if (i13 < 3) {
                break;
            } else {
                i14 = i15;
            }
        }
        for (int i17 = 0; i17 < 3; i17++) {
            c(iArrCreate2, iArrCreate3);
        }
        b.inv(iArrCreate3, iArrCreate3);
        b.mul(iArrCreate2, iArrCreate3, iArrCreate2);
        b.normalize(iArrCreate2);
        b.encode(iArrCreate2, bArr3, i12);
    }

    public static void scalarMultBase(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArrCreate = b.create();
        int[] iArrCreate2 = b.create();
        gh.b.scalarMultBaseYZ(C0375a.f24889a, bArr, i10, iArrCreate, iArrCreate2);
        b.apm(iArrCreate2, iArrCreate, iArrCreate, iArrCreate2);
        b.inv(iArrCreate2, iArrCreate2);
        b.mul(iArrCreate, iArrCreate2, iArrCreate);
        b.normalize(iArrCreate);
        b.encode(iArrCreate, bArr2, i11);
    }
}
