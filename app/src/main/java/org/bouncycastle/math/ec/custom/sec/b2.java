package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class b2 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35575x;

    public b2() {
        this.f35575x = hh.h.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.h.create64();
        a2.add(this.f35575x, ((b2) fVar).f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.h.create64();
        a2.addOne(this.f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            return hh.h.eq64(this.f35575x, ((b2) obj).f35575x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT239Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 239;
    }

    public int getK1() {
        return 158;
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
        return 0;
    }

    public int getM() {
        return 239;
    }

    public int getRepresentation() {
        return 2;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.h.create64();
        a2.halfTrace(this.f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35575x, 0, 4) ^ 23900158;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.h.create64();
        a2.invert(this.f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.h.isOne64(this.f35575x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.h.isZero64(this.f35575x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.h.create64();
        a2.multiply(this.f35575x, ((b2) fVar).f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35575x;
        long[] jArr2 = ((b2) fVar).f35575x;
        long[] jArr3 = ((b2) fVar2).f35575x;
        long[] jArr4 = ((b2) fVar3).f35575x;
        long[] jArrCreateExt64 = hh.h.createExt64();
        a2.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        a2.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = hh.h.create64();
        a2.reduce(jArrCreateExt64, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.h.create64();
        a2.sqrt(this.f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.h.create64();
        a2.square(this.f35575x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35575x;
        long[] jArr2 = ((b2) fVar).f35575x;
        long[] jArr3 = ((b2) fVar2).f35575x;
        long[] jArrCreateExt64 = hh.h.createExt64();
        a2.squareAddToExt(jArr, jArrCreateExt64);
        a2.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = hh.h.create64();
        a2.reduce(jArrCreateExt64, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.h.create64();
        a2.squareN(this.f35575x, i10, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35575x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.h.toBigInteger64(this.f35575x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return a2.trace(this.f35575x);
    }

    public b2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f35575x = a2.fromBigInteger(bigInteger);
    }

    public b2(long[] jArr) {
        this.f35575x = jArr;
    }
}
