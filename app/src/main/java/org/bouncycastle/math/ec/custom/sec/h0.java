package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class h0 extends i.c {
    public h0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i iVar) {
        int[] iArr;
        int[] iArr2;
        char c10;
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
        g0 g0Var = (g0) this.f35780x;
        g0 g0Var2 = (g0) this.f35781y;
        g0 g0Var3 = (g0) iVar.getXCoord();
        g0 g0Var4 = (g0) iVar.getYCoord();
        g0 g0Var5 = (g0) this.zs[0];
        g0 g0Var6 = (g0) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreateExt2 = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        int[] iArrCreate2 = hh.h.create();
        int[] iArrCreate3 = hh.h.create();
        boolean zIsOne = g0Var5.isOne();
        if (zIsOne) {
            iArr = g0Var3.f35610x;
            iArr2 = g0Var4.f35610x;
        } else {
            f0.square(g0Var5.f35610x, iArrCreate2, iArrCreateExt);
            f0.multiply(iArrCreate2, g0Var3.f35610x, iArrCreate, iArrCreateExt);
            f0.multiply(iArrCreate2, g0Var5.f35610x, iArrCreate2, iArrCreateExt);
            f0.multiply(iArrCreate2, g0Var4.f35610x, iArrCreate2, iArrCreateExt);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = g0Var6.isOne();
        if (zIsOne2) {
            iArr3 = g0Var.f35610x;
            iArr4 = g0Var2.f35610x;
            c10 = 0;
        } else {
            c10 = 0;
            f0.square(g0Var6.f35610x, iArrCreate3, iArrCreateExt);
            f0.multiply(iArrCreate3, g0Var.f35610x, iArrCreateExt2, iArrCreateExt);
            f0.multiply(iArrCreate3, g0Var6.f35610x, iArrCreate3, iArrCreateExt);
            f0.multiply(iArrCreate3, g0Var2.f35610x, iArrCreate3, iArrCreateExt);
            iArr3 = iArrCreateExt2;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.h.create();
        f0.subtract(iArr3, iArr, iArrCreate4);
        f0.subtract(iArr4, iArr2, iArrCreate);
        if (hh.h.isZero(iArrCreate4)) {
            return hh.h.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        f0.square(iArrCreate4, iArrCreate2, iArrCreateExt);
        int[] iArrCreate5 = hh.h.create();
        f0.multiply(iArrCreate2, iArrCreate4, iArrCreate5, iArrCreateExt);
        f0.multiply(iArrCreate2, iArr3, iArrCreate2, iArrCreateExt);
        f0.negate(iArrCreate5, iArrCreate5);
        hh.h.mul(iArr4, iArrCreate5, iArrCreateExt2);
        f0.reduce32(hh.h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        g0 g0Var7 = new g0(iArrCreate3);
        f0.square(iArrCreate, g0Var7.f35610x, iArrCreateExt);
        int[] iArr5 = g0Var7.f35610x;
        f0.subtract(iArr5, iArrCreate5, iArr5);
        g0 g0Var8 = new g0(iArrCreate5);
        f0.subtract(iArrCreate2, g0Var7.f35610x, g0Var8.f35610x);
        f0.multiplyAddToExt(g0Var8.f35610x, iArrCreate, iArrCreateExt2);
        f0.reduce(iArrCreateExt2, g0Var8.f35610x);
        g0 g0Var9 = new g0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = g0Var9.f35610x;
            f0.multiply(iArr6, g0Var5.f35610x, iArr6, iArrCreateExt);
        }
        if (!zIsOne2) {
            int[] iArr7 = g0Var9.f35610x;
            f0.multiply(iArr7, g0Var6.f35610x, iArr7, iArrCreateExt);
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[1];
        fVarArr[c10] = g0Var9;
        return new h0(curve, g0Var7, g0Var8, fVarArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new h0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new h0(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        g0 g0Var = (g0) this.f35781y;
        if (g0Var.isZero()) {
            return curve.getInfinity();
        }
        g0 g0Var2 = (g0) this.f35780x;
        g0 g0Var3 = (g0) this.zs[0];
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        f0.square(g0Var.f35610x, iArrCreate, iArrCreateExt);
        int[] iArrCreate2 = hh.h.create();
        f0.square(iArrCreate, iArrCreate2, iArrCreateExt);
        int[] iArrCreate3 = hh.h.create();
        f0.square(g0Var2.f35610x, iArrCreate3, iArrCreateExt);
        f0.reduce32(hh.h.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        f0.multiply(iArrCreate, g0Var2.f35610x, iArrCreate, iArrCreateExt);
        f0.reduce32(hh.n.shiftUpBits(8, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = hh.h.create();
        f0.reduce32(hh.n.shiftUpBits(8, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        g0 g0Var4 = new g0(iArrCreate2);
        f0.square(iArrCreate3, g0Var4.f35610x, iArrCreateExt);
        int[] iArr = g0Var4.f35610x;
        f0.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = g0Var4.f35610x;
        f0.subtract(iArr2, iArrCreate, iArr2);
        g0 g0Var5 = new g0(iArrCreate);
        f0.subtract(iArrCreate, g0Var4.f35610x, g0Var5.f35610x);
        int[] iArr3 = g0Var5.f35610x;
        f0.multiply(iArr3, iArrCreate3, iArr3, iArrCreateExt);
        int[] iArr4 = g0Var5.f35610x;
        f0.subtract(iArr4, iArrCreate4, iArr4);
        g0 g0Var6 = new g0(iArrCreate3);
        f0.twice(g0Var.f35610x, g0Var6.f35610x);
        if (!g0Var3.isOne()) {
            int[] iArr5 = g0Var6.f35610x;
            f0.multiply(iArr5, g0Var3.f35610x, iArr5, iArrCreateExt);
        }
        return new h0(curve, g0Var4, g0Var5, new org.bouncycastle.math.ec.f[]{g0Var6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public h0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
