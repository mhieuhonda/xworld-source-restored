package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 extends b {
    public static final int KEY_SIZE = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24514b;

    public v0(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[32];
        this.f24514b = bArr;
        if (32 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X25519 public key");
        }
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24514b, 0, bArr, i10, 32);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24514b);
    }

    public v0(byte[] bArr) {
        this(a(bArr), 0);
    }

    public v0(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[32];
        this.f24514b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
