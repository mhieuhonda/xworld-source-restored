package eg;

import gh.b;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends b {
    public static final int KEY_SIZE = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.h f24518b;

    public x(b.h hVar) {
        super(false);
        if (hVar == null) {
            throw new NullPointerException("'publicPoint' cannot be null");
        }
        this.f24518b = hVar;
    }

    public static b.h a(byte[] bArr, int i10) {
        b.h hVarValidatePublicKeyPartialExport = gh.b.validatePublicKeyPartialExport(bArr, i10);
        if (hVarValidatePublicKeyPartialExport != null) {
            return hVarValidatePublicKeyPartialExport;
        }
        throw new IllegalArgumentException("invalid public key");
    }

    private static byte[] b(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void encode(byte[] bArr, int i10) {
        gh.b.encodePublicPoint(this.f24518b, bArr, i10);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[32];
        encode(bArr, 0);
        return bArr;
    }

    public boolean verify(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        if (i10 == 0) {
            if (bArr == null) {
                return gh.b.verify(bArr3, i13, this.f24518b, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i10 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return gh.b.verify(bArr3, i13, this.f24518b, bArr, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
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
        if (64 == i12) {
            return gh.b.verifyPrehash(bArr3, i13, this.f24518b, bArr, bArr2, i11);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public x(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[32];
        if (32 != oi.a.readFully(inputStream, bArr)) {
            throw new EOFException("EOF encountered in middle of Ed25519 public key");
        }
        this.f24518b = a(bArr, 0);
    }

    public x(byte[] bArr) {
        this(b(bArr), 0);
    }

    public x(byte[] bArr, int i10) {
        super(false);
        this.f24518b = a(bArr, i10);
    }
}
