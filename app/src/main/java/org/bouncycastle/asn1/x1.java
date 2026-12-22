package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class x1 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35097b;

    public x1() {
        this.f35097b = -1;
    }

    public static x1 convert(d0 d0Var) {
        return (x1) d0Var.f();
    }

    public static boolean k(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    private int l() {
        if (this.f35097b < 0) {
            int length = this.elements.length;
            int iE = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iE += this.elements[i10].toASN1Primitive().f().e(true);
            }
            this.f35097b = iE;
        }
        return this.f35097b;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.q(z10, 49);
        u1 u1VarB = xVar.b();
        int length = this.elements.length;
        int i10 = 0;
        if (this.f35097b >= 0 || length > 16) {
            xVar.i(l());
            while (i10 < length) {
                this.elements[i10].toASN1Primitive().f().c(u1VarB, true);
                i10++;
            }
            return;
        }
        y[] yVarArr = new y[length];
        int iE = 0;
        for (int i11 = 0; i11 < length; i11++) {
            y yVarF = this.elements[i11].toASN1Primitive().f();
            yVarArr[i11] = yVarF;
            iE += yVarF.e(true);
        }
        this.f35097b = iE;
        xVar.i(iE);
        while (i10 < length) {
            yVarArr[i10].c(u1VarB, true);
            i10++;
        }
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, l());
    }

    @Override // org.bouncycastle.asn1.d0, org.bouncycastle.asn1.y
    public y f() {
        return this.sortedElements != null ? this : super.f();
    }

    @Override // org.bouncycastle.asn1.d0, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public x1(f fVar) {
        super(fVar);
        this.f35097b = -1;
    }

    public x1(g gVar) {
        super(gVar, true);
        this.f35097b = -1;
    }

    public x1(boolean z10, f[] fVarArr) {
        super(k(z10), fVarArr);
        this.f35097b = -1;
    }

    public x1(f[] fVarArr) {
        super(fVarArr, true);
        this.f35097b = -1;
    }
}
