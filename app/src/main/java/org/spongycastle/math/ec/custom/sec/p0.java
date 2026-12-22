package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class p0 extends g.b {
    public p0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g gVar) {
        int[] iArr;
        int[] iArr2;
        char c10;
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
        o0 o0Var = (o0) this.f37066x;
        o0 o0Var2 = (o0) this.f37067y;
        o0 o0Var3 = (o0) gVar.getXCoord();
        o0 o0Var4 = (o0) gVar.getYCoord();
        o0 o0Var5 = (o0) this.zs[0];
        o0 o0Var6 = (o0) gVar.getZCoord(0);
        int[] iArrCreate = tl.m.create(24);
        int[] iArrCreate2 = tl.m.create(24);
        int[] iArrCreate3 = tl.m.create(12);
        int[] iArrCreate4 = tl.m.create(12);
        boolean zIsOne = o0Var5.isOne();
        if (zIsOne) {
            iArr = o0Var3.f37019x;
            iArr2 = o0Var4.f37019x;
        } else {
            n0.square(o0Var5.f37019x, iArrCreate3);
            n0.multiply(iArrCreate3, o0Var3.f37019x, iArrCreate2);
            n0.multiply(iArrCreate3, o0Var5.f37019x, iArrCreate3);
            n0.multiply(iArrCreate3, o0Var4.f37019x, iArrCreate3);
            iArr = iArrCreate2;
            iArr2 = iArrCreate3;
        }
        boolean zIsOne2 = o0Var6.isOne();
        if (zIsOne2) {
            iArr3 = o0Var.f37019x;
            iArr4 = o0Var2.f37019x;
            c10 = 0;
        } else {
            c10 = 0;
            n0.square(o0Var6.f37019x, iArrCreate4);
            n0.multiply(iArrCreate4, o0Var.f37019x, iArrCreate);
            n0.multiply(iArrCreate4, o0Var6.f37019x, iArrCreate4);
            n0.multiply(iArrCreate4, o0Var2.f37019x, iArrCreate4);
            iArr3 = iArrCreate;
            iArr4 = iArrCreate4;
        }
        int[] iArrCreate5 = tl.m.create(12);
        n0.subtract(iArr3, iArr, iArrCreate5);
        int[] iArrCreate6 = tl.m.create(12);
        n0.subtract(iArr4, iArr2, iArrCreate6);
        if (tl.m.isZero(12, iArrCreate5)) {
            return tl.m.isZero(12, iArrCreate6) ? twice() : curve.getInfinity();
        }
        n0.square(iArrCreate5, iArrCreate3);
        int[] iArrCreate7 = tl.m.create(12);
        n0.multiply(iArrCreate3, iArrCreate5, iArrCreate7);
        n0.multiply(iArrCreate3, iArr3, iArrCreate3);
        n0.negate(iArrCreate7, iArrCreate7);
        tl.i.mul(iArr4, iArrCreate7, iArrCreate);
        n0.reduce32(tl.m.addBothTo(12, iArrCreate3, iArrCreate3, iArrCreate7), iArrCreate7);
        o0 o0Var7 = new o0(iArrCreate4);
        n0.square(iArrCreate6, o0Var7.f37019x);
        int[] iArr5 = o0Var7.f37019x;
        n0.subtract(iArr5, iArrCreate7, iArr5);
        o0 o0Var8 = new o0(iArrCreate7);
        n0.subtract(iArrCreate3, o0Var7.f37019x, o0Var8.f37019x);
        tl.i.mul(o0Var8.f37019x, iArrCreate6, iArrCreate2);
        n0.addExt(iArrCreate, iArrCreate2, iArrCreate);
        n0.reduce(iArrCreate, o0Var8.f37019x);
        o0 o0Var9 = new o0(iArrCreate5);
        if (!zIsOne) {
            int[] iArr6 = o0Var9.f37019x;
            n0.multiply(iArr6, o0Var5.f37019x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = o0Var9.f37019x;
            n0.multiply(iArr7, o0Var6.f37019x, iArr7);
        }
        org.spongycastle.math.ec.e[] eVarArr = new org.spongycastle.math.ec.e[1];
        eVarArr[c10] = o0Var9;
        return new p0(curve, o0Var7, o0Var8, eVarArr, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new p0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new p0(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        o0 o0Var = (o0) this.f37067y;
        if (o0Var.isZero()) {
            return curve.getInfinity();
        }
        o0 o0Var2 = (o0) this.f37066x;
        o0 o0Var3 = (o0) this.zs[0];
        int[] iArrCreate = tl.m.create(12);
        int[] iArrCreate2 = tl.m.create(12);
        int[] iArrCreate3 = tl.m.create(12);
        n0.square(o0Var.f37019x, iArrCreate3);
        int[] iArrCreate4 = tl.m.create(12);
        n0.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = o0Var3.isOne();
        int[] iArr = o0Var3.f37019x;
        if (!zIsOne) {
            n0.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        n0.subtract(o0Var2.f37019x, iArr, iArrCreate);
        n0.add(o0Var2.f37019x, iArr, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        n0.reduce32(tl.m.addBothTo(12, iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        n0.multiply(iArrCreate3, o0Var2.f37019x, iArrCreate3);
        n0.reduce32(tl.m.shiftUpBits(12, iArrCreate3, 2, 0), iArrCreate3);
        n0.reduce32(tl.m.shiftUpBits(12, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        o0 o0Var4 = new o0(iArrCreate4);
        n0.square(iArrCreate2, o0Var4.f37019x);
        int[] iArr2 = o0Var4.f37019x;
        n0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = o0Var4.f37019x;
        n0.subtract(iArr3, iArrCreate3, iArr3);
        o0 o0Var5 = new o0(iArrCreate3);
        n0.subtract(iArrCreate3, o0Var4.f37019x, o0Var5.f37019x);
        int[] iArr4 = o0Var5.f37019x;
        n0.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = o0Var5.f37019x;
        n0.subtract(iArr5, iArrCreate, iArr5);
        o0 o0Var6 = new o0(iArrCreate2);
        n0.twice(o0Var.f37019x, o0Var6.f37019x);
        if (!zIsOne) {
            int[] iArr6 = o0Var6.f37019x;
            n0.multiply(iArr6, o0Var3.f37019x, iArr6);
        }
        return new p0(curve, o0Var4, o0Var5, new org.spongycastle.math.ec.e[]{o0Var6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public p0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public p0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
