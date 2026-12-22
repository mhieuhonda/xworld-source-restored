package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class t0 extends g.b {
    public t0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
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
        s0 s0Var = (s0) this.f37066x;
        s0 s0Var2 = (s0) this.f37067y;
        s0 s0Var3 = (s0) gVar.getXCoord();
        s0 s0Var4 = (s0) gVar.getYCoord();
        s0 s0Var5 = (s0) this.zs[0];
        s0 s0Var6 = (s0) gVar.getZCoord(0);
        int[] iArrCreate = tl.m.create(17);
        int[] iArrCreate2 = tl.m.create(17);
        int[] iArrCreate3 = tl.m.create(17);
        int[] iArrCreate4 = tl.m.create(17);
        boolean zIsOne = s0Var5.isOne();
        if (zIsOne) {
            iArr = s0Var3.f37030x;
            iArr2 = s0Var4.f37030x;
        } else {
            r0.square(s0Var5.f37030x, iArrCreate3);
            r0.multiply(iArrCreate3, s0Var3.f37030x, iArrCreate2);
            r0.multiply(iArrCreate3, s0Var5.f37030x, iArrCreate3);
            r0.multiply(iArrCreate3, s0Var4.f37030x, iArrCreate3);
            iArr = iArrCreate2;
            iArr2 = iArrCreate3;
        }
        boolean zIsOne2 = s0Var6.isOne();
        if (zIsOne2) {
            iArr3 = s0Var.f37030x;
            iArr4 = s0Var2.f37030x;
            c10 = 0;
        } else {
            c10 = 0;
            r0.square(s0Var6.f37030x, iArrCreate4);
            r0.multiply(iArrCreate4, s0Var.f37030x, iArrCreate);
            r0.multiply(iArrCreate4, s0Var6.f37030x, iArrCreate4);
            r0.multiply(iArrCreate4, s0Var2.f37030x, iArrCreate4);
            iArr3 = iArrCreate;
            iArr4 = iArrCreate4;
        }
        int[] iArrCreate5 = tl.m.create(17);
        r0.subtract(iArr3, iArr, iArrCreate5);
        r0.subtract(iArr4, iArr2, iArrCreate2);
        if (tl.m.isZero(17, iArrCreate5)) {
            return tl.m.isZero(17, iArrCreate2) ? twice() : curve.getInfinity();
        }
        r0.square(iArrCreate5, iArrCreate3);
        int[] iArrCreate6 = tl.m.create(17);
        r0.multiply(iArrCreate3, iArrCreate5, iArrCreate6);
        r0.multiply(iArrCreate3, iArr3, iArrCreate3);
        r0.multiply(iArr4, iArrCreate6, iArrCreate);
        s0 s0Var7 = new s0(iArrCreate4);
        r0.square(iArrCreate2, s0Var7.f37030x);
        int[] iArr5 = s0Var7.f37030x;
        r0.add(iArr5, iArrCreate6, iArr5);
        int[] iArr6 = s0Var7.f37030x;
        r0.subtract(iArr6, iArrCreate3, iArr6);
        int[] iArr7 = s0Var7.f37030x;
        r0.subtract(iArr7, iArrCreate3, iArr7);
        s0 s0Var8 = new s0(iArrCreate6);
        r0.subtract(iArrCreate3, s0Var7.f37030x, s0Var8.f37030x);
        r0.multiply(s0Var8.f37030x, iArrCreate2, iArrCreate2);
        r0.subtract(iArrCreate2, iArrCreate, s0Var8.f37030x);
        s0 s0Var9 = new s0(iArrCreate5);
        if (!zIsOne) {
            int[] iArr8 = s0Var9.f37030x;
            r0.multiply(iArr8, s0Var5.f37030x, iArr8);
        }
        if (!zIsOne2) {
            int[] iArr9 = s0Var9.f37030x;
            r0.multiply(iArr9, s0Var6.f37030x, iArr9);
        }
        org.spongycastle.math.ec.e[] eVarArr = new org.spongycastle.math.ec.e[1];
        eVarArr[c10] = s0Var9;
        return new t0(curve, s0Var7, s0Var8, eVarArr, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new t0(null, getAffineXCoord(), getAffineYCoord());
    }

    public org.spongycastle.math.ec.e doubleProductFromSquares(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3, org.spongycastle.math.ec.e eVar4) {
        return eVar.add(eVar2).square().subtract(eVar3).subtract(eVar4);
    }

    public org.spongycastle.math.ec.e eight(org.spongycastle.math.ec.e eVar) {
        return four(two(eVar));
    }

    public org.spongycastle.math.ec.e four(org.spongycastle.math.ec.e eVar) {
        return two(two(eVar));
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        return isInfinity() ? this : new t0(this.curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
    }

    public org.spongycastle.math.ec.e three(org.spongycastle.math.ec.e eVar) {
        return two(eVar).add(eVar);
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
        s0 s0Var = (s0) this.f37067y;
        if (s0Var.isZero()) {
            return curve.getInfinity();
        }
        s0 s0Var2 = (s0) this.f37066x;
        s0 s0Var3 = (s0) this.zs[0];
        int[] iArrCreate = tl.m.create(17);
        int[] iArrCreate2 = tl.m.create(17);
        int[] iArrCreate3 = tl.m.create(17);
        r0.square(s0Var.f37030x, iArrCreate3);
        int[] iArrCreate4 = tl.m.create(17);
        r0.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = s0Var3.isOne();
        int[] iArr = s0Var3.f37030x;
        if (!zIsOne) {
            r0.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        r0.subtract(s0Var2.f37030x, iArr, iArrCreate);
        r0.add(s0Var2.f37030x, iArr, iArrCreate2);
        r0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        tl.m.addBothTo(17, iArrCreate2, iArrCreate2, iArrCreate2);
        r0.reduce23(iArrCreate2);
        r0.multiply(iArrCreate3, s0Var2.f37030x, iArrCreate3);
        tl.m.shiftUpBits(17, iArrCreate3, 2, 0);
        r0.reduce23(iArrCreate3);
        tl.m.shiftUpBits(17, iArrCreate4, 3, 0, iArrCreate);
        r0.reduce23(iArrCreate);
        s0 s0Var4 = new s0(iArrCreate4);
        r0.square(iArrCreate2, s0Var4.f37030x);
        int[] iArr2 = s0Var4.f37030x;
        r0.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = s0Var4.f37030x;
        r0.subtract(iArr3, iArrCreate3, iArr3);
        s0 s0Var5 = new s0(iArrCreate3);
        r0.subtract(iArrCreate3, s0Var4.f37030x, s0Var5.f37030x);
        int[] iArr4 = s0Var5.f37030x;
        r0.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = s0Var5.f37030x;
        r0.subtract(iArr5, iArrCreate, iArr5);
        s0 s0Var6 = new s0(iArrCreate2);
        r0.twice(s0Var.f37030x, s0Var6.f37030x);
        if (!zIsOne) {
            int[] iArr6 = s0Var6.f37030x;
            r0.multiply(iArr6, s0Var3.f37030x, iArr6);
        }
        return new t0(curve, s0Var4, s0Var5, new org.spongycastle.math.ec.e[]{s0Var6}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twice().add(gVar);
    }

    public org.spongycastle.math.ec.e two(org.spongycastle.math.ec.e eVar) {
        return eVar.add(eVar);
    }

    public t0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public t0(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
