package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class z extends g.b {
    public z(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        y yVar = (y) this.f37066x;
        y yVar2 = (y) this.f37067y;
        y yVar3 = (y) gVar.getXCoord();
        y yVar4 = (y) gVar.getYCoord();
        y yVar5 = (y) this.zs[0];
        y yVar6 = (y) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.f.createExt();
        int[] iArrCreate = tl.f.create();
        int[] iArrCreate2 = tl.f.create();
        int[] iArrCreate3 = tl.f.create();
        boolean zIsOne = yVar5.isOne();
        if (zIsOne) {
            iArr = yVar3.f37044x;
            iArr2 = yVar4.f37044x;
        } else {
            x.square(yVar5.f37044x, iArrCreate2);
            x.multiply(iArrCreate2, yVar3.f37044x, iArrCreate);
            x.multiply(iArrCreate2, yVar5.f37044x, iArrCreate2);
            x.multiply(iArrCreate2, yVar4.f37044x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = yVar6.isOne();
        if (zIsOne2) {
            iArr3 = yVar.f37044x;
            iArr4 = yVar2.f37044x;
        } else {
            x.square(yVar6.f37044x, iArrCreate3);
            x.multiply(iArrCreate3, yVar.f37044x, iArrCreateExt);
            x.multiply(iArrCreate3, yVar6.f37044x, iArrCreate3);
            x.multiply(iArrCreate3, yVar2.f37044x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.f.create();
        x.subtract(iArr3, iArr, iArrCreate4);
        x.subtract(iArr4, iArr2, iArrCreate);
        if (tl.f.isZero(iArrCreate4)) {
            return tl.f.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        x.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.f.create();
        x.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        x.multiply(iArrCreate2, iArr3, iArrCreate2);
        x.negate(iArrCreate5, iArrCreate5);
        tl.f.mul(iArr4, iArrCreate5, iArrCreateExt);
        x.reduce32(tl.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        y yVar7 = new y(iArrCreate3);
        x.square(iArrCreate, yVar7.f37044x);
        int[] iArr5 = yVar7.f37044x;
        x.subtract(iArr5, iArrCreate5, iArr5);
        y yVar8 = new y(iArrCreate5);
        x.subtract(iArrCreate2, yVar7.f37044x, yVar8.f37044x);
        x.multiplyAddToExt(yVar8.f37044x, iArrCreate, iArrCreateExt);
        x.reduce(iArrCreateExt, yVar8.f37044x);
        y yVar9 = new y(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = yVar9.f37044x;
            x.multiply(iArr6, yVar5.f37044x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = yVar9.f37044x;
            x.multiply(iArr7, yVar6.f37044x, iArr7);
        }
        return new z(curve, yVar7, yVar8, new org.spongycastle.math.ec.e[]{yVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new z(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new z(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        y yVar = (y) this.f37067y;
        if (yVar.isZero()) {
            return curve.getInfinity();
        }
        y yVar2 = (y) this.f37066x;
        y yVar3 = (y) this.zs[0];
        int[] iArrCreate = tl.f.create();
        x.square(yVar.f37044x, iArrCreate);
        int[] iArrCreate2 = tl.f.create();
        x.square(iArrCreate, iArrCreate2);
        int[] iArrCreate3 = tl.f.create();
        x.square(yVar2.f37044x, iArrCreate3);
        x.reduce32(tl.f.addBothTo(iArrCreate3, iArrCreate3, iArrCreate3), iArrCreate3);
        x.multiply(iArrCreate, yVar2.f37044x, iArrCreate);
        x.reduce32(tl.m.shiftUpBits(7, iArrCreate, 2, 0), iArrCreate);
        int[] iArrCreate4 = tl.f.create();
        x.reduce32(tl.m.shiftUpBits(7, iArrCreate2, 3, 0, iArrCreate4), iArrCreate4);
        y yVar4 = new y(iArrCreate2);
        x.square(iArrCreate3, yVar4.f37044x);
        int[] iArr = yVar4.f37044x;
        x.subtract(iArr, iArrCreate, iArr);
        int[] iArr2 = yVar4.f37044x;
        x.subtract(iArr2, iArrCreate, iArr2);
        y yVar5 = new y(iArrCreate);
        x.subtract(iArrCreate, yVar4.f37044x, yVar5.f37044x);
        int[] iArr3 = yVar5.f37044x;
        x.multiply(iArr3, iArrCreate3, iArr3);
        int[] iArr4 = yVar5.f37044x;
        x.subtract(iArr4, iArrCreate4, iArr4);
        y yVar6 = new y(iArrCreate3);
        x.twice(yVar.f37044x, yVar6.f37044x);
        if (!yVar3.isOne()) {
            int[] iArr5 = yVar6.f37044x;
            x.multiply(iArr5, yVar3.f37044x, iArr5);
        }
        return new z(curve, yVar4, yVar5, new org.spongycastle.math.ec.e[]{yVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public z(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public z(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
