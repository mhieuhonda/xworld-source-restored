package xg;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes7.dex */
public class d extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Signature f47731a;

    public d(Signature signature) {
        this.f47731a = signature;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        try {
            this.f47731a.update((byte) i10);
        } catch (SignatureException e10) {
            throw f.ioException(e10.getMessage(), e10);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f47731a.update(bArr);
        } catch (SignatureException e10) {
            throw f.ioException(e10.getMessage(), e10);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.f47731a.update(bArr, i10, i11);
        } catch (SignatureException e10) {
            throw f.ioException(e10.getMessage(), e10);
        }
    }
}
