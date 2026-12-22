package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class c0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f36586b;

    public c0(int i10, w wVar) {
        this.f36585a = i10;
        this.f36586b = wVar;
    }

    @Override // org.spongycastle.asn1.b, org.spongycastle.asn1.u1
    public r getLoadedObject() throws IOException {
        return new b0(this.f36585a, this.f36586b.d());
    }

    @Override // org.spongycastle.asn1.b
    public f readObject() throws IOException {
        return this.f36586b.readObject();
    }

    @Override // org.spongycastle.asn1.b, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }
}
