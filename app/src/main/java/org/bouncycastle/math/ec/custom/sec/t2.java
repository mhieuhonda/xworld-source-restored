package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class t2 extends i.b {
    public t2(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i iVar) {
        char c10;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3;
        if (isInfinity()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return this;
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        r2 r2Var4 = (r2) this.f35780x;
        r2 r2Var5 = (r2) iVar.getRawXCoord();
        if (r2Var4.isZero()) {
            return r2Var5.isZero() ? curve.getInfinity() : iVar.add(this);
        }
        r2 r2Var6 = (r2) this.f35781y;
        r2 r2Var7 = (r2) this.zs[0];
        r2 r2Var8 = (r2) iVar.getRawYCoord();
        r2 r2Var9 = (r2) iVar.getZCoord(0);
        long[] jArrCreate64 = hh.m.create64();
        long[] jArrCreate642 = hh.m.create64();
        long[] jArrCreate643 = hh.m.create64();
        long[] jArrCreate644 = hh.m.create64();
        long[] jArrPrecompMultiplicand = r2Var7.isOne() ? null : q2.precompMultiplicand(r2Var7.f35693x);
        if (jArrPrecompMultiplicand == null) {
            jArr = r2Var5.f35693x;
            c10 = 0;
            jArr2 = r2Var8.f35693x;
        } else {
            c10 = 0;
            q2.multiplyPrecomp(r2Var5.f35693x, jArrPrecompMultiplicand, jArrCreate642);
            q2.multiplyPrecomp(r2Var8.f35693x, jArrPrecompMultiplicand, jArrCreate644);
            jArr = jArrCreate642;
            jArr2 = jArrCreate644;
        }
        long[] jArrPrecompMultiplicand2 = r2Var9.isOne() ? null : q2.precompMultiplicand(r2Var9.f35693x);
        long[] jArr4 = r2Var4.f35693x;
        if (jArrPrecompMultiplicand2 == null) {
            jArr3 = r2Var6.f35693x;
        } else {
            q2.multiplyPrecomp(jArr4, jArrPrecompMultiplicand2, jArrCreate64);
            q2.multiplyPrecomp(r2Var6.f35693x, jArrPrecompMultiplicand2, jArrCreate643);
            jArr4 = jArrCreate64;
            jArr3 = jArrCreate643;
        }
        q2.add(jArr3, jArr2, jArrCreate643);
        q2.add(jArr4, jArr, jArrCreate644);
        if (hh.m.isZero64(jArrCreate644)) {
            return hh.m.isZero64(jArrCreate643) ? twice() : curve.getInfinity();
        }
        if (r2Var5.isZero()) {
            org.bouncycastle.math.ec.i iVarNormalize = normalize();
            r2 r2Var10 = (r2) iVarNormalize.getXCoord();
            org.bouncycastle.math.ec.f yCoord = iVarNormalize.getYCoord();
            org.bouncycastle.math.ec.f fVarDivide = yCoord.add(r2Var8).divide(r2Var10);
            r2Var = (r2) fVarDivide.square().add(fVarDivide).add(r2Var10);
            if (r2Var.isZero()) {
                return new t2(curve, r2Var, curve.getB());
            }
            r2Var2 = (r2) fVarDivide.multiply(r2Var10.add(r2Var)).add(r2Var).add(yCoord).divide(r2Var).add(r2Var);
            r2Var3 = (r2) curve.fromBigInteger(org.bouncycastle.math.ec.d.ONE);
        } else {
            q2.square(jArrCreate644, jArrCreate644);
            long[] jArrPrecompMultiplicand3 = q2.precompMultiplicand(jArrCreate643);
            q2.multiplyPrecomp(jArr4, jArrPrecompMultiplicand3, jArrCreate64);
            q2.multiplyPrecomp(jArr, jArrPrecompMultiplicand3, jArrCreate642);
            r2 r2Var11 = new r2(jArrCreate64);
            q2.multiply(jArrCreate64, jArrCreate642, r2Var11.f35693x);
            if (r2Var11.isZero()) {
                return new t2(curve, r2Var11, curve.getB());
            }
            r2 r2Var12 = new r2(jArrCreate643);
            q2.multiplyPrecomp(jArrCreate644, jArrPrecompMultiplicand3, r2Var12.f35693x);
            if (jArrPrecompMultiplicand2 != null) {
                long[] jArr5 = r2Var12.f35693x;
                q2.multiplyPrecomp(jArr5, jArrPrecompMultiplicand2, jArr5);
            }
            long[] jArrCreateExt64 = hh.m.createExt64();
            q2.add(jArrCreate642, jArrCreate644, jArrCreate644);
            q2.squareAddToExt(jArrCreate644, jArrCreateExt64);
            q2.add(r2Var6.f35693x, r2Var7.f35693x, jArrCreate644);
            q2.multiplyAddToExt(jArrCreate644, r2Var12.f35693x, jArrCreateExt64);
            r2 r2Var13 = new r2(jArrCreate644);
            q2.reduce(jArrCreateExt64, r2Var13.f35693x);
            if (jArrPrecompMultiplicand != null) {
                long[] jArr6 = r2Var12.f35693x;
                q2.multiplyPrecomp(jArr6, jArrPrecompMultiplicand, jArr6);
            }
            r2Var = r2Var11;
            r2Var2 = r2Var13;
            r2Var3 = r2Var12;
        }
        org.bouncycastle.math.ec.f[] fVarArr = new org.bouncycastle.math.ec.f[1];
        fVarArr[c10] = r2Var3;
        return new t2(curve, r2Var, r2Var2, fVarArr);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new t2(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public boolean getCompressionYTilde() {
        org.bouncycastle.math.ec.f rawXCoord = getRawXCoord();
        return (rawXCoord.isZero() || getRawYCoord().testBitZero() == rawXCoord.testBitZero()) ? false : true;
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.f getYCoord() {
        org.bouncycastle.math.ec.f fVar = this.f35780x;
        org.bouncycastle.math.ec.f fVar2 = this.f35781y;
        if (isInfinity() || fVar.isZero()) {
            return fVar2;
        }
        org.bouncycastle.math.ec.f fVarMultiply = fVar2.add(fVar).multiply(fVar);
        org.bouncycastle.math.ec.f fVar3 = this.zs[0];
        return !fVar3.isOne() ? fVarMultiply.divide(fVar3) : fVarMultiply;
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i negate() {
        if (!isInfinity()) {
            org.bouncycastle.math.ec.f fVar = this.f35780x;
            if (!fVar.isZero()) {
                org.bouncycastle.math.ec.f fVar2 = this.f35781y;
                org.bouncycastle.math.ec.f fVar3 = this.zs[0];
                return new t2(this.curve, fVar, fVar2.add(fVar3), new org.bouncycastle.math.ec.f[]{fVar3});
            }
        }
        return this;
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twice() {
        if (isInfinity()) {
            return this;
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        org.bouncycastle.math.ec.f fVar = this.f35780x;
        if (fVar.isZero()) {
            return curve.getInfinity();
        }
        org.bouncycastle.math.ec.f fVar2 = this.f35781y;
        org.bouncycastle.math.ec.f fVarSquare = this.zs[0];
        boolean zIsOne = fVarSquare.isOne();
        org.bouncycastle.math.ec.f fVarSquare2 = zIsOne ? fVarSquare : fVarSquare.square();
        org.bouncycastle.math.ec.f fVarAdd = zIsOne ? fVar2.square().add(fVar2) : fVar2.add(fVarSquare).multiply(fVar2);
        if (fVarAdd.isZero()) {
            return new t2(curve, fVarAdd, curve.getB());
        }
        org.bouncycastle.math.ec.f fVarSquare3 = fVarAdd.square();
        org.bouncycastle.math.ec.f fVarMultiply = zIsOne ? fVarAdd : fVarAdd.multiply(fVarSquare2);
        org.bouncycastle.math.ec.f fVarSquare4 = fVar2.add(fVar).square();
        if (!zIsOne) {
            fVarSquare = fVarSquare2.square();
        }
        return new t2(curve, fVarSquare3, fVarSquare4.add(fVarAdd).add(fVarSquare2).multiply(fVarSquare4).add(fVarSquare).add(fVarSquare3).add(fVarMultiply), new org.bouncycastle.math.ec.f[]{fVarMultiply});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i twicePlus(org.bouncycastle.math.ec.i iVar) {
        if (isInfinity()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return twice();
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        org.bouncycastle.math.ec.f fVar = this.f35780x;
        if (fVar.isZero()) {
            return iVar;
        }
        org.bouncycastle.math.ec.f rawXCoord = iVar.getRawXCoord();
        org.bouncycastle.math.ec.f zCoord = iVar.getZCoord(0);
        if (rawXCoord.isZero() || !zCoord.isOne()) {
            return twice().add(iVar);
        }
        org.bouncycastle.math.ec.f fVar2 = this.f35781y;
        org.bouncycastle.math.ec.f fVar3 = this.zs[0];
        org.bouncycastle.math.ec.f rawYCoord = iVar.getRawYCoord();
        org.bouncycastle.math.ec.f fVarSquare = fVar.square();
        org.bouncycastle.math.ec.f fVarSquare2 = fVar2.square();
        org.bouncycastle.math.ec.f fVarSquare3 = fVar3.square();
        org.bouncycastle.math.ec.f fVarAdd = fVarSquare2.add(fVar2.multiply(fVar3));
        org.bouncycastle.math.ec.f fVarAddOne = rawYCoord.addOne();
        org.bouncycastle.math.ec.f fVarMultiplyPlusProduct = fVarAddOne.multiply(fVarSquare3).add(fVarSquare2).multiplyPlusProduct(fVarAdd, fVarSquare, fVarSquare3);
        org.bouncycastle.math.ec.f fVarMultiply = rawXCoord.multiply(fVarSquare3);
        org.bouncycastle.math.ec.f fVarSquare4 = fVarMultiply.add(fVarAdd).square();
        if (fVarSquare4.isZero()) {
            return fVarMultiplyPlusProduct.isZero() ? iVar.twice() : curve.getInfinity();
        }
        if (fVarMultiplyPlusProduct.isZero()) {
            return new t2(curve, fVarMultiplyPlusProduct, curve.getB());
        }
        org.bouncycastle.math.ec.f fVarMultiply2 = fVarMultiplyPlusProduct.square().multiply(fVarMultiply);
        org.bouncycastle.math.ec.f fVarMultiply3 = fVarMultiplyPlusProduct.multiply(fVarSquare4).multiply(fVarSquare3);
        return new t2(curve, fVarMultiply2, fVarMultiplyPlusProduct.add(fVarSquare4).square().multiplyPlusProduct(fVarAdd, fVarAddOne, fVarMultiply3), new org.bouncycastle.math.ec.f[]{fVarMultiply3});
    }

    public t2(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
