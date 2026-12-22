package org.bouncycastle.crypto.digests;

import com.google.common.base.Ascii;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public class a implements p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final long[] f35172v = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[][] f35173w = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI}, new byte[]{Ascii.SO, 10, 4, 8, 9, Ascii.SI, Ascii.CR, 6, 1, Ascii.FF, 0, 2, Ascii.VT, 7, 5, 3}, new byte[]{Ascii.VT, 8, Ascii.FF, 0, 5, 2, Ascii.SI, Ascii.CR, 10, Ascii.SO, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, Ascii.CR, Ascii.FF, Ascii.VT, Ascii.SO, 2, 6, 5, 10, 4, 0, Ascii.SI, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, Ascii.SI, Ascii.SO, 1, Ascii.VT, Ascii.FF, 6, 8, 3, Ascii.CR}, new byte[]{2, Ascii.FF, 6, 10, 0, Ascii.VT, 8, 3, 4, Ascii.CR, 7, 5, Ascii.SI, Ascii.SO, 1, 9}, new byte[]{Ascii.FF, 5, 1, Ascii.SI, Ascii.SO, Ascii.CR, 4, 10, 0, 7, 6, 3, 9, 2, 8, Ascii.VT}, new byte[]{Ascii.CR, Ascii.VT, 7, Ascii.SO, Ascii.FF, 1, 3, 9, 5, 0, Ascii.SI, 4, 8, 6, 2, 10}, new byte[]{6, Ascii.SI, Ascii.SO, 9, Ascii.VT, 3, 0, 8, Ascii.FF, 2, Ascii.CR, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, Ascii.SI, Ascii.VT, 9, Ascii.SO, 3, Ascii.FF, Ascii.CR, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI}, new byte[]{Ascii.SO, 10, 4, 8, 9, Ascii.SI, Ascii.CR, 6, 1, Ascii.FF, 0, 2, Ascii.VT, 7, 5, 3}};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f35174x = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f35177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f35178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f35179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f35186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f35187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f35188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long[] f35189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long[] f35190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f35191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f35192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f35193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f35194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CryptoServicePurpose f35195u;

    public a() {
        this(512, CryptoServicePurpose.ANY);
    }

    public final void a(long j10, long j11, int i10, int i11, int i12, int i13) {
        long[] jArr = this.f35189o;
        long j12 = jArr[i10] + jArr[i11] + j10;
        jArr[i10] = j12;
        jArr[i13] = org.bouncycastle.util.k.rotateRight(jArr[i13] ^ j12, 32);
        long[] jArr2 = this.f35189o;
        long j13 = jArr2[i12] + jArr2[i13];
        jArr2[i12] = j13;
        jArr2[i11] = org.bouncycastle.util.k.rotateRight(j13 ^ jArr2[i11], 24);
        long[] jArr3 = this.f35189o;
        long j14 = jArr3[i10] + jArr3[i11] + j11;
        jArr3[i10] = j14;
        jArr3[i13] = org.bouncycastle.util.k.rotateRight(jArr3[i13] ^ j14, 16);
        long[] jArr4 = this.f35189o;
        long j15 = jArr4[i12] + jArr4[i13];
        jArr4[i12] = j15;
        jArr4[i11] = org.bouncycastle.util.k.rotateRight(j15 ^ jArr4[i11], 63);
    }

    public final void b(byte[] bArr, int i10) {
        d();
        long[] jArr = new long[16];
        org.bouncycastle.util.n.littleEndianToLong(bArr, i10, jArr);
        int i11 = 0;
        for (int i12 = 0; i12 < f35174x; i12++) {
            byte[][] bArr2 = f35173w;
            byte[] bArr3 = bArr2[i12];
            a(jArr[bArr3[0]], jArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i12];
            a(jArr[bArr4[2]], jArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i12];
            a(jArr[bArr5[4]], jArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i12];
            a(jArr[bArr6[6]], jArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i12];
            a(jArr[bArr7[8]], jArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i12];
            a(jArr[bArr8[10]], jArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i12];
            a(jArr[bArr9[12]], jArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i12];
            a(jArr[bArr10[14]], jArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.f35190p;
            if (i11 >= jArr2.length) {
                return;
            }
            long j10 = jArr2[i11];
            long[] jArr3 = this.f35189o;
            jArr2[i11] = (j10 ^ jArr3[i11]) ^ jArr3[i11 + 8];
            i11++;
        }
    }

    public final void c() {
        if (this.f35190p == null) {
            long[] jArr = {jArr[0] ^ ((long) ((this.f35175a | (this.f35176b << 8)) | (((this.f35180f << 16) | (this.f35181g << 24)) | (this.f35182h << 32)))), jArr[1] ^ this.f35183i, jArr[2] ^ ((long) (this.f35184j | (this.f35185k << 8))), jArr[3], j, jArr[5], 0, 0};
            this.f35190p = jArr;
            long[] jArr2 = f35172v;
            long j10 = jArr2[4];
            byte[] bArr = this.f35177c;
            if (bArr != null) {
                jArr[4] = j10 ^ org.bouncycastle.util.n.littleEndianToLong(bArr, 0);
                long[] jArr3 = this.f35190p;
                jArr3[5] = jArr3[5] ^ org.bouncycastle.util.n.littleEndianToLong(this.f35177c, 8);
            }
            long[] jArr4 = this.f35190p;
            long j11 = jArr2[6];
            jArr4[6] = j11;
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.f35178d;
            if (bArr2 != null) {
                jArr4[6] = org.bouncycastle.util.n.littleEndianToLong(bArr2, 0) ^ j11;
                long[] jArr5 = this.f35190p;
                jArr5[7] = jArr5[7] ^ org.bouncycastle.util.n.littleEndianToLong(this.f35178d, 8);
            }
        }
    }

    public void clearKey() {
        byte[] bArr = this.f35179e;
        if (bArr != null) {
            org.bouncycastle.util.a.fill(bArr, (byte) 0);
            org.bouncycastle.util.a.fill(this.f35187m, (byte) 0);
        }
    }

    public void clearSalt() {
        byte[] bArr = this.f35177c;
        if (bArr != null) {
            org.bouncycastle.util.a.fill(bArr, (byte) 0);
        }
    }

    public final void d() {
        long[] jArr = this.f35190p;
        System.arraycopy(jArr, 0, this.f35189o, 0, jArr.length);
        long[] jArr2 = f35172v;
        System.arraycopy(jArr2, 0, this.f35189o, this.f35190p.length, 4);
        long[] jArr3 = this.f35189o;
        jArr3[12] = this.f35191q ^ jArr2[4];
        jArr3[13] = this.f35192r ^ jArr2[5];
        jArr3[14] = this.f35193s ^ jArr2[6];
        jArr3[15] = this.f35194t ^ jArr2[7];
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        if (i10 > bArr.length - this.f35175a) {
            throw new OutputLengthException("output buffer too short");
        }
        this.f35193s = -1L;
        if (this.f35186l) {
            this.f35194t = -1L;
        }
        long j10 = this.f35191q;
        int i11 = this.f35188n;
        long j11 = j10 + ((long) i11);
        this.f35191q = j11;
        if (i11 > 0 && j11 == 0) {
            this.f35192r++;
        }
        b(this.f35187m, 0);
        org.bouncycastle.util.a.fill(this.f35187m, (byte) 0);
        org.bouncycastle.util.a.fill(this.f35189o, 0L);
        int i12 = this.f35175a;
        int i13 = i12 >>> 3;
        int i14 = i12 & 7;
        org.bouncycastle.util.n.longToLittleEndian(this.f35190p, 0, i13, bArr, i10);
        if (i14 > 0) {
            byte[] bArr2 = new byte[8];
            org.bouncycastle.util.n.longToLittleEndian(this.f35190p[i13], bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, (i10 + this.f35175a) - i14, i14);
        }
        org.bouncycastle.util.a.fill(this.f35190p, 0L);
        reset();
        return this.f35175a;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "BLAKE2b";
    }

    @Override // org.bouncycastle.crypto.p
    public int getByteLength() {
        return 128;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return this.f35175a;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void reset() {
        this.f35188n = 0;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35186l = false;
        this.f35190p = null;
        org.bouncycastle.util.a.fill(this.f35187m, (byte) 0);
        byte[] bArr = this.f35179e;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.f35187m, 0, bArr.length);
            this.f35188n = 128;
        }
        c();
    }

    public void setAsLastNode() {
        this.f35186l = true;
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte b10) {
        int i10 = this.f35188n;
        if (128 - i10 != 0) {
            this.f35187m[i10] = b10;
            this.f35188n = i10 + 1;
            return;
        }
        long j10 = this.f35191q + 128;
        this.f35191q = j10;
        if (j10 == 0) {
            this.f35192r++;
        }
        b(this.f35187m, 0);
        org.bouncycastle.util.a.fill(this.f35187m, (byte) 0);
        this.f35187m[0] = b10;
        this.f35188n = 1;
    }

    public a(int i10) {
        this(i10, CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public void update(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || i11 == 0) {
            return;
        }
        int i13 = this.f35188n;
        if (i13 != 0) {
            i12 = 128 - i13;
            if (i12 >= i11) {
                System.arraycopy(bArr, i10, this.f35187m, i13, i11);
                this.f35188n += i11;
            }
            System.arraycopy(bArr, i10, this.f35187m, i13, i12);
            long j10 = this.f35191q + 128;
            this.f35191q = j10;
            if (j10 == 0) {
                this.f35192r++;
            }
            b(this.f35187m, 0);
            this.f35188n = 0;
            org.bouncycastle.util.a.fill(this.f35187m, (byte) 0);
        } else {
            i12 = 0;
        }
        int i14 = i11 + i10;
        int i15 = i14 - 128;
        int i16 = i10 + i12;
        while (i16 < i15) {
            long j11 = this.f35191q + 128;
            this.f35191q = j11;
            if (j11 == 0) {
                this.f35192r++;
            }
            b(bArr, i16);
            i16 += 128;
        }
        i11 = i14 - i16;
        System.arraycopy(bArr, i16, this.f35187m, 0, i11);
        this.f35188n += i11;
    }

    public a(int i10, CryptoServicePurpose cryptoServicePurpose) {
        this.f35175a = 64;
        this.f35176b = 0;
        this.f35177c = null;
        this.f35178d = null;
        this.f35179e = null;
        this.f35180f = 1;
        this.f35181g = 1;
        this.f35182h = 0;
        this.f35183i = 0L;
        this.f35184j = 0;
        this.f35185k = 0;
        this.f35186l = false;
        this.f35187m = null;
        this.f35188n = 0;
        this.f35189o = new long[16];
        this.f35190p = null;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35195u = cryptoServicePurpose;
        if (i10 < 8 || i10 > 512 || i10 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.f35187m = new byte[128];
        this.f35176b = 0;
        this.f35175a = i10 / 8;
        org.bouncycastle.crypto.i.checkConstraints(n.a(this, i10, cryptoServicePurpose));
        c();
    }

    public a(a aVar) {
        this.f35175a = 64;
        this.f35176b = 0;
        this.f35177c = null;
        this.f35178d = null;
        this.f35179e = null;
        this.f35180f = 1;
        this.f35181g = 1;
        this.f35182h = 0;
        this.f35183i = 0L;
        this.f35184j = 0;
        this.f35185k = 0;
        this.f35186l = false;
        this.f35187m = null;
        this.f35188n = 0;
        this.f35189o = new long[16];
        this.f35190p = null;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35188n = aVar.f35188n;
        this.f35187m = org.bouncycastle.util.a.clone(aVar.f35187m);
        this.f35176b = aVar.f35176b;
        this.f35179e = org.bouncycastle.util.a.clone(aVar.f35179e);
        this.f35175a = aVar.f35175a;
        this.f35190p = org.bouncycastle.util.a.clone(aVar.f35190p);
        this.f35178d = org.bouncycastle.util.a.clone(aVar.f35178d);
        this.f35177c = org.bouncycastle.util.a.clone(aVar.f35177c);
        this.f35191q = aVar.f35191q;
        this.f35192r = aVar.f35192r;
        this.f35193s = aVar.f35193s;
        this.f35195u = aVar.f35195u;
    }

    public a(byte[] bArr) {
        this(bArr, CryptoServicePurpose.ANY);
    }

    public a(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3) {
        this(bArr, i10, bArr2, bArr3, CryptoServicePurpose.ANY);
    }

    public a(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, CryptoServicePurpose cryptoServicePurpose) {
        this.f35175a = 64;
        this.f35176b = 0;
        this.f35177c = null;
        this.f35178d = null;
        this.f35179e = null;
        this.f35180f = 1;
        this.f35181g = 1;
        this.f35182h = 0;
        this.f35183i = 0L;
        this.f35184j = 0;
        this.f35185k = 0;
        this.f35186l = false;
        this.f35188n = 0;
        this.f35189o = new long[16];
        this.f35190p = null;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35195u = cryptoServicePurpose;
        this.f35187m = new byte[128];
        if (i10 < 1 || i10 > 64) {
            throw new IllegalArgumentException("Invalid digest length (required: 1 - 64)");
        }
        this.f35175a = i10;
        if (bArr2 != null) {
            if (bArr2.length != 16) {
                throw new IllegalArgumentException("salt length must be exactly 16 bytes");
            }
            byte[] bArr4 = new byte[16];
            this.f35177c = bArr4;
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
        }
        if (bArr3 != null) {
            if (bArr3.length != 16) {
                throw new IllegalArgumentException("personalization length must be exactly 16 bytes");
            }
            byte[] bArr5 = new byte[16];
            this.f35178d = bArr5;
            System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
        }
        if (bArr != null) {
            byte[] bArr6 = new byte[bArr.length];
            this.f35179e = bArr6;
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            if (bArr.length > 64) {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
            this.f35176b = bArr.length;
            System.arraycopy(bArr, 0, this.f35187m, 0, bArr.length);
            this.f35188n = 128;
        }
        org.bouncycastle.crypto.i.checkConstraints(n.a(this, i10 * 8, cryptoServicePurpose));
        c();
    }

    public a(byte[] bArr, CryptoServicePurpose cryptoServicePurpose) {
        this.f35175a = 64;
        this.f35176b = 0;
        this.f35177c = null;
        this.f35178d = null;
        this.f35179e = null;
        this.f35180f = 1;
        this.f35181g = 1;
        this.f35182h = 0;
        this.f35183i = 0L;
        this.f35184j = 0;
        this.f35185k = 0;
        this.f35186l = false;
        this.f35188n = 0;
        this.f35189o = new long[16];
        this.f35190p = null;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35187m = new byte[128];
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.f35179e = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            if (bArr.length > 64) {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
            this.f35176b = bArr.length;
            System.arraycopy(bArr, 0, this.f35187m, 0, bArr.length);
            this.f35188n = 128;
        }
        this.f35195u = cryptoServicePurpose;
        this.f35175a = 64;
        org.bouncycastle.crypto.i.checkConstraints(n.a(this, 64 * 8, cryptoServicePurpose));
        c();
    }

    public a(byte[] bArr, byte[] bArr2) {
        this.f35175a = 64;
        this.f35176b = 0;
        this.f35177c = null;
        this.f35178d = null;
        this.f35179e = null;
        this.f35180f = 1;
        this.f35181g = 1;
        this.f35182h = 0;
        this.f35183i = 0L;
        this.f35184j = 0;
        this.f35185k = 0;
        this.f35186l = false;
        this.f35188n = 0;
        this.f35189o = new long[16];
        this.f35190p = null;
        this.f35191q = 0L;
        this.f35192r = 0L;
        this.f35193s = 0L;
        this.f35194t = 0L;
        this.f35187m = new byte[128];
        this.f35195u = CryptoServicePurpose.ANY;
        this.f35175a = bArr2[0];
        this.f35176b = bArr2[1];
        this.f35180f = bArr2[2];
        this.f35181g = bArr2[3];
        this.f35182h = org.bouncycastle.util.n.littleEndianToInt(bArr2, 4);
        this.f35183i |= (long) org.bouncycastle.util.n.littleEndianToInt(bArr2, 8);
        this.f35184j = bArr2[16];
        this.f35185k = bArr2[17];
        c();
    }
}
