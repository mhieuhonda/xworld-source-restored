package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class h0 extends g.b {
    public h0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return this;
        }
        if (this == gVar) {
            return twice();
        }
        org.spongycastle.math.ec.d curve = getCurve();
        g0 g0Var = (g0) this.f37066x;
        g0 g0Var2 = (g0) this.f37067y;
        g0 g0Var3 = (g0) gVar.getXCoord();
        g0 g0Var4 = (g0) gVar.getYCoord();
        g0 g0Var5 = (g0) this.zs[0];
        g0 g0Var6 = (g0) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.g.createExt();
        int[] iArrCreate = tl.g.create();
        int[] iArrCreate2 = tl.g.create();
        int[] iArrCreate3 = tl.g.create();
        boolean zIsOne = g0Var5.isOne();
        if (zIsOne) {
            iArr = g0Var3.f36997x;
            iArr2 = g0Var4.f36997x;
        } else {
            f0.square(g0Var5.f36997x, iArrCreate2);
            f0.multiply(iArrCreate2, g0Var3.f36997x, iArrCreate);
            f0.multiply(iArrCreate2, g0Var5.f36997x, iArrCreate2);
            f0.multiply(iArrCreate2, g0Var4.f36997x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = g0Var6.isOne();
        if (zIsOne2) {
            iArr3 = g0Var.f36997x;
            iArr4 = g0Var2.f36997x;
        } else {
            f0.square(g0Var6.f36997x, iArrCreate3);
            f0.multiply(iArrCreate3, g0Var.f36997x, iArrCreateExt);
            f0.multiply(iArrCreate3, g0Var6.f36997x, iArrCreate3);
            f0.multiply(iArrCreate3, g0Var2.f36997x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.g.create();
        f0.subtract(iArr3, iArr, iArrCreate4);
        f0.subtract(iArr4, iArr2, iArrCreate);
        if (tl.g.isZero(iArrCreate4)) {
            return tl.g.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        f0.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.g.create();
        f0.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        f0.multiply(iArrCreate2, iArr3, iArrCreate2);
        f0.negate(iArrCreate5, iArrCreate5);
        tl.g.mul(iArr4, iArrCreate5, iArrCreateExt);
        f0.reduce32(tl.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        g0 g0Var7 = new g0(iArrCreate3);
        f0.square(iArrCreate, g0Var7.f36997x);
        int[] iArr5 = g0Var7.f36997x;
        f0.subtract(iArr5, iArrCreate5, iArr5);
        g0 g0Var8 = new g0(iArrCreate5);
        f0.subtract(iArrCreate2, g0Var7.f36997x, g0Var8.f36997x);
        f0.multiplyAddToExt(g0Var8.f36997x, iArrCreate, iArrCreateExt);
        f0.reduce(iArrCreateExt, g0Var8.f36997x);
        g0 g0Var9 = new g0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = g0Var9.f36997x;
            f0.multiply(iArr6, g0Var5.f36997x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = g0Var9.f36997x;
            f0.multiply(iArr7, g0Var6.f36997x, iArr7);
        }
        return new h0(curve, g0Var7, g0Var8, new org.spongycastle.math.ec.e[]{g0Var9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new h0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new h0(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g threeTimes() {
        return (isInfinity() || this.f37067y.isZero()) ? this : twice().add(this);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twice() {
        if (isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        g0 g0Var = (g0) this.f37067y;
        if (g0Var.isZero()) {
            return curve.getInfinity();
        }
        g0 g0Var2 = (g0) this.f37066x;
        g0 g0Var3 = (g0) this.zs[0];
        int[] iArrCreate = tl.g.create();
        f0.square(g0Var.f36997x, iArrCreate);
        int[] iArrCreate2 = tl.g.create();
        f0.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = tl.g.create();
        f0.square(g0Var2.f36997x, iArrCreate3);
        f0.reduce32(tl.g.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        f0.multiply(iArrCreate, g0Var2.f36997x, iArrCreate);
        f0.reduce32(tl.m.shiftUpBits(8, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = tl.g.create();
        f0.reduce32(tl.m.shiftUpBits(8, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        g0 g0Var4 = new g0(iArrCreate2);
        f0.square(iArrCreate3, g0Var4.f36997x);
        int[] iArr = g0Var4.f36997x;
        f0.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = g0Var4.f36997x;
        f0.subtract(iArr2, iArrCreate, iArr2);
        g0 g0Var5 = new g0(iArrCreate);
        f0.subtract(iArrCreate, g0Var4.f36997x, g0Var5.f36997x);
        int[] iArr3 = g0Var5.f36997x;
        f0.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = g0Var5.f36997x;
        f0.subtract(iArr4, iArrCreate4, iArr4);
        g0 g0Var6 = new g0(iArrCreate3);
        f0.twice(g0Var.f36997x, g0Var6.f36997x);
        if (!g0Var3.isOne()) {
            int[] iArr5 = g0Var6.f36997x;
            f0.multiply(iArr5, g0Var3.f36997x, iArr5);
        }
        return new h0(curve, g0Var4, g0Var5, new org.spongycastle.math.ec.e[]{g0Var6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public h0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public h0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
