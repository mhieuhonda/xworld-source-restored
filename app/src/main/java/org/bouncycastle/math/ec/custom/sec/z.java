package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class z extends i.c {
    public z(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        y yVar = (y) this.f35780x;
        y yVar2 = (y) this.f35781y;
        y yVar3 = (y) iVar.getXCoord();
        y yVar4 = (y) iVar.getYCoord();
        y yVar5 = (y) this.zs[0];
        y yVar6 = (y) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.g.createExt();
        int[] iArrCreate = hh.g.create();
        int[] iArrCreate2 = hh.g.create();
        int[] iArrCreate3 = hh.g.create();
        boolean zIsOne = yVar5.isOne();
        if (zIsOne) {
            iArr = yVar3.f35737x;
            iArr2 = yVar4.f35737x;
        } else {
            x.square(yVar5.f35737x, iArrCreate2);
            x.multiply(iArrCreate2, yVar3.f35737x, iArrCreate);
            x.multiply(iArrCreate2, yVar5.f35737x, iArrCreate2);
            x.multiply(iArrCreate2, yVar4.f35737x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = yVar6.isOne();
        if (zIsOne2) {
            iArr3 = yVar.f35737x;
            iArr4 = yVar2.f35737x;
        } else {
            x.square(yVar6.f35737x, iArrCreate3);
            x.multiply(iArrCreate3, yVar.f35737x, iArrCreateExt);
            x.multiply(iArrCreate3, yVar6.f35737x, iArrCreate3);
            x.multiply(iArrCreate3, yVar2.f35737x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.g.create();
        x.subtract(iArr3, iArr, iArrCreate4);
        x.subtract(iArr4, iArr2, iArrCreate);
        if (hh.g.isZero(iArrCreate4)) {
            return hh.g.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        x.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.g.create();
        x.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        x.multiply(iArrCreate2, iArr3, iArrCreate2);
        x.negate(iArrCreate5, iArrCreate5);
        hh.g.mul(iArr4, iArrCreate5, iArrCreateExt);
        x.reduce32(hh.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        y yVar7 = new y(iArrCreate3);
        x.square(iArrCreate, yVar7.f35737x);
        int[] iArr5 = yVar7.f35737x;
        x.subtract(iArr5, iArrCreate5, iArr5);
        y yVar8 = new y(iArrCreate5);
        x.subtract(iArrCreate2, yVar7.f35737x, yVar8.f35737x);
        x.multiplyAddToExt(yVar8.f35737x, iArrCreate, iArrCreateExt);
        x.reduce(iArrCreateExt, yVar8.f35737x);
        y yVar9 = new y(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = yVar9.f35737x;
            x.multiply(iArr6, yVar5.f35737x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = yVar9.f35737x;
            x.multiply(iArr7, yVar6.f35737x, iArr7);
        }
        return new z(curve, yVar7, yVar8, new org.bouncycastle.math.ec.f[]{yVar9});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new z(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new z(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        y yVar = (y) this.f35781y;
        if (yVar.isZero()) {
            return curve.getInfinity();
        }
        y yVar2 = (y) this.f35780x;
        y yVar3 = (y) this.zs[0];
        int[] iArrCreate = hh.g.create();
        x.square(yVar.f35737x, iArrCreate);
        int[] iArrCreate2 = hh.g.create();
        x.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = hh.g.create();
        x.square(yVar2.f35737x, iArrCreate3);
        x.reduce32(hh.g.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        x.multiply(iArrCreate, yVar2.f35737x, iArrCreate);
        x.reduce32(hh.n.shiftUpBits(7, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = hh.g.create();
        x.reduce32(hh.n.shiftUpBits(7, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        y yVar4 = new y(iArrCreate2);
        x.square(iArrCreate3, yVar4.f35737x);
        int[] iArr = yVar4.f35737x;
        x.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = yVar4.f35737x;
        x.subtract(iArr2, iArrCreate, iArr2);
        y yVar5 = new y(iArrCreate);
        x.subtract(iArrCreate, yVar4.f35737x, yVar5.f35737x);
        int[] iArr3 = yVar5.f35737x;
        x.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = yVar5.f35737x;
        x.subtract(iArr4, iArrCreate4, iArr4);
        y yVar6 = new y(iArrCreate3);
        x.twice(yVar.f35737x, yVar6.f35737x);
        if (!yVar3.isOne()) {
            int[] iArr5 = yVar6.f35737x;
            x.multiply(iArr5, yVar3.f35737x, iArr5);
        }
        return new z(curve, yVar4, yVar5, new org.bouncycastle.math.ec.f[]{yVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public z(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
