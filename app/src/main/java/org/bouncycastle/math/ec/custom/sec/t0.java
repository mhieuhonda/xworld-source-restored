package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class t0 extends i.c {
    public t0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        s0 s0Var = (s0) this.f35780x;
        s0 s0Var2 = (s0) this.f35781y;
        s0 s0Var3 = (s0) iVar.getXCoord();
        s0 s0Var4 = (s0) iVar.getYCoord();
        s0 s0Var5 = (s0) this.zs[0];
        s0 s0Var6 = (s0) iVar.getZCoord(0);
        int[] iArrCreate = hh.n.create(33);
        int[] iArrCreate2 = hh.n.create(17);
        int[] iArrCreate3 = hh.n.create(17);
        int[] iArrCreate4 = hh.n.create(17);
        int[] iArrCreate5 = hh.n.create(17);
        boolean zIsOne = s0Var5.isOne();
        if (zIsOne) {
            iArr = s0Var3.f35699x;
            iArr2 = s0Var4.f35699x;
            c10 = 0;
        } else {
            c10 = 0;
            r0.square(s0Var5.f35699x, iArrCreate4, iArrCreate);
            r0.multiply(iArrCreate4, s0Var3.f35699x, iArrCreate3, iArrCreate);
            r0.multiply(iArrCreate4, s0Var5.f35699x, iArrCreate4, iArrCreate);
            r0.multiply(iArrCreate4, s0Var4.f35699x, iArrCreate4, iArrCreate);
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
        }
        boolean zIsOne2 = s0Var6.isOne();
        if (zIsOne2) {
            iArr3 = s0Var.f35699x;
            iArr4 = s0Var2.f35699x;
            i10 = 17;
        } else {
            i10 = 17;
            r0.square(s0Var6.f35699x, iArrCreate5, iArrCreate);
            r0.multiply(iArrCreate5, s0Var.f35699x, iArrCreate2, iArrCreate);
            r0.multiply(iArrCreate5, s0Var6.f35699x, iArrCreate5, iArrCreate);
            r0.multiply(iArrCreate5, s0Var2.f35699x, iArrCreate5, iArrCreate);
            iArr3 = iArrCreate2;
            iArr4 = iArrCreate5;
        }
        int[] iArrCreate6 = hh.n.create(i10);
        r0.subtract(iArr3, iArr, iArrCreate6);
        r0.subtract(iArr4, iArr2, iArrCreate3);
        int i11 = i10;
        if (hh.n.isZero(i11, iArrCreate6)) {
            return hh.n.isZero(i11, iArrCreate3) ? twice() : curve.getInfinity();
        }
        r0.square(iArrCreate6, iArrCreate4, iArrCreate);
        int[] iArrCreate7 = hh.n.create(i11);
        r0.multiply(iArrCreate4, iArrCreate6, iArrCreate7, iArrCreate);
        r0.multiply(iArrCreate4, iArr3, iArrCreate4, iArrCreate);
        r0.multiply(iArr4, iArrCreate7, iArrCreate2, iArrCreate);
        s0 s0Var7 = new s0(iArrCreate5);
        r0.square(iArrCreate3, s0Var7.f35699x, iArrCreate);
        int[] iArr5 = s0Var7.f35699x;
        r0.add(iArr5, iArrCreate7, iArr5);
        int[] iArr6 = s0Var7.f35699x;
        r0.subtract(iArr6, iArrCreate4, iArr6);
        int[] iArr7 = s0Var7.f35699x;
        r0.subtract(iArr7, iArrCreate4, iArr7);
        s0 s0Var8 = new s0(iArrCreate7);
        r0.subtract(iArrCreate4, s0Var7.f35699x, s0Var8.f35699x);
        r0.multiply(s0Var8.f35699x, iArrCreate3, iArrCreate3, iArrCreate);
        r0.subtract(iArrCreate3, iArrCreate2, s0Var8.f35699x);
        s0 s0Var9 = new s0(iArrCreate6);
        if (!zIsOne) {
            int[] iArr8 = s0Var9.f35699x;
            r0.multiply(iArr8, s0Var5.f35699x, iArr8, iArrCreate);
        }
        if (!zIsOne2) {
            int[] iArr9 = s0Var9.f35699x;
            r0.multiply(iArr9, s0Var6.f35699x, iArr9, iArrCreate);
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[1];
        fVarArr[c10] = s0Var9;
        return new t0(curve, s0Var7, s0Var8, fVarArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new t0(null, getAffineXCoord(), getAffineYCoord());
    }

    public org.bouncycastle.math.ec.f doubleProductFromSquares(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3, org.bouncycastle.math.ec.f fVar4) {
        return fVar.add(fVar2).square().subtract(fVar3).subtract(fVar4);
    }

    public org.bouncycastle.math.ec.f eight(org.bouncycastle.math.ec.f fVar) {
        return four(two(fVar));
    }

    public org.bouncycastle.math.ec.f four(org.bouncycastle.math.ec.f fVar) {
        return two(two(fVar));
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new t0(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
    }

    public org.bouncycastle.math.ec.f three(org.bouncycastle.math.ec.f fVar) {
        return two(fVar).add(fVar);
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
        s0 s0Var = (s0) this.f35781y;
        if (s0Var.isZero()) {
            return curve.getInfinity();
        }
        s0 s0Var2 = (s0) this.f35780x;
        s0 s0Var3 = (s0) this.zs[0];
        int[] iArrCreate = hh.n.create(33);
        int[] iArrCreate2 = hh.n.create(17);
        int[] iArrCreate3 = hh.n.create(17);
        int[] iArrCreate4 = hh.n.create(17);
        r0.square(s0Var.f35699x, iArrCreate4, iArrCreate);
        int[] iArrCreate5 = hh.n.create(17);
        r0.square(iArrCreate4, iArrCreate5, iArrCreate);
        boolean zIsOne = s0Var3.isOne();
        int[] iArr = s0Var3.f35699x;
        if (!zIsOne) {
            r0.square(iArr, iArrCreate3, iArrCreate);
            iArr = iArrCreate3;
        }
        r0.subtract(s0Var2.f35699x, iArr, iArrCreate2);
        r0.add(s0Var2.f35699x, iArr, iArrCreate3);
        r0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreate);
        hh.n.addBothTo(17, iArrCreate3, iArrCreate3, iArrCreate3);
        r0.reduce23(iArrCreate3);
        r0.multiply(iArrCreate4, s0Var2.f35699x, iArrCreate4, iArrCreate);
        hh.n.shiftUpBits(17, iArrCreate4, 2, 0);
        r0.reduce23(iArrCreate4);
        hh.n.shiftUpBits(17, iArrCreate5, 3, 0, iArrCreate2);
        r0.reduce23(iArrCreate2);
        s0 s0Var4 = new s0(iArrCreate5);
        r0.square(iArrCreate3, s0Var4.f35699x, iArrCreate);
        int[] iArr2 = s0Var4.f35699x;
        r0.subtract(iArr2, iArrCreate4, iArr2);
        int[] iArr3 = s0Var4.f35699x;
        r0.subtract(iArr3, iArrCreate4, iArr3);
        s0 s0Var5 = new s0(iArrCreate4);
        r0.subtract(iArrCreate4, s0Var4.f35699x, s0Var5.f35699x);
        int[] iArr4 = s0Var5.f35699x;
        r0.multiply(iArr4, iArrCreate3, iArr4, iArrCreate);
        int[] iArr5 = s0Var5.f35699x;
        r0.subtract(iArr5, iArrCreate2, iArr5);
        s0 s0Var6 = new s0(iArrCreate3);
        r0.twice(s0Var.f35699x, s0Var6.f35699x);
        if (!zIsOne) {
            int[] iArr6 = s0Var6.f35699x;
            r0.multiply(iArr6, s0Var3.f35699x, iArr6, iArrCreate);
        }
        return new t0(curve, s0Var4, s0Var5, new org.bouncycastle.math.ec.f[]{s0Var6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public org.bouncycastle.math.ec.f two(org.bouncycastle.math.ec.f fVar) {
        return fVar.add(fVar);
    }

    public t0(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
