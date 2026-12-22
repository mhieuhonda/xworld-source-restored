package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class b1 extends d0 {
    public b1() {
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.p(z10, 49, this.elements);
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        int iE = z10 ? 4 : 3;
        int length = this.elements.length;
        for (int i10 = 0; i10 < length; i10++) {
            iE += this.elements[i10].toASN1Primitive().e(true);
        }
        return iE;
    }

    public b1(f fVar) {
        super(fVar);
    }

    public b1(g gVar) {
        super(gVar, false);
    }

    public b1(boolean z10, f[] fVarArr) {
        super(z10, fVarArr);
    }

    public b1(f[] fVarArr) {
        super(fVarArr, false);
    }
}
