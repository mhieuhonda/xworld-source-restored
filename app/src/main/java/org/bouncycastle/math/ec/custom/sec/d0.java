package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends i.c {
    public d0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i iVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return this;
        }
        if (this == iVar) {
            return twice();
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        c0 c0Var = (c0) this.f35780x;
        c0 c0Var2 = (c0) this.f35781y;
        c0 c0Var3 = (c0) iVar.getXCoord();
        c0 c0Var4 = (c0) iVar.getYCoord();
        c0 c0Var5 = (c0) this.zs[0];
        c0 c0Var6 = (c0) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.g.createExt();
        int[] iArrCreate = hh.g.create();
        int[] iArrCreate2 = hh.g.create();
        int[] iArrCreate3 = hh.g.create();
        boolean zIsOne = c0Var5.isOne();
        if (zIsOne) {
            iArr = c0Var3.f35577x;
            iArr2 = c0Var4.f35577x;
        } else {
            b0.square(c0Var5.f35577x, iArrCreate2);
            b0.multiply(iArrCreate2, c0Var3.f35577x, iArrCreate);
            b0.multiply(iArrCreate2, c0Var5.f35577x, iArrCreate2);
            b0.multiply(iArrCreate2, c0Var4.f35577x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = c0Var6.isOne();
        if (zIsOne2) {
            iArr3 = c0Var.f35577x;
            iArr4 = c0Var2.f35577x;
        } else {
            b0.square(c0Var6.f35577x, iArrCreate3);
            b0.multiply(iArrCreate3, c0Var.f35577x, iArrCreateExt);
            b0.multiply(iArrCreate3, c0Var6.f35577x, iArrCreate3);
            b0.multiply(iArrCreate3, c0Var2.f35577x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.g.create();
        b0.subtract(iArr3, iArr, iArrCreate4);
        b0.subtract(iArr4, iArr2, iArrCreate);
        if (hh.g.isZero(iArrCreate4)) {
            return hh.g.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        b0.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.g.create();
        b0.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        b0.multiply(iArrCreate2, iArr3, iArrCreate2);
        b0.negate(iArrCreate5, iArrCreate5);
        hh.g.mul(iArr4, iArrCreate5, iArrCreateExt);
        b0.reduce32(hh.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        c0 c0Var7 = new c0(iArrCreate3);
        b0.square(iArrCreate, c0Var7.f35577x);
        int[] iArr5 = c0Var7.f35577x;
        b0.subtract(iArr5, iArrCreate5, iArr5);
        c0 c0Var8 = new c0(iArrCreate5);
        b0.subtract(iArrCreate2, c0Var7.f35577x, c0Var8.f35577x);
        b0.multiplyAddToExt(c0Var8.f35577x, iArrCreate, iArrCreateExt);
        b0.reduce(iArrCreateExt, c0Var8.f35577x);
        c0 c0Var9 = new c0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = c0Var9.f35577x;
            b0.multiply(iArr6, c0Var5.f35577x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = c0Var9.f35577x;
            b0.multiply(iArr7, c0Var6.f35577x, iArr7);
        }
        return new d0(curve, c0Var7, c0Var8, new org.bouncycastle.math.ec.f[]{c0Var9});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new d0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new d0(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i threeTimes() {
        return (isInfinity() || this.f35781y.isZero()) ? this : twice().add(this);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twice() {
        if (isInfinity()) {
            return this;
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        c0 c0Var = (c0) this.f35781y;
        if (c0Var.isZero()) {
            return curve.getInfinity();
        }
        c0 c0Var2 = (c0) this.f35780x;
        c0 c0Var3 = (c0) this.zs[0];
        int[] iArrCreate = hh.g.create();
        int[] iArrCreate2 = hh.g.create();
        int[] iArrCreate3 = hh.g.create();
        b0.square(c0Var.f35577x, iArrCreate3);
        int[] iArrCreate4 = hh.g.create();
        b0.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = c0Var3.isOne();
        int[] iArr = c0Var3.f35577x;
        if (!zIsOne) {
            b0.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        b0.subtract(c0Var2.f35577x, iArr, iArrCreate);
        b0.add(c0Var2.f35577x, iArr, iArrCreate2);
        b0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        b0.reduce32(hh.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        b0.multiply(iArrCreate3, c0Var2.f35577x, iArrCreate3);
        b0.reduce32(hh.n.shiftUpBits(7, iArrCreate3, 2, 0), iArrCreate3);
        b0.reduce32(hh.n.shiftUpBits(7, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        c0 c0Var4 = new c0(iArrCreate4);
        b0.square(iArrCreate2, c0Var4.f35577x);
        int[] iArr2 = c0Var4.f35577x;
        b0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = c0Var4.f35577x;
        b0.subtract(iArr3, iArrCreate3, iArr3);
        c0 c0Var5 = new c0(iArrCreate3);
        b0.subtract(iArrCreate3, c0Var4.f35577x, c0Var5.f35577x);
        int[] iArr4 = c0Var5.f35577x;
        b0.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = c0Var5.f35577x;
        b0.subtract(iArr5, iArrCreate, iArr5);
        c0 c0Var6 = new c0(iArrCreate2);
        b0.twice(c0Var.f35577x, c0Var6.f35577x);
        if (!zIsOne) {
            int[] iArr6 = c0Var6.f35577x;
            b0.multiply(iArr6, c0Var3.f35577x, iArr6);
        }
        return new d0(curve, c0Var4, c0Var5, new org.bouncycastle.math.ec.f[]{c0Var6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public d0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
