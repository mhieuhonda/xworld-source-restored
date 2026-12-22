package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class w1 extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35092c;

    public w1() {
        this.f35092c = -1;
    }

    public static w1 convert(b0 b0Var) {
        return (w1) b0Var.f();
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.q(z10, 48);
        u1 u1VarB = xVar.b();
        int length = this.f34968a.length;
        int i10 = 0;
        if (this.f35092c >= 0 || length > 16) {
            xVar.i(o());
            while (i10 < length) {
                this.f34968a[i10].toASN1Primitive().f().c(u1VarB, true);
                i10++;
            }
            return;
        }
        y[] yVarArr = new y[length];
        int iE = 0;
        for (int i11 = 0; i11 < length; i11++) {
            y yVarF = this.f34968a[i11].toASN1Primitive().f();
            yVarArr[i11] = yVarF;
            iE += yVarF.e(true);
        }
        this.f35092c = iE;
        xVar.i(iE);
        while (i10 < length) {
            yVarArr[i10].c(u1VarB, true);
            i10++;
        }
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, o());
    }

    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.y
    public y f() {
        return this;
    }

    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    @Override // org.bouncycastle.asn1.b0
    public b j() {
        return new i1(u0.i(h()), false);
    }

    @Override // org.bouncycastle.asn1.b0
    public i k() {
        return new j1(this);
    }

    @Override // org.bouncycastle.asn1.b0
    public v l() {
        return new s1(x0.i(i()));
    }

    @Override // org.bouncycastle.asn1.b0
    public d0 m() {
        return new m2(false, n());
    }

    public final int o() {
        if (this.f35092c < 0) {
            int length = this.f34968a.length;
            int iE = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iE += this.f34968a[i10].toASN1Primitive().f().e(true);
            }
            this.f35092c = iE;
        }
        return this.f35092c;
    }

    public w1(f fVar) {
        super(fVar);
        this.f35092c = -1;
    }

    public w1(g gVar) {
        super(gVar);
        this.f35092c = -1;
    }

    public w1(f[] fVarArr) {
        super(fVarArr);
        this.f35092c = -1;
    }

    public w1(f[] fVarArr, boolean z10) {
        super(fVarArr, z10);
        this.f35092c = -1;
    }
}
