package org.spongycastle.math.ec.custom.sec;

import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class d1 extends g.a {
    public d1(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g gVar) {
        org.spongycastle.math.ec.e eVarMultiply;
        org.spongycastle.math.ec.e eVarMultiply2;
        org.spongycastle.math.ec.e eVarMultiply3;
        org.spongycastle.math.ec.e eVarAdd;
        org.spongycastle.math.ec.e eVar;
        org.spongycastle.math.ec.e eVarFromBigInteger;
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        org.spongycastle.math.ec.e eVarMultiply4 = this.f37066x;
        org.spongycastle.math.ec.e rawXCoord = gVar.getRawXCoord();
        if (eVarMultiply4.isZero()) {
            return rawXCoord.isZero() ? curve.getInfinity() : gVar.add(this);
        }
        org.spongycastle.math.ec.e eVar2 = this.f37067y;
        org.spongycastle.math.ec.e eVar3 = this.zs[0];
        org.spongycastle.math.ec.e rawYCoord = gVar.getRawYCoord();
        org.spongycastle.math.ec.e zCoord = gVar.getZCoord(0);
        boolean zIsOne = eVar3.isOne();
        if (zIsOne) {
            eVarMultiply = rawXCoord;
            eVarMultiply2 = rawYCoord;
        } else {
            eVarMultiply = rawXCoord.multiply(eVar3);
            eVarMultiply2 = rawYCoord.multiply(eVar3);
        }
        boolean zIsOne2 = zCoord.isOne();
        if (zIsOne2) {
            eVarMultiply3 = eVar2;
        } else {
            eVarMultiply4 = eVarMultiply4.multiply(zCoord);
            eVarMultiply3 = eVar2.multiply(zCoord);
        }
        org.spongycastle.math.ec.e eVarAdd2 = eVarMultiply3.add(eVarMultiply2);
        org.spongycastle.math.ec.e eVarAdd3 = eVarMultiply4.add(eVarMultiply);
        if (eVarAdd3.isZero()) {
            return eVarAdd2.isZero() ? twice() : curve.getInfinity();
        }
        if (rawXCoord.isZero()) {
            org.spongycastle.math.ec.g gVarNormalize = normalize();
            org.spongycastle.math.ec.e xCoord = gVarNormalize.getXCoord();
            org.spongycastle.math.ec.e yCoord = gVarNormalize.getYCoord();
            org.spongycastle.math.ec.e eVarDivide = yCoord.add(rawYCoord).divide(xCoord);
            eVarAdd = eVarDivide.square().add(eVarDivide).add(xCoord).add(curve.getA());
            if (eVarAdd.isZero()) {
                return new d1(curve, eVarAdd, curve.getB().sqrt(), this.withCompression);
            }
            org.spongycastle.math.ec.e eVarAdd4 = eVarDivide.multiply(xCoord.add(eVarAdd)).add(eVarAdd).add(yCoord).divide(eVarAdd).add(eVarAdd);
            eVarFromBigInteger = curve.fromBigInteger(org.spongycastle.math.ec.c.ONE);
            eVar = eVarAdd4;
        } else {
            org.spongycastle.math.ec.e eVarSquare = eVarAdd3.square();
            org.spongycastle.math.ec.e eVarMultiply5 = eVarAdd2.multiply(eVarMultiply4);
            org.spongycastle.math.ec.e eVarMultiply6 = eVarAdd2.multiply(eVarMultiply);
            org.spongycastle.math.ec.e eVarMultiply7 = eVarMultiply5.multiply(eVarMultiply6);
            if (eVarMultiply7.isZero()) {
                return new d1(curve, eVarMultiply7, curve.getB().sqrt(), this.withCompression);
            }
            org.spongycastle.math.ec.e eVarMultiply8 = eVarAdd2.multiply(eVarSquare);
            org.spongycastle.math.ec.e eVarMultiply9 = !zIsOne2 ? eVarMultiply8.multiply(zCoord) : eVarMultiply8;
            org.spongycastle.math.ec.e eVarSquarePlusProduct = eVarMultiply6.add(eVarSquare).squarePlusProduct(eVarMultiply9, eVar2.add(eVar3));
            if (!zIsOne) {
                eVarMultiply9 = eVarMultiply9.multiply(eVar3);
            }
            eVarAdd = eVarMultiply7;
            eVar = eVarSquarePlusProduct;
            eVarFromBigInteger = eVarMultiply9;
        }
        return new d1(curve, eVarAdd, eVar, new org.spongycastle.math.ec.e[]{eVarFromBigInteger}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g detach() {
        return new d1(null, getAffineXCoord(), getAffineYCoord());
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
                return new d1(this.curve, eVar, eVar2.add(eVar3), new org.spongycastle.math.ec.e[]{eVar3}, this.withCompression);
            }
        }
        return this;
    }

    @Override // org.spongycastle.math.ec.g
    public org.spongycastle.math.ec.g twice() {
        if (isInfinity()) {
            return this;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        org.spongycastle.math.ec.e eVarMultiply = this.f37066x;
        if (eVarMultiply.isZero()) {
            return curve.getInfinity();
        }
        org.spongycastle.math.ec.e eVar = this.f37067y;
        org.spongycastle.math.ec.e eVar2 = this.zs[0];
        boolean zIsOne = eVar2.isOne();
        org.spongycastle.math.ec.e eVarMultiply2 = zIsOne ? eVar : eVar.multiply(eVar2);
        org.spongycastle.math.ec.e eVarSquare = zIsOne ? eVar2 : eVar2.square();
        org.spongycastle.math.ec.e a10 = curve.getA();
        if (!zIsOne) {
            a10 = a10.multiply(eVarSquare);
        }
        org.spongycastle.math.ec.e eVarAdd = eVar.square().add(eVarMultiply2).add(a10);
        if (eVarAdd.isZero()) {
            return new d1(curve, eVarAdd, curve.getB().sqrt(), this.withCompression);
        }
        org.spongycastle.math.ec.e eVarSquare2 = eVarAdd.square();
        org.spongycastle.math.ec.e eVarMultiply3 = zIsOne ? eVarAdd : eVarAdd.multiply(eVarSquare);
        if (!zIsOne) {
            eVarMultiply = eVarMultiply.multiply(eVar2);
        }
        return new d1(curve, eVarSquare2, eVarMultiply.squarePlusProduct(eVarAdd, eVarMultiply2).add(eVarSquare2).add(eVarMultiply3), new org.spongycastle.math.ec.e[]{eVarMultiply3}, this.withCompression);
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
        org.spongycastle.math.ec.e eVar = this.f37066x;
        if (eVar.isZero()) {
            return gVar;
        }
        org.spongycastle.math.ec.e rawXCoord = gVar.getRawXCoord();
        org.spongycastle.math.ec.e zCoord = gVar.getZCoord(0);
        if (rawXCoord.isZero() || !zCoord.isOne()) {
            return twice().add(gVar);
        }
        org.spongycastle.math.ec.e eVar2 = this.f37067y;
        org.spongycastle.math.ec.e eVar3 = this.zs[0];
        org.spongycastle.math.ec.e rawYCoord = gVar.getRawYCoord();
        org.spongycastle.math.ec.e eVarSquare = eVar.square();
        org.spongycastle.math.ec.e eVarSquare2 = eVar2.square();
        org.spongycastle.math.ec.e eVarSquare3 = eVar3.square();
        org.spongycastle.math.ec.e eVarAdd = curve.getA().multiply(eVarSquare3).add(eVarSquare2).add(eVar2.multiply(eVar3));
        org.spongycastle.math.ec.e eVarAddOne = rawYCoord.addOne();
        org.spongycastle.math.ec.e eVarMultiplyPlusProduct = curve.getA().add(eVarAddOne).multiply(eVarSquare3).add(eVarSquare2).multiplyPlusProduct(eVarAdd, eVarSquare, eVarSquare3);
        org.spongycastle.math.ec.e eVarMultiply = rawXCoord.multiply(eVarSquare3);
        org.spongycastle.math.ec.e eVarSquare4 = eVarMultiply.add(eVarAdd).square();
        if (eVarSquare4.isZero()) {
            return eVarMultiplyPlusProduct.isZero() ? gVar.twice() : curve.getInfinity();
        }
        if (eVarMultiplyPlusProduct.isZero()) {
            return new d1(curve, eVarMultiplyPlusProduct, curve.getB().sqrt(), this.withCompression);
        }
        org.spongycastle.math.ec.e eVarMultiply2 = eVarMultiplyPlusProduct.square().multiply(eVarMultiply);
        org.spongycastle.math.ec.e eVarMultiply3 = eVarMultiplyPlusProduct.multiply(eVarSquare4).multiply(eVarSquare3);
        return new d1(curve, eVarMultiply2, eVarMultiplyPlusProduct.add(eVarSquare4).square().multiplyPlusProduct(eVarAdd, eVarAddOne, eVarMultiply3), new org.spongycastle.math.ec.e[]{eVarMultiply3}, this.withCompression);
    }

    public d1(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public d1(org.spongycastle.math.ec.d dVar, org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
