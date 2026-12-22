package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends b {
    public static final int KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f24521c;

    public y(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[57];
        this.f24520b = bArr;
        if (57 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed448 private key");
        }
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24520b, 0, bArr, i10, 57);
    }

    public z generatePublicKey() {
        z zVar;
        synchronized (this.f24520b) {
            try {
                if (this.f24521c == null) {
                    this.f24521c = new z(gh.c.generatePublicKey(this.f24520b, 0));
                }
                zVar = this.f24521c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zVar;
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24520b);
    }

    public void sign(int i10, z zVar, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        sign(i10, bArr, bArr2, i11, i12, bArr3, i13);
    }

    public y(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[57];
        this.f24520b = bArr;
        gh.c.generatePrivateKey(secureRandom, bArr);
    }

    public void sign(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        byte[] bArr4 = new byte[57];
        generatePublicKey().encode(bArr4, 0);
        if (i10 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            gh.c.sign(this.f24520b, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
            return;
        }
        if (i10 != 1) {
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
        gh.c.signPrehash(this.f24520b, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
    }

    public y(byte[] bArr) {
        this(a(bArr), 0);
    }

    public y(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[57];
        this.f24520b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 57);
    }
}
