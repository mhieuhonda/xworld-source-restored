package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class k2 extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35027c;

    public k2() {
        this.f35027c = -1;
    }

    private int o() {
        if (this.f35027c < 0) {
            int length = this.f34968a.length;
            int iE = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iE += this.f34968a[i10].toASN1Primitive().g().e(true);
            }
            this.f35027c = iE;
        }
        return this.f35027c;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.q(z10, 48);
        j2 j2VarC = xVar.c();
        int length = this.f34968a.length;
        int i10 = 0;
        if (this.f35027c >= 0 || length > 16) {
            xVar.i(o());
            while (i10 < length) {
                j2VarC.s(this.f34968a[i10].toASN1Primitive(), true);
                i10++;
            }
            return;
        }
        y[] yVarArr = new y[length];
        int iE = 0;
        for (int i11 = 0; i11 < length; i11++) {
            y yVarG = this.f34968a[i11].toASN1Primitive().g();
            yVarArr[i11] = yVarG;
            iE += yVarG.e(true);
        }
        this.f35027c = iE;
        xVar.i(iE);
        while (i10 < length) {
            j2VarC.s(yVarArr[i10], true);
            i10++;
        }
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, o());
    }

    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    @Override // org.bouncycastle.asn1.b0
    public b j() {
        return new f2(u0.i(h()), false);
    }

    @Override // org.bouncycastle.asn1.b0
    public i k() {
        return new h2(this);
    }

    @Override // org.bouncycastle.asn1.b0
    public v l() {
        return new s1(x0.i(i()));
    }

    @Override // org.bouncycastle.asn1.b0
    public d0 m() {
        return new m2(false, n());
    }

    public k2(f fVar) {
        super(fVar);
        this.f35027c = -1;
    }

    public k2(g gVar) {
        super(gVar);
        this.f35027c = -1;
    }

    public k2(f[] fVarArr) {
        super(fVarArr);
        this.f35027c = -1;
    }

    public k2(f[] fVarArr, boolean z10) {
        super(fVarArr, z10);
        this.f35027c = -1;
    }
}
