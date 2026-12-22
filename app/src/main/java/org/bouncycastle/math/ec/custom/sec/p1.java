package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class p1 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35680x;

    public p1() {
        this.f35680x = hh.h.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.h.create64();
        o1.add(this.f35680x, ((p1) fVar).f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.h.create64();
        o1.addOne(this.f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            return hh.h.eq64(this.f35680x, ((p1) obj).f35680x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT193Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 193;
    }

    public int getK1() {
        return 15;
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
        return 0;
    }

    public int getM() {
        return 193;
    }

    public int getRepresentation() {
        return 2;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.h.create64();
        o1.halfTrace(this.f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35680x, 0, 4) ^ 1930015;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.h.create64();
        o1.invert(this.f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.h.isOne64(this.f35680x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.h.isZero64(this.f35680x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.h.create64();
        o1.multiply(this.f35680x, ((p1) fVar).f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35680x;
        long[] jArr2 = ((p1) fVar).f35680x;
        long[] jArr3 = ((p1) fVar2).f35680x;
        long[] jArr4 = ((p1) fVar3).f35680x;
        long[] jArrCreateExt64 = hh.h.createExt64();
        o1.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        o1.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = hh.h.create64();
        o1.reduce(jArrCreateExt64, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.h.create64();
        o1.sqrt(this.f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.h.create64();
        o1.square(this.f35680x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35680x;
        long[] jArr2 = ((p1) fVar).f35680x;
        long[] jArr3 = ((p1) fVar2).f35680x;
        long[] jArrCreateExt64 = hh.h.createExt64();
        o1.squareAddToExt(jArr, jArrCreateExt64);
        o1.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = hh.h.create64();
        o1.reduce(jArrCreateExt64, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.h.create64();
        o1.squareN(this.f35680x, i10, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35680x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.h.toBigInteger64(this.f35680x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return o1.trace(this.f35680x);
    }

    public p1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f35680x = o1.fromBigInteger(bigInteger);
    }

    public p1(long[] jArr) {
        this.f35680x = jArr;
    }
}
