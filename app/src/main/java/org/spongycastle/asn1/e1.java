package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class e1 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36597a;

    public e1(w wVar) {
        this.f36597a = wVar;
    }

    @Override // org.spongycastle.asn1.t, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new d1(this.f36597a.d());
    }

    @Override // org.spongycastle.asn1.t
    public f readObject() throws IOException {
        return this.f36597a.readObject();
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
