package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class v extends i.c {
    public v(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        u uVar = (u) this.f35780x;
        u uVar2 = (u) this.f35781y;
        u uVar3 = (u) iVar.getXCoord();
        u uVar4 = (u) iVar.getYCoord();
        u uVar5 = (u) this.zs[0];
        u uVar6 = (u) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.f.createExt();
        int[] iArrCreate = hh.f.create();
        int[] iArrCreate2 = hh.f.create();
        int[] iArrCreate3 = hh.f.create();
        boolean zIsOne = uVar5.isOne();
        if (zIsOne) {
            iArr = uVar3.f35711x;
            iArr2 = uVar4.f35711x;
        } else {
            t.square(uVar5.f35711x, iArrCreate2);
            t.multiply(iArrCreate2, uVar3.f35711x, iArrCreate);
            t.multiply(iArrCreate2, uVar5.f35711x, iArrCreate2);
            t.multiply(iArrCreate2, uVar4.f35711x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = uVar6.isOne();
        if (zIsOne2) {
            iArr3 = uVar.f35711x;
            iArr4 = uVar2.f35711x;
        } else {
            t.square(uVar6.f35711x, iArrCreate3);
            t.multiply(iArrCreate3, uVar.f35711x, iArrCreateExt);
            t.multiply(iArrCreate3, uVar6.f35711x, iArrCreate3);
            t.multiply(iArrCreate3, uVar2.f35711x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.f.create();
        t.subtract(iArr3, iArr, iArrCreate4);
        t.subtract(iArr4, iArr2, iArrCreate);
        if (hh.f.isZero(iArrCreate4)) {
            return hh.f.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        t.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.f.create();
        t.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        t.multiply(iArrCreate2, iArr3, iArrCreate2);
        t.negate(iArrCreate5, iArrCreate5);
        hh.f.mul(iArr4, iArrCreate5, iArrCreateExt);
        t.reduce32(hh.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        u uVar7 = new u(iArrCreate3);
        t.square(iArrCreate, uVar7.f35711x);
        int[] iArr5 = uVar7.f35711x;
        t.subtract(iArr5, iArrCreate5, iArr5);
        u uVar8 = new u(iArrCreate5);
        t.subtract(iArrCreate2, uVar7.f35711x, uVar8.f35711x);
        t.multiplyAddToExt(uVar8.f35711x, iArrCreate, iArrCreateExt);
        t.reduce(iArrCreateExt, uVar8.f35711x);
        u uVar9 = new u(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = uVar9.f35711x;
            t.multiply(iArr6, uVar5.f35711x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = uVar9.f35711x;
            t.multiply(iArr7, uVar6.f35711x, iArr7);
        }
        return new v(curve, uVar7, uVar8, new org.bouncycastle.math.ec.f[]{uVar9});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new v(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new v(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        u uVar = (u) this.f35781y;
        if (uVar.isZero()) {
            return curve.getInfinity();
        }
        u uVar2 = (u) this.f35780x;
        u uVar3 = (u) this.zs[0];
        int[] iArrCreate = hh.f.create();
        int[] iArrCreate2 = hh.f.create();
        int[] iArrCreate3 = hh.f.create();
        t.square(uVar.f35711x, iArrCreate3);
        int[] iArrCreate4 = hh.f.create();
        t.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = uVar3.isOne();
        int[] iArr = uVar3.f35711x;
        if (!zIsOne) {
            t.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        t.subtract(uVar2.f35711x, iArr, iArrCreate);
        t.add(uVar2.f35711x, iArr, iArrCreate2);
        t.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        t.reduce32(hh.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        t.multiply(iArrCreate3, uVar2.f35711x, iArrCreate3);
        t.reduce32(hh.n.shiftUpBits(6, iArrCreate3, 2, 0), iArrCreate3);
        t.reduce32(hh.n.shiftUpBits(6, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        u uVar4 = new u(iArrCreate4);
        t.square(iArrCreate2, uVar4.f35711x);
        int[] iArr2 = uVar4.f35711x;
        t.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = uVar4.f35711x;
        t.subtract(iArr3, iArrCreate3, iArr3);
        u uVar5 = new u(iArrCreate3);
        t.subtract(iArrCreate3, uVar4.f35711x, uVar5.f35711x);
        int[] iArr4 = uVar5.f35711x;
        t.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = uVar5.f35711x;
        t.subtract(iArr5, iArrCreate, iArr5);
        u uVar6 = new u(iArrCreate2);
        t.twice(uVar.f35711x, uVar6.f35711x);
        if (!zIsOne) {
            int[] iArr6 = uVar6.f35711x;
            t.multiply(iArr6, uVar3.f35711x, iArr6);
        }
        return new v(curve, uVar4, uVar5, new org.bouncycastle.math.ec.f[]{uVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public v(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
