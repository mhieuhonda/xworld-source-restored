package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    protected static final f[] EMPTY_ZS = new f[0];
    protected org.bouncycastle.math.ec.e curve;
    protected Hashtable preCompTable;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected f f35780x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected f f35781y;
    protected f[] zs;

    public class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f35782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f35783b;

        public a(boolean z10, boolean z11) {
            this.f35782a = z10;
            this.f35783b = z11;
        }

        @Override // org.bouncycastle.math.ec.p
        public q precompute(q qVar) {
            u uVar = qVar instanceof u ? (u) qVar : null;
            if (uVar == null) {
                uVar = new u();
            }
            if (!uVar.b()) {
                if (!uVar.a()) {
                    if (!this.f35782a && !i.this.satisfiesCurveEquation()) {
                        uVar.e();
                        return uVar;
                    }
                    uVar.d();
                }
                if (this.f35783b && !uVar.c()) {
                    if (!i.this.satisfiesOrder()) {
                        uVar.e();
                        return uVar;
                    }
                    uVar.f();
                }
            }
            return uVar;
        }
    }

    public static abstract class b extends i {
        public b(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.i
        public boolean satisfiesCurveEquation() {
            f fVarMultiplyPlusProduct;
            f fVarSquarePlusProduct;
            org.bouncycastle.math.ec.e curve = getCurve();
            f fVar = this.f35780x;
            f a10 = curve.getA();
            f b10 = curve.getB();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 6) {
                f fVar2 = this.f35781y;
                f fVarMultiply = fVar2.add(fVar).multiply(fVar2);
                if (coordinateSystem != 0) {
                    if (coordinateSystem != 1) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    f fVar3 = this.zs[0];
                    if (!fVar3.isOne()) {
                        f fVarMultiply2 = fVar3.multiply(fVar3.square());
                        fVarMultiply = fVarMultiply.multiply(fVar3);
                        a10 = a10.multiply(fVar3);
                        b10 = b10.multiply(fVarMultiply2);
                    }
                }
                return fVarMultiply.equals(fVar.add(a10).multiply(fVar.square()).add(b10));
            }
            f fVar4 = this.zs[0];
            boolean zIsOne = fVar4.isOne();
            if (fVar.isZero()) {
                f fVarSquare = this.f35781y.square();
                if (!zIsOne) {
                    b10 = b10.multiply(fVar4.square());
                }
                return fVarSquare.equals(b10);
            }
            f fVar5 = this.f35781y;
            f fVarSquare2 = fVar.square();
            if (zIsOne) {
                fVarMultiplyPlusProduct = fVar5.square().add(fVar5).add(a10);
                fVarSquarePlusProduct = fVarSquare2.square().add(b10);
            } else {
                f fVarSquare3 = fVar4.square();
                f fVarSquare4 = fVarSquare3.square();
                fVarMultiplyPlusProduct = fVar5.add(fVar4).multiplyPlusProduct(fVar5, a10, fVarSquare3);
                fVarSquarePlusProduct = fVarSquare2.squarePlusProduct(b10, fVarSquare4);
            }
            return fVarMultiplyPlusProduct.multiply(fVarSquare2).equals(fVarSquarePlusProduct);
        }

        @Override // org.bouncycastle.math.ec.i
        public boolean satisfiesOrder() {
            BigInteger cofactor = this.curve.getCofactor();
            if (org.bouncycastle.math.ec.d.TWO.equals(cofactor)) {
                return ((f.a) normalize().getAffineXCoord()).trace() != 0;
            }
            if (!org.bouncycastle.math.ec.d.FOUR.equals(cofactor)) {
                return super.satisfiesOrder();
            }
            i iVarNormalize = normalize();
            f affineXCoord = iVarNormalize.getAffineXCoord();
            org.bouncycastle.math.ec.e eVar = this.curve;
            f fVarSolveQuadraticEquation = ((e.b) eVar).solveQuadraticEquation(affineXCoord.add(eVar.getA()));
            if (fVarSolveQuadraticEquation == null) {
                return false;
            }
            return ((f.a) affineXCoord.multiply(fVarSolveQuadraticEquation).add(iVarNormalize.getAffineYCoord())).trace() == 0;
        }

        @Override // org.bouncycastle.math.ec.i
        public i scaleX(f fVar) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem == 5) {
                f rawXCoord = getRawXCoord();
                return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).divide(fVar).add(rawXCoord.multiply(fVar)), getRawZCoords());
            }
            if (curveCoordinateSystem != 6) {
                return super.scaleX(fVar);
            }
            f rawXCoord2 = getRawXCoord();
            f rawYCoord = getRawYCoord();
            f fVar2 = getRawZCoords()[0];
            f fVarMultiply = rawXCoord2.multiply(fVar.square());
            return getCurve().createRawPoint(fVarMultiply, rawYCoord.add(rawXCoord2).add(fVarMultiply), new f[]{fVar2.multiply(fVar)});
        }

        @Override // org.bouncycastle.math.ec.i
        public i scaleXNegateY(f fVar) {
            return scaleX(fVar);
        }

        @Override // org.bouncycastle.math.ec.i
        public i scaleY(f fVar) {
            if (isInfinity()) {
                return this;
            }
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return super.scaleY(fVar);
            }
            f rawXCoord = getRawXCoord();
            return getCurve().createRawPoint(rawXCoord, getRawYCoord().add(rawXCoord).multiply(fVar).add(rawXCoord), getRawZCoords());
        }

        @Override // org.bouncycastle.math.ec.i
        public i scaleYNegateX(f fVar) {
            return scaleY(fVar);
        }

        @Override // org.bouncycastle.math.ec.i
        public i subtract(i iVar) {
            return iVar.isInfinity() ? this : add(iVar.negate());
        }

        public b tau() {
            i iVarCreateRawPoint;
            if (isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            f fVar = this.f35780x;
            if (coordinateSystem == 0) {
                iVarCreateRawPoint = curve.createRawPoint(fVar.square(), this.f35781y.square());
            } else {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                    iVarCreateRawPoint = curve.createRawPoint(fVar.square(), this.f35781y.square());
                }
                iVarCreateRawPoint = curve.createRawPoint(fVar.square(), this.f35781y.square(), new f[]{this.zs[0].square()});
            }
            return (b) iVarCreateRawPoint;
        }

        public b tauPow(int i10) {
            i iVarCreateRawPoint;
            if (isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            f fVar = this.f35780x;
            if (coordinateSystem == 0) {
                iVarCreateRawPoint = curve.createRawPoint(fVar.squarePow(i10), this.f35781y.squarePow(i10));
            } else {
                if (coordinateSystem != 1) {
                    if (coordinateSystem != 5) {
                        if (coordinateSystem != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                    iVarCreateRawPoint = curve.createRawPoint(fVar.squarePow(i10), this.f35781y.squarePow(i10));
                }
                iVarCreateRawPoint = curve.createRawPoint(fVar.squarePow(i10), this.f35781y.squarePow(i10), new f[]{this.zs[0].squarePow(i10)});
            }
            return (b) iVarCreateRawPoint;
        }

        public b(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }
    }

    public static abstract class c extends i {
        public c(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.i
        public boolean getCompressionYTilde() {
            return getAffineYCoord().testBitZero();
        }

        @Override // org.bouncycastle.math.ec.i
        public boolean satisfiesCurveEquation() {
            f fVar = this.f35780x;
            f fVar2 = this.f35781y;
            f a10 = this.curve.getA();
            f b10 = this.curve.getB();
            f fVarSquare = fVar2.square();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 0) {
                if (curveCoordinateSystem == 1) {
                    f fVar3 = this.zs[0];
                    if (!fVar3.isOne()) {
                        f fVarSquare2 = fVar3.square();
                        f fVarMultiply = fVar3.multiply(fVarSquare2);
                        fVarSquare = fVarSquare.multiply(fVar3);
                        a10 = a10.multiply(fVarSquare2);
                        b10 = b10.multiply(fVarMultiply);
                    }
                } else {
                    if (curveCoordinateSystem != 2 && curveCoordinateSystem != 3 && curveCoordinateSystem != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    f fVar4 = this.zs[0];
                    if (!fVar4.isOne()) {
                        f fVarSquare3 = fVar4.square();
                        f fVarSquare4 = fVarSquare3.square();
                        f fVarMultiply2 = fVarSquare3.multiply(fVarSquare4);
                        a10 = a10.multiply(fVarSquare4);
                        b10 = b10.multiply(fVarMultiply2);
                    }
                }
            }
            return fVarSquare.equals(fVar.square().add(a10).multiply(fVar).add(b10));
        }

        @Override // org.bouncycastle.math.ec.i
        public i subtract(i iVar) {
            return iVar.isInfinity() ? this : add(iVar.negate());
        }

        public c(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }
    }

    public static class d extends b {
        public d(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.i
        public i add(i iVar) {
            f fVarMultiply;
            f fVarMultiply2;
            f fVarMultiply3;
            f fVarFromBigInteger;
            f fVarAdd;
            f fVarAdd2;
            if (isInfinity()) {
                return iVar;
            }
            if (iVar.isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            f fVarMultiply4 = this.f35780x;
            f fVar = iVar.f35780x;
            if (coordinateSystem == 0) {
                f fVar2 = this.f35781y;
                f fVar3 = iVar.f35781y;
                f fVarAdd3 = fVarMultiply4.add(fVar);
                f fVarAdd4 = fVar2.add(fVar3);
                if (fVarAdd3.isZero()) {
                    return fVarAdd4.isZero() ? twice() : curve.getInfinity();
                }
                f fVarDivide = fVarAdd4.divide(fVarAdd3);
                f fVarAdd5 = fVarDivide.square().add(fVarDivide).add(fVarAdd3).add(curve.getA());
                return new d(curve, fVarAdd5, fVarDivide.multiply(fVarMultiply4.add(fVarAdd5)).add(fVarAdd5).add(fVar2));
            }
            if (coordinateSystem == 1) {
                f fVar4 = this.f35781y;
                f fVarMultiply5 = this.zs[0];
                f fVar5 = iVar.f35781y;
                f fVar6 = iVar.zs[0];
                boolean zIsOne = fVar6.isOne();
                f fVarAdd6 = fVarMultiply5.multiply(fVar5).add(zIsOne ? fVar4 : fVar4.multiply(fVar6));
                f fVarAdd7 = fVarMultiply5.multiply(fVar).add(zIsOne ? fVarMultiply4 : fVarMultiply4.multiply(fVar6));
                if (fVarAdd7.isZero()) {
                    return fVarAdd6.isZero() ? twice() : curve.getInfinity();
                }
                f fVarSquare = fVarAdd7.square();
                f fVarMultiply6 = fVarSquare.multiply(fVarAdd7);
                if (!zIsOne) {
                    fVarMultiply5 = fVarMultiply5.multiply(fVar6);
                }
                f fVarAdd8 = fVarAdd6.add(fVarAdd7);
                f fVarAdd9 = fVarAdd8.multiplyPlusProduct(fVarAdd6, fVarSquare, curve.getA()).multiply(fVarMultiply5).add(fVarMultiply6);
                f fVarMultiply7 = fVarAdd7.multiply(fVarAdd9);
                if (!zIsOne) {
                    fVarSquare = fVarSquare.multiply(fVar6);
                }
                return new d(curve, fVarMultiply7, fVarAdd6.multiplyPlusProduct(fVarMultiply4, fVarAdd7, fVar4).multiplyPlusProduct(fVarSquare, fVarAdd8, fVarAdd9), new f[]{fVarMultiply6.multiply(fVarMultiply5)});
            }
            if (coordinateSystem != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            if (fVarMultiply4.isZero()) {
                return fVar.isZero() ? curve.getInfinity() : iVar.add(this);
            }
            f fVar7 = this.f35781y;
            f fVar8 = this.zs[0];
            f fVar9 = iVar.f35781y;
            f fVar10 = iVar.zs[0];
            boolean zIsOne2 = fVar8.isOne();
            if (zIsOne2) {
                fVarMultiply = fVar;
                fVarMultiply2 = fVar9;
            } else {
                fVarMultiply = fVar.multiply(fVar8);
                fVarMultiply2 = fVar9.multiply(fVar8);
            }
            boolean zIsOne3 = fVar10.isOne();
            if (zIsOne3) {
                fVarMultiply3 = fVar7;
            } else {
                fVarMultiply4 = fVarMultiply4.multiply(fVar10);
                fVarMultiply3 = fVar7.multiply(fVar10);
            }
            f fVarAdd10 = fVarMultiply3.add(fVarMultiply2);
            f fVarAdd11 = fVarMultiply4.add(fVarMultiply);
            if (fVarAdd11.isZero()) {
                return fVarAdd10.isZero() ? twice() : curve.getInfinity();
            }
            if (fVar.isZero()) {
                i iVarNormalize = normalize();
                f xCoord = iVarNormalize.getXCoord();
                f yCoord = iVarNormalize.getYCoord();
                f fVarDivide2 = yCoord.add(fVar9).divide(xCoord);
                fVarAdd2 = fVarDivide2.square().add(fVarDivide2).add(xCoord).add(curve.getA());
                if (fVarAdd2.isZero()) {
                    return new d(curve, fVarAdd2, curve.getB().sqrt());
                }
                fVarAdd = fVarDivide2.multiply(xCoord.add(fVarAdd2)).add(fVarAdd2).add(yCoord).divide(fVarAdd2).add(fVarAdd2);
                fVarFromBigInteger = curve.fromBigInteger(org.bouncycastle.math.ec.d.ONE);
            } else {
                f fVarSquare2 = fVarAdd11.square();
                f fVarMultiply8 = fVarAdd10.multiply(fVarMultiply4);
                f fVarMultiply9 = fVarAdd10.multiply(fVarMultiply);
                f fVarMultiply10 = fVarMultiply8.multiply(fVarMultiply9);
                if (fVarMultiply10.isZero()) {
                    return new d(curve, fVarMultiply10, curve.getB().sqrt());
                }
                f fVarMultiply11 = fVarAdd10.multiply(fVarSquare2);
                f fVarMultiply12 = !zIsOne3 ? fVarMultiply11.multiply(fVar10) : fVarMultiply11;
                f fVarSquarePlusProduct = fVarMultiply9.add(fVarSquare2).squarePlusProduct(fVarMultiply12, fVar7.add(fVar8));
                if (!zIsOne2) {
                    fVarMultiply12 = fVarMultiply12.multiply(fVar8);
                }
                fVarFromBigInteger = fVarMultiply12;
                fVarAdd = fVarSquarePlusProduct;
                fVarAdd2 = fVarMultiply10;
            }
            return new d(curve, fVarAdd2, fVarAdd, new f[]{fVarFromBigInteger});
        }

        @Override // org.bouncycastle.math.ec.i
        public i detach() {
            return new d(null, getAffineXCoord(), getAffineYCoord());
        }

        @Override // org.bouncycastle.math.ec.i
        public boolean getCompressionYTilde() {
            f rawXCoord = getRawXCoord();
            if (rawXCoord.isZero()) {
                return false;
            }
            f rawYCoord = getRawYCoord();
            int curveCoordinateSystem = getCurveCoordinateSystem();
            return (curveCoordinateSystem == 5 || curveCoordinateSystem == 6) ? rawYCoord.testBitZero() != rawXCoord.testBitZero() : rawYCoord.divide(rawXCoord).testBitZero();
        }

        @Override // org.bouncycastle.math.ec.i
        public f getYCoord() {
            int curveCoordinateSystem = getCurveCoordinateSystem();
            if (curveCoordinateSystem != 5 && curveCoordinateSystem != 6) {
                return this.f35781y;
            }
            f fVar = this.f35780x;
            f fVar2 = this.f35781y;
            if (isInfinity() || fVar.isZero()) {
                return fVar2;
            }
            f fVarMultiply = fVar2.add(fVar).multiply(fVar);
            if (6 == curveCoordinateSystem) {
                f fVar3 = this.zs[0];
                if (!fVar3.isOne()) {
                    return fVarMultiply.divide(fVar3);
                }
            }
            return fVarMultiply;
        }

        @Override // org.bouncycastle.math.ec.i
        public i negate() {
            if (!isInfinity()) {
                f fVar = this.f35780x;
                if (!fVar.isZero()) {
                    int curveCoordinateSystem = getCurveCoordinateSystem();
                    if (curveCoordinateSystem == 0) {
                        return new d(this.curve, fVar, this.f35781y.add(fVar));
                    }
                    if (curveCoordinateSystem == 1) {
                        return new d(this.curve, fVar, this.f35781y.add(fVar), new f[]{this.zs[0]});
                    }
                    if (curveCoordinateSystem == 5) {
                        return new d(this.curve, fVar, this.f35781y.addOne());
                    }
                    if (curveCoordinateSystem != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    f fVar2 = this.f35781y;
                    f fVar3 = this.zs[0];
                    return new d(this.curve, fVar, fVar2.add(fVar3), new f[]{fVar3});
                }
            }
            return this;
        }

        @Override // org.bouncycastle.math.ec.i
        public i twice() {
            f fVarAdd;
            if (isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            f fVarMultiply = this.f35780x;
            if (fVarMultiply.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem == 0) {
                f fVarAdd2 = this.f35781y.divide(fVarMultiply).add(fVarMultiply);
                f fVarAdd3 = fVarAdd2.square().add(fVarAdd2).add(curve.getA());
                return new d(curve, fVarAdd3, fVarMultiply.squarePlusProduct(fVarAdd3, fVarAdd2.addOne()));
            }
            if (coordinateSystem == 1) {
                f fVarMultiply2 = this.f35781y;
                f fVar = this.zs[0];
                boolean zIsOne = fVar.isOne();
                f fVarMultiply3 = zIsOne ? fVarMultiply : fVarMultiply.multiply(fVar);
                if (!zIsOne) {
                    fVarMultiply2 = fVarMultiply2.multiply(fVar);
                }
                f fVarSquare = fVarMultiply.square();
                f fVarAdd4 = fVarSquare.add(fVarMultiply2);
                f fVarSquare2 = fVarMultiply3.square();
                f fVarAdd5 = fVarAdd4.add(fVarMultiply3);
                f fVarMultiplyPlusProduct = fVarAdd5.multiplyPlusProduct(fVarAdd4, fVarSquare2, curve.getA());
                return new d(curve, fVarMultiply3.multiply(fVarMultiplyPlusProduct), fVarSquare.square().multiplyPlusProduct(fVarMultiply3, fVarMultiplyPlusProduct, fVarAdd5), new f[]{fVarMultiply3.multiply(fVarSquare2)});
            }
            if (coordinateSystem != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            f fVar2 = this.f35781y;
            f fVar3 = this.zs[0];
            boolean zIsOne2 = fVar3.isOne();
            f fVarMultiply4 = zIsOne2 ? fVar2 : fVar2.multiply(fVar3);
            f fVarSquare3 = zIsOne2 ? fVar3 : fVar3.square();
            f a10 = curve.getA();
            f fVarMultiply5 = zIsOne2 ? a10 : a10.multiply(fVarSquare3);
            f fVarAdd6 = fVar2.square().add(fVarMultiply4).add(fVarMultiply5);
            if (fVarAdd6.isZero()) {
                return new d(curve, fVarAdd6, curve.getB().sqrt());
            }
            f fVarSquare4 = fVarAdd6.square();
            f fVarMultiply6 = zIsOne2 ? fVarAdd6 : fVarAdd6.multiply(fVarSquare3);
            f b10 = curve.getB();
            if (b10.bitLength() < (curve.getFieldSize() >> 1)) {
                f fVarSquare5 = fVar2.add(fVarMultiply).square();
                fVarAdd = fVarSquare5.add(fVarAdd6).add(fVarSquare3).multiply(fVarSquare5).add(b10.isOne() ? fVarMultiply5.add(fVarSquare3).square() : fVarMultiply5.squarePlusProduct(b10, fVarSquare3.square())).add(fVarSquare4);
                if (!a10.isZero()) {
                    if (!a10.isOne()) {
                        fVarAdd = fVarAdd.add(a10.addOne().multiply(fVarMultiply6));
                    }
                }
                return new d(curve, fVarSquare4, fVarAdd, new f[]{fVarMultiply6});
            }
            if (!zIsOne2) {
                fVarMultiply = fVarMultiply.multiply(fVar3);
            }
            fVarAdd = fVarMultiply.squarePlusProduct(fVarAdd6, fVarMultiply4).add(fVarSquare4);
            fVarAdd = fVarAdd.add(fVarMultiply6);
            return new d(curve, fVarSquare4, fVarAdd, new f[]{fVarMultiply6});
        }

        @Override // org.bouncycastle.math.ec.i
        public i twicePlus(i iVar) {
            if (isInfinity()) {
                return iVar;
            }
            if (iVar.isInfinity()) {
                return twice();
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            f fVar = this.f35780x;
            if (fVar.isZero()) {
                return iVar;
            }
            if (curve.getCoordinateSystem() != 6) {
                return twice().add(iVar);
            }
            f fVar2 = iVar.f35780x;
            f fVar3 = iVar.zs[0];
            if (fVar2.isZero() || !fVar3.isOne()) {
                return twice().add(iVar);
            }
            f fVar4 = this.f35781y;
            f fVar5 = this.zs[0];
            f fVar6 = iVar.f35781y;
            f fVarSquare = fVar.square();
            f fVarSquare2 = fVar4.square();
            f fVarSquare3 = fVar5.square();
            f fVarAdd = curve.getA().multiply(fVarSquare3).add(fVarSquare2).add(fVar4.multiply(fVar5));
            f fVarAddOne = fVar6.addOne();
            f fVarMultiplyPlusProduct = curve.getA().add(fVarAddOne).multiply(fVarSquare3).add(fVarSquare2).multiplyPlusProduct(fVarAdd, fVarSquare, fVarSquare3);
            f fVarMultiply = fVar2.multiply(fVarSquare3);
            f fVarSquare4 = fVarMultiply.add(fVarAdd).square();
            if (fVarSquare4.isZero()) {
                return fVarMultiplyPlusProduct.isZero() ? iVar.twice() : curve.getInfinity();
            }
            if (fVarMultiplyPlusProduct.isZero()) {
                return new d(curve, fVarMultiplyPlusProduct, curve.getB().sqrt());
            }
            f fVarMultiply2 = fVarMultiplyPlusProduct.square().multiply(fVarMultiply);
            f fVarMultiply3 = fVarMultiplyPlusProduct.multiply(fVarSquare4).multiply(fVarSquare3);
            return new d(curve, fVarMultiply2, fVarMultiplyPlusProduct.add(fVarSquare4).square().multiplyPlusProduct(fVarAdd, fVarAddOne, fVarMultiply3), new f[]{fVarMultiply3});
        }

        public d(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }
    }

    public static class e extends c {
        public e(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
        @Override // org.bouncycastle.math.ec.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.bouncycastle.math.ec.i add(org.bouncycastle.math.ec.i r19) {
            /*
                Method dump skipped, instruction units count: 539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.i.e.add(org.bouncycastle.math.ec.i):org.bouncycastle.math.ec.i");
        }

        public f calculateJacobianModifiedW(f fVar, f fVar2) {
            f a10 = getCurve().getA();
            if (a10.isZero() || fVar.isOne()) {
                return a10;
            }
            if (fVar2 == null) {
                fVar2 = fVar.square();
            }
            f fVarSquare = fVar2.square();
            f fVarNegate = a10.negate();
            return fVarNegate.bitLength() < a10.bitLength() ? fVarSquare.multiply(fVarNegate).negate() : fVarSquare.multiply(a10);
        }

        @Override // org.bouncycastle.math.ec.i
        public i detach() {
            return new e(null, getAffineXCoord(), getAffineYCoord());
        }

        public f doubleProductFromSquares(f fVar, f fVar2, f fVar3, f fVar4) {
            return fVar.add(fVar2).square().subtract(fVar3).subtract(fVar4);
        }

        public f eight(f fVar) {
            return four(two(fVar));
        }

        public f four(f fVar) {
            return two(two(fVar));
        }

        public f getJacobianModifiedW() {
            f[] fVarArr = this.zs;
            f fVar = fVarArr[1];
            if (fVar != null) {
                return fVar;
            }
            f fVarCalculateJacobianModifiedW = calculateJacobianModifiedW(fVarArr[0], null);
            fVarArr[1] = fVarCalculateJacobianModifiedW;
            return fVarCalculateJacobianModifiedW;
        }

        @Override // org.bouncycastle.math.ec.i
        public f getZCoord(int i10) {
            return (i10 == 1 && 4 == getCurveCoordinateSystem()) ? getJacobianModifiedW() : super.getZCoord(i10);
        }

        @Override // org.bouncycastle.math.ec.i
        public i negate() {
            if (isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            return curve.getCoordinateSystem() != 0 ? new e(curve, this.f35780x, this.f35781y.negate(), this.zs) : new e(curve, this.f35780x, this.f35781y.negate());
        }

        public f three(f fVar) {
            return two(fVar).add(fVar);
        }

        @Override // org.bouncycastle.math.ec.i
        public i threeTimes() {
            if (!isInfinity()) {
                f fVar = this.f35781y;
                if (!fVar.isZero()) {
                    org.bouncycastle.math.ec.e curve = getCurve();
                    int coordinateSystem = curve.getCoordinateSystem();
                    if (coordinateSystem != 0) {
                        return coordinateSystem != 4 ? twice().add(this) : twiceJacobianModified(false).add(this);
                    }
                    f fVar2 = this.f35780x;
                    f fVarTwo = two(fVar);
                    f fVarSquare = fVarTwo.square();
                    f fVarAdd = three(fVar2.square()).add(getCurve().getA());
                    f fVarSubtract = three(fVar2).multiply(fVarSquare).subtract(fVarAdd.square());
                    if (fVarSubtract.isZero()) {
                        return getCurve().getInfinity();
                    }
                    f fVarInvert = fVarSubtract.multiply(fVarTwo).invert();
                    f fVarMultiply = fVarSubtract.multiply(fVarInvert).multiply(fVarAdd);
                    f fVarSubtract2 = fVarSquare.square().multiply(fVarInvert).subtract(fVarMultiply);
                    f fVarAdd2 = fVarSubtract2.subtract(fVarMultiply).multiply(fVarMultiply.add(fVarSubtract2)).add(fVar2);
                    return new e(curve, fVarAdd2, fVar2.subtract(fVarAdd2).multiply(fVarSubtract2).subtract(fVar));
                }
            }
            return this;
        }

        @Override // org.bouncycastle.math.ec.i
        public i timesPow2(int i10) {
            f fVarSquare;
            if (i10 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            }
            if (i10 == 0 || isInfinity()) {
                return this;
            }
            if (i10 == 1) {
                return twice();
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            f fVarSubtract = this.f35781y;
            if (fVarSubtract.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            f a10 = curve.getA();
            f fVarMultiply = this.f35780x;
            f[] fVarArr = this.zs;
            boolean z10 = false;
            f fVarFromBigInteger = fVarArr.length < 1 ? curve.fromBigInteger(org.bouncycastle.math.ec.d.ONE) : fVarArr[0];
            if (!fVarFromBigInteger.isOne() && coordinateSystem != 0) {
                if (coordinateSystem == 1) {
                    fVarSquare = fVarFromBigInteger.square();
                    fVarMultiply = fVarMultiply.multiply(fVarFromBigInteger);
                    fVarSubtract = fVarSubtract.multiply(fVarSquare);
                } else if (coordinateSystem == 2) {
                    fVarSquare = null;
                } else {
                    if (coordinateSystem != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    a10 = getJacobianModifiedW();
                }
                a10 = calculateJacobianModifiedW(fVarFromBigInteger, fVarSquare);
            }
            int i11 = 0;
            while (i11 < i10) {
                if (fVarSubtract.isZero()) {
                    return curve.getInfinity();
                }
                f fVarThree = three(fVarMultiply.square());
                f fVarTwo = two(fVarSubtract);
                f fVarMultiply2 = fVarTwo.multiply(fVarSubtract);
                f fVarTwo2 = two(fVarMultiply.multiply(fVarMultiply2));
                f fVarTwo3 = two(fVarMultiply2.square());
                if (!a10.isZero()) {
                    fVarThree = fVarThree.add(a10);
                    a10 = two(fVarTwo3.multiply(a10));
                }
                boolean z11 = z10;
                f fVarSubtract2 = fVarThree.square().subtract(two(fVarTwo2));
                fVarSubtract = fVarThree.multiply(fVarTwo2.subtract(fVarSubtract2)).subtract(fVarTwo3);
                fVarFromBigInteger = fVarFromBigInteger.isOne() ? fVarTwo : fVarTwo.multiply(fVarFromBigInteger);
                i11++;
                fVarMultiply = fVarSubtract2;
                z10 = z11;
            }
            boolean z12 = z10;
            if (coordinateSystem == 0) {
                f fVarInvert = fVarFromBigInteger.invert();
                f fVarSquare2 = fVarInvert.square();
                return new e(curve, fVarMultiply.multiply(fVarSquare2), fVarSubtract.multiply(fVarSquare2.multiply(fVarInvert)));
            }
            if (coordinateSystem == 1) {
                f fVarMultiply3 = fVarMultiply.multiply(fVarFromBigInteger);
                f[] fVarArr2 = new f[1];
                fVarArr2[z12 ? 1 : 0] = fVarFromBigInteger.multiply(fVarFromBigInteger.square());
                return new e(curve, fVarMultiply3, fVarSubtract, fVarArr2);
            }
            if (coordinateSystem == 2) {
                f[] fVarArr3 = new f[1];
                fVarArr3[z12 ? 1 : 0] = fVarFromBigInteger;
                return new e(curve, fVarMultiply, fVarSubtract, fVarArr3);
            }
            if (coordinateSystem != 4) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            f[] fVarArr4 = new f[2];
            fVarArr4[z12 ? 1 : 0] = fVarFromBigInteger;
            fVarArr4[1] = a10;
            return new e(curve, fVarMultiply, fVarSubtract, fVarArr4);
        }

        @Override // org.bouncycastle.math.ec.i
        public i twice() {
            f fVarSubtract;
            f fVarMultiply;
            if (isInfinity()) {
                return this;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            f fVar = this.f35781y;
            if (fVar.isZero()) {
                return curve.getInfinity();
            }
            int coordinateSystem = curve.getCoordinateSystem();
            f fVar2 = this.f35780x;
            if (coordinateSystem == 0) {
                f fVarDivide = three(fVar2.square()).add(getCurve().getA()).divide(two(fVar));
                f fVarSubtract2 = fVarDivide.square().subtract(two(fVar2));
                return new e(curve, fVarSubtract2, fVarDivide.multiply(fVar2.subtract(fVarSubtract2)).subtract(fVar));
            }
            if (coordinateSystem == 1) {
                f fVar3 = this.zs[0];
                boolean zIsOne = fVar3.isOne();
                f a10 = curve.getA();
                if (!a10.isZero() && !zIsOne) {
                    a10 = a10.multiply(fVar3.square());
                }
                f fVarAdd = a10.add(three(fVar2.square()));
                f fVarMultiply2 = zIsOne ? fVar : fVar.multiply(fVar3);
                f fVarSquare = zIsOne ? fVar.square() : fVarMultiply2.multiply(fVar);
                f fVarFour = four(fVar2.multiply(fVarSquare));
                f fVarSubtract3 = fVarAdd.square().subtract(two(fVarFour));
                f fVarTwo = two(fVarMultiply2);
                f fVarMultiply3 = fVarSubtract3.multiply(fVarTwo);
                f fVarTwo2 = two(fVarSquare);
                return new e(curve, fVarMultiply3, fVarFour.subtract(fVarSubtract3).multiply(fVarAdd).subtract(two(fVarTwo2.square())), new f[]{two(zIsOne ? two(fVarTwo2) : fVarTwo.square()).multiply(fVarMultiply2)});
            }
            if (coordinateSystem != 2) {
                if (coordinateSystem == 4) {
                    return twiceJacobianModified(true);
                }
                throw new IllegalStateException("unsupported coordinate system");
            }
            f fVar4 = this.zs[0];
            boolean zIsOne2 = fVar4.isOne();
            f fVarSquare2 = fVar.square();
            f fVarSquare3 = fVarSquare2.square();
            f a11 = curve.getA();
            f fVarNegate = a11.negate();
            if (fVarNegate.toBigInteger().equals(BigInteger.valueOf(3L))) {
                f fVarSquare4 = zIsOne2 ? fVar4 : fVar4.square();
                fVarSubtract = three(fVar2.add(fVarSquare4).multiply(fVar2.subtract(fVarSquare4)));
                fVarMultiply = fVarSquare2.multiply(fVar2);
            } else {
                f fVarThree = three(fVar2.square());
                if (zIsOne2) {
                    fVarSubtract = fVarThree.add(a11);
                    fVarMultiply = fVar2.multiply(fVarSquare2);
                } else {
                    if (a11.isZero()) {
                        fVarSubtract = fVarThree;
                    } else {
                        f fVarSquare5 = fVar4.square().square();
                        if (fVarNegate.bitLength() < a11.bitLength()) {
                            fVarSubtract = fVarThree.subtract(fVarSquare5.multiply(fVarNegate));
                        } else {
                            a11 = fVarSquare5.multiply(a11);
                            fVarSubtract = fVarThree.add(a11);
                        }
                    }
                    fVarMultiply = fVar2.multiply(fVarSquare2);
                }
            }
            f fVarFour2 = four(fVarMultiply);
            f fVarSubtract4 = fVarSubtract.square().subtract(two(fVarFour2));
            f fVarSubtract5 = fVarFour2.subtract(fVarSubtract4).multiply(fVarSubtract).subtract(eight(fVarSquare3));
            f fVarTwo3 = two(fVar);
            if (!zIsOne2) {
                fVarTwo3 = fVarTwo3.multiply(fVar4);
            }
            return new e(curve, fVarSubtract4, fVarSubtract5, new f[]{fVarTwo3});
        }

        public e twiceJacobianModified(boolean z10) {
            f fVar = this.f35780x;
            f fVar2 = this.f35781y;
            f fVar3 = this.zs[0];
            f jacobianModifiedW = getJacobianModifiedW();
            f fVarAdd = three(fVar.square()).add(jacobianModifiedW);
            f fVarTwo = two(fVar2);
            f fVarMultiply = fVarTwo.multiply(fVar2);
            f fVarTwo2 = two(fVar.multiply(fVarMultiply));
            f fVarSubtract = fVarAdd.square().subtract(two(fVarTwo2));
            f fVarTwo3 = two(fVarMultiply.square());
            f fVarSubtract2 = fVarAdd.multiply(fVarTwo2.subtract(fVarSubtract)).subtract(fVarTwo3);
            f fVarTwo4 = z10 ? two(fVarTwo3.multiply(jacobianModifiedW)) : null;
            if (!fVar3.isOne()) {
                fVarTwo = fVarTwo.multiply(fVar3);
            }
            return new e(getCurve(), fVarSubtract, fVarSubtract2, new f[]{fVarTwo, fVarTwo4});
        }

        @Override // org.bouncycastle.math.ec.i
        public i twicePlus(i iVar) {
            if (this == iVar) {
                return threeTimes();
            }
            if (isInfinity()) {
                return iVar;
            }
            if (iVar.isInfinity()) {
                return twice();
            }
            f fVar = this.f35781y;
            if (fVar.isZero()) {
                return iVar;
            }
            org.bouncycastle.math.ec.e curve = getCurve();
            int coordinateSystem = curve.getCoordinateSystem();
            if (coordinateSystem != 0) {
                return coordinateSystem != 4 ? twice().add(iVar) : twiceJacobianModified(false).add(iVar);
            }
            f fVar2 = this.f35780x;
            f fVar3 = iVar.f35780x;
            f fVar4 = iVar.f35781y;
            f fVarSubtract = fVar3.subtract(fVar2);
            f fVarSubtract2 = fVar4.subtract(fVar);
            if (fVarSubtract.isZero()) {
                return fVarSubtract2.isZero() ? threeTimes() : this;
            }
            f fVarSquare = fVarSubtract.square();
            f fVarSubtract3 = fVarSquare.multiply(two(fVar2).add(fVar3)).subtract(fVarSubtract2.square());
            if (fVarSubtract3.isZero()) {
                return curve.getInfinity();
            }
            f fVarInvert = fVarSubtract3.multiply(fVarSubtract).invert();
            f fVarMultiply = fVarSubtract3.multiply(fVarInvert).multiply(fVarSubtract2);
            f fVarSubtract4 = two(fVar).multiply(fVarSquare).multiply(fVarSubtract).multiply(fVarInvert).subtract(fVarMultiply);
            f fVarAdd = fVarSubtract4.subtract(fVarMultiply).multiply(fVarMultiply.add(fVarSubtract4)).add(fVar3);
            return new e(curve, fVarAdd, fVar2.subtract(fVarAdd).multiply(fVarSubtract4).subtract(fVar));
        }

        public f two(f fVar) {
            return fVar.add(fVar);
        }

        public e(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }
    }

    public i(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2) {
        this(eVar, fVar, fVar2, getInitialZCoords(eVar));
    }

    public static f[] getInitialZCoords(org.bouncycastle.math.ec.e eVar) {
        int coordinateSystem = eVar == null ? 0 : eVar.getCoordinateSystem();
        if (coordinateSystem == 0 || coordinateSystem == 5) {
            return EMPTY_ZS;
        }
        f fVarFromBigInteger = eVar.fromBigInteger(org.bouncycastle.math.ec.d.ONE);
        if (coordinateSystem != 1 && coordinateSystem != 2) {
            if (coordinateSystem == 3) {
                return new f[]{fVarFromBigInteger, fVarFromBigInteger, fVarFromBigInteger};
            }
            if (coordinateSystem == 4) {
                return new f[]{fVarFromBigInteger, eVar.getA()};
            }
            if (coordinateSystem != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new f[]{fVarFromBigInteger};
    }

    public boolean a(boolean z10, boolean z11) {
        if (isInfinity()) {
            return true;
        }
        return !((u) getCurve().precompute(this, "bc_validity", new a(z10, z11))).b();
    }

    public abstract i add(i iVar);

    public boolean b() {
        return a(false, false);
    }

    public i c(f fVar) {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        if (curveCoordinateSystem != 1) {
            if (curveCoordinateSystem == 2 || curveCoordinateSystem == 3 || curveCoordinateSystem == 4) {
                f fVarSquare = fVar.square();
                return createScaledPoint(fVarSquare, fVarSquare.multiply(fVar));
            }
            if (curveCoordinateSystem != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return createScaledPoint(fVar, fVar);
    }

    public void checkNormalized() {
        if (!isNormalized()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public i createScaledPoint(f fVar, f fVar2) {
        return getCurve().createRawPoint(getRawXCoord().multiply(fVar), getRawYCoord().multiply(fVar2));
    }

    public abstract i detach();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return equals((i) obj);
        }
        return false;
    }

    public f getAffineXCoord() {
        checkNormalized();
        return getXCoord();
    }

    public f getAffineYCoord() {
        checkNormalized();
        return getYCoord();
    }

    public abstract boolean getCompressionYTilde();

    public org.bouncycastle.math.ec.e getCurve() {
        return this.curve;
    }

    public int getCurveCoordinateSystem() {
        org.bouncycastle.math.ec.e eVar = this.curve;
        if (eVar == null) {
            return 0;
        }
        return eVar.getCoordinateSystem();
    }

    public final i getDetachedPoint() {
        return normalize().detach();
    }

    public byte[] getEncoded(boolean z10) {
        if (isInfinity()) {
            return new byte[1];
        }
        i iVarNormalize = normalize();
        byte[] encoded = iVarNormalize.getXCoord().getEncoded();
        if (z10) {
            byte[] bArr = new byte[encoded.length + 1];
            bArr[0] = (byte) (iVarNormalize.getCompressionYTilde() ? 3 : 2);
            System.arraycopy(encoded, 0, bArr, 1, encoded.length);
            return bArr;
        }
        byte[] encoded2 = iVarNormalize.getYCoord().getEncoded();
        byte[] bArr2 = new byte[encoded.length + encoded2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(encoded, 0, bArr2, 1, encoded.length);
        System.arraycopy(encoded2, 0, bArr2, encoded.length + 1, encoded2.length);
        return bArr2;
    }

    public final f getRawXCoord() {
        return this.f35780x;
    }

    public final f getRawYCoord() {
        return this.f35781y;
    }

    public final f[] getRawZCoords() {
        return this.zs;
    }

    public f getXCoord() {
        return this.f35780x;
    }

    public f getYCoord() {
        return this.f35781y;
    }

    public f getZCoord(int i10) {
        if (i10 < 0) {
            return null;
        }
        f[] fVarArr = this.zs;
        if (i10 >= fVarArr.length) {
            return null;
        }
        return fVarArr[i10];
    }

    public f[] getZCoords() {
        f[] fVarArr = this.zs;
        int length = fVarArr.length;
        if (length == 0) {
            return EMPTY_ZS;
        }
        f[] fVarArr2 = new f[length];
        System.arraycopy(fVarArr, 0, fVarArr2, 0, length);
        return fVarArr2;
    }

    public int hashCode() {
        org.bouncycastle.math.ec.e curve = getCurve();
        int i10 = curve == null ? 0 : ~curve.hashCode();
        if (isInfinity()) {
            return i10;
        }
        i iVarNormalize = normalize();
        return (i10 ^ (iVarNormalize.getXCoord().hashCode() * 17)) ^ (iVarNormalize.getYCoord().hashCode() * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD);
    }

    public boolean isInfinity() {
        if (this.f35780x == null || this.f35781y == null) {
            return true;
        }
        f[] fVarArr = this.zs;
        return fVarArr.length > 0 && fVarArr[0].isZero();
    }

    public boolean isNormalized() {
        int curveCoordinateSystem = getCurveCoordinateSystem();
        return curveCoordinateSystem == 0 || curveCoordinateSystem == 5 || isInfinity() || this.zs[0].isOne();
    }

    public boolean isValid() {
        return a(false, true);
    }

    public i multiply(BigInteger bigInteger) {
        return getCurve().getMultiplier().multiply(this, bigInteger);
    }

    public abstract i negate();

    public i normalize() {
        int curveCoordinateSystem;
        if (!isInfinity() && (curveCoordinateSystem = getCurveCoordinateSystem()) != 0 && curveCoordinateSystem != 5) {
            f zCoord = getZCoord(0);
            if (!zCoord.isOne()) {
                if (this.curve == null) {
                    throw new IllegalStateException("Detached points must be in affine coordinates");
                }
                f fVarRandomFieldElementMult = this.curve.randomFieldElementMult(org.bouncycastle.crypto.i.getSecureRandom());
                return c(zCoord.multiply(fVarRandomFieldElementMult).invert().multiply(fVarRandomFieldElementMult));
            }
        }
        return this;
    }

    public abstract boolean satisfiesCurveEquation();

    public boolean satisfiesOrder() {
        BigInteger order;
        return org.bouncycastle.math.ec.d.ONE.equals(this.curve.getCofactor()) || (order = this.curve.getOrder()) == null || org.bouncycastle.math.ec.c.referenceMultiply(this, order).isInfinity();
    }

    public i scaleX(f fVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().multiply(fVar), getRawYCoord(), getRawZCoords());
    }

    public i scaleXNegateY(f fVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().multiply(fVar), getRawYCoord().negate(), getRawZCoords());
    }

    public i scaleY(f fVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord(), getRawYCoord().multiply(fVar), getRawZCoords());
    }

    public i scaleYNegateX(f fVar) {
        return isInfinity() ? this : getCurve().createRawPoint(getRawXCoord().negate(), getRawYCoord().multiply(fVar), getRawZCoords());
    }

    public abstract i subtract(i iVar);

    public i threeTimes() {
        return twicePlus(this);
    }

    public i timesPow2(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        i iVarTwice = this;
        while (true) {
            i10--;
            if (i10 < 0) {
                return iVarTwice;
            }
            iVarTwice = iVarTwice.twice();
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

    public abstract i twice();

    public i twicePlus(i iVar) {
        return twice().add(iVar);
    }

    public i(org.bouncycastle.math.ec.e eVar, f fVar, f fVar2, f[] fVarArr) {
        this.preCompTable = null;
        this.curve = eVar;
        this.f35780x = fVar;
        this.f35781y = fVar2;
        this.zs = fVarArr;
    }

    public boolean equals(i iVar) {
        i iVarNormalize;
        if (iVar == null) {
            return false;
        }
        org.bouncycastle.math.ec.e curve = getCurve();
        org.bouncycastle.math.ec.e curve2 = iVar.getCurve();
        boolean z10 = curve == null;
        boolean z11 = curve2 == null;
        boolean zIsInfinity = isInfinity();
        boolean zIsInfinity2 = iVar.isInfinity();
        if (zIsInfinity || zIsInfinity2) {
            return zIsInfinity && zIsInfinity2 && (z10 || z11 || curve.equals(curve2));
        }
        if (z10 && z11) {
            iVarNormalize = this;
        } else if (z10) {
            iVar = iVar.normalize();
            iVarNormalize = this;
        } else if (z11) {
            iVarNormalize = normalize();
        } else {
            if (!curve.equals(curve2)) {
                return false;
            }
            i[] iVarArr = {this, curve.importPoint(iVar)};
            curve.normalizeAll(iVarArr);
            iVarNormalize = iVarArr[0];
            iVar = iVarArr[1];
        }
        return iVarNormalize.getXCoord().equals(iVar.getXCoord()) && iVarNormalize.getYCoord().equals(iVar.getYCoord());
    }
}
