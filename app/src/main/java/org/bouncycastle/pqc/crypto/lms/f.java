package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f extends o implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f35936c;

    public f(int i10, r rVar) {
        super(false);
        if (rVar == null) {
            throw new NullPointerException("lmsPublicKey");
        }
        this.f35935b = i10;
        this.f35936c = rVar;
    }

    public static f getInstance(Object obj) throws Throwable {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj instanceof DataInputStream) {
            return new f(((DataInputStream) obj).readInt(), r.getInstance(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return getInstance(oi.a.readAll((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                f fVar = getInstance(dataInputStream2);
                dataInputStream2.close();
                return fVar;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f35935b != fVar.f35935b) {
            return false;
        }
        return this.f35936c.equals(fVar.f35936c);
    }

    @Override // org.bouncycastle.pqc.crypto.lms.n
    public l generateLMSContext(byte[] bArr) throws Throwable {
        try {
            g gVar = g.getInstance(bArr, getL());
            t[] signedPubKey = gVar.getSignedPubKey();
            return (signedPubKey.length != 0 ? signedPubKey[signedPubKey.length - 1].getPublicKey() : getLMSPublicKey()).a(gVar.getSignature()).h(signedPubKey);
        } catch (IOException e10) {
            throw new IllegalStateException("cannot parse signature: " + e10.getMessage());
        }
    }

    @Override // org.bouncycastle.pqc.crypto.lms.o, org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return a.compose().u32str(this.f35935b).bytes(this.f35936c.getEncoded()).build();
    }

    public int getL() {
        return this.f35935b;
    }

    public r getLMSPublicKey() {
        return this.f35936c;
    }

    public int hashCode() {
        return (this.f35935b * 31) + this.f35936c.hashCode();
    }

    @Override // org.bouncycastle.pqc.crypto.lms.n
    public boolean verify(l lVar) {
        t[] tVarArrG = lVar.g();
        if (tVarArrG.length != getL() - 1) {
            return false;
        }
        r lMSPublicKey = getLMSPublicKey();
        boolean z10 = false;
        for (int i10 = 0; i10 < tVarArrG.length; i10++) {
            if (!k.verifySignature(lMSPublicKey, tVarArrG[i10].getSignature(), tVarArrG[i10].getPublicKey().toByteArray())) {
                z10 = true;
            }
            lMSPublicKey = tVarArrG[i10].getPublicKey();
        }
        return lMSPublicKey.verify(lVar) & (!z10);
    }
}
