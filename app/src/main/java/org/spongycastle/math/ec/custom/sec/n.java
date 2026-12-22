package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class n extends g.b {
    public n(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return this;
        }
        if (this == gVar) {
            return twice();
        }
        org.spongycastle.math.ec.d curve = getCurve();
        m mVar = (m) this.f37066x;
        m mVar2 = (m) this.f37067y;
        m mVar3 = (m) gVar.getXCoord();
        m mVar4 = (m) gVar.getYCoord();
        m mVar5 = (m) this.zs[0];
        m mVar6 = (m) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.d.createExt();
        int[] iArrCreate = tl.d.create();
        int[] iArrCreate2 = tl.d.create();
        int[] iArrCreate3 = tl.d.create();
        boolean zIsOne = mVar5.isOne();
        if (zIsOne) {
            iArr = mVar3.f37013x;
            iArr2 = mVar4.f37013x;
        } else {
            l.square(mVar5.f37013x, iArrCreate2);
            l.multiply(iArrCreate2, mVar3.f37013x, iArrCreate);
            l.multiply(iArrCreate2, mVar5.f37013x, iArrCreate2);
            l.multiply(iArrCreate2, mVar4.f37013x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = mVar6.isOne();
        if (zIsOne2) {
            iArr3 = mVar.f37013x;
            iArr4 = mVar2.f37013x;
        } else {
            l.square(mVar6.f37013x, iArrCreate3);
            l.multiply(iArrCreate3, mVar.f37013x, iArrCreateExt);
            l.multiply(iArrCreate3, mVar6.f37013x, iArrCreate3);
            l.multiply(iArrCreate3, mVar2.f37013x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.d.create();
        l.subtract(iArr3, iArr, iArrCreate4);
        l.subtract(iArr4, iArr2, iArrCreate);
        if (tl.d.isZero(iArrCreate4)) {
            return tl.d.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        l.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.d.create();
        l.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        l.multiply(iArrCreate2, iArr3, iArrCreate2);
        l.negate(iArrCreate5, iArrCreate5);
        tl.d.mul(iArr4, iArrCreate5, iArrCreateExt);
        l.reduce32(tl.d.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        m mVar7 = new m(iArrCreate3);
        l.square(iArrCreate, mVar7.f37013x);
        int[] iArr5 = mVar7.f37013x;
        l.subtract(iArr5, iArrCreate5, iArr5);
        m mVar8 = new m(iArrCreate5);
        l.subtract(iArrCreate2, mVar7.f37013x, mVar8.f37013x);
        l.multiplyAddToExt(mVar8.f37013x, iArrCreate, iArrCreateExt);
        l.reduce(iArrCreateExt, mVar8.f37013x);
        m mVar9 = new m(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = mVar9.f37013x;
            l.multiply(iArr6, mVar5.f37013x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = mVar9.f37013x;
            l.multiply(iArr7, mVar6.f37013x, iArr7);
        }
        return new n(curve, mVar7, mVar8, new org.spongycastle.math.ec.e[]{mVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new n(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new n(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g threeTimes() {
        return (isInfinity() || this.f37067y.isZero()) ? this : twice().add(this);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twice() {
        if (isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        m mVar = (m) this.f37067y;
        if (mVar.isZero()) {
            return curve.getInfinity();
        }
        m mVar2 = (m) this.f37066x;
        m mVar3 = (m) this.zs[0];
        int[] iArrCreate = tl.d.create();
        int[] iArrCreate2 = tl.d.create();
        int[] iArrCreate3 = tl.d.create();
        l.square(mVar.f37013x, iArrCreate3);
        int[] iArrCreate4 = tl.d.create();
        l.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = mVar3.isOne();
        int[] iArr = mVar3.f37013x;
        if (!zIsOne) {
            l.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        l.subtract(mVar2.f37013x, iArr, iArrCreate);
        l.add(mVar2.f37013x, iArr, iArrCreate2);
        l.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        l.reduce32(tl.d.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        l.multiply(iArrCreate3, mVar2.f37013x, iArrCreate3);
        l.reduce32(tl.m.shiftUpBits(5, iArrCreate3, 2, 0), iArrCreate3);
        l.reduce32(tl.m.shiftUpBits(5, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        m mVar4 = new m(iArrCreate4);
        l.square(iArrCreate2, mVar4.f37013x);
        int[] iArr2 = mVar4.f37013x;
        l.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = mVar4.f37013x;
        l.subtract(iArr3, iArrCreate3, iArr3);
        m mVar5 = new m(iArrCreate3);
        l.subtract(iArrCreate3, mVar4.f37013x, mVar5.f37013x);
        int[] iArr4 = mVar5.f37013x;
        l.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = mVar5.f37013x;
        l.subtract(iArr5, iArrCreate, iArr5);
        m mVar6 = new m(iArrCreate2);
        l.twice(mVar.f37013x, mVar6.f37013x);
        if (!zIsOne) {
            int[] iArr6 = mVar6.f37013x;
            l.multiply(iArr6, mVar3.f37013x, iArr6);
        }
        return new n(curve, mVar4, mVar5, new org.spongycastle.math.ec.e[]{mVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public n(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public n(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
