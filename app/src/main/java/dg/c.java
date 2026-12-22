package dg;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.r;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class c implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f24202l = new byte[15];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.crypto.engines.b f24203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f24204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f24205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f24206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f24207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f24208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f24209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f24210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f24211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f24213k;

    public c() {
        this(new cg.b());
    }

    public final void a() {
        int i10 = this.f24212j;
        if (i10 == 1) {
            this.f24212j = 2;
            return;
        }
        if (i10 != 2) {
            if (i10 == 4) {
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            }
            if (i10 == 5) {
                this.f24212j = 6;
            } else if (i10 != 6) {
                throw new IllegalStateException();
            }
        }
    }

    public final void b() {
        int i10;
        switch (this.f24212j) {
            case 1:
            case 2:
                i10 = 3;
                break;
            case 3:
            case 7:
                return;
            case 4:
                throw new IllegalStateException("ChaCha20Poly1305 cannot be reused for encryption");
            case 5:
            case 6:
                i10 = 7;
                break;
            default:
                throw new IllegalStateException();
        }
        c(i10);
    }

    public final void c(int i10) {
        g(this.f24210h);
        this.f24212j = i10;
    }

    public final void d(int i10) {
        g(this.f24211i);
        byte[] bArr = new byte[16];
        n.longToLittleEndian(this.f24210h, bArr, 0);
        n.longToLittleEndian(this.f24211i, bArr, 8);
        this.f24204b.update(bArr, 0, 16);
        this.f24204b.doFinal(this.f24208f, 0);
        this.f24212j = i10;
    }

    @Override // dg.a
    public int doFinal(byte[] bArr, int i10) throws InvalidCipherTextException, IllegalStateException {
        int i11;
        int i12;
        if (bArr == null) {
            throw new NullPointerException("'out' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        b();
        org.bouncycastle.util.a.clear(this.f24208f);
        int i13 = this.f24212j;
        if (i13 == 3) {
            int i14 = this.f24213k;
            int i15 = i14 + 16;
            if (i10 > bArr.length - i15) {
                throw new OutputLengthException("Output buffer too short");
            }
            if (i14 > 0) {
                h(this.f24207e, 0, i14, bArr, i10);
                this.f24204b.update(bArr, i10, this.f24213k);
            }
            d(4);
            System.arraycopy(this.f24208f, 0, bArr, this.f24213k + i10, 16);
            i11 = i15;
        } else {
            if (i13 != 7) {
                throw new IllegalStateException();
            }
            int i16 = this.f24213k;
            if (i16 < 16) {
                throw new InvalidCipherTextException("data too short");
            }
            int i17 = i16 - 16;
            if (i10 > bArr.length - i17) {
                throw new OutputLengthException("Output buffer too short");
            }
            if (i17 > 0) {
                this.f24204b.update(this.f24207e, 0, i17);
                i12 = i17;
                h(this.f24207e, 0, i12, bArr, i10);
            } else {
                i12 = i17;
            }
            d(8);
            if (!org.bouncycastle.util.a.constantTimeAreEqual(16, this.f24208f, 0, this.f24207e, i12)) {
                throw new InvalidCipherTextException("mac check in ChaCha20Poly1305 failed");
            }
            i11 = i12;
        }
        i(false, true);
        return i11;
    }

    public final long e(long j10, int i10, long j11) {
        long j12 = i10;
        if (j10 - Long.MIN_VALUE <= (j11 - j12) - Long.MIN_VALUE) {
            return j10 + j12;
        }
        throw new IllegalStateException("Limit exceeded");
    }

    public final void f() {
        byte[] bArr = new byte[64];
        try {
            this.f24203a.processBytes(bArr, 0, 64, bArr, 0);
            this.f24204b.init(new l0(bArr, 0, 32));
        } finally {
            org.bouncycastle.util.a.clear(bArr);
        }
    }

    public final void g(long j10) {
        int i10 = ((int) j10) & 15;
        if (i10 != 0) {
            this.f24204b.update(f24202l, 0, 16 - i10);
        }
    }

    @Override // dg.a
    public String getAlgorithmName() {
        return "ChaCha20Poly1305";
    }

    @Override // dg.a
    public byte[] getMac() {
        return org.bouncycastle.util.a.clone(this.f24208f);
    }

    @Override // dg.a
    public int getOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.f24213k;
        int i11 = this.f24212j;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return iMax + 16;
        }
        if (i11 == 5 || i11 == 6 || i11 == 7) {
            return Math.max(0, iMax - 16);
        }
        throw new IllegalStateException();
    }

    @Override // dg.a
    public int getUpdateOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.f24213k;
        int i11 = this.f24212j;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            if (i11 != 5 && i11 != 6 && i11 != 7) {
                throw new IllegalStateException();
            }
            iMax = Math.max(0, iMax - 16);
        }
        return iMax - (iMax % 64);
    }

    public final void h(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i12 > bArr2.length - i11) {
            throw new OutputLengthException("Output buffer too short");
        }
        this.f24203a.processBytes(bArr, i10, i11, bArr2, i12);
        this.f24211i = e(this.f24211i, i11, 274877906880L);
    }

    public final void i(boolean z10, boolean z11) {
        org.bouncycastle.util.a.clear(this.f24207e);
        if (z10) {
            org.bouncycastle.util.a.clear(this.f24208f);
        }
        this.f24210h = 0L;
        this.f24211i = 0L;
        this.f24213k = 0;
        switch (this.f24212j) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.f24212j = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.f24212j = 5;
                break;
            default:
                throw new IllegalStateException();
        }
        if (z11) {
            this.f24203a.reset();
        }
        f();
        byte[] bArr = this.f24209g;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }

    @Override // dg.a
    public void init(boolean z10, f fVar) throws IllegalArgumentException {
        p0 p0Var;
        l0 key;
        byte[] iv;
        if (fVar instanceof eg.a) {
            eg.a aVar = (eg.a) fVar;
            int macSize = aVar.getMacSize();
            if (128 != macSize) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + macSize);
            }
            key = aVar.getKey();
            iv = aVar.getNonce();
            p0Var = new p0(key, iv);
            this.f24209g = aVar.getAssociatedText();
        } else {
            if (!(fVar instanceof p0)) {
                throw new IllegalArgumentException("invalid parameters passed to ChaCha20Poly1305");
            }
            p0Var = (p0) fVar;
            key = (l0) p0Var.getParameters();
            iv = p0Var.getIV();
            this.f24209g = null;
        }
        if (key == null) {
            if (this.f24212j == 0) {
                throw new IllegalArgumentException("Key must be specified in initial init");
            }
        } else if (32 != key.getKeyLength()) {
            throw new IllegalArgumentException("Key must be 256 bits");
        }
        if (iv == null || 12 != iv.length) {
            throw new IllegalArgumentException("Nonce must be 96 bits");
        }
        if (this.f24212j != 0 && z10 && org.bouncycastle.util.a.areEqual(this.f24206d, iv) && (key == null || org.bouncycastle.util.a.areEqual(this.f24205c, key.getKey()))) {
            throw new IllegalArgumentException("cannot reuse nonce for ChaCha20Poly1305 encryption");
        }
        if (key != null) {
            key.copyTo(this.f24205c, 0, 32);
        }
        System.arraycopy(iv, 0, this.f24206d, 0, 12);
        this.f24203a.init(true, p0Var);
        this.f24212j = z10 ? 1 : 5;
        i(true, false);
    }

    @Override // dg.a
    public void processAADByte(byte b10) {
        a();
        this.f24210h = e(this.f24210h, 1, -1L);
        this.f24204b.update(b10);
    }

    @Override // dg.a
    public void processAADBytes(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i10 > bArr.length - i11) {
            throw new DataLengthException("Input buffer too short");
        }
        a();
        if (i11 > 0) {
            this.f24210h = e(this.f24210h, i11, -1L);
            this.f24204b.update(bArr, i10, i11);
        }
    }

    @Override // dg.a
    public int processByte(byte b10, byte[] bArr, int i10) throws DataLengthException {
        b();
        int i11 = this.f24212j;
        if (i11 == 3) {
            byte[] bArr2 = this.f24207e;
            int i12 = this.f24213k;
            bArr2[i12] = b10;
            int i13 = i12 + 1;
            this.f24213k = i13;
            if (i13 != 64) {
                return 0;
            }
            h(bArr2, 0, 64, bArr, i10);
            this.f24204b.update(bArr, i10, 64);
            this.f24213k = 0;
            return 64;
        }
        if (i11 != 7) {
            throw new IllegalStateException();
        }
        byte[] bArr3 = this.f24207e;
        int i14 = this.f24213k;
        bArr3[i14] = b10;
        int i15 = i14 + 1;
        this.f24213k = i15;
        if (i15 != bArr3.length) {
            return 0;
        }
        this.f24204b.update(bArr3, 0, 64);
        h(this.f24207e, 0, 64, bArr, i10);
        byte[] bArr4 = this.f24207e;
        System.arraycopy(bArr4, 64, bArr4, 0, 16);
        this.f24213k = 16;
        return 64;
    }

    @Override // dg.a
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        int i13;
        int i14;
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i10 > bArr.length - i11) {
            throw new DataLengthException("Input buffer too short");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        b();
        int i15 = this.f24212j;
        if (i15 != 3) {
            if (i15 != 7) {
                throw new IllegalStateException();
            }
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                byte[] bArr3 = this.f24207e;
                int i18 = this.f24213k;
                bArr3[i18] = bArr[i10 + i17];
                int i19 = i18 + 1;
                this.f24213k = i19;
                if (i19 == bArr3.length) {
                    this.f24204b.update(bArr3, 0, 64);
                    h(this.f24207e, 0, 64, bArr2, i12 + i16);
                    byte[] bArr4 = this.f24207e;
                    System.arraycopy(bArr4, 64, bArr4, 0, 16);
                    this.f24213k = 16;
                    i16 += 64;
                }
            }
            return i16;
        }
        if (this.f24213k != 0) {
            while (i11 > 0) {
                i11--;
                byte[] bArr5 = this.f24207e;
                int i20 = this.f24213k;
                int i21 = i10 + 1;
                bArr5[i20] = bArr[i10];
                int i22 = i20 + 1;
                this.f24213k = i22;
                if (i22 == 64) {
                    h(bArr5, 0, 64, bArr2, i12);
                    this.f24204b.update(bArr2, i12, 64);
                    this.f24213k = 0;
                    i14 = 64;
                    i13 = i21;
                    break;
                }
                i10 = i21;
            }
            i13 = i10;
            i14 = 0;
        } else {
            i13 = i10;
            i14 = 0;
        }
        while (i11 >= 64) {
            int i23 = i12 + i14;
            h(bArr, i13, 64, bArr2, i23);
            this.f24204b.update(bArr2, i23, 64);
            i13 += 64;
            i11 -= 64;
            i14 += 64;
        }
        if (i11 > 0) {
            System.arraycopy(bArr, i13, this.f24207e, 0, i11);
            this.f24213k = i11;
        }
        return i14;
    }

    @Override // dg.a
    public void reset() {
        i(true, true);
    }

    public c(r rVar) {
        this.f24205c = new byte[32];
        this.f24206d = new byte[12];
        this.f24207e = new byte[80];
        this.f24208f = new byte[16];
        this.f24212j = 0;
        if (rVar == null) {
            throw new NullPointerException("'poly1305' cannot be null");
        }
        if (16 != rVar.getMacSize()) {
            throw new IllegalArgumentException("'poly1305' must be a 128-bit MAC");
        }
        this.f24203a = new org.bouncycastle.crypto.engines.b();
        this.f24204b = rVar;
    }
}
