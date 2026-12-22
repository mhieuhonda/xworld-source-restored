package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 extends b {
    public static final int KEY_SIZE = 56;
    public static final int SECRET_SIZE = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24517b;

    public w0(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[56];
        this.f24517b = bArr;
        if (56 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X448 private key");
        }
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length == 56) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24517b, 0, bArr, i10, 56);
    }

    public x0 generatePublicKey() {
        byte[] bArr = new byte[56];
        fh.c.generatePublicKey(this.f24517b, 0, bArr, 0);
        return new x0(bArr, 0);
    }

    public void generateSecret(x0 x0Var, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[56];
        x0Var.encode(bArr2, 0);
        if (!fh.c.calculateAgreement(this.f24517b, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X448 agreement failed");
        }
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24517b);
    }

    public w0(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[56];
        this.f24517b = bArr;
        fh.c.generatePrivateKey(secureRandom, bArr);
    }

    public w0(byte[] bArr) {
        this(a(bArr), 0);
    }

    public w0(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.f24517b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 56);
    }
}
