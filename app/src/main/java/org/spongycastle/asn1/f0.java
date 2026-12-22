package org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36598a;

    public f0(w wVar) {
        this.f36598a = wVar;
    }

    @Override // org.spongycastle.asn1.p, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new e0(jm.a.readAll(getOctetStream()));
    }

    @Override // org.spongycastle.asn1.p
    public InputStream getOctetStream() {
        return new m0(this.f36598a);
    }

    @Override // org.spongycastle.asn1.p, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
