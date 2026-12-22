package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class r extends i.c {
    public r(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        q qVar = (q) this.f35780x;
        q qVar2 = (q) this.f35781y;
        q qVar3 = (q) iVar.getXCoord();
        q qVar4 = (q) iVar.getYCoord();
        q qVar5 = (q) this.zs[0];
        q qVar6 = (q) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.f.createExt();
        int[] iArrCreate = hh.f.create();
        int[] iArrCreate2 = hh.f.create();
        int[] iArrCreate3 = hh.f.create();
        boolean zIsOne = qVar5.isOne();
        if (zIsOne) {
            iArr = qVar3.f35681x;
            iArr2 = qVar4.f35681x;
        } else {
            p.square(qVar5.f35681x, iArrCreate2);
            p.multiply(iArrCreate2, qVar3.f35681x, iArrCreate);
            p.multiply(iArrCreate2, qVar5.f35681x, iArrCreate2);
            p.multiply(iArrCreate2, qVar4.f35681x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = qVar6.isOne();
        if (zIsOne2) {
            iArr3 = qVar.f35681x;
            iArr4 = qVar2.f35681x;
        } else {
            p.square(qVar6.f35681x, iArrCreate3);
            p.multiply(iArrCreate3, qVar.f35681x, iArrCreateExt);
            p.multiply(iArrCreate3, qVar6.f35681x, iArrCreate3);
            p.multiply(iArrCreate3, qVar2.f35681x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.f.create();
        p.subtract(iArr3, iArr, iArrCreate4);
        p.subtract(iArr4, iArr2, iArrCreate);
        if (hh.f.isZero(iArrCreate4)) {
            return hh.f.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        p.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.f.create();
        p.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        p.multiply(iArrCreate2, iArr3, iArrCreate2);
        p.negate(iArrCreate5, iArrCreate5);
        hh.f.mul(iArr4, iArrCreate5, iArrCreateExt);
        p.reduce32(hh.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        q qVar7 = new q(iArrCreate3);
        p.square(iArrCreate, qVar7.f35681x);
        int[] iArr5 = qVar7.f35681x;
        p.subtract(iArr5, iArrCreate5, iArr5);
        q qVar8 = new q(iArrCreate5);
        p.subtract(iArrCreate2, qVar7.f35681x, qVar8.f35681x);
        p.multiplyAddToExt(qVar8.f35681x, iArrCreate, iArrCreateExt);
        p.reduce(iArrCreateExt, qVar8.f35681x);
        q qVar9 = new q(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = qVar9.f35681x;
            p.multiply(iArr6, qVar5.f35681x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = qVar9.f35681x;
            p.multiply(iArr7, qVar6.f35681x, iArr7);
        }
        return new r(curve, qVar7, qVar8, new org.bouncycastle.math.ec.f[]{qVar9});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new r(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new r(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        q qVar = (q) this.f35781y;
        if (qVar.isZero()) {
            return curve.getInfinity();
        }
        q qVar2 = (q) this.f35780x;
        q qVar3 = (q) this.zs[0];
        int[] iArrCreate = hh.f.create();
        p.square(qVar.f35681x, iArrCreate);
        int[] iArrCreate2 = hh.f.create();
        p.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = hh.f.create();
        p.square(qVar2.f35681x, iArrCreate3);
        p.reduce32(hh.f.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        p.multiply(iArrCreate, qVar2.f35681x, iArrCreate);
        p.reduce32(hh.n.shiftUpBits(6, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = hh.f.create();
        p.reduce32(hh.n.shiftUpBits(6, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        q qVar4 = new q(iArrCreate2);
        p.square(iArrCreate3, qVar4.f35681x);
        int[] iArr = qVar4.f35681x;
        p.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = qVar4.f35681x;
        p.subtract(iArr2, iArrCreate, iArr2);
        q qVar5 = new q(iArrCreate);
        p.subtract(iArrCreate, qVar4.f35681x, qVar5.f35681x);
        int[] iArr3 = qVar5.f35681x;
        p.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = qVar5.f35681x;
        p.subtract(iArr4, iArrCreate4, iArr4);
        q qVar6 = new q(iArrCreate3);
        p.twice(qVar.f35681x, qVar6.f35681x);
        if (!qVar3.isOne()) {
            int[] iArr5 = qVar6.f35681x;
            p.multiply(iArr5, qVar3.f35681x, iArr5);
        }
        return new r(curve, qVar4, qVar5, new org.bouncycastle.math.ec.f[]{qVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public r(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
