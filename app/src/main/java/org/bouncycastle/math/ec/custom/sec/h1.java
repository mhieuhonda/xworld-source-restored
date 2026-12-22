package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class h1 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35619x;

    public h1() {
        this.f35619x = hh.f.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.f.create64();
        g1.add(this.f35619x, ((h1) fVar).f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.f.create64();
        g1.addOne(this.f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h1) {
            return hh.f.eq64(this.f35619x, ((h1) obj).f35619x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT163Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 163;
    }

    public int getK1() {
        return 3;
    }

    public int getK2() {
        return 6;
    }

    public int getK3() {
        return 7;
    }

    public int getM() {
        return 163;
    }

    public int getRepresentation() {
        return 3;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.f.create64();
        g1.halfTrace(this.f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35619x, 0, 3) ^ 163763;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.f.create64();
        g1.invert(this.f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.f.isOne64(this.f35619x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.f.isZero64(this.f35619x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.f.create64();
        g1.multiply(this.f35619x, ((h1) fVar).f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35619x;
        long[] jArr2 = ((h1) fVar).f35619x;
        long[] jArr3 = ((h1) fVar2).f35619x;
        long[] jArr4 = ((h1) fVar3).f35619x;
        long[] jArrCreateExt64 = hh.f.createExt64();
        g1.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        g1.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = hh.f.create64();
        g1.reduce(jArrCreateExt64, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.f.create64();
        g1.sqrt(this.f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.f.create64();
        g1.square(this.f35619x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35619x;
        long[] jArr2 = ((h1) fVar).f35619x;
        long[] jArr3 = ((h1) fVar2).f35619x;
        long[] jArrCreateExt64 = hh.f.createExt64();
        g1.squareAddToExt(jArr, jArrCreateExt64);
        g1.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = hh.f.create64();
        g1.reduce(jArrCreateExt64, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.f.create64();
        g1.squareN(this.f35619x, i10, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35619x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.f.toBigInteger64(this.f35619x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return g1.trace(this.f35619x);
    }

    public h1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f35619x = g1.fromBigInteger(bigInteger);
    }

    public h1(long[] jArr) {
        this.f35619x = jArr;
    }
}
