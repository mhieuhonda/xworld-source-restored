package org.spongycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;
import org.spongycastle.math.ec.e;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    protected static e[] EMPTY_ZS = new e[0];
    protected org.spongycastle.math.ec.d curve;
    protected Hashtable preCompTable;
    protected boolean withCompression;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected e f37066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected e f37067y;
    protected e[] zs;

    public static abstract class a extends g {
        public a(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
            super(dVar, eVar, eVar2);
        }

        @Override // org.spongycastle.math.ec.g
        public boolean satisfiesCurveEquation() {
            e eVarMultiplyPlusProduct;
            e eVarSquarePlusProduct;
            org.spongycastle.math.ec.d curve = getCurve();
            e eVar = this.f37066x;
            e a10 = curve.getA();
            e b10 = curve.getB();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 6) {
                e eVar2 = this.f37067y;
                e eVarMultiply = eVar2.add(eVar).multiply(eVar2);
                if (coordinateSystem != 0) {
                    if (coordinateSystem != 1) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    e eVar3 = this.zs[0];
                    if (!eVar3.isOne()) {
                        e eVarMultiply2 = eVar3.multiply(eVar3.square());
                        eVarMultiply = eVarMultiply.multiply(eVar3);
                        a10 = a10.multiply(eVar3);
                        b10 = b10.multiply(eVarMultiply2);
                    }
                }
                return eVarMultiply.equals(eVar.add(a10).multiply(eVar.square()).add(b10));
            }
            e eVar4 = this.zs[0];
            boolean zIsOne = eVar4.isOne();
            if (eVar.isZero()) {
                e eVarSquare = this.f37067y.square();
                if (!zIsOne) {
                    b10 = b10.multiply(eVar4.square());
                }
                return eVarSquare.equals(b10);
            }
            e eVar5 = this.f37067y;
            e eVarSquare2 = eVar.square();
            if (zIsOne) {
                eVarMultiplyPlusProduct = eVar5.square().add(eVar5).add(a10);
                eVarSquarePlusProduct = eVarSquare2.square().add(b10);
            } else {
                e eVarSquare3 = eVar4.square();
                e eVarSquare4 = eVarSquare3.square();
                eVarMultiplyPlusProduct = eVar5.add(eVar4).multiplyPlusProduct(eVar5, a10, eVarSquare3);
                eVarSquarePlusProduct = eVarSquare2.squarePlusProduct(b10, eVarSquare4);
            }
            return eVarMultiplyPlusProduct.multiply(eVarSquare2).equals(eVarSquarePlusProduct);
        }

        @Override // org.spongycastle.math.ec.g
        public g scaleX(e eVar) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem == 5) {
                e rawXCoord = getRawXCoord();
                return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).divide(eVar).add(rawXCoord.multiply(eVar)), getRawZCoords(), this.withCompression);
            }
            if (curveCoordinateSystem != 6) {
                return super.scaleX(eVar);
            }
            e rawXCoord2 = getRawXCoord();
            e rawYCoord = getRawYCoord();
            e eVar2 = getRawZCoords()[0];
            e eVarMultiply = rawXCoord2.multiply(eVar.square());
            return getCurve().createRawPoint(eVarMultiply, rawYCoord.add(rawXCoord2).add(eVarMultiply), new e[]{eVar2.multiply(eVar)}, this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g scaleY(e eVar) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return super.scaleY(eVar);
            }
            e rawXCoord = getRawXCoord();
            return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).multiply(eVar).add(rawXCoord), getRawZCoords(), this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g subtract(g gVar) {
            return gVar.isInfinity() ? this : add(gVar.negate());
        }

        public a tau() {
            if (isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            e eVar = this.f37066x;
            if (coordinateSystem != 0) {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                return (a) curve.createRawPoint(eVar.square(), this.f37067y.square(), new e[]{this.zs[0].square()}, this.withCompression);
            }
            return (a) curve.createRawPoint(eVar.square(), this.f37067y.square(), this.withCompression);
        }

        public a tauPow(int i10) {
            if (isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            e eVar = this.f37066x;
            if (coordinateSystem != 0) {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                return (a) curve.createRawPoint(eVar.squarePow(i10), this.f37067y.squarePow(i10), new e[]{this.zs[0].squarePow(i10)}, this.withCompression);
            }
            return (a) curve.createRawPoint(eVar.squarePow(i10), this.f37067y.squarePow(i10), this.withCompression);
        }

        public a(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }
    }

    public static abstract class b extends g {
        public b(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
            super(dVar, eVar, eVar2);
        }

        @Override // org.spongycastle.math.ec.g
        public boolean getCompressionYTilde() {
            return getAffineYCoord().testBitZero();
        }

        @Override // org.spongycastle.math.ec.g
        public boolean satisfiesCurveEquation() {
            e eVar = this.f37066x;
            e eVar2 = this.f37067y;
            e a10 = this.curve.getA();
            e b10 = this.curve.getB();
            e eVarSquare = eVar2.square();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 0) {
                if (curveCoordinateSystem == 1) {
                    e eVar3 = this.zs[0];
                    if (!eVar3.isOne()) {
                        e eVarSquare2 = eVar3.square();
                        e eVarMultiply = eVar3.multiply(eVarSquare2);
                        eVarSquare = eVarSquare.multiply(eVar3);
                        a10 = a10.multiply(eVarSquare2);
                        b10 = b10.multiply(eVarMultiply);
                    }
                } else {
                    if (curveCoordinateSystem != 2 && curveCoordinateSystem != 3 && curveCoordinateSystem != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    e eVar4 = this.zs[0];
                    if (!eVar4.isOne()) {
                        e eVarSquare3 = eVar4.square();
                        e eVarSquare4 = eVarSquare3.square();
                        e eVarMultiply2 = eVarSquare3.multiply(eVarSquare4);
                        a10 = a10.multiply(eVarSquare4);
                        b10 = b10.multiply(eVarMultiply2);
                    }
                }
            }
            return eVarSquare.equals(eVar.square().add(a10).multiply(eVar).add(b10));
        }

        @Override // org.spongycastle.math.ec.g
        public g subtract(g gVar) {
            return gVar.isInfinity() ? this : add(gVar.negate());
        }

        public b(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }
    }

    public static class c extends a {
        public c(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
            this(dVar, eVar, eVar2, false);
        }

        @Override // org.spongycastle.math.ec.g
        public g add(g gVar) {
            e eVarMultiply;
            e eVarMultiply2;
            e eVarMultiply3;
            e eVarFromBigInteger;
            e eVarAdd;
            e eVarAdd2;
            if (isInfinity()) {
                return gVar;
            }
            if (gVar.isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            e eVarMultiply4 = this.f37066x;
            e eVar = gVar.f37066x;
            if (coordinateSystem == 0) {
                e eVar2 = this.f37067y;
                e eVar3 = gVar.f37067y;
                e eVarAdd3 = eVarMultiply4.add(eVar);
                e eVarAdd4 = eVar2.add(eVar3);
                if (eVarAdd3.isZero()) {
                    return eVarAdd4.isZero() ? twice() : curve.getInfinity();
                }
                e eVarDivide = eVarAdd4.divide(eVarAdd3);
                e eVarAdd5 = eVarDivide.square().add(eVarDivide).add(eVarAdd3).add(curve.getA());
                return new c(curve, eVarAdd5, eVarDivide.multiply(eVarMultiply4.add(eVarAdd5)).add(eVarAdd5).add(eVar2), this.withCompression);
            }
            if (coordinateSystem == 1) {
                e eVar4 = this.f37067y;
                e eVarMultiply5 = this.zs[0];
                e eVar5 = gVar.f37067y;
                e eVar6 = gVar.zs[0];
                boolean zIsOne = eVar6.isOne();
                e eVarAdd6 = eVarMultiply5.multiply(eVar5).add(zIsOne ? eVar4 : eVar4.multiply(eVar6));
                e eVarAdd7 = eVarMultiply5.multiply(eVar).add(zIsOne ? eVarMultiply4 : eVarMultiply4.multiply(eVar6));
                if (eVarAdd7.isZero()) {
                    return eVarAdd6.isZero() ? twice() : curve.getInfinity();
                }
                e eVarSquare = eVarAdd7.square();
                e eVarMultiply6 = eVarSquare.multiply(eVarAdd7);
                if (!zIsOne) {
                    eVarMultiply5 = eVarMultiply5.multiply(eVar6);
                }
                e eVarAdd8 = eVarAdd6.add(eVarAdd7);
                e eVarAdd9 = eVarAdd8.multiplyPlusProduct(eVarAdd6, eVarSquare, curve.getA()).multiply(eVarMultiply5).add(eVarMultiply6);
                e eVarMultiply7 = eVarAdd7.multiply(eVarAdd9);
                if (!zIsOne) {
                    eVarSquare = eVarSquare.multiply(eVar6);
                }
                return new c(curve, eVarMultiply7, eVarAdd6.multiplyPlusProduct(eVarMultiply4, eVarAdd7, eVar4).multiplyPlusProduct(eVarSquare, eVarAdd8, eVarAdd9), new e[]{eVarMultiply6.multiply(eVarMultiply5)}, this.withCompression);
            }
            if (coordinateSystem != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            if (eVarMultiply4.isZero()) {
                return eVar.isZero() ? curve.getInfinity() : gVar.add(this);
            }
            e eVar7 = this.f37067y;
            e eVar8 = this.zs[0];
            e eVar9 = gVar.f37067y;
            e eVar10 = gVar.zs[0];
            boolean zIsOne2 = eVar8.isOne();
            if (zIsOne2) {
                eVarMultiply = eVar;
                eVarMultiply2 = eVar9;
            } else {
                eVarMultiply = eVar.multiply(eVar8);
                eVarMultiply2 = eVar9.multiply(eVar8);
            }
            boolean zIsOne3 = eVar10.isOne();
            if (zIsOne3) {
                eVarMultiply3 = eVar7;
            } else {
                eVarMultiply4 = eVarMultiply4.multiply(eVar10);
                eVarMultiply3 = eVar7.multiply(eVar10);
            }
            e eVarAdd10 = eVarMultiply3.add(eVarMultiply2);
            e eVarAdd11 = eVarMultiply4.add(eVarMultiply);
            if (eVarAdd11.isZero()) {
                return eVarAdd10.isZero() ? twice() : curve.getInfinity();
            }
            if (eVar.isZero()) {
                g gVarNormalize = normalize();
                e xCoord = gVarNormalize.getXCoord();
                e yCoord = gVarNormalize.getYCoord();
                e eVarDivide2 = yCoord.add(eVar9).divide(xCoord);
                eVarAdd2 = eVarDivide2.square().add(eVarDivide2).add(xCoord).add(curve.getA());
                if (eVarAdd2.isZero()) {
                    return new c(curve, eVarAdd2, curve.getB().sqrt(), this.withCompression);
                }
                eVarAdd = eVarDivide2.multiply(xCoord.add(eVarAdd2)).add(eVarAdd2).add(yCoord).divide(eVarAdd2).add(eVarAdd2);
                eVarFromBigInteger = curve.fromBigInteger(org.spongycastle.math.ec.c.ONE);
            } else {
                e eVarSquare2 = eVarAdd11.square();
                e eVarMultiply8 = eVarAdd10.multiply(eVarMultiply4);
                e eVarMultiply9 = eVarAdd10.multiply(eVarMultiply);
                e eVarMultiply10 = eVarMultiply8.multiply(eVarMultiply9);
                if (eVarMultiply10.isZero()) {
                    return new c(curve, eVarMultiply10, curve.getB().sqrt(), this.withCompression);
                }
                e eVarMultiply11 = eVarAdd10.multiply(eVarSquare2);
                e eVarMultiply12 = !zIsOne3 ? eVarMultiply11.multiply(eVar10) : eVarMultiply11;
                e eVarSquarePlusProduct = eVarMultiply9.add(eVarSquare2).squarePlusProduct(eVarMultiply12, eVar7.add(eVar8));
                if (!zIsOne2) {
                    eVarMultiply12 = eVarMultiply12.multiply(eVar8);
                }
                eVarFromBigInteger = eVarMultiply12;
                eVarAdd = eVarSquarePlusProduct;
                eVarAdd2 = eVarMultiply10;
            }
            return new c(curve, eVarAdd2, eVarAdd, new e[]{eVarFromBigInteger}, this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g detach() {
            return new c(null, getAffineXCoord(), getAffineYCoord());
        }

        @Override // org.spongycastle.math.ec.g
        public boolean getCompressionYTilde() {
            e rawXCoord = getRawXCoord();
            if (rawXCoord.isZero()) {
                return false;
            }
            e rawYCoord = getRawYCoord();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            return (curveCoordinateSystem == 5 || curveCoordinateSystem == 6) ? rawYCoord.testBitZero() != rawXCoord.testBitZero() : rawYCoord.divide(rawXCoord).testBitZero();
        }

        @Override // org.spongycastle.math.ec.g
        public e getYCoord() {
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return this.f37067y;
            }
            e eVar = this.f37066x;
            e eVar2 = this.f37067y;
            if (isInfinity() || eVar.isZero()) {
                return eVar2;
            }
            e eVarMultiply = eVar2.add(eVar).multiply(eVar);
            if (6 == curveCoordinateSystem) {
                e eVar3 = this.zs[0];
                if (!eVar3.isOne()) {
                    return eVarMultiply.divide(eVar3);
                }
            }
            return eVarMultiply;
        }

        @Override // org.spongycastle.math.ec.g
        public g negate() {
            if (!isInfinity()) {
                e eVar = this.f37066x;
                if (!eVar.isZero()) {
                    int curveCoordinateSystem = getCurveCoordinateSystem();
                    if (curveCoordinateSystem == 0) {
                        return new c(this.curve, eVar, this.f37067y.add(eVar), this.withCompression);
                    }
                    if (curveCoordinateSystem == 1) {
                        return new c(this.curve, eVar, this.f37067y.add(eVar), new e[]{this.zs[0]}, this.withCompression);
                    }
                    if (curveCoordinateSystem == 5) {
                        return new c(this.curve, eVar, this.f37067y.addOne(), this.withCompression);
                    }
                    if (curveCoordinateSystem != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    e eVar2 = this.f37067y;
                    e eVar3 = this.zs[0];
                    return new c(this.curve, eVar, eVar2.add(eVar3), new e[]{eVar3}, this.withCompression);
                }
            }
            return this;
        }

        @Override // org.spongycastle.math.ec.g
        public g twice() {
            e eVarAdd;
            if (isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            e eVarMultiply = this.f37066x;
            if (eVarMultiply.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem == 0) {
                e eVarAdd2 = this.f37067y.divide(eVarMultiply).add(eVarMultiply);
                e eVarAdd3 = eVarAdd2.square().add(eVarAdd2).add(curve.getA());
                return new c(curve, eVarAdd3, eVarMultiply.squarePlusProduct(eVarAdd3, eVarAdd2.addOne()), this.withCompression);
            }
            if (coordinateSystem == 1) {
                e eVarMultiply2 = this.f37067y;
                e eVar = this.zs[0];
                boolean zIsOne = eVar.isOne();
                e eVarMultiply3 = zIsOne ? eVarMultiply : eVarMultiply.multiply(eVar);
                if (!zIsOne) {
                    eVarMultiply2 = eVarMultiply2.multiply(eVar);
                }
                e eVarSquare = eVarMultiply.square();
                e eVarAdd4 = eVarSquare.add(eVarMultiply2);
                e eVarSquare2 = eVarMultiply3.square();
                e eVarAdd5 = eVarAdd4.add(eVarMultiply3);
                e eVarMultiplyPlusProduct = eVarAdd5.multiplyPlusProduct(eVarAdd4, eVarSquare2, curve.getA());
                return new c(curve, eVarMultiply3.multiply(eVarMultiplyPlusProduct), eVarSquare.square().multiplyPlusProduct(eVarMultiply3, eVarMultiplyPlusProduct, eVarAdd5), new e[]{eVarMultiply3.multiply(eVarSquare2)}, this.withCompression);
            }
            if (coordinateSystem != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            e eVar2 = this.f37067y;
            e eVar3 = this.zs[0];
            boolean zIsOne2 = eVar3.isOne();
            e eVarMultiply4 = zIsOne2 ? eVar2 : eVar2.multiply(eVar3);
            e eVarSquare3 = zIsOne2 ? eVar3 : eVar3.square();
            e a10 = curve.getA();
            e eVarMultiply5 = zIsOne2 ? a10 : a10.multiply(eVarSquare3);
            e eVarAdd6 = eVar2.square().add(eVarMultiply4).add(eVarMultiply5);
            if (eVarAdd6.isZero()) {
                return new c(curve, eVarAdd6, curve.getB().sqrt(), this.withCompression);
            }
            e eVarSquare4 = eVarAdd6.square();
            e eVarMultiply6 = zIsOne2 ? eVarAdd6 : eVarAdd6.multiply(eVarSquare3);
            e b10 = curve.getB();
            if (b10.bitLength() < (curve.getFieldSize() >> 1)) {
                e eVarSquare5 = eVar2.add(eVarMultiply).square();
                eVarAdd = eVarSquare5.add(eVarAdd6).add(eVarSquare3).multiply(eVarSquare5).add(b10.isOne() ? eVarMultiply5.add(eVarSquare3).square() : eVarMultiply5.squarePlusProduct(b10, eVarSquare3.square())).add(eVarSquare4);
                if (a10.isZero()) {
                    eVarAdd = eVarAdd.add(eVarMultiply6);
                } else if (!a10.isOne()) {
                    eVarAdd = eVarAdd.add(a10.addOne().multiply(eVarMultiply6));
                }
            } else {
                if (!zIsOne2) {
                    eVarMultiply = eVarMultiply.multiply(eVar3);
                }
                eVarAdd = eVarMultiply.squarePlusProduct(eVarAdd6, eVarMultiply4).add(eVarSquare4).add(eVarMultiply6);
            }
            return new c(curve, eVarSquare4, eVarAdd, new e[]{eVarMultiply6}, this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g twicePlus(g gVar) {
            if (isInfinity()) {
                return gVar;
            }
            if (gVar.isInfinity()) {
                return twice();
            }
            org.spongycastle.math.ec.d curve = getCurve();
            e eVar = this.f37066x;
            if (eVar.isZero()) {
                return gVar;
            }
            if (curve.getCoordinateSystem() != 6) {
                return twice().add(gVar);
            }
            e eVar2 = gVar.f37066x;
            e eVar3 = gVar.zs[0];
            if (eVar2.isZero() || !eVar3.isOne()) {
                return twice().add(gVar);
            }
            e eVar4 = this.f37067y;
            e eVar5 = this.zs[0];
            e eVar6 = gVar.f37067y;
            e eVarSquare = eVar.square();
            e eVarSquare2 = eVar4.square();
            e eVarSquare3 = eVar5.square();
            e eVarAdd = curve.getA().multiply(eVarSquare3).add(eVarSquare2).add(eVar4.multiply(eVar5));
            e eVarAddOne = eVar6.addOne();
            e eVarMultiplyPlusProduct = curve.getA().add(eVarAddOne).multiply(eVarSquare3).add(eVarSquare2).multiplyPlusProduct(eVarAdd, eVarSquare, eVarSquare3);
            e eVarMultiply = eVar2.multiply(eVarSquare3);
            e eVarSquare4 = eVarMultiply.add(eVarAdd).square();
            if (eVarSquare4.isZero()) {
                return eVarMultiplyPlusProduct.isZero() ? gVar.twice() : curve.getInfinity();
            }
            if (eVarMultiplyPlusProduct.isZero()) {
                return new c(curve, eVarMultiplyPlusProduct, curve.getB().sqrt(), this.withCompression);
            }
            e eVarMultiply2 = eVarMultiplyPlusProduct.square().multiply(eVarMultiply);
            e eVarMultiply3 = eVarMultiplyPlusProduct.multiply(eVarSquare4).multiply(eVarSquare3);
            return new c(curve, eVarMultiply2, eVarMultiplyPlusProduct.add(eVarSquare4).square().multiplyPlusProduct(eVarAdd, eVarAddOne, eVarMultiply3), new e[]{eVarMultiply3}, this.withCompression);
        }

        public c(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, boolean z10) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) != (eVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            if (eVar != null) {
                e.a.checkFieldElements(this.f37066x, this.f37067y);
                if (dVar != null) {
                    e.a.checkFieldElements(this.f37066x, this.curve.getA());
                }
            }
            this.withCompression = z10;
        }

        public c(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z10) {
            super(dVar, eVar, eVar2, eVarArr);
            this.withCompression = z10;
        }
    }

    public static class d extends b {
        public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
            this(dVar, eVar, eVar2, false);
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x013e  */
        @Override // org.spongycastle.math.ec.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.spongycastle.math.ec.g add(org.spongycastle.math.ec.g r20) {
            /*
                Method dump skipped, instruction units count: 551
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.math.ec.g.d.add(org.spongycastle.math.ec.g):org.spongycastle.math.ec.g");
        }

        public e calculateJacobianModifiedW(e eVar, e eVar2) {
            e a10 = getCurve().getA();
            if (a10.isZero() || eVar.isOne()) {
                return a10;
            }
            if (eVar2 == null) {
                eVar2 = eVar.square();
            }
            e eVarSquare = eVar2.square();
            e eVarNegate = a10.negate();
            return eVarNegate.bitLength() < a10.bitLength() ? eVarSquare.multiply(eVarNegate).negate() : eVarSquare.multiply(a10);
        }

        @Override // org.spongycastle.math.ec.g
        public g detach() {
            return new d(null, getAffineXCoord(), getAffineYCoord());
        }

        public e doubleProductFromSquares(e eVar, e eVar2, e eVar3, e eVar4) {
            return eVar.add(eVar2).square().subtract(eVar3).subtract(eVar4);
        }

        public e eight(e eVar) {
            return four(two(eVar));
        }

        public e four(e eVar) {
            return two(two(eVar));
        }

        public e getJacobianModifiedW() {
            e[] eVarArr = this.zs;
            e eVar = eVarArr[1];
            if (eVar != null) {
                return eVar;
            }
            e eVarCalculateJacobianModifiedW = calculateJacobianModifiedW(eVarArr[0], null);
            eVarArr[1] = eVarCalculateJacobianModifiedW;
            return eVarCalculateJacobianModifiedW;
        }

        @Override // org.spongycastle.math.ec.g
        public e getZCoord(int i10) {
            return (i10 == 1 && 4 == getCurveCoordinateSystem()) ? getJacobianModifiedW() : super.getZCoord(i10);
        }

        @Override // org.spongycastle.math.ec.g
        public g negate() {
            if (isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            return curve.getCoordinateSystem() != 0 ? new d(curve, this.f37066x, this.f37067y.negate(), this.zs, this.withCompression) : new d(curve, this.f37066x, this.f37067y.negate(), this.withCompression);
        }

        public e three(e eVar) {
            return two(eVar).add(eVar);
        }

        @Override // org.spongycastle.math.ec.g
        public g threeTimes() {
            if (!isInfinity()) {
                e eVar = this.f37067y;
                if (!eVar.isZero()) {
                    org.spongycastle.math.ec.d curve = getCurve();
                    int coordinateSystem = curve.getCoordinateSystem();
                    if (coordinateSystem != 0) {
                        return coordinateSystem != 4 ? twice().add(this) : twiceJacobianModified(false).add(this);
                    }
                    e eVar2 = this.f37066x;
                    e eVarTwo = two(eVar);
                    e eVarSquare = eVarTwo.square();
                    e eVarAdd = three(eVar2.square()).add(getCurve().getA());
                    e eVarSubtract = three(eVar2).multiply(eVarSquare).subtract(eVarAdd.square());
                    if (eVarSubtract.isZero()) {
                        return getCurve().getInfinity();
                    }
                    e eVarInvert = eVarSubtract.multiply(eVarTwo).invert();
                    e eVarMultiply = eVarSubtract.multiply(eVarInvert).multiply(eVarAdd);
                    e eVarSubtract2 = eVarSquare.square().multiply(eVarInvert).subtract(eVarMultiply);
                    e eVarAdd2 = eVarSubtract2.subtract(eVarMultiply).multiply(eVarMultiply.add(eVarSubtract2)).add(eVar2);
                    return new d(curve, eVarAdd2, eVar2.subtract(eVarAdd2).multiply(eVarSubtract2).subtract(eVar), this.withCompression);
                }
            }
            return this;
        }

        @Override // org.spongycastle.math.ec.g
        public g timesPow2(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            }
            if (i10 == 0 || isInfinity()) {
                return this;
            }
            if (i10 == 1) {
                return twice();
            }
            org.spongycastle.math.ec.d curve = getCurve();
            e eVarSubtract = this.f37067y;
            if (eVarSubtract.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            e a10 = curve.getA();
            e eVarMultiply = this.f37066x;
            e[] eVarArr = this.zs;
            boolean z10 = false;
            e eVarFromBigInteger = eVarArr.length < 1 ? curve.fromBigInteger(org.spongycastle.math.ec.c.ONE) : eVarArr[0];
            if (!eVarFromBigInteger.isOne() && coordinateSystem != 0) {
                if (coordinateSystem == 1) {
                    e eVarSquare = eVarFromBigInteger.square();
                    eVarMultiply = eVarMultiply.multiply(eVarFromBigInteger);
                    eVarSubtract = eVarSubtract.multiply(eVarSquare);
                    a10 = calculateJacobianModifiedW(eVarFromBigInteger, eVarSquare);
                } else if (coordinateSystem == 2) {
                    a10 = calculateJacobianModifiedW(eVarFromBigInteger, null);
                } else {
                    if (coordinateSystem != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    a10 = getJacobianModifiedW();
                }
            }
            int i11 = 0;
            while (i11 < i10) {
                if (eVarSubtract.isZero()) {
                    return curve.getInfinity();
                }
                e eVarThree = three(eVarMultiply.square());
                e eVarTwo = two(eVarSubtract);
                e eVarMultiply2 = eVarTwo.multiply(eVarSubtract);
                e eVarTwo2 = two(eVarMultiply.multiply(eVarMultiply2));
                e eVarTwo3 = two(eVarMultiply2.square());
                if (!a10.isZero()) {
                    eVarThree = eVarThree.add(a10);
                    a10 = two(eVarTwo3.multiply(a10));
                }
                boolean z11 = z10;
                e eVarSubtract2 = eVarThree.square().subtract(two(eVarTwo2));
                eVarSubtract = eVarThree.multiply(eVarTwo2.subtract(eVarSubtract2)).subtract(eVarTwo3);
                eVarFromBigInteger = eVarFromBigInteger.isOne() ? eVarTwo : eVarTwo.multiply(eVarFromBigInteger);
                i11++;
                eVarMultiply = eVarSubtract2;
                z10 = z11;
            }
            boolean z12 = z10;
            if (coordinateSystem == 0) {
                e eVar = eVarSubtract;
                e eVarInvert = eVarFromBigInteger.invert();
                e eVarSquare2 = eVarInvert.square();
                return new d(curve, eVarMultiply.multiply(eVarSquare2), eVar.multiply(eVarSquare2.multiply(eVarInvert)), this.withCompression);
            }
            if (coordinateSystem == 1) {
                e eVar2 = eVarSubtract;
                e eVarMultiply3 = eVarMultiply.multiply(eVarFromBigInteger);
                e[] eVarArr2 = new e[1];
                eVarArr2[z12 ? 1 : 0] = eVarFromBigInteger.multiply(eVarFromBigInteger.square());
                return new d(curve, eVarMultiply3, eVar2, eVarArr2, this.withCompression);
            }
            if (coordinateSystem == 2) {
                e eVar3 = eVarSubtract;
                e[] eVarArr3 = new e[1];
                eVarArr3[z12 ? 1 : 0] = eVarFromBigInteger;
                return new d(curve, eVarMultiply, eVar3, eVarArr3, this.withCompression);
            }
            if (coordinateSystem != 4) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            e[] eVarArr4 = new e[2];
            eVarArr4[z12 ? 1 : 0] = eVarFromBigInteger;
            eVarArr4[1] = a10;
            return new d(curve, eVarMultiply, eVarSubtract, eVarArr4, this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g twice() {
            e eVarSubtract;
            e eVarFour;
            if (isInfinity()) {
                return this;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            e eVar = this.f37067y;
            if (eVar.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            e eVar2 = this.f37066x;
            if (coordinateSystem == 0) {
                e eVarDivide = three(eVar2.square()).add(getCurve().getA()).divide(two(eVar));
                e eVarSubtract2 = eVarDivide.square().subtract(two(eVar2));
                return new d(curve, eVarSubtract2, eVarDivide.multiply(eVar2.subtract(eVarSubtract2)).subtract(eVar), this.withCompression);
            }
            if (coordinateSystem == 1) {
                e eVar3 = this.zs[0];
                boolean zIsOne = eVar3.isOne();
                e a10 = curve.getA();
                if (!a10.isZero() && !zIsOne) {
                    a10 = a10.multiply(eVar3.square());
                }
                e eVarAdd = a10.add(three(eVar2.square()));
                e eVarMultiply = zIsOne ? eVar : eVar.multiply(eVar3);
                e eVarSquare = zIsOne ? eVar.square() : eVarMultiply.multiply(eVar);
                e eVarFour2 = four(eVar2.multiply(eVarSquare));
                e eVarSubtract3 = eVarAdd.square().subtract(two(eVarFour2));
                e eVarTwo = two(eVarMultiply);
                e eVarMultiply2 = eVarSubtract3.multiply(eVarTwo);
                e eVarTwo2 = two(eVarSquare);
                return new d(curve, eVarMultiply2, eVarFour2.subtract(eVarSubtract3).multiply(eVarAdd).subtract(two(eVarTwo2.square())), new e[]{two(zIsOne ? two(eVarTwo2) : eVarTwo.square()).multiply(eVarMultiply)}, this.withCompression);
            }
            if (coordinateSystem != 2) {
                if (coordinateSystem == 4) {
                    return twiceJacobianModified(true);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
            e eVar4 = this.zs[0];
            boolean zIsOne2 = eVar4.isOne();
            e eVarSquare2 = eVar.square();
            e eVarSquare3 = eVarSquare2.square();
            e a11 = curve.getA();
            e eVarNegate = a11.negate();
            if (eVarNegate.toBigInteger().equals(BigInteger.valueOf(3L))) {
                e eVarSquare4 = zIsOne2 ? eVar4 : eVar4.square();
                eVarSubtract = three(eVar2.add(eVarSquare4).multiply(eVar2.subtract(eVarSquare4)));
                eVarFour = four(eVarSquare2.multiply(eVar2));
            } else {
                e eVarThree = three(eVar2.square());
                if (zIsOne2) {
                    eVarSubtract = eVarThree.add(a11);
                } else if (a11.isZero()) {
                    eVarSubtract = eVarThree;
                } else {
                    e eVarSquare5 = eVar4.square().square();
                    eVarSubtract = eVarNegate.bitLength() < a11.bitLength() ? eVarThree.subtract(eVarSquare5.multiply(eVarNegate)) : eVarThree.add(eVarSquare5.multiply(a11));
                }
                eVarFour = four(eVar2.multiply(eVarSquare2));
            }
            e eVarSubtract4 = eVarSubtract.square().subtract(two(eVarFour));
            e eVarSubtract5 = eVarFour.subtract(eVarSubtract4).multiply(eVarSubtract).subtract(eight(eVarSquare3));
            e eVarTwo3 = two(eVar);
            if (!zIsOne2) {
                eVarTwo3 = eVarTwo3.multiply(eVar4);
            }
            return new d(curve, eVarSubtract4, eVarSubtract5, new e[]{eVarTwo3}, this.withCompression);
        }

        public d twiceJacobianModified(boolean z10) {
            e eVar = this.f37066x;
            e eVar2 = this.f37067y;
            e eVar3 = this.zs[0];
            e jacobianModifiedW = getJacobianModifiedW();
            e eVarAdd = three(eVar.square()).add(jacobianModifiedW);
            e eVarTwo = two(eVar2);
            e eVarMultiply = eVarTwo.multiply(eVar2);
            e eVarTwo2 = two(eVar.multiply(eVarMultiply));
            e eVarSubtract = eVarAdd.square().subtract(two(eVarTwo2));
            e eVarTwo3 = two(eVarMultiply.square());
            e eVarSubtract2 = eVarAdd.multiply(eVarTwo2.subtract(eVarSubtract)).subtract(eVarTwo3);
            e eVarTwo4 = z10 ? two(eVarTwo3.multiply(jacobianModifiedW)) : null;
            if (!eVar3.isOne()) {
                eVarTwo = eVarTwo.multiply(eVar3);
            }
            return new d(getCurve(), eVarSubtract, eVarSubtract2, new e[]{eVarTwo, eVarTwo4}, this.withCompression);
        }

        @Override // org.spongycastle.math.ec.g
        public g twicePlus(g gVar) {
            if (this == gVar) {
                return threeTimes();
            }
            if (isInfinity()) {
                return gVar;
            }
            if (gVar.isInfinity()) {
                return twice();
            }
            e eVar = this.f37067y;
            if (eVar.isZero()) {
                return gVar;
            }
            org.spongycastle.math.ec.d curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 0) {
                return coordinateSystem != 4 ? twice().add(gVar) : twiceJacobianModified(false).add(gVar);
            }
            e eVar2 = this.f37066x;
            e eVar3 = gVar.f37066x;
            e eVar4 = gVar.f37067y;
            e eVarSubtract = eVar3.subtract(eVar2);
            e eVarSubtract2 = eVar4.subtract(eVar);
            if (eVarSubtract.isZero()) {
                return eVarSubtract2.isZero() ? threeTimes() : this;
            }
            e eVarSquare = eVarSubtract.square();
            e eVarSubtract3 = eVarSquare.multiply(two(eVar2).add(eVar3)).subtract(eVarSubtract2.square());
            if (eVarSubtract3.isZero()) {
                return curve.getInfinity();
            }
            e eVarInvert = eVarSubtract3.multiply(eVarSubtract).invert();
            e eVarMultiply = eVarSubtract3.multiply(eVarInvert).multiply(eVarSubtract2);
            e eVarSubtract4 = two(eVar).multiply(eVarSquare).multiply(eVarSubtract).multiply(eVarInvert).subtract(eVarMultiply);
            e eVarAdd = eVarSubtract4.subtract(eVarMultiply).multiply(eVarMultiply.add(eVarSubtract4)).add(eVar3);
            return new d(curve, eVarAdd, eVar2.subtract(eVarAdd).multiply(eVarSubtract4).subtract(eVar), this.withCompression);
        }

        public e two(e eVar) {
            return eVar.add(eVar);
        }

        public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, boolean z10) {
            super(dVar, eVar, eVar2);
            if ((eVar == null) != (eVar2 == null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            this.withCompression = z10;
        }

        public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z10) {
            super(dVar, eVar, eVar2, eVarArr);
            this.withCompression = z10;
        }
    }

    public g(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, getInitialZCoords(dVar));
    }

    public static e[] getInitialZCoords(org.spongycastle.math.ec.d dVar) {
        int coordinateSystem = dVar == null ? 0 : dVar.getCoordinateSystem();
        if (coordinateSystem == 0 || coordinateSystem == 5) {
            return EMPTY_ZS;
        }
        e eVarFromBigInteger = dVar.fromBigInteger(org.spongycastle.math.ec.c.ONE);
        if (coordinateSystem != 1 && coordinateSystem != 2) {
            if (coordinateSystem == 3) {
                return new e[]{eVarFromBigInteger, eVarFromBigInteger, eVarFromBigInteger};
            }
            if (coordinateSystem == 4) {
                return new e[]{eVarFromBigInteger, dVar.getA()};
            }
            if (coordinateSystem != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new e[]{eVarFromBigInteger};
    }

    public g a(e eVar) {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 1) {
            if (curveCoordinateSystem == 2 || curveCoordinateSystem == 3 || curveCoordinateSystem == 4) {
                e eVarSquare = eVar.square();
                return createScaledPoint(eVarSquare, eVarSquare.multiply(eVar));
            }
            if (curveCoordinateSystem != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return createScaledPoint(eVar, eVar);
    }

    public abstract g add(g gVar);

    public void checkNormalized() {
        if (!isNormalized()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public g createScaledPoint(e eVar, e eVar2) {
        return getCurve().createRawPoint(getRawXCoord().multiply(eVar), getRawYCoord().multiply(eVar2), this.withCompression);
    }

    public abstract g detach();

    public boolean equals(g gVar) {
        g gVarNormalize;
        if (gVar == null) {
            return false;
        }
        org.spongycastle.math.ec.d curve = getCurve();
        org.spongycastle.math.ec.d curve2 = gVar.getCurve();
        boolean z10 = curve == null;
        boolean z11 = curve2 == null;
        boolean zIsInfinity = isInfinity();
        boolean zIsInfinity2 = gVar.isInfinity();
        if (zIsInfinity || zIsInfinity2) {
            return zIsInfinity && zIsInfinity2 && (z10 || z11 || curve.equals(curve2));
        }
        if (z10 && z11) {
            gVarNormalize = this;
        } else if (z10) {
            gVar = gVar.normalize();
            gVarNormalize = this;
        } else if (z11) {
            gVarNormalize = normalize();
        } else {
            if (!curve.equals(curve2)) {
                return false;
            }
            g[] gVarArr = {this, curve.importPoint(gVar)};
            curve.normalizeAll(gVarArr);
            gVarNormalize = gVarArr[0];
            gVar = gVarArr[1];
        }
        return gVarNormalize.getXCoord().equals(gVar.getXCoord()) && gVarNormalize.getYCoord().equals(gVar.getYCoord());
    }

    public e getAffineXCoord() {
        checkNormalized();
        return getXCoord();
    }

    public e getAffineYCoord() {
        checkNormalized();
        return getYCoord();
    }

    public abstract boolean getCompressionYTilde();

    public org.spongycastle.math.ec.d getCurve() {
        return this.curve;
    }

    public int getCurveCoordinateSystem() {
        org.spongycastle.math.ec.d dVar = this.curve;
        if (dVar == null) {
            return 0;
        }
        return dVar.getCoordinateSystem();
    }

    public final g getDetachedPoint() {
        return normalize().detach();
    }

    public byte[] getEncoded() {
        return getEncoded(this.withCompression);
    }

    public final e getRawXCoord() {
        return this.f37066x;
    }

    public final e getRawYCoord() {
        return this.f37067y;
    }

    public final e[] getRawZCoords() {
        return this.zs;
    }

    public e getX() {
        return normalize().getXCoord();
    }

    public e getXCoord() {
        return this.f37066x;
    }

    public e getY() {
        return normalize().getYCoord();
    }

    public e getYCoord() {
        return this.f37067y;
    }

    public e getZCoord(int i10) {
        if (i10 < 0) {
            return null;
        }
        e[] eVarArr = this.zs;
        if (i10 >= eVarArr.length) {
            return null;
        }
        return eVarArr[i10];
    }

    public e[] getZCoords() {
        e[] eVarArr = this.zs;
        int length = eVarArr.length;
        if (length == 0) {
            return EMPTY_ZS;
        }
        e[] eVarArr2 = new e[length];
        System.arraycopy(eVarArr, 0, eVarArr2, 0, length);
        return eVarArr2;
    }

    public int hashCode() {
        org.spongycastle.math.ec.d curve = getCurve();
        int i10 = curve == null ? 0 : ~curve.hashCode();
        if (isInfinity()) {
            return i10;
        }
        g gVarNormalize = normalize();
        return (i10 ^ (gVarNormalize.getXCoord().hashCode() * 17)) ^ (gVarNormalize.getYCoord().hashCode() * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD);
    }

    public boolean isCompressed() {
        return this.withCompression;
    }

    public boolean isInfinity() {
        if (this.f37066x == null || this.f37067y == null) {
            return true;
        }
        e[] eVarArr = this.zs;
        return eVarArr.length > 0 && eVarArr[0].isZero();
    }

    public boolean isNormalized() {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        return curveCoordinateSystem == 0 || curveCoordinateSystem == 5 || isInfinity() || this.zs[0].isOne();
    }

    public boolean isValid() {
        return isInfinity() || getCurve() == null || (satisfiesCurveEquation() && satisfiesCofactor());
    }

    public g multiply(BigInteger bigInteger) {
        return getCurve().getMultiplier().multiply(this, bigInteger);
    }

    public abstract g negate();

    public g normalize() {
        int curveCoordinateSystem;
        if (!isInfinity() && (curveCoordinateSystem = getCurveCoordinateSystem()) != 0 && curveCoordinateSystem != 5) {
            e zCoord = getZCoord(0);
            if (!zCoord.isOne()) {
                return a(zCoord.invert());
            }
        }
        return this;
    }

    public boolean satisfiesCofactor() {
        BigInteger cofactor = this.curve.getCofactor();
        return cofactor == null || cofactor.equals(org.spongycastle.math.ec.c.ONE) || !org.spongycastle.math.ec.b.referenceMultiply(this, cofactor).isInfinity();
    }

    public abstract boolean satisfiesCurveEquation();

    public g scaleX(e eVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().multiply(eVar), getRawYCoord(), getRawZCoords(), this.withCompression);
    }

    public g scaleY(e eVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord(), getRawYCoord().multiply(eVar), getRawZCoords(), this.withCompression);
    }

    public abstract g subtract(g gVar);

    public g threeTimes() {
        return twicePlus(this);
    }

    public g timesPow2(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        g gVarTwice = this;
        while (true) {
            i10--;
            if (i10 < 0) {
                return gVarTwice;
            }
            gVarTwice = gVarTwice.twice();
        }
    }

    public String toString() {
        if (isInfinity()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(getRawXCoord());
        stringBuffer.append(kotlinx.serialization.json.internal.b.COMMA);
        stringBuffer.append(getRawYCoord());
        for (int i10 = 0; i10 < this.zs.length; i10++) {
            stringBuffer.append(kotlinx.serialization.json.internal.b.COMMA);
            stringBuffer.append(this.zs[i10]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public abstract g twice();

    public g twicePlus(g gVar) {
        return twice().add(gVar);
    }

    public g(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr) {
        this.preCompTable = null;
        this.curve = dVar;
        this.f37066x = eVar;
        this.f37067y = eVar2;
        this.zs = eVarArr;
    }

    public byte[] getEncoded(boolean z10) {
        if (isInfinity()) {
            return new byte[1];
        }
        g gVarNormalize = normalize();
        byte[] encoded = gVarNormalize.getXCoord().getEncoded();
        if (z10) {
            byte[] bArr = new byte[encoded.length + 1];
            bArr[0] = (byte) (gVarNormalize.getCompressionYTilde() ? 3 : 2);
            System.arraycopy(encoded, 0, bArr, 1, encoded.length);
            return bArr;
        }
        byte[] encoded2 = gVarNormalize.getYCoord().getEncoded();
        byte[] bArr2 = new byte[encoded.length + encoded2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(encoded, 0, bArr2, 1, encoded.length);
        System.arraycopy(encoded2, 0, bArr2, encoded.length + 1, encoded2.length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return equals((g) obj);
        }
        return false;
    }
}
