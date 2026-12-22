package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class m2 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35038b;

    public m2() {
        this.f35038b = -1;
    }

    private int k() {
        if (this.f35038b < 0) {
            int length = this.elements.length;
            int iE = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iE += this.elements[i10].toASN1Primitive().g().e(true);
            }
            this.f35038b = iE;
        }
        return this.f35038b;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.q(z10, 49);
        j2 j2VarC = xVar.c();
        int length = this.elements.length;
        int i10 = 0;
        if (this.f35038b >= 0 || length > 16) {
            xVar.i(k());
            while (i10 < length) {
                j2VarC.s(this.elements[i10].toASN1Primitive(), true);
                i10++;
            }
            return;
        }
        y[] yVarArr = new y[length];
        int iE = 0;
        for (int i11 = 0; i11 < length; i11++) {
            y yVarG = this.elements[i11].toASN1Primitive().g();
            yVarArr[i11] = yVarG;
            iE += yVarG.e(true);
        }
        this.f35038b = iE;
        xVar.i(iE);
        while (i10 < length) {
            j2VarC.s(yVarArr[i10], true);
            i10++;
        }
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, k());
    }

    @Override // org.bouncycastle.asn1.d0, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public m2(f fVar) {
        super(fVar);
        this.f35038b = -1;
    }

    public m2(g gVar) {
        super(gVar, false);
        this.f35038b = -1;
    }

    public m2(boolean z10, f[] fVarArr) {
        super(z10, fVarArr);
        this.f35038b = -1;
    }

    public m2(f[] fVarArr) {
        super(fVarArr, false);
        this.f35038b = -1;
    }

    public m2(f[] fVarArr, f[] fVarArr2) {
        super(fVarArr, fVarArr2);
        this.f35038b = -1;
    }
}
