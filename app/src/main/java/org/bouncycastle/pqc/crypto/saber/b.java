package org.bouncycastle.pqc.crypto.saber;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.pqc.crypto.saber.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public static final int SABER_EP = 10;
    public static final int SABER_N = 256;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f36070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f36073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f36074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f36075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f36076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f36077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h f36078s;
    protected final g symmetric;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f36079t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f36080u;
    protected final boolean usingEffectiveMasking;

    public b(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        this.f36075p = i11;
        this.f36080u = z10;
        this.usingEffectiveMasking = z11;
        this.f36060a = i10;
        if (i10 == 2) {
            this.f36061b = 10;
            this.f36062c = 3;
        } else {
            if (i10 == 3) {
                this.f36061b = 8;
                i12 = 4;
            } else {
                i12 = 6;
                this.f36061b = 6;
            }
            this.f36062c = i12;
        }
        this.symmetric = z10 ? new g.a() : new g.b();
        if (z11) {
            this.f36064e = 12;
            this.f36063d = 64;
        } else {
            this.f36064e = 13;
            this.f36063d = (this.f36061b * 256) / 8;
        }
        int i13 = this.f36064e;
        int i14 = (i13 * 256) / 8;
        this.f36065f = i14;
        int i15 = i14 * i10;
        this.f36066g = i15;
        this.f36067h = kh.a.DilithiumPolyT1PackedBytes;
        int i16 = i10 * kh.a.DilithiumPolyT1PackedBytes;
        this.f36068i = i16;
        int i17 = this.f36062c;
        int i18 = (i17 * 256) / 8;
        this.f36069j = i18;
        int i19 = i16 + 32;
        this.f36070k = i19;
        this.f36071l = i15;
        this.f36072m = i19;
        this.f36073n = i15 + i19 + 64;
        this.f36074o = i16 + i18;
        this.f36076q = 1 << (i13 - 11);
        this.f36077r = (256 - (1 << (9 - i17))) + (1 << (i13 - 11));
        this.f36078s = new h(this);
        this.f36079t = new a(this);
    }

    public static void a(byte[] bArr, byte[] bArr2, int i10, int i11, byte b10) {
        byte b11 = (byte) (-b10);
        for (int i12 = 0; i12 < i11; i12++) {
            byte b12 = bArr[i12];
            bArr[i12] = (byte) (b12 ^ ((bArr2[i12 + i10] ^ b12) & b11));
        }
    }

    public static int e(byte[] bArr, byte[] bArr2, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 |= (long) (bArr[i11] ^ bArr2[i11]);
        }
        return (int) ((-j10) >>> 63);
    }

    public final void b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = {this.f36060a, 256};
        Class cls = Short.TYPE;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, iArr);
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        short[] sArr3 = new short[256];
        short[] sArr4 = new short[256];
        this.f36078s.BS2POLVECq(bArr, 0, sArr);
        this.f36078s.BS2POLVECp(bArr2, sArr2);
        this.f36079t.InnerProd(sArr2, sArr, sArr3);
        this.f36078s.BS2POLT(bArr2, this.f36068i, sArr4);
        for (int i10 = 0; i10 < 256; i10++) {
            sArr3[i10] = (short) ((((sArr3[i10] + this.f36077r) - (sArr4[i10] << (10 - this.f36062c))) & 65535) >> 9);
        }
        this.f36078s.POLmsg2BS(bArr3, sArr3);
    }

    public final void c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int i10 = this.f36060a;
        int[] iArr = {i10, i10, 256};
        Class cls = Short.TYPE;
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) cls, iArr);
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        short[] sArr5 = new short[256];
        short[] sArr6 = new short[256];
        this.f36079t.GenMatrix(sArr, org.bouncycastle.util.a.copyOfRange(bArr3, this.f36068i, bArr3.length));
        this.f36079t.GenSecret(sArr2, bArr2);
        this.f36079t.MatrixVectorMul(sArr, sArr2, sArr3, 0);
        for (int i11 = 0; i11 < this.f36060a; i11++) {
            for (int i12 = 0; i12 < 256; i12++) {
                short[] sArr7 = sArr3[i11];
                sArr7[i12] = (short) (((sArr7[i12] + this.f36076q) & 65535) >>> (this.f36064e - 10));
            }
        }
        this.f36078s.POLVECp2BS(bArr4, sArr3);
        this.f36078s.BS2POLVECp(bArr3, sArr4);
        this.f36079t.InnerProd(sArr4, sArr2, sArr6);
        this.f36078s.BS2POLmsg(bArr, sArr5);
        for (int i13 = 0; i13 < 256; i13++) {
            sArr6[i13] = (short) ((((sArr6[i13] - (sArr5[i13] << 9)) + this.f36076q) & 65535) >>> (10 - this.f36062c));
        }
        this.f36078s.POLT2BS(bArr4, this.f36068i, sArr6);
    }

    public int crypto_kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[this.f36074o];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[64];
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr3, this.f36071l, bArr3.length);
        b(bArr3, bArr2, bArr5);
        for (int i10 = 0; i10 < 32; i10++) {
            bArr5[i10 + 32] = bArr3[(this.f36073n - 64) + i10];
        }
        this.symmetric.a(bArr6, bArr5);
        c(bArr5, org.bouncycastle.util.a.copyOfRange(bArr6, 32, 64), bArrCopyOfRange, bArr4);
        int iE = e(bArr2, bArr4, this.f36074o);
        this.symmetric.b(bArr6, bArr2, 32);
        a(bArr6, bArr3, this.f36073n - 32, 32, (byte) iE);
        byte[] bArr7 = new byte[32];
        this.symmetric.b(bArr7, bArr6, 0);
        System.arraycopy(bArr7, 0, bArr, 0, this.f36075p / 8);
        return 0;
    }

    public int crypto_kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        byte[] bArr4 = new byte[64];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        secureRandom.nextBytes(bArr6);
        this.symmetric.b(bArr6, bArr6, 0);
        System.arraycopy(bArr6, 0, bArr5, 0, 32);
        this.symmetric.b(bArr5, bArr3, 32);
        this.symmetric.a(bArr4, bArr5);
        c(bArr5, org.bouncycastle.util.a.copyOfRange(bArr4, 32, 64), bArr3, bArr);
        this.symmetric.b(bArr4, bArr, 32);
        byte[] bArr7 = new byte[32];
        this.symmetric.b(bArr7, bArr4, 0);
        System.arraycopy(bArr7, 0, bArr2, 0, this.f36075p / 8);
        return 0;
    }

    public int crypto_kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        d(bArr, bArr2, secureRandom);
        for (int i10 = 0; i10 < this.f36070k; i10++) {
            bArr2[this.f36071l + i10] = bArr[i10];
        }
        this.symmetric.b(bArr2, bArr, this.f36073n - 64);
        byte[] bArr3 = new byte[32];
        secureRandom.nextBytes(bArr3);
        System.arraycopy(bArr3, 0, bArr2, this.f36073n - 32, 32);
        return 0;
    }

    public final void d(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        int i10 = this.f36060a;
        int[] iArr = {i10, i10, 256};
        Class cls = Short.TYPE;
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) cls, iArr);
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, this.f36060a, 256);
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        secureRandom.nextBytes(bArr3);
        this.symmetric.c(bArr3, bArr3, 32, 32);
        secureRandom.nextBytes(bArr4);
        this.f36079t.GenMatrix(sArr, bArr3);
        this.f36079t.GenSecret(sArr2, bArr4);
        this.f36079t.MatrixVectorMul(sArr, sArr2, sArr3, 1);
        for (int i11 = 0; i11 < this.f36060a; i11++) {
            for (int i12 = 0; i12 < 256; i12++) {
                short[] sArr4 = sArr3[i11];
                sArr4[i12] = (short) (((sArr4[i12] + this.f36076q) & 65535) >>> (this.f36064e - 10));
            }
        }
        this.f36078s.POLVECq2BS(bArr2, sArr2);
        this.f36078s.POLVECp2BS(bArr, sArr3);
        System.arraycopy(bArr3, 0, bArr, this.f36068i, 32);
    }

    public int getCipherTextSize() {
        return this.f36074o;
    }

    public int getPrivateKeySize() {
        return this.f36073n;
    }

    public int getPublicKeySize() {
        return this.f36072m;
    }

    public int getSABER_EP() {
        return 10;
    }

    public int getSABER_ET() {
        return this.f36062c;
    }

    public int getSABER_KEYBYTES() {
        return 32;
    }

    public int getSABER_L() {
        return this.f36060a;
    }

    public int getSABER_MU() {
        return this.f36061b;
    }

    public int getSABER_N() {
        return 256;
    }

    public int getSABER_NOISE_SEEDBYTES() {
        return 32;
    }

    public int getSABER_POLYBYTES() {
        return this.f36065f;
    }

    public int getSABER_POLYCOINBYTES() {
        return this.f36063d;
    }

    public int getSABER_POLYVECBYTES() {
        return this.f36066g;
    }

    public int getSABER_SEEDBYTES() {
        return 32;
    }

    public int getSessionKeySize() {
        return this.f36075p / 8;
    }

    public h getUtils() {
        return this.f36078s;
    }
}
