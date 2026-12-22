package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 extends b {
    public static final int KEY_SIZE = 32;
    public static final int SECRET_SIZE = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24513b;

    public u0(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.f24513b = bArr;
        if (32 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X25519 private key");
        }
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24513b, 0, bArr, i10, 32);
    }

    public v0 generatePublicKey() {
        byte[] bArr = new byte[32];
        fh.a.generatePublicKey(this.f24513b, 0, bArr, 0);
        return new v0(bArr, 0);
    }

    public void generateSecret(v0 v0Var, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[32];
        v0Var.encode(bArr2, 0);
        if (!fh.a.calculateAgreement(this.f24513b, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X25519 agreement failed");
        }
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24513b);
    }

    public u0(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f24513b = bArr;
        fh.a.generatePrivateKey(secureRandom, bArr);
    }

    public u0(byte[] bArr) {
        this(a(bArr), 0);
    }

    public u0(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f24513b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
