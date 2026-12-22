package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class d extends g.b {
    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        c cVar = (c) this.f37066x;
        c cVar2 = (c) this.f37067y;
        c cVar3 = (c) gVar.getXCoord();
        c cVar4 = (c) gVar.getYCoord();
        c cVar5 = (c) this.zs[0];
        c cVar6 = (c) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.c.createExt();
        int[] iArrCreate = tl.c.create();
        int[] iArrCreate2 = tl.c.create();
        int[] iArrCreate3 = tl.c.create();
        boolean zIsOne = cVar5.isOne();
        if (zIsOne) {
            iArr = cVar3.f36987x;
            iArr2 = cVar4.f36987x;
        } else {
            b.square(cVar5.f36987x, iArrCreate2);
            b.multiply(iArrCreate2, cVar3.f36987x, iArrCreate);
            b.multiply(iArrCreate2, cVar5.f36987x, iArrCreate2);
            b.multiply(iArrCreate2, cVar4.f36987x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = cVar6.isOne();
        if (zIsOne2) {
            iArr3 = cVar.f36987x;
            iArr4 = cVar2.f36987x;
        } else {
            b.square(cVar6.f36987x, iArrCreate3);
            b.multiply(iArrCreate3, cVar.f36987x, iArrCreateExt);
            b.multiply(iArrCreate3, cVar6.f36987x, iArrCreate3);
            b.multiply(iArrCreate3, cVar2.f36987x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.c.create();
        b.subtract(iArr3, iArr, iArrCreate4);
        b.subtract(iArr4, iArr2, iArrCreate);
        if (tl.c.isZero(iArrCreate4)) {
            return tl.c.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        b.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.c.create();
        b.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        b.multiply(iArrCreate2, iArr3, iArrCreate2);
        b.negate(iArrCreate5, iArrCreate5);
        tl.c.mul(iArr4, iArrCreate5, iArrCreateExt);
        b.reduce32(tl.c.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        c cVar7 = new c(iArrCreate3);
        b.square(iArrCreate, cVar7.f36987x);
        int[] iArr5 = cVar7.f36987x;
        b.subtract(iArr5, iArrCreate5, iArr5);
        c cVar8 = new c(iArrCreate5);
        b.subtract(iArrCreate2, cVar7.f36987x, cVar8.f36987x);
        b.multiplyAddToExt(cVar8.f36987x, iArrCreate, iArrCreateExt);
        b.reduce(iArrCreateExt, cVar8.f36987x);
        c cVar9 = new c(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = cVar9.f36987x;
            b.multiply(iArr6, cVar5.f36987x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = cVar9.f36987x;
            b.multiply(iArr7, cVar6.f36987x, iArr7);
        }
        return new d(curve, cVar7, cVar8, new org.spongycastle.math.ec.e[]{cVar9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new d(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new d(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        c cVar = (c) this.f37067y;
        if (cVar.isZero()) {
            return curve.getInfinity();
        }
        c cVar2 = (c) this.f37066x;
        c cVar3 = (c) this.zs[0];
        int[] iArrCreate = tl.c.create();
        int[] iArrCreate2 = tl.c.create();
        int[] iArrCreate3 = tl.c.create();
        b.square(cVar.f36987x, iArrCreate3);
        int[] iArrCreate4 = tl.c.create();
        b.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = cVar3.isOne();
        int[] iArr = cVar3.f36987x;
        if (!zIsOne) {
            b.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        b.subtract(cVar2.f36987x, iArr, iArrCreate);
        b.add(cVar2.f36987x, iArr, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        b.reduce32(tl.c.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        b.multiply(iArrCreate3, cVar2.f36987x, iArrCreate3);
        b.reduce32(tl.m.shiftUpBits(4, iArrCreate3, 2, 0), iArrCreate3);
        b.reduce32(tl.m.shiftUpBits(4, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        c cVar4 = new c(iArrCreate4);
        b.square(iArrCreate2, cVar4.f36987x);
        int[] iArr2 = cVar4.f36987x;
        b.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = cVar4.f36987x;
        b.subtract(iArr3, iArrCreate3, iArr3);
        c cVar5 = new c(iArrCreate3);
        b.subtract(iArrCreate3, cVar4.f36987x, cVar5.f36987x);
        int[] iArr4 = cVar5.f36987x;
        b.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = cVar5.f36987x;
        b.subtract(iArr5, iArrCreate, iArr5);
        c cVar6 = new c(iArrCreate2);
        b.twice(cVar.f36987x, cVar6.f36987x);
        if (!zIsOne) {
            int[] iArr6 = cVar6.f36987x;
            b.multiply(iArr6, cVar3.f36987x, iArr6);
        }
        return new d(curve, cVar4, cVar5, new org.spongycastle.math.ec.e[]{cVar6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public d(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
