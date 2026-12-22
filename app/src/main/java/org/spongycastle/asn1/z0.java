package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class z0 extends o {
    public z0(byte[] bArr) {
        super(bArr);
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36629a.length) + 1 + this.f36629a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(4, this.f36629a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public z0(f fVar) throws IOException {
        super(fVar.toASN1Primitive().getEncoded("DER"));
    }
}
