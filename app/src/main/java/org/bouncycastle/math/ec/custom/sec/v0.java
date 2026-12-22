package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class v0 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35718x;

    public v0() {
        this.f35718x = hh.d.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.d.create64();
        u0.add(this.f35718x, ((v0) fVar).f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.d.create64();
        u0.addOne(this.f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            return hh.d.eq64(this.f35718x, ((v0) obj).f35718x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT113Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 113;
    }

    public int getK1() {
        return 9;
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
        return 0;
    }

    public int getM() {
        return 113;
    }

    public int getRepresentation() {
        return 2;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.d.create64();
        u0.halfTrace(this.f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35718x, 0, 2) ^ 113009;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.d.create64();
        u0.invert(this.f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.d.isOne64(this.f35718x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.d.isZero64(this.f35718x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.d.create64();
        u0.multiply(this.f35718x, ((v0) fVar).f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35718x;
        long[] jArr2 = ((v0) fVar).f35718x;
        long[] jArr3 = ((v0) fVar2).f35718x;
        long[] jArr4 = ((v0) fVar3).f35718x;
        long[] jArrCreateExt64 = hh.d.createExt64();
        u0.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        u0.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = hh.d.create64();
        u0.reduce(jArrCreateExt64, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.d.create64();
        u0.sqrt(this.f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.d.create64();
        u0.square(this.f35718x, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35718x;
        long[] jArr2 = ((v0) fVar).f35718x;
        long[] jArr3 = ((v0) fVar2).f35718x;
        long[] jArrCreateExt64 = hh.d.createExt64();
        u0.squareAddToExt(jArr, jArrCreateExt64);
        u0.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = hh.d.create64();
        u0.reduce(jArrCreateExt64, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.d.create64();
        u0.squareN(this.f35718x, i10, jArrCreate64);
        return new v0(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35718x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.d.toBigInteger64(this.f35718x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return u0.trace(this.f35718x);
    }

    public v0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f35718x = u0.fromBigInteger(bigInteger);
    }

    public v0(long[] jArr) {
        this.f35718x = jArr;
    }
}
