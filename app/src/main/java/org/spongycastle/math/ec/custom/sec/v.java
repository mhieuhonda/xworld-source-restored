package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class v extends g.b {
    public v(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        u uVar = (u) this.f37066x;
        u uVar2 = (u) this.f37067y;
        u uVar3 = (u) gVar.getXCoord();
        u uVar4 = (u) gVar.getYCoord();
        u uVar5 = (u) this.zs[0];
        u uVar6 = (u) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.e.createExt();
        int[] iArrCreate = tl.e.create();
        int[] iArrCreate2 = tl.e.create();
        int[] iArrCreate3 = tl.e.create();
        boolean zIsOne = uVar5.isOne();
        if (zIsOne) {
            iArr = uVar3.f37034x;
            iArr2 = uVar4.f37034x;
        } else {
            t.square(uVar5.f37034x, iArrCreate2);
            t.multiply(iArrCreate2, uVar3.f37034x, iArrCreate);
            t.multiply(iArrCreate2, uVar5.f37034x, iArrCreate2);
            t.multiply(iArrCreate2, uVar4.f37034x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = uVar6.isOne();
        if (zIsOne2) {
            iArr3 = uVar.f37034x;
            iArr4 = uVar2.f37034x;
        } else {
            t.square(uVar6.f37034x, iArrCreate3);
            t.multiply(iArrCreate3, uVar.f37034x, iArrCreateExt);
            t.multiply(iArrCreate3, uVar6.f37034x, iArrCreate3);
            t.multiply(iArrCreate3, uVar2.f37034x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.e.create();
        t.subtract(iArr3, iArr, iArrCreate4);
        t.subtract(iArr4, iArr2, iArrCreate);
        if (tl.e.isZero(iArrCreate4)) {
            return tl.e.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        t.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.e.create();
        t.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        t.multiply(iArrCreate2, iArr3, iArrCreate2);
        t.negate(iArrCreate5, iArrCreate5);
        tl.e.mul(iArr4, iArrCreate5, iArrCreateExt);
        t.reduce32(tl.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        u uVar7 = new u(iArrCreate3);
        t.square(iArrCreate, uVar7.f37034x);
        int[] iArr5 = uVar7.f37034x;
        t.subtract(iArr5, iArrCreate5, iArr5);
        u uVar8 = new u(iArrCreate5);
        t.subtract(iArrCreate2, uVar7.f37034x, uVar8.f37034x);
        t.multiplyAddToExt(uVar8.f37034x, iArrCreate, iArrCreateExt);
        t.reduce(iArrCreateExt, uVar8.f37034x);
        u uVar9 = new u(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = uVar9.f37034x;
            t.multiply(iArr6, uVar5.f37034x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = uVar9.f37034x;
            t.multiply(iArr7, uVar6.f37034x, iArr7);
        }
        return new v(curve, uVar7, uVar8, new org.spongycastle.math.ec.e[]{uVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new v(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new v(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        u uVar = (u) this.f37067y;
        if (uVar.isZero()) {
            return curve.getInfinity();
        }
        u uVar2 = (u) this.f37066x;
        u uVar3 = (u) this.zs[0];
        int[] iArrCreate = tl.e.create();
        int[] iArrCreate2 = tl.e.create();
        int[] iArrCreate3 = tl.e.create();
        t.square(uVar.f37034x, iArrCreate3);
        int[] iArrCreate4 = tl.e.create();
        t.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = uVar3.isOne();
        int[] iArr = uVar3.f37034x;
        if (!zIsOne) {
            t.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        t.subtract(uVar2.f37034x, iArr, iArrCreate);
        t.add(uVar2.f37034x, iArr, iArrCreate2);
        t.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        t.reduce32(tl.e.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        t.multiply(iArrCreate3, uVar2.f37034x, iArrCreate3);
        t.reduce32(tl.m.shiftUpBits(6, iArrCreate3, 2, 0), iArrCreate3);
        t.reduce32(tl.m.shiftUpBits(6, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        u uVar4 = new u(iArrCreate4);
        t.square(iArrCreate2, uVar4.f37034x);
        int[] iArr2 = uVar4.f37034x;
        t.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = uVar4.f37034x;
        t.subtract(iArr3, iArrCreate3, iArr3);
        u uVar5 = new u(iArrCreate3);
        t.subtract(iArrCreate3, uVar4.f37034x, uVar5.f37034x);
        int[] iArr4 = uVar5.f37034x;
        t.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = uVar5.f37034x;
        t.subtract(iArr5, iArrCreate, iArr5);
        u uVar6 = new u(iArrCreate2);
        t.twice(uVar.f37034x, uVar6.f37034x);
        if (!zIsOne) {
            int[] iArr6 = uVar6.f37034x;
            t.multiply(iArr6, uVar3.f37034x, iArr6);
        }
        return new v(curve, uVar4, uVar5, new org.spongycastle.math.ec.e[]{uVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public v(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public v(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
