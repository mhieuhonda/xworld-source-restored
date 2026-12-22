package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class z0 extends b0 {
    public z0() {
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.p(z10, 48, this.f34968a);
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        int iE = z10 ? 4 : 3;
        int length = this.f34968a.length;
        for (int i10 = 0; i10 < length; i10++) {
            iE += this.f34968a[i10].toASN1Primitive().e(true);
        }
        return iE;
    }

    @Override // org.bouncycastle.asn1.b0
    public b j() {
        return new u0(h());
    }

    @Override // org.bouncycastle.asn1.b0
    public i k() {
        return ((b0) g()).k();
    }

    @Override // org.bouncycastle.asn1.b0
    public v l() {
        return new x0(i());
    }

    @Override // org.bouncycastle.asn1.b0
    public d0 m() {
        return new b1(false, n());
    }

    public z0(f fVar) {
        super(fVar);
    }

    public z0(g gVar) {
        super(gVar);
    }

    public z0(f[] fVarArr) {
        super(fVarArr);
    }
}
