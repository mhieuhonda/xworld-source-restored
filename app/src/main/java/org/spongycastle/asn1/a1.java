package org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class a1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t1 f36582a;

    public a1(t1 t1Var) {
        this.f36582a = t1Var;
    }

    @Override // org.spongycastle.asn1.p, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new z0(this.f36582a.e());
    }

    @Override // org.spongycastle.asn1.p
    public InputStream getOctetStream() {
        return this.f36582a;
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
