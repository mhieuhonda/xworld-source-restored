package org.bouncycastle.asn1;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class j2 extends x {
    public j2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.x
    public j2 c() {
        return this;
    }

    @Override // org.bouncycastle.asn1.x
    public void j(f[] fVarArr) {
        for (f fVar : fVarArr) {
            fVar.toASN1Primitive().g().c(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.x
    public void s(y yVar, boolean z10) {
        yVar.g().c(this, z10);
    }

    @Override // org.bouncycastle.asn1.x
    public void t(y[] yVarArr) {
        for (y yVar : yVarArr) {
            yVar.g().c(this, true);
        }
    }
}
