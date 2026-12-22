package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class z1 extends j0 {
    public z1(int i10, int i11, int i12, f fVar) {
        super(i10, i11, i12, fVar);
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        y yVarF = this.f35023d.toASN1Primitive().f();
        boolean zIsExplicit = isExplicit();
        if (z10) {
            int i10 = this.f35021b;
            if (zIsExplicit || yVarF.d()) {
                i10 |= 32;
            }
            xVar.r(true, i10, this.f35022c);
        }
        if (zIsExplicit) {
            xVar.i(yVarF.e(true));
        }
        yVarF.c(xVar.b(), zIsExplicit);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return isExplicit() || this.f35023d.toASN1Primitive().f().d();
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        y yVarF = this.f35023d.toASN1Primitive().f();
        boolean zIsExplicit = isExplicit();
        int iE = yVarF.e(zIsExplicit);
        if (zIsExplicit) {
            iE += x.d(iE);
        }
        return iE + (z10 ? x.f(this.f35022c) : 0);
    }

    @Override // org.bouncycastle.asn1.j0, org.bouncycastle.asn1.y
    public y f() {
        return this;
    }

    @Override // org.bouncycastle.asn1.j0, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    @Override // org.bouncycastle.asn1.j0
    public b0 p(y yVar) {
        return new w1(yVar);
    }

    @Override // org.bouncycastle.asn1.j0
    public j0 q(int i10, int i11) {
        return new z1(this.f35020a, i10, i11, this.f35023d);
    }

    public z1(int i10, int i11, f fVar) {
        super(true, i10, i11, fVar);
    }

    public z1(int i10, f fVar) {
        super(true, i10, fVar);
    }

    public z1(boolean z10, int i10, int i11, f fVar) {
        super(z10, i10, i11, fVar);
    }

    public z1(boolean z10, int i10, f fVar) {
        super(z10, i10, fVar);
    }
}
