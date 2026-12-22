package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class b1 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35574x;

    public b1() {
        this.f35574x = hh.f.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.f.create64();
        a1.add(this.f35574x, ((b1) fVar).f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.f.create64();
        a1.addOne(this.f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1) {
            return hh.f.eq64(this.f35574x, ((b1) obj).f35574x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT131Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 131;
    }

    public int getK1() {
        return 2;
    }

    public int getK2() {
        return 3;
    }

    public int getK3() {
        return 8;
    }

    public int getM() {
        return 131;
    }

    public int getRepresentation() {
        return 3;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.f.create64();
        a1.halfTrace(this.f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35574x, 0, 3) ^ 131832;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.f.create64();
        a1.invert(this.f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.f.isOne64(this.f35574x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.f.isZero64(this.f35574x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.f.create64();
        a1.multiply(this.f35574x, ((b1) fVar).f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35574x;
        long[] jArr2 = ((b1) fVar).f35574x;
        long[] jArr3 = ((b1) fVar2).f35574x;
        long[] jArr4 = ((b1) fVar3).f35574x;
        long[] jArrCreate64 = hh.n.create64(5);
        a1.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        a1.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = hh.f.create64();
        a1.reduce(jArrCreate64, jArrCreate642);
        return new b1(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.f.create64();
        a1.sqrt(this.f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.f.create64();
        a1.square(this.f35574x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35574x;
        long[] jArr2 = ((b1) fVar).f35574x;
        long[] jArr3 = ((b1) fVar2).f35574x;
        long[] jArrCreate64 = hh.n.create64(5);
        a1.squareAddToExt(jArr, jArrCreate64);
        a1.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = hh.f.create64();
        a1.reduce(jArrCreate64, jArrCreate642);
        return new b1(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.f.create64();
        a1.squareN(this.f35574x, i10, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35574x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.f.toBigInteger64(this.f35574x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return a1.trace(this.f35574x);
    }

    public b1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f35574x = a1.fromBigInteger(bigInteger);
    }

    public b1(long[] jArr) {
        this.f35574x = jArr;
    }
}
