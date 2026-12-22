package eg;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 extends b {
    public static final int KEY_SIZE = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24519b;

    public x0(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[56];
        this.f24519b = bArr;
        if (56 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of X448 public key");
        }
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length == 56) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public void encode(byte[] bArr, int i10) {
        System.arraycopy(this.f24519b, 0, bArr, i10, 56);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f24519b);
    }

    public x0(byte[] bArr) {
        this(a(bArr), 0);
    }

    public x0(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[56];
        this.f24519b = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 56);
    }
}
