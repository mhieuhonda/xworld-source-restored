package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class h0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36604a;

    public h0(w wVar) {
        this.f36604a = wVar;
    }

    @Override // org.spongycastle.asn1.t, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new g0(this.f36604a.d());
    }

    @Override // org.spongycastle.asn1.t
    public f readObject() throws IOException {
        return this.f36604a.readObject();
    }

    @Override // org.spongycastle.asn1.t, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
