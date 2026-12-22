package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class r extends g.b {
    public r(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        q qVar = (q) this.f37066x;
        q qVar2 = (q) this.f37067y;
        q qVar3 = (q) gVar.getXCoord();
        q qVar4 = (q) gVar.getYCoord();
        q qVar5 = (q) this.zs[0];
        q qVar6 = (q) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.e.createExt();
        int[] iArrCreate = tl.e.create();
        int[] iArrCreate2 = tl.e.create();
        int[] iArrCreate3 = tl.e.create();
        boolean zIsOne = qVar5.isOne();
        if (zIsOne) {
            iArr = qVar3.f37024x;
            iArr2 = qVar4.f37024x;
        } else {
            p.square(qVar5.f37024x, iArrCreate2);
            p.multiply(iArrCreate2, qVar3.f37024x, iArrCreate);
            p.multiply(iArrCreate2, qVar5.f37024x, iArrCreate2);
            p.multiply(iArrCreate2, qVar4.f37024x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = qVar6.isOne();
        if (zIsOne2) {
            iArr3 = qVar.f37024x;
            iArr4 = qVar2.f37024x;
        } else {
            p.square(qVar6.f37024x, iArrCreate3);
            p.multiply(iArrCreate3, qVar.f37024x, iArrCreateExt);
            p.multiply(iArrCreate3, qVar6.f37024x, iArrCreate3);
            p.multiply(iArrCreate3, qVar2.f37024x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.e.create();
        p.subtract(iArr3, iArr, iArrCreate4);
        p.subtract(iArr4, iArr2, iArrCreate);
        if (tl.e.isZero(iArrCreate4)) {
            return tl.e.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        p.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.e.create();
        p.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        p.multiply(iArrCreate2, iArr3, iArrCreate2);
        p.negate(iArrCreate5, iArrCreate5);
        tl.e.mul(iArr4, iArrCreate5, iArrCreateExt);
        p.reduce32(tl.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        q qVar7 = new q(iArrCreate3);
        p.square(iArrCreate, qVar7.f37024x);
        int[] iArr5 = qVar7.f37024x;
        p.subtract(iArr5, iArrCreate5, iArr5);
        q qVar8 = new q(iArrCreate5);
        p.subtract(iArrCreate2, qVar7.f37024x, qVar8.f37024x);
        p.multiplyAddToExt(qVar8.f37024x, iArrCreate, iArrCreateExt);
        p.reduce(iArrCreateExt, qVar8.f37024x);
        q qVar9 = new q(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = qVar9.f37024x;
            p.multiply(iArr6, qVar5.f37024x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = qVar9.f37024x;
            p.multiply(iArr7, qVar6.f37024x, iArr7);
        }
        return new r(curve, qVar7, qVar8, new org.spongycastle.math.ec.e[]{qVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new r(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new r(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        q qVar = (q) this.f37067y;
        if (qVar.isZero()) {
            return curve.getInfinity();
        }
        q qVar2 = (q) this.f37066x;
        q qVar3 = (q) this.zs[0];
        int[] iArrCreate = tl.e.create();
        p.square(qVar.f37024x, iArrCreate);
        int[] iArrCreate2 = tl.e.create();
        p.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = tl.e.create();
        p.square(qVar2.f37024x, iArrCreate3);
        p.reduce32(tl.e.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        p.multiply(iArrCreate, qVar2.f37024x, iArrCreate);
        p.reduce32(tl.m.shiftUpBits(6, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = tl.e.create();
        p.reduce32(tl.m.shiftUpBits(6, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        q qVar4 = new q(iArrCreate2);
        p.square(iArrCreate3, qVar4.f37024x);
        int[] iArr = qVar4.f37024x;
        p.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = qVar4.f37024x;
        p.subtract(iArr2, iArrCreate, iArr2);
        q qVar5 = new q(iArrCreate);
        p.subtract(iArrCreate, qVar4.f37024x, qVar5.f37024x);
        int[] iArr3 = qVar5.f37024x;
        p.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = qVar5.f37024x;
        p.subtract(iArr4, iArrCreate4, iArr4);
        q qVar6 = new q(iArrCreate3);
        p.twice(qVar.f37024x, qVar6.f37024x);
        if (!qVar3.isOne()) {
            int[] iArr5 = qVar6.f37024x;
            p.multiply(iArr5, qVar3.f37024x, iArr5);
        }
        return new r(curve, qVar4, qVar5, new org.spongycastle.math.ec.e[]{qVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public r(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public r(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
