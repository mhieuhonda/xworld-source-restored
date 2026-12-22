package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class j extends g.b {
    public j(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        i iVar = (i) this.f37066x;
        i iVar2 = (i) this.f37067y;
        i iVar3 = (i) gVar.getXCoord();
        i iVar4 = (i) gVar.getYCoord();
        i iVar5 = (i) this.zs[0];
        i iVar6 = (i) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.d.createExt();
        int[] iArrCreate = tl.d.create();
        int[] iArrCreate2 = tl.d.create();
        int[] iArrCreate3 = tl.d.create();
        boolean zIsOne = iVar5.isOne();
        if (zIsOne) {
            iArr = iVar3.f37003x;
            iArr2 = iVar4.f37003x;
        } else {
            h.square(iVar5.f37003x, iArrCreate2);
            h.multiply(iArrCreate2, iVar3.f37003x, iArrCreate);
            h.multiply(iArrCreate2, iVar5.f37003x, iArrCreate2);
            h.multiply(iArrCreate2, iVar4.f37003x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = iVar6.isOne();
        if (zIsOne2) {
            iArr3 = iVar.f37003x;
            iArr4 = iVar2.f37003x;
        } else {
            h.square(iVar6.f37003x, iArrCreate3);
            h.multiply(iArrCreate3, iVar.f37003x, iArrCreateExt);
            h.multiply(iArrCreate3, iVar6.f37003x, iArrCreate3);
            h.multiply(iArrCreate3, iVar2.f37003x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.d.create();
        h.subtract(iArr3, iArr, iArrCreate4);
        h.subtract(iArr4, iArr2, iArrCreate);
        if (tl.d.isZero(iArrCreate4)) {
            return tl.d.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        h.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.d.create();
        h.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        h.multiply(iArrCreate2, iArr3, iArrCreate2);
        h.negate(iArrCreate5, iArrCreate5);
        tl.d.mul(iArr4, iArrCreate5, iArrCreateExt);
        h.reduce32(tl.d.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        i iVar7 = new i(iArrCreate3);
        h.square(iArrCreate, iVar7.f37003x);
        int[] iArr5 = iVar7.f37003x;
        h.subtract(iArr5, iArrCreate5, iArr5);
        i iVar8 = new i(iArrCreate5);
        h.subtract(iArrCreate2, iVar7.f37003x, iVar8.f37003x);
        h.multiplyAddToExt(iVar8.f37003x, iArrCreate, iArrCreateExt);
        h.reduce(iArrCreateExt, iVar8.f37003x);
        i iVar9 = new i(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = iVar9.f37003x;
            h.multiply(iArr6, iVar5.f37003x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = iVar9.f37003x;
            h.multiply(iArr7, iVar6.f37003x, iArr7);
        }
        return new j(curve, iVar7, iVar8, new org.spongycastle.math.ec.e[]{iVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new j(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new j(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        i iVar = (i) this.f37067y;
        if (iVar.isZero()) {
            return curve.getInfinity();
        }
        i iVar2 = (i) this.f37066x;
        i iVar3 = (i) this.zs[0];
        int[] iArrCreate = tl.d.create();
        int[] iArrCreate2 = tl.d.create();
        int[] iArrCreate3 = tl.d.create();
        h.square(iVar.f37003x, iArrCreate3);
        int[] iArrCreate4 = tl.d.create();
        h.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = iVar3.isOne();
        int[] iArr = iVar3.f37003x;
        if (!zIsOne) {
            h.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        h.subtract(iVar2.f37003x, iArr, iArrCreate);
        h.add(iVar2.f37003x, iArr, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.reduce32(tl.d.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        h.multiply(iArrCreate3, iVar2.f37003x, iArrCreate3);
        h.reduce32(tl.m.shiftUpBits(5, iArrCreate3, 2, 0), iArrCreate3);
        h.reduce32(tl.m.shiftUpBits(5, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        i iVar4 = new i(iArrCreate4);
        h.square(iArrCreate2, iVar4.f37003x);
        int[] iArr2 = iVar4.f37003x;
        h.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = iVar4.f37003x;
        h.subtract(iArr3, iArrCreate3, iArr3);
        i iVar5 = new i(iArrCreate3);
        h.subtract(iArrCreate3, iVar4.f37003x, iVar5.f37003x);
        int[] iArr4 = iVar5.f37003x;
        h.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = iVar5.f37003x;
        h.subtract(iArr5, iArrCreate, iArr5);
        i iVar6 = new i(iArrCreate2);
        h.twice(iVar.f37003x, iVar6.f37003x);
        if (!zIsOne) {
            int[] iArr6 = iVar6.f37003x;
            h.multiply(iArr6, iVar3.f37003x, iArr6);
        }
        return new j(curve, iVar4, iVar5, new org.spongycastle.math.ec.e[]{iVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public j(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public j(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
