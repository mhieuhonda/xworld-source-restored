package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class p0 extends i.c {
    public p0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i iVar) {
        char c10;
        int[] iArr;
        int[] iArr2;
        int i10;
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
        o0 o0Var = (o0) this.f35780x;
        o0 o0Var2 = (o0) this.f35781y;
        o0 o0Var3 = (o0) iVar.getXCoord();
        o0 o0Var4 = (o0) iVar.getYCoord();
        o0 o0Var5 = (o0) this.zs[0];
        o0 o0Var6 = (o0) iVar.getZCoord(0);
        int[] iArrCreate = hh.n.create(24);
        int[] iArrCreate2 = hh.n.create(24);
        int[] iArrCreate3 = hh.n.create(24);
        int[] iArrCreate4 = hh.n.create(12);
        int[] iArrCreate5 = hh.n.create(12);
        boolean zIsOne = o0Var5.isOne();
        if (zIsOne) {
            iArr = o0Var3.f35672x;
            iArr2 = o0Var4.f35672x;
            c10 = 0;
        } else {
            c10 = 0;
            n0.square(o0Var5.f35672x, iArrCreate4, iArrCreate);
            n0.multiply(iArrCreate4, o0Var3.f35672x, iArrCreate3, iArrCreate);
            n0.multiply(iArrCreate4, o0Var5.f35672x, iArrCreate4, iArrCreate);
            n0.multiply(iArrCreate4, o0Var4.f35672x, iArrCreate4, iArrCreate);
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
        }
        boolean zIsOne2 = o0Var6.isOne();
        if (zIsOne2) {
            iArr3 = o0Var.f35672x;
            iArr4 = o0Var2.f35672x;
            i10 = 12;
        } else {
            i10 = 12;
            n0.square(o0Var6.f35672x, iArrCreate5, iArrCreate);
            n0.multiply(iArrCreate5, o0Var.f35672x, iArrCreate2, iArrCreate);
            n0.multiply(iArrCreate5, o0Var6.f35672x, iArrCreate5, iArrCreate);
            n0.multiply(iArrCreate5, o0Var2.f35672x, iArrCreate5, iArrCreate);
            iArr3 = iArrCreate2;
            iArr4 = iArrCreate5;
        }
        int[] iArrCreate6 = hh.n.create(i10);
        n0.subtract(iArr3, iArr, iArrCreate6);
        int[] iArrCreate7 = hh.n.create(i10);
        n0.subtract(iArr4, iArr2, iArrCreate7);
        int i11 = i10;
        if (hh.n.isZero(i11, iArrCreate6)) {
            return hh.n.isZero(i11, iArrCreate7) ? twice() : curve.getInfinity();
        }
        n0.square(iArrCreate6, iArrCreate4, iArrCreate);
        int[] iArrCreate8 = hh.n.create(i11);
        n0.multiply(iArrCreate4, iArrCreate6, iArrCreate8, iArrCreate);
        n0.multiply(iArrCreate4, iArr3, iArrCreate4, iArrCreate);
        n0.negate(iArrCreate8, iArrCreate8);
        hh.j.mul(iArr4, iArrCreate8, iArrCreate2);
        n0.reduce32(hh.n.addBothTo(i11, iArrCreate4, iArrCreate4, iArrCreate8), iArrCreate8);
        o0 o0Var7 = new o0(iArrCreate5);
        n0.square(iArrCreate7, o0Var7.f35672x, iArrCreate);
        int[] iArr5 = o0Var7.f35672x;
        n0.subtract(iArr5, iArrCreate8, iArr5);
        o0 o0Var8 = new o0(iArrCreate8);
        n0.subtract(iArrCreate4, o0Var7.f35672x, o0Var8.f35672x);
        hh.j.mul(o0Var8.f35672x, iArrCreate7, iArrCreate3);
        n0.addExt(iArrCreate2, iArrCreate3, iArrCreate2);
        n0.reduce(iArrCreate2, o0Var8.f35672x);
        o0 o0Var9 = new o0(iArrCreate6);
        if (!zIsOne) {
            int[] iArr6 = o0Var9.f35672x;
            n0.multiply(iArr6, o0Var5.f35672x, iArr6, iArrCreate);
        }
        if (!zIsOne2) {
            int[] iArr7 = o0Var9.f35672x;
            n0.multiply(iArr7, o0Var6.f35672x, iArr7, iArrCreate);
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[1];
        fVarArr[c10] = o0Var9;
        return new p0(curve, o0Var7, o0Var8, fVarArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new p0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new p0(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        o0 o0Var = (o0) this.f35781y;
        if (o0Var.isZero()) {
            return curve.getInfinity();
        }
        o0 o0Var2 = (o0) this.f35780x;
        o0 o0Var3 = (o0) this.zs[0];
        int[] iArrCreate = hh.n.create(24);
        int[] iArrCreate2 = hh.n.create(12);
        int[] iArrCreate3 = hh.n.create(12);
        int[] iArrCreate4 = hh.n.create(12);
        n0.square(o0Var.f35672x, iArrCreate4, iArrCreate);
        int[] iArrCreate5 = hh.n.create(12);
        n0.square(iArrCreate4, iArrCreate5, iArrCreate);
        boolean zIsOne = o0Var3.isOne();
        int[] iArr = o0Var3.f35672x;
        if (!zIsOne) {
            n0.square(iArr, iArrCreate3, iArrCreate);
            iArr = iArrCreate3;
        }
        n0.subtract(o0Var2.f35672x, iArr, iArrCreate2);
        n0.add(o0Var2.f35672x, iArr, iArrCreate3);
        n0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreate);
        n0.reduce32(hh.n.addBothTo(12, iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        n0.multiply(iArrCreate4, o0Var2.f35672x, iArrCreate4, iArrCreate);
        n0.reduce32(hh.n.shiftUpBits(12, iArrCreate4, 2, 0), iArrCreate4);
        n0.reduce32(hh.n.shiftUpBits(12, iArrCreate5, 3, 0, iArrCreate2), iArrCreate2);
        o0 o0Var4 = new o0(iArrCreate5);
        n0.square(iArrCreate3, o0Var4.f35672x, iArrCreate);
        int[] iArr2 = o0Var4.f35672x;
        n0.subtract(iArr2, iArrCreate4, iArr2);
        int[] iArr3 = o0Var4.f35672x;
        n0.subtract(iArr3, iArrCreate4, iArr3);
        o0 o0Var5 = new o0(iArrCreate4);
        n0.subtract(iArrCreate4, o0Var4.f35672x, o0Var5.f35672x);
        int[] iArr4 = o0Var5.f35672x;
        n0.multiply(iArr4, iArrCreate3, iArr4, iArrCreate);
        int[] iArr5 = o0Var5.f35672x;
        n0.subtract(iArr5, iArrCreate2, iArr5);
        o0 o0Var6 = new o0(iArrCreate3);
        n0.twice(o0Var.f35672x, o0Var6.f35672x);
        if (!zIsOne) {
            int[] iArr6 = o0Var6.f35672x;
            n0.multiply(iArr6, o0Var3.f35672x, iArr6, iArrCreate);
        }
        return new p0(curve, o0Var4, o0Var5, new org.bouncycastle.math.ec.f[]{o0Var6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public p0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
