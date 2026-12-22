package eg;

import gh.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends b {
    public static final int KEY_SIZE = 57;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.e f24522b;

    public z(c.e eVar) {
        super(false);
        if (eVar == null) {
            throw new NullPointerException("'publicPoint' cannot be null");
        }
        this.f24522b = eVar;
    }

    public static c.e a(byte[] bArr, int i10) {
        c.e eVarValidatePublicKeyPartialExport = gh.c.validatePublicKeyPartialExport(bArr, i10);
        if (eVarValidatePublicKeyPartialExport != null) {
            return eVarValidatePublicKeyPartialExport;
        }
        throw new IllegalArgumentException("invalid public key");
    }

    private static byte[] b(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public void encode(byte[] bArr, int i10) {
        gh.c.encodePublicPoint(this.f24522b, bArr, i10);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[57];
        encode(bArr, 0);
        return bArr;
    }

    public boolean verify(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        if (i10 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return gh.c.verify(bArr3, i13, this.f24522b, bArr, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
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
        if (64 == i12) {
            return gh.c.verifyPrehash(bArr3, i13, this.f24522b, bArr, bArr2, i11);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public z(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[57];
        if (57 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed448 public key");
        }
        this.f24522b = a(bArr, 0);
    }

    public z(byte[] bArr) {
        this(b(bArr), 0);
    }

    public z(byte[] bArr, int i10) {
        super(false);
        this.f24522b = a(bArr, i10);
    }
}
