package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class l0 extends g.b {
    public l0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        k0 k0Var = (k0) this.f37066x;
        k0 k0Var2 = (k0) this.f37067y;
        k0 k0Var3 = (k0) gVar.getXCoord();
        k0 k0Var4 = (k0) gVar.getYCoord();
        k0 k0Var5 = (k0) this.zs[0];
        k0 k0Var6 = (k0) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.g.createExt();
        int[] iArrCreate = tl.g.create();
        int[] iArrCreate2 = tl.g.create();
        int[] iArrCreate3 = tl.g.create();
        boolean zIsOne = k0Var5.isOne();
        if (zIsOne) {
            iArr = k0Var3.f37008x;
            iArr2 = k0Var4.f37008x;
        } else {
            j0.square(k0Var5.f37008x, iArrCreate2);
            j0.multiply(iArrCreate2, k0Var3.f37008x, iArrCreate);
            j0.multiply(iArrCreate2, k0Var5.f37008x, iArrCreate2);
            j0.multiply(iArrCreate2, k0Var4.f37008x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = k0Var6.isOne();
        if (zIsOne2) {
            iArr3 = k0Var.f37008x;
            iArr4 = k0Var2.f37008x;
        } else {
            j0.square(k0Var6.f37008x, iArrCreate3);
            j0.multiply(iArrCreate3, k0Var.f37008x, iArrCreateExt);
            j0.multiply(iArrCreate3, k0Var6.f37008x, iArrCreate3);
            j0.multiply(iArrCreate3, k0Var2.f37008x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.g.create();
        j0.subtract(iArr3, iArr, iArrCreate4);
        j0.subtract(iArr4, iArr2, iArrCreate);
        if (tl.g.isZero(iArrCreate4)) {
            return tl.g.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        j0.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.g.create();
        j0.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        j0.multiply(iArrCreate2, iArr3, iArrCreate2);
        j0.negate(iArrCreate5, iArrCreate5);
        tl.g.mul(iArr4, iArrCreate5, iArrCreateExt);
        j0.reduce32(tl.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        k0 k0Var7 = new k0(iArrCreate3);
        j0.square(iArrCreate, k0Var7.f37008x);
        int[] iArr5 = k0Var7.f37008x;
        j0.subtract(iArr5, iArrCreate5, iArr5);
        k0 k0Var8 = new k0(iArrCreate5);
        j0.subtract(iArrCreate2, k0Var7.f37008x, k0Var8.f37008x);
        j0.multiplyAddToExt(k0Var8.f37008x, iArrCreate, iArrCreateExt);
        j0.reduce(iArrCreateExt, k0Var8.f37008x);
        k0 k0Var9 = new k0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = k0Var9.f37008x;
            j0.multiply(iArr6, k0Var5.f37008x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = k0Var9.f37008x;
            j0.multiply(iArr7, k0Var6.f37008x, iArr7);
        }
        return new l0(curve, k0Var7, k0Var8, new org.spongycastle.math.ec.e[]{k0Var9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new l0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new l0(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        k0 k0Var = (k0) this.f37067y;
        if (k0Var.isZero()) {
            return curve.getInfinity();
        }
        k0 k0Var2 = (k0) this.f37066x;
        k0 k0Var3 = (k0) this.zs[0];
        int[] iArrCreate = tl.g.create();
        int[] iArrCreate2 = tl.g.create();
        int[] iArrCreate3 = tl.g.create();
        j0.square(k0Var.f37008x, iArrCreate3);
        int[] iArrCreate4 = tl.g.create();
        j0.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = k0Var3.isOne();
        int[] iArr = k0Var3.f37008x;
        if (!zIsOne) {
            j0.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        j0.subtract(k0Var2.f37008x, iArr, iArrCreate);
        j0.add(k0Var2.f37008x, iArr, iArrCreate2);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        j0.reduce32(tl.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        j0.multiply(iArrCreate3, k0Var2.f37008x, iArrCreate3);
        j0.reduce32(tl.m.shiftUpBits(8, iArrCreate3, 2, 0), iArrCreate3);
        j0.reduce32(tl.m.shiftUpBits(8, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        k0 k0Var4 = new k0(iArrCreate4);
        j0.square(iArrCreate2, k0Var4.f37008x);
        int[] iArr2 = k0Var4.f37008x;
        j0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = k0Var4.f37008x;
        j0.subtract(iArr3, iArrCreate3, iArr3);
        k0 k0Var5 = new k0(iArrCreate3);
        j0.subtract(iArrCreate3, k0Var4.f37008x, k0Var5.f37008x);
        int[] iArr4 = k0Var5.f37008x;
        j0.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = k0Var5.f37008x;
        j0.subtract(iArr5, iArrCreate, iArr5);
        k0 k0Var6 = new k0(iArrCreate2);
        j0.twice(k0Var.f37008x, k0Var6.f37008x);
        if (!zIsOne) {
            int[] iArr6 = k0Var6.f37008x;
            j0.multiply(iArr6, k0Var3.f37008x, iArr6);
        }
        return new l0(curve, k0Var4, k0Var5, new org.spongycastle.math.ec.e[]{k0Var6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public l0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public l0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
