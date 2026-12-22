package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class j0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36611a;

    public j0(w wVar) {
        this.f36611a = wVar;
    }

    @Override // org.spongycastle.asn1.v, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new i0(this.f36611a.d());
    }

    @Override // org.spongycastle.asn1.v
    public f readObject() throws IOException {
        return this.f36611a.readObject();
    }

    @Override // org.spongycastle.asn1.v, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }
}
