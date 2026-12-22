package org.bouncycastle.asn1;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class u1 extends j2 {
    public u1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.x
    public u1 b() {
        return this;
    }

    @Override // org.bouncycastle.asn1.j2, org.bouncycastle.asn1.x
    public void j(f[] fVarArr) {
        for (f fVar : fVarArr) {
            fVar.toASN1Primitive().f().c(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.j2, org.bouncycastle.asn1.x
    public void s(y yVar, boolean z10) {
        yVar.f().c(this, z10);
    }

    @Override // org.bouncycastle.asn1.j2, org.bouncycastle.asn1.x
    public void t(y[] yVarArr) {
        for (y yVar : yVarArr) {
            yVar.f().c(this, true);
        }
    }
}
