package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends g.b {
    public d0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        c0 c0Var = (c0) this.f37066x;
        c0 c0Var2 = (c0) this.f37067y;
        c0 c0Var3 = (c0) gVar.getXCoord();
        c0 c0Var4 = (c0) gVar.getYCoord();
        c0 c0Var5 = (c0) this.zs[0];
        c0 c0Var6 = (c0) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.f.createExt();
        int[] iArrCreate = tl.f.create();
        int[] iArrCreate2 = tl.f.create();
        int[] iArrCreate3 = tl.f.create();
        boolean zIsOne = c0Var5.isOne();
        if (zIsOne) {
            iArr = c0Var3.f36988x;
            iArr2 = c0Var4.f36988x;
        } else {
            b0.square(c0Var5.f36988x, iArrCreate2);
            b0.multiply(iArrCreate2, c0Var3.f36988x, iArrCreate);
            b0.multiply(iArrCreate2, c0Var5.f36988x, iArrCreate2);
            b0.multiply(iArrCreate2, c0Var4.f36988x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = c0Var6.isOne();
        if (zIsOne2) {
            iArr3 = c0Var.f36988x;
            iArr4 = c0Var2.f36988x;
        } else {
            b0.square(c0Var6.f36988x, iArrCreate3);
            b0.multiply(iArrCreate3, c0Var.f36988x, iArrCreateExt);
            b0.multiply(iArrCreate3, c0Var6.f36988x, iArrCreate3);
            b0.multiply(iArrCreate3, c0Var2.f36988x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.f.create();
        b0.subtract(iArr3, iArr, iArrCreate4);
        b0.subtract(iArr4, iArr2, iArrCreate);
        if (tl.f.isZero(iArrCreate4)) {
            return tl.f.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        b0.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.f.create();
        b0.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        b0.multiply(iArrCreate2, iArr3, iArrCreate2);
        b0.negate(iArrCreate5, iArrCreate5);
        tl.f.mul(iArr4, iArrCreate5, iArrCreateExt);
        b0.reduce32(tl.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        c0 c0Var7 = new c0(iArrCreate3);
        b0.square(iArrCreate, c0Var7.f36988x);
        int[] iArr5 = c0Var7.f36988x;
        b0.subtract(iArr5, iArrCreate5, iArr5);
        c0 c0Var8 = new c0(iArrCreate5);
        b0.subtract(iArrCreate2, c0Var7.f36988x, c0Var8.f36988x);
        b0.multiplyAddToExt(c0Var8.f36988x, iArrCreate, iArrCreateExt);
        b0.reduce(iArrCreateExt, c0Var8.f36988x);
        c0 c0Var9 = new c0(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = c0Var9.f36988x;
            b0.multiply(iArr6, c0Var5.f36988x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = c0Var9.f36988x;
            b0.multiply(iArr7, c0Var6.f36988x, iArr7);
        }
        return new d0(curve, c0Var7, c0Var8, new org.spongycastle.math.ec.e[]{c0Var9}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new d0(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new d0(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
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
        c0 c0Var = (c0) this.f37067y;
        if (c0Var.isZero()) {
            return curve.getInfinity();
        }
        c0 c0Var2 = (c0) this.f37066x;
        c0 c0Var3 = (c0) this.zs[0];
        int[] iArrCreate = tl.f.create();
        int[] iArrCreate2 = tl.f.create();
        int[] iArrCreate3 = tl.f.create();
        b0.square(c0Var.f36988x, iArrCreate3);
        int[] iArrCreate4 = tl.f.create();
        b0.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = c0Var3.isOne();
        int[] iArr = c0Var3.f36988x;
        if (!zIsOne) {
            b0.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        b0.subtract(c0Var2.f36988x, iArr, iArrCreate);
        b0.add(c0Var2.f36988x, iArr, iArrCreate2);
        b0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        b0.reduce32(tl.f.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        b0.multiply(iArrCreate3, c0Var2.f36988x, iArrCreate3);
        b0.reduce32(tl.m.shiftUpBits(7, iArrCreate3, 2, 0), iArrCreate3);
        b0.reduce32(tl.m.shiftUpBits(7, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        c0 c0Var4 = new c0(iArrCreate4);
        b0.square(iArrCreate2, c0Var4.f36988x);
        int[] iArr2 = c0Var4.f36988x;
        b0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = c0Var4.f36988x;
        b0.subtract(iArr3, iArrCreate3, iArr3);
        c0 c0Var5 = new c0(iArrCreate3);
        b0.subtract(iArrCreate3, c0Var4.f36988x, c0Var5.f36988x);
        int[] iArr4 = c0Var5.f36988x;
        b0.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = c0Var5.f36988x;
        b0.subtract(iArr5, iArrCreate, iArr5);
        c0 c0Var6 = new c0(iArrCreate2);
        b0.twice(c0Var.f36988x, c0Var6.f36988x);
        if (!zIsOne) {
            int[] iArr6 = c0Var6.f36988x;
            b0.multiply(iArr6, c0Var3.f36988x, iArr6);
        }
        return new d0(curve, c0Var4, c0Var5, new org.spongycastle.math.ec.e[]{c0Var6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public d0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public d0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
