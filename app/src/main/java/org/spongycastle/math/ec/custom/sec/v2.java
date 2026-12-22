package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class v2 extends g.a {
    public v2(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g gVar) {
        char c10;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3;
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        r2 r2Var4 = (r2) this.f37066x;
        r2 r2Var5 = (r2) gVar.getRawXCoord();
        if (r2Var4.isZero()) {
            return r2Var5.isZero() ? curve.getInfinity() : gVar.add(this);
        }
        r2 r2Var6 = (r2) this.f37067y;
        r2 r2Var7 = (r2) this.zs[0];
        r2 r2Var8 = (r2) gVar.getRawYCoord();
        r2 r2Var9 = (r2) gVar.getZCoord(0);
        long[] jArrCreate64 = tl.l.create64();
        long[] jArrCreate642 = tl.l.create64();
        long[] jArrCreate643 = tl.l.create64();
        long[] jArrCreate644 = tl.l.create64();
        long[] jArrPrecompMultiplicand = r2Var7.isOne() ? null : q2.precompMultiplicand(r2Var7.f37028x);
        if (jArrPrecompMultiplicand == null) {
            jArr = r2Var5.f37028x;
            c10 = 0;
            jArr2 = r2Var8.f37028x;
        } else {
            c10 = 0;
            q2.multiplyPrecomp(r2Var5.f37028x, jArrPrecompMultiplicand, jArrCreate642);
            q2.multiplyPrecomp(r2Var8.f37028x, jArrPrecompMultiplicand, jArrCreate644);
            jArr = jArrCreate642;
            jArr2 = jArrCreate644;
        }
        long[] jArrPrecompMultiplicand2 = r2Var9.isOne() ? null : q2.precompMultiplicand(r2Var9.f37028x);
        if (jArrPrecompMultiplicand2 == null) {
            jArr3 = r2Var4.f37028x;
            jArr4 = r2Var6.f37028x;
        } else {
            q2.multiplyPrecomp(r2Var4.f37028x, jArrPrecompMultiplicand2, jArrCreate64);
            q2.multiplyPrecomp(r2Var6.f37028x, jArrPrecompMultiplicand2, jArrCreate643);
            jArr3 = jArrCreate64;
            jArr4 = jArrCreate643;
        }
        q2.add(jArr4, jArr2, jArrCreate643);
        q2.add(jArr3, jArr, jArrCreate644);
        if (tl.l.isZero64(jArrCreate644)) {
            return tl.l.isZero64(jArrCreate643) ? twice() : curve.getInfinity();
        }
        if (r2Var5.isZero()) {
            org.spongycastle.math.ec.g gVarNormalize = normalize();
            r2 r2Var10 = (r2) gVarNormalize.getXCoord();
            org.spongycastle.math.ec.e yCoord = gVarNormalize.getYCoord();
            org.spongycastle.math.ec.e eVarDivide = yCoord.add(r2Var8).divide(r2Var10);
            r2Var3 = (r2) eVarDivide.square().add(eVarDivide).add(r2Var10).addOne();
            if (r2Var3.isZero()) {
                return new v2(curve, r2Var3, u2.f37036e, this.withCompression);
            }
            r2 r2Var11 = (r2) eVarDivide.multiply(r2Var10.add(r2Var3)).add(r2Var3).add(yCoord).divide(r2Var3).add(r2Var3);
            r2Var = (r2) curve.fromBigInteger(org.spongycastle.math.ec.c.ONE);
            r2Var2 = r2Var11;
        } else {
            q2.square(jArrCreate644, jArrCreate644);
            long[] jArrPrecompMultiplicand3 = q2.precompMultiplicand(jArrCreate643);
            q2.multiplyPrecomp(jArr3, jArrPrecompMultiplicand3, jArrCreate64);
            q2.multiplyPrecomp(jArr, jArrPrecompMultiplicand3, jArrCreate642);
            r2 r2Var12 = new r2(jArrCreate64);
            q2.multiply(jArrCreate64, jArrCreate642, r2Var12.f37028x);
            if (r2Var12.isZero()) {
                return new v2(curve, r2Var12, u2.f37036e, this.withCompression);
            }
            r2 r2Var13 = new r2(jArrCreate643);
            q2.multiplyPrecomp(jArrCreate644, jArrPrecompMultiplicand3, r2Var13.f37028x);
            if (jArrPrecompMultiplicand2 != null) {
                long[] jArr5 = r2Var13.f37028x;
                q2.multiplyPrecomp(jArr5, jArrPrecompMultiplicand2, jArr5);
            }
            long[] jArrCreateExt64 = tl.l.createExt64();
            q2.add(jArrCreate642, jArrCreate644, jArrCreate644);
            q2.squareAddToExt(jArrCreate644, jArrCreateExt64);
            q2.add(r2Var6.f37028x, r2Var7.f37028x, jArrCreate644);
            q2.multiplyAddToExt(jArrCreate644, r2Var13.f37028x, jArrCreateExt64);
            r2 r2Var14 = new r2(jArrCreate644);
            q2.reduce(jArrCreateExt64, r2Var14.f37028x);
            if (jArrPrecompMultiplicand != null) {
                long[] jArr6 = r2Var13.f37028x;
                q2.multiplyPrecomp(jArr6, jArrPrecompMultiplicand, jArr6);
            }
            r2Var = r2Var13;
            r2Var2 = r2Var14;
            r2Var3 = r2Var12;
        }
        org.spongycastle.math.ec.e[] eVarArr = new org.spongycastle.math.ec.e[1];
        eVarArr[c10] = r2Var;
        return new v2(curve, r2Var3, r2Var2, eVarArr, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new v2(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongycastle.math.ec.g
    public boolean getCompressionYTilde() {
        org.spongycastle.math.ec.e rawXCoord = getRawXCoord();
        return (rawXCoord.isZero() || getRawYCoord().testBitZero() == rawXCoord.testBitZero()) ? false : true;
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.e getYCoord() {
        org.spongycastle.math.ec.e eVar = this.f37066x;
        org.spongycastle.math.ec.e eVar2 = this.f37067y;
        if (isInfinity() || eVar.isZero()) {
            return eVar2;
        }
        org.spongycastle.math.ec.e eVarMultiply = eVar2.add(eVar).multiply(eVar);
        org.spongycastle.math.ec.e eVar3 = this.zs[0];
        return !eVar3.isOne() ? eVarMultiply.divide(eVar3) : eVarMultiply;
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g negate() {
        if (!isInfinity()) {
            org.spongycastle.math.ec.e eVar = this.f37066x;
            if (!eVar.isZero()) {
                org.spongycastle.math.ec.e eVar2 = this.f37067y;
                org.spongycastle.math.ec.e eVar3 = this.zs[0];
                return new v2(this.curve, eVar, eVar2.add(eVar3), new org.spongycastle.math.ec.e[]{eVar3}, this.withCompression);
            }
        }
        return this;
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twice() {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        if (isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        r2 r2Var = (r2) this.f37066x;
        if (r2Var.isZero()) {
            return curve.getInfinity();
        }
        r2 r2Var2 = (r2) this.f37067y;
        r2 r2Var3 = (r2) this.zs[0];
        long[] jArrCreate64 = tl.l.create64();
        long[] jArrCreate642 = tl.l.create64();
        long[] jArrPrecompMultiplicand = r2Var3.isOne() ? null : q2.precompMultiplicand(r2Var3.f37028x);
        if (jArrPrecompMultiplicand == null) {
            jArr = r2Var2.f37028x;
            jArr2 = r2Var3.f37028x;
        } else {
            q2.multiplyPrecomp(r2Var2.f37028x, jArrPrecompMultiplicand, jArrCreate64);
            q2.square(r2Var3.f37028x, jArrCreate642);
            jArr = jArrCreate64;
            jArr2 = jArrCreate642;
        }
        long[] jArrCreate643 = tl.l.create64();
        q2.square(r2Var2.f37028x, jArrCreate643);
        q2.addBothTo(jArr, jArr2, jArrCreate643);
        if (tl.l.isZero64(jArrCreate643)) {
            return new v2(curve, new r2(jArrCreate643), u2.f37036e, this.withCompression);
        }
        long[] jArrCreateExt64 = tl.l.createExt64();
        q2.multiplyAddToExt(jArrCreate643, jArr, jArrCreateExt64);
        long[] jArr4 = jArr2;
        r2 r2Var4 = new r2(jArrCreate64);
        q2.square(jArrCreate643, r2Var4.f37028x);
        r2 r2Var5 = new r2(jArrCreate643);
        if (jArrPrecompMultiplicand != null) {
            long[] jArr5 = r2Var5.f37028x;
            q2.multiply(jArr5, jArr4, jArr5);
        }
        if (jArrPrecompMultiplicand == null) {
            jArr3 = r2Var.f37028x;
        } else {
            q2.multiplyPrecomp(r2Var.f37028x, jArrPrecompMultiplicand, jArrCreate642);
            jArr3 = jArrCreate642;
        }
        q2.squareAddToExt(jArr3, jArrCreateExt64);
        q2.reduce(jArrCreateExt64, jArrCreate642);
        q2.addBothTo(r2Var4.f37028x, r2Var5.f37028x, jArrCreate642);
        return new v2(curve, r2Var4, new r2(jArrCreate642), new org.spongycastle.math.ec.e[]{r2Var5}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twicePlus(org.spongycastle.math.ec.g gVar) {
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return twice();
        }
        org.spongycastle.math.ec.d curve = getCurve();
        r2 r2Var = (r2) this.f37066x;
        if (r2Var.isZero()) {
            return gVar;
        }
        r2 r2Var2 = (r2) gVar.getRawXCoord();
        r2 r2Var3 = (r2) gVar.getZCoord(0);
        if (r2Var2.isZero() || !r2Var3.isOne()) {
            return twice().add(gVar);
        }
        r2 r2Var4 = (r2) this.f37067y;
        r2 r2Var5 = (r2) this.zs[0];
        r2 r2Var6 = (r2) gVar.getRawYCoord();
        long[] jArrCreate64 = tl.l.create64();
        long[] jArrCreate642 = tl.l.create64();
        long[] jArrCreate643 = tl.l.create64();
        long[] jArrCreate644 = tl.l.create64();
        q2.square(r2Var.f37028x, jArrCreate64);
        q2.square(r2Var4.f37028x, jArrCreate642);
        q2.square(r2Var5.f37028x, jArrCreate643);
        q2.multiply(r2Var4.f37028x, r2Var5.f37028x, jArrCreate644);
        q2.addBothTo(jArrCreate643, jArrCreate642, jArrCreate644);
        long[] jArrPrecompMultiplicand = q2.precompMultiplicand(jArrCreate643);
        q2.multiplyPrecomp(r2Var6.f37028x, jArrPrecompMultiplicand, jArrCreate643);
        q2.add(jArrCreate643, jArrCreate642, jArrCreate643);
        long[] jArrCreateExt64 = tl.l.createExt64();
        q2.multiplyAddToExt(jArrCreate643, jArrCreate644, jArrCreateExt64);
        q2.multiplyPrecompAddToExt(jArrCreate64, jArrPrecompMultiplicand, jArrCreateExt64);
        q2.reduce(jArrCreateExt64, jArrCreate643);
        q2.multiplyPrecomp(r2Var2.f37028x, jArrPrecompMultiplicand, jArrCreate64);
        q2.add(jArrCreate64, jArrCreate644, jArrCreate642);
        q2.square(jArrCreate642, jArrCreate642);
        if (tl.l.isZero64(jArrCreate642)) {
            return tl.l.isZero64(jArrCreate643) ? gVar.twice() : curve.getInfinity();
        }
        if (tl.l.isZero64(jArrCreate643)) {
            return new v2(curve, new r2(jArrCreate643), u2.f37036e, this.withCompression);
        }
        r2 r2Var7 = new r2();
        q2.square(jArrCreate643, r2Var7.f37028x);
        long[] jArr = r2Var7.f37028x;
        q2.multiply(jArr, jArrCreate64, jArr);
        r2 r2Var8 = new r2(jArrCreate64);
        q2.multiply(jArrCreate643, jArrCreate642, r2Var8.f37028x);
        long[] jArr2 = r2Var8.f37028x;
        q2.multiplyPrecomp(jArr2, jArrPrecompMultiplicand, jArr2);
        r2 r2Var9 = new r2(jArrCreate642);
        q2.add(jArrCreate643, jArrCreate642, r2Var9.f37028x);
        long[] jArr3 = r2Var9.f37028x;
        q2.square(jArr3, jArr3);
        tl.m.zero64(18, jArrCreateExt64);
        q2.multiplyAddToExt(r2Var9.f37028x, jArrCreate644, jArrCreateExt64);
        q2.addOne(r2Var6.f37028x, jArrCreate644);
        q2.multiplyAddToExt(jArrCreate644, r2Var8.f37028x, jArrCreateExt64);
        q2.reduce(jArrCreateExt64, r2Var9.f37028x);
        return new v2(curve, r2Var7, r2Var9, new org.spongycastle.math.ec.e[]{r2Var8}, this.withCompression);
    }

    public v2(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public v2(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
