package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import wf.j;

/* JADX INFO: loaded from: classes7.dex */
public class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CRLException f35407b;

    public e(org.bouncycastle.jcajce.util.b bVar, j jVar, String str, byte[] bArr, boolean z10, byte[] bArr2, CRLException cRLException) {
        super(bVar, jVar, str, bArr, z10);
        this.f35406a = bArr2;
        this.f35407b = cRLException;
    }

    @Override // java.security.cert.X509CRL
    public byte[] getEncoded() throws CRLException {
        CRLException cRLException = this.f35407b;
        if (cRLException != null) {
            throw cRLException;
        }
        byte[] bArr = this.f35406a;
        if (bArr != null) {
            return bArr;
        }
        throw new CRLException();
    }
}
