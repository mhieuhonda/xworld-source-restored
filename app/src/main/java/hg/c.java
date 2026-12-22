package hg;

import eg.q0;
import eg.x;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.i;
import org.bouncycastle.crypto.w;

/* JADX INFO: loaded from: classes7.dex */
public class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f25503a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public eg.w f25505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f25506d;

    public static final class b extends ByteArrayOutputStream {
        public b() {
        }

        public synchronized byte[] a(eg.w wVar) {
            byte[] bArr;
            bArr = new byte[64];
            wVar.sign(0, null, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr, 0);
            reset();
            return bArr;
        }

        public synchronized boolean b(x xVar, byte[] bArr) {
            if (64 != bArr.length) {
                reset();
                return false;
            }
            boolean zVerify = xVar.verify(0, null, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr, 0);
            reset();
            return zVerify;
        }

        @Override // java.io.ByteArrayOutputStream
        public synchronized void reset() {
            org.bouncycastle.util.a.fill(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
            ((ByteArrayOutputStream) this).count = 0;
        }
    }

    @Override // org.bouncycastle.crypto.w
    public byte[] generateSignature() {
        eg.w wVar;
        if (!this.f25504b || (wVar = this.f25505c) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for signature generation.");
        }
        return this.f25503a.a(wVar);
    }

    @Override // org.bouncycastle.crypto.w
    public void init(boolean z10, org.bouncycastle.crypto.f fVar) {
        this.f25504b = z10;
        if (fVar instanceof q0) {
            fVar = ((q0) fVar).getParameters();
        }
        x xVar = null;
        if (z10) {
            this.f25505c = (eg.w) fVar;
        } else {
            this.f25505c = null;
            xVar = (x) fVar;
        }
        this.f25506d = xVar;
        i.checkConstraints(f.a("Ed25519", 128, fVar, z10));
        reset();
    }

    @Override // org.bouncycastle.crypto.w
    public void reset() {
        this.f25503a.reset();
    }

    @Override // org.bouncycastle.crypto.w
    public void update(byte b10) throws IOException {
        this.f25503a.write(b10);
    }

    @Override // org.bouncycastle.crypto.w
    public boolean verifySignature(byte[] bArr) {
        x xVar;
        if (this.f25504b || (xVar = this.f25506d) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for verification");
        }
        return this.f25503a.b(xVar, bArr);
    }

    @Override // org.bouncycastle.crypto.w
    public void update(byte[] bArr, int i10, int i11) throws IOException {
        this.f25503a.write(bArr, i10, i11);
    }
}
