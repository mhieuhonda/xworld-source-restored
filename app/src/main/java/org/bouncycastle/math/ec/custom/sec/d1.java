package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class d1 extends i.b {
    public d1(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i iVar) {
        org.bouncycastle.math.ec.f fVarMultiply;
        org.bouncycastle.math.ec.f fVarMultiply2;
        org.bouncycastle.math.ec.f fVarMultiply3;
        org.bouncycastle.math.ec.f fVarAdd;
        org.bouncycastle.math.ec.f fVarFromBigInteger;
        org.bouncycastle.math.ec.f fVarAdd2;
        if (isInfinity()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return this;
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        org.bouncycastle.math.ec.f fVarMultiply4 = this.f35780x;
        org.bouncycastle.math.ec.f rawXCoord = iVar.getRawXCoord();
        if (fVarMultiply4.isZero()) {
            return rawXCoord.isZero() ? curve.getInfinity() : iVar.add(this);
        }
        org.bouncycastle.math.ec.f fVar = this.f35781y;
        org.bouncycastle.math.ec.f fVar2 = this.zs[0];
        org.bouncycastle.math.ec.f rawYCoord = iVar.getRawYCoord();
        org.bouncycastle.math.ec.f zCoord = iVar.getZCoord(0);
        boolean zIsOne = fVar2.isOne();
        if (zIsOne) {
            fVarMultiply = rawXCoord;
            fVarMultiply2 = rawYCoord;
        } else {
            fVarMultiply = rawXCoord.multiply(fVar2);
            fVarMultiply2 = rawYCoord.multiply(fVar2);
        }
        boolean zIsOne2 = zCoord.isOne();
        if (zIsOne2) {
            fVarMultiply3 = fVar;
        } else {
            fVarMultiply4 = fVarMultiply4.multiply(zCoord);
            fVarMultiply3 = fVar.multiply(zCoord);
        }
        org.bouncycastle.math.ec.f fVarAdd3 = fVarMultiply3.add(fVarMultiply2);
        org.bouncycastle.math.ec.f fVarAdd4 = fVarMultiply4.add(fVarMultiply);
        if (fVarAdd4.isZero()) {
            return fVarAdd3.isZero() ? twice() : curve.getInfinity();
        }
        if (rawXCoord.isZero()) {
            org.bouncycastle.math.ec.i iVarNormalize = normalize();
            org.bouncycastle.math.ec.f xCoord = iVarNormalize.getXCoord();
            org.bouncycastle.math.ec.f yCoord = iVarNormalize.getYCoord();
            org.bouncycastle.math.ec.f fVarDivide = yCoord.add(rawYCoord).divide(xCoord);
            fVarAdd = fVarDivide.square().add(fVarDivide).add(xCoord).add(curve.getA());
            if (fVarAdd.isZero()) {
                return new d1(curve, fVarAdd, curve.getB().sqrt());
            }
            fVarAdd2 = fVarDivide.multiply(xCoord.add(fVarAdd)).add(fVarAdd).add(yCoord).divide(fVarAdd).add(fVarAdd);
            fVarFromBigInteger = curve.fromBigInteger(org.bouncycastle.math.ec.d.ONE);
        } else {
            org.bouncycastle.math.ec.f fVarSquare = fVarAdd4.square();
            org.bouncycastle.math.ec.f fVarMultiply5 = fVarAdd3.multiply(fVarMultiply4);
            org.bouncycastle.math.ec.f fVarMultiply6 = fVarAdd3.multiply(fVarMultiply);
            org.bouncycastle.math.ec.f fVarMultiply7 = fVarMultiply5.multiply(fVarMultiply6);
            if (fVarMultiply7.isZero()) {
                return new d1(curve, fVarMultiply7, curve.getB().sqrt());
            }
            org.bouncycastle.math.ec.f fVarMultiply8 = fVarAdd3.multiply(fVarSquare);
            org.bouncycastle.math.ec.f fVarMultiply9 = !zIsOne2 ? fVarMultiply8.multiply(zCoord) : fVarMultiply8;
            org.bouncycastle.math.ec.f fVarSquarePlusProduct = fVarMultiply6.add(fVarSquare).squarePlusProduct(fVarMultiply9, fVar.add(fVar2));
            if (!zIsOne) {
                fVarMultiply9 = fVarMultiply9.multiply(fVar2);
            }
            fVarAdd = fVarMultiply7;
            fVarFromBigInteger = fVarMultiply9;
            fVarAdd2 = fVarSquarePlusProduct;
        }
        return new d1(curve, fVarAdd, fVarAdd2, new org.bouncycastle.math.ec.f[]{fVarFromBigInteger});
    }

    @Override // org.bouncycastle.math.ec.i
    public org.bouncycastle.math.ec.i detach() {
        return new d1(null, getAffineXCoord(), getAffineYCoord());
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
                return new d1(this.curve, fVar, fVar2.add(fVar3), new org.bouncycastle.math.ec.f[]{fVar3});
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
        org.bouncycastle.math.ec.f fVarMultiply = this.f35780x;
        if (fVarMultiply.isZero()) {
            return curve.getInfinity();
        }
        org.bouncycastle.math.ec.f fVar = this.f35781y;
        org.bouncycastle.math.ec.f fVar2 = this.zs[0];
        boolean zIsOne = fVar2.isOne();
        org.bouncycastle.math.ec.f fVarMultiply2 = zIsOne ? fVar : fVar.multiply(fVar2);
        org.bouncycastle.math.ec.f fVarSquare = zIsOne ? fVar2 : fVar2.square();
        org.bouncycastle.math.ec.f a10 = curve.getA();
        if (!zIsOne) {
            a10 = a10.multiply(fVarSquare);
        }
        org.bouncycastle.math.ec.f fVarAdd = fVar.square().add(fVarMultiply2).add(a10);
        if (fVarAdd.isZero()) {
            return new d1(curve, fVarAdd, curve.getB().sqrt());
        }
        org.bouncycastle.math.ec.f fVarSquare2 = fVarAdd.square();
        org.bouncycastle.math.ec.f fVarMultiply3 = zIsOne ? fVarAdd : fVarAdd.multiply(fVarSquare);
        if (!zIsOne) {
            fVarMultiply = fVarMultiply.multiply(fVar2);
        }
        return new d1(curve, fVarSquare2, fVarMultiply.squarePlusProduct(fVarAdd, fVarMultiply2).add(fVarSquare2).add(fVarMultiply3), new org.bouncycastle.math.ec.f[]{fVarMultiply3});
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
        org.bouncycastle.math.ec.f fVarAdd = curve.getA().multiply(fVarSquare3).add(fVarSquare2).add(fVar2.multiply(fVar3));
        org.bouncycastle.math.ec.f fVarAddOne = rawYCoord.addOne();
        org.bouncycastle.math.ec.f fVarMultiplyPlusProduct = curve.getA().add(fVarAddOne).multiply(fVarSquare3).add(fVarSquare2).multiplyPlusProduct(fVarAdd, fVarSquare, fVarSquare3);
        org.bouncycastle.math.ec.f fVarMultiply = rawXCoord.multiply(fVarSquare3);
        org.bouncycastle.math.ec.f fVarSquare4 = fVarMultiply.add(fVarAdd).square();
        if (fVarSquare4.isZero()) {
            return fVarMultiplyPlusProduct.isZero() ? iVar.twice() : curve.getInfinity();
        }
        if (fVarMultiplyPlusProduct.isZero()) {
            return new d1(curve, fVarMultiplyPlusProduct, curve.getB().sqrt());
        }
        org.bouncycastle.math.ec.f fVarMultiply2 = fVarMultiplyPlusProduct.square().multiply(fVarMultiply);
        org.bouncycastle.math.ec.f fVarMultiply3 = fVarMultiplyPlusProduct.multiply(fVarSquare4).multiply(fVarSquare3);
        return new d1(curve, fVarMultiply2, fVarMultiplyPlusProduct.add(fVarSquare4).square().multiplyPlusProduct(fVarAdd, fVarAddOne, fVarMultiply3), new org.bouncycastle.math.ec.f[]{fVarMultiply3});
    }

    public d1(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
