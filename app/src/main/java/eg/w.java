package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends b {
    public static final int KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f24516c;

    public w(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.f24515b = bArr;
        if (32 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed25519 private key");
        }
    }

    public static byte[] a(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24515b, 0, bArr, i10, 32);
    }

    public x generatePublicKey() {
        x xVar;
        synchronized (this.f24515b) {
            try {
                if (this.f24516c == null) {
                    this.f24516c = new x(gh.b.generatePublicKey(this.f24515b, 0));
                }
                xVar = this.f24516c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVar;
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24515b);
    }

    public void sign(int i10, x xVar, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        sign(i10, bArr, bArr2, i11, i12, bArr3, i13);
    }

    public w(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f24515b = bArr;
        gh.b.generatePrivateKey(secureRandom, bArr);
    }

    public void sign(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        byte[] bArr4 = new byte[32];
        generatePublicKey().encode(bArr4, 0);
        if (i10 == 0) {
            if (bArr != null) {
                throw new IllegalArgumentException("ctx");
            }
            gh.b.sign(this.f24515b, 0, bArr4, 0, bArr2, i11, i12, bArr3, i13);
            return;
        }
        if (i10 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            gh.b.sign(this.f24515b, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
            return;
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 != i12) {
            throw new IllegalArgumentException("msgLen");
        }
        gh.b.signPrehash(this.f24515b, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
    }

    public w(byte[] bArr) {
        this(a(bArr), 0);
    }

    public w(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f24515b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
