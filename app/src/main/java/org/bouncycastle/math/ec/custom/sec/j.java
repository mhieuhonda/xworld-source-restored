package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class j extends i.c {
    public j(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        i iVar2 = (i) this.f35780x;
        i iVar3 = (i) this.f35781y;
        i iVar4 = (i) iVar.getXCoord();
        i iVar5 = (i) iVar.getYCoord();
        i iVar6 = (i) this.zs[0];
        i iVar7 = (i) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.e.createExt();
        int[] iArrCreate = hh.e.create();
        int[] iArrCreate2 = hh.e.create();
        int[] iArrCreate3 = hh.e.create();
        boolean zIsOne = iVar6.isOne();
        if (zIsOne) {
            iArr = iVar4.f35620x;
            iArr2 = iVar5.f35620x;
        } else {
            h.square(iVar6.f35620x, iArrCreate2);
            h.multiply(iArrCreate2, iVar4.f35620x, iArrCreate);
            h.multiply(iArrCreate2, iVar6.f35620x, iArrCreate2);
            h.multiply(iArrCreate2, iVar5.f35620x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = iVar7.isOne();
        if (zIsOne2) {
            iArr3 = iVar2.f35620x;
            iArr4 = iVar3.f35620x;
        } else {
            h.square(iVar7.f35620x, iArrCreate3);
            h.multiply(iArrCreate3, iVar2.f35620x, iArrCreateExt);
            h.multiply(iArrCreate3, iVar7.f35620x, iArrCreate3);
            h.multiply(iArrCreate3, iVar3.f35620x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.e.create();
        h.subtract(iArr3, iArr, iArrCreate4);
        h.subtract(iArr4, iArr2, iArrCreate);
        if (hh.e.isZero(iArrCreate4)) {
            return hh.e.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        h.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.e.create();
        h.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        h.multiply(iArrCreate2, iArr3, iArrCreate2);
        h.negate(iArrCreate5, iArrCreate5);
        hh.e.mul(iArr4, iArrCreate5, iArrCreateExt);
        h.reduce32(hh.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        i iVar8 = new i(iArrCreate3);
        h.square(iArrCreate, iVar8.f35620x);
        int[] iArr5 = iVar8.f35620x;
        h.subtract(iArr5, iArrCreate5, iArr5);
        i iVar9 = new i(iArrCreate5);
        h.subtract(iArrCreate2, iVar8.f35620x, iVar9.f35620x);
        h.multiplyAddToExt(iVar9.f35620x, iArrCreate, iArrCreateExt);
        h.reduce(iArrCreateExt, iVar9.f35620x);
        i iVar10 = new i(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = iVar10.f35620x;
            h.multiply(iArr6, iVar6.f35620x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = iVar10.f35620x;
            h.multiply(iArr7, iVar7.f35620x, iArr7);
        }
        return new j(curve, iVar8, iVar9, new org.bouncycastle.math.ec.f[]{iVar10});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new j(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new j(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        i iVar = (i) this.f35781y;
        if (iVar.isZero()) {
            return curve.getInfinity();
        }
        i iVar2 = (i) this.f35780x;
        i iVar3 = (i) this.zs[0];
        int[] iArrCreate = hh.e.create();
        int[] iArrCreate2 = hh.e.create();
        int[] iArrCreate3 = hh.e.create();
        h.square(iVar.f35620x, iArrCreate3);
        int[] iArrCreate4 = hh.e.create();
        h.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = iVar3.isOne();
        int[] iArr = iVar3.f35620x;
        if (!zIsOne) {
            h.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        h.subtract(iVar2.f35620x, iArr, iArrCreate);
        h.add(iVar2.f35620x, iArr, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.reduce32(hh.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        h.multiply(iArrCreate3, iVar2.f35620x, iArrCreate3);
        h.reduce32(hh.n.shiftUpBits(5, iArrCreate3, 2, 0), iArrCreate3);
        h.reduce32(hh.n.shiftUpBits(5, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        i iVar4 = new i(iArrCreate4);
        h.square(iArrCreate2, iVar4.f35620x);
        int[] iArr2 = iVar4.f35620x;
        h.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = iVar4.f35620x;
        h.subtract(iArr3, iArrCreate3, iArr3);
        i iVar5 = new i(iArrCreate3);
        h.subtract(iArrCreate3, iVar4.f35620x, iVar5.f35620x);
        int[] iArr4 = iVar5.f35620x;
        h.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = iVar5.f35620x;
        h.subtract(iArr5, iArrCreate, iArr5);
        i iVar6 = new i(iArrCreate2);
        h.twice(iVar.f35620x, iVar6.f35620x);
        if (!zIsOne) {
            int[] iArr6 = iVar6.f35620x;
            h.multiply(iArr6, iVar3.f35620x, iArr6);
        }
        return new j(curve, iVar4, iVar5, new org.bouncycastle.math.ec.f[]{iVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public j(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
