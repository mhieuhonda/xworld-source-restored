package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class l0 extends i.c {
    public l0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        k0 k0Var = (k0) this.f35780x;
        k0 k0Var2 = (k0) this.f35781y;
        k0 k0Var3 = (k0) iVar.getXCoord();
        k0 k0Var4 = (k0) iVar.getYCoord();
        k0 k0Var5 = (k0) this.zs[0];
        k0 k0Var6 = (k0) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreateExt2 = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        int[] iArrCreate2 = hh.h.create();
        int[] iArrCreate3 = hh.h.create();
        boolean zIsOne = k0Var5.isOne();
        if (zIsOne) {
            iArr = k0Var3.f35641x;
            iArr2 = k0Var4.f35641x;
        } else {
            j0.square(k0Var5.f35641x, iArrCreate2, iArrCreateExt);
            j0.multiply(iArrCreate2, k0Var3.f35641x, iArrCreate, iArrCreateExt);
            j0.multiply(iArrCreate2, k0Var5.f35641x, iArrCreate2, iArrCreateExt);
            j0.multiply(iArrCreate2, k0Var4.f35641x, iArrCreate2, iArrCreateExt);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = k0Var6.isOne();
        if (zIsOne2) {
            iArr3 = k0Var.f35641x;
            iArr4 = k0Var2.f35641x;
            c10 = 0;
        } else {
            c10 = 0;
            j0.square(k0Var6.f35641x, iArrCreate3, iArrCreateExt);
            j0.multiply(iArrCreate3, k0Var.f35641x, iArrCreateExt2, iArrCreateExt);
            j0.multiply(iArrCreate3, k0Var6.f35641x, iArrCreate3, iArrCreateExt);
            j0.multiply(iArrCreate3, k0Var2.f35641x, iArrCreate3, iArrCreateExt);
            iArr3 = iArrCreateExt2;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.h.create();
        j0.subtract(iArr3, iArr, iArrCreate4);
        j0.subtract(iArr4, iArr2, iArrCreate);
        if (hh.h.isZero(iArrCreate4)) {
            return hh.h.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        j0.square(iArrCreate4, iArrCreate2, iArrCreateExt);
        int[] iArrCreate5 = hh.h.create();
        j0.multiply(iArrCreate2, iArrCreate4, iArrCreate5, iArrCreateExt);
        j0.multiply(iArrCreate2, iArr3, iArrCreate2, iArrCreateExt);
        j0.negate(iArrCreate5, iArrCreate5);
        hh.h.mul(iArr4, iArrCreate5, iArrCreateExt2);
        j0.reduce32(hh.h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        k0 k0Var7 = new k0(iArrCreate3);
        j0.square(iArrCreate, k0Var7.f35641x, iArrCreateExt);
        int[] iArr5 = k0Var7.f35641x;
        j0.subtract(iArr5, iArrCreate5, iArr5);
        k0 k0Var8 = new k0(iArrCreate5);
        j0.subtract(iArrCreate2, k0Var7.f35641x, k0Var8.f35641x);
        j0.multiplyAddToExt(k0Var8.f35641x, iArrCreate, iArrCreateExt2);
        j0.reduce(iArrCreateExt2, k0Var8.f35641x);
        k0 k0Var9 = new k0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = k0Var9.f35641x;
            j0.multiply(iArr6, k0Var5.f35641x, iArr6, iArrCreateExt);
        }
        if (!zIsOne2) {
            int[] iArr7 = k0Var9.f35641x;
            j0.multiply(iArr7, k0Var6.f35641x, iArr7, iArrCreateExt);
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[1];
        fVarArr[c10] = k0Var9;
        return new l0(curve, k0Var7, k0Var8, fVarArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new l0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new l0(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        k0 k0Var = (k0) this.f35781y;
        if (k0Var.isZero()) {
            return curve.getInfinity();
        }
        k0 k0Var2 = (k0) this.f35780x;
        k0 k0Var3 = (k0) this.zs[0];
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        int[] iArrCreate2 = hh.h.create();
        int[] iArrCreate3 = hh.h.create();
        j0.square(k0Var.f35641x, iArrCreate3, iArrCreateExt);
        int[] iArrCreate4 = hh.h.create();
        j0.square(iArrCreate3, iArrCreate4, iArrCreateExt);
        boolean zIsOne = k0Var3.isOne();
        int[] iArr = k0Var3.f35641x;
        if (!zIsOne) {
            j0.square(iArr, iArrCreate2, iArrCreateExt);
            iArr = iArrCreate2;
        }
        j0.subtract(k0Var2.f35641x, iArr, iArrCreate);
        j0.add(k0Var2.f35641x, iArr, iArrCreate2);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2, iArrCreateExt);
        j0.reduce32(hh.h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        j0.multiply(iArrCreate3, k0Var2.f35641x, iArrCreate3, iArrCreateExt);
        j0.reduce32(hh.n.shiftUpBits(8, iArrCreate3, 2, 0), iArrCreate3);
        j0.reduce32(hh.n.shiftUpBits(8, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        k0 k0Var4 = new k0(iArrCreate4);
        j0.square(iArrCreate2, k0Var4.f35641x, iArrCreateExt);
        int[] iArr2 = k0Var4.f35641x;
        j0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = k0Var4.f35641x;
        j0.subtract(iArr3, iArrCreate3, iArr3);
        k0 k0Var5 = new k0(iArrCreate3);
        j0.subtract(iArrCreate3, k0Var4.f35641x, k0Var5.f35641x);
        int[] iArr4 = k0Var5.f35641x;
        j0.multiply(iArr4, iArrCreate2, iArr4, iArrCreateExt);
        int[] iArr5 = k0Var5.f35641x;
        j0.subtract(iArr5, iArrCreate, iArr5);
        k0 k0Var6 = new k0(iArrCreate2);
        j0.twice(k0Var.f35641x, k0Var6.f35641x);
        if (!zIsOne) {
            int[] iArr6 = k0Var6.f35641x;
            j0.multiply(iArr6, k0Var3.f35641x, iArr6, iArrCreateExt);
        }
        return new l0(curve, k0Var4, k0Var5, new org.bouncycastle.math.ec.f[]{k0Var6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public l0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
