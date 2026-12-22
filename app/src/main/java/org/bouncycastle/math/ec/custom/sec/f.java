package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class f extends i.c {
    public f(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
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
        m mVar = (m) this.f35780x;
        m mVar2 = (m) this.f35781y;
        m mVar3 = (m) iVar.getXCoord();
        m mVar4 = (m) iVar.getYCoord();
        m mVar5 = (m) this.zs[0];
        m mVar6 = (m) iVar.getZCoord(0);
        int[] iArrCreateExt = hh.e.createExt();
        int[] iArrCreate = hh.e.create();
        int[] iArrCreate2 = hh.e.create();
        int[] iArrCreate3 = hh.e.create();
        boolean zIsOne = mVar5.isOne();
        if (zIsOne) {
            iArr = mVar3.f35650x;
            iArr2 = mVar4.f35650x;
        } else {
            l.square(mVar5.f35650x, iArrCreate2);
            l.multiply(iArrCreate2, mVar3.f35650x, iArrCreate);
            l.multiply(iArrCreate2, mVar5.f35650x, iArrCreate2);
            l.multiply(iArrCreate2, mVar4.f35650x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = mVar6.isOne();
        if (zIsOne2) {
            iArr3 = mVar.f35650x;
            iArr4 = mVar2.f35650x;
        } else {
            l.square(mVar6.f35650x, iArrCreate3);
            l.multiply(iArrCreate3, mVar.f35650x, iArrCreateExt);
            l.multiply(iArrCreate3, mVar6.f35650x, iArrCreate3);
            l.multiply(iArrCreate3, mVar2.f35650x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = hh.e.create();
        l.subtract(iArr3, iArr, iArrCreate4);
        l.subtract(iArr4, iArr2, iArrCreate);
        if (hh.e.isZero(iArrCreate4)) {
            return hh.e.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        l.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.e.create();
        l.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        l.multiply(iArrCreate2, iArr3, iArrCreate2);
        l.negate(iArrCreate5, iArrCreate5);
        hh.e.mul(iArr4, iArrCreate5, iArrCreateExt);
        l.reduce32(hh.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        m mVar7 = new m(iArrCreate3);
        l.square(iArrCreate, mVar7.f35650x);
        int[] iArr5 = mVar7.f35650x;
        l.subtract(iArr5, iArrCreate5, iArr5);
        m mVar8 = new m(iArrCreate5);
        l.subtract(iArrCreate2, mVar7.f35650x, mVar8.f35650x);
        l.multiplyAddToExt(mVar8.f35650x, iArrCreate, iArrCreateExt);
        l.reduce(iArrCreateExt, mVar8.f35650x);
        m mVar9 = new m(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = mVar9.f35650x;
            l.multiply(iArr6, mVar5.f35650x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = mVar9.f35650x;
            l.multiply(iArr7, mVar6.f35650x, iArr7);
        }
        return new f(curve, mVar7, mVar8, new org.bouncycastle.math.ec.f[]{mVar9});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new f(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        return isInfinity() ? this : new f(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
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
        m mVar = (m) this.f35781y;
        if (mVar.isZero()) {
            return curve.getInfinity();
        }
        m mVar2 = (m) this.f35780x;
        m mVar3 = (m) this.zs[0];
        int[] iArrCreate = hh.e.create();
        l.square(mVar.f35650x, iArrCreate);
        int[] iArrCreate2 = hh.e.create();
        l.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = hh.e.create();
        l.square(mVar2.f35650x, iArrCreate3);
        l.reduce32(hh.e.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        l.multiply(iArrCreate, mVar2.f35650x, iArrCreate);
        l.reduce32(hh.n.shiftUpBits(5, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = hh.e.create();
        l.reduce32(hh.n.shiftUpBits(5, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        m mVar4 = new m(iArrCreate2);
        l.square(iArrCreate3, mVar4.f35650x);
        int[] iArr = mVar4.f35650x;
        l.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = mVar4.f35650x;
        l.subtract(iArr2, iArrCreate, iArr2);
        m mVar5 = new m(iArrCreate);
        l.subtract(iArrCreate, mVar4.f35650x, mVar5.f35650x);
        int[] iArr3 = mVar5.f35650x;
        l.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = mVar5.f35650x;
        l.subtract(iArr4, iArrCreate4, iArr4);
        m mVar6 = new m(iArrCreate3);
        l.twice(mVar.f35650x, mVar6.f35650x);
        if (!mVar3.isOne()) {
            int[] iArr5 = mVar6.f35650x;
            l.multiply(iArr5, mVar3.f35650x, iArr5);
        }
        return new f(curve, mVar4, mVar5, new org.bouncycastle.math.ec.f[]{mVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public f(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
