package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class r0 implements f, u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36640a;

    public r0(w wVar) {
        this.f36640a = wVar;
    }

    @Override // org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        try {
            return new q0(this.f36640a.d());
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception(e10.getMessage(), e10);
        }
    }

    public f readObject() throws IOException {
        return this.f36640a.readObject();
    }

    @Override // org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new ASN1ParsingException("unable to get DER object", e11);
        }
    }
}
