package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class r2 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35693x;

    public r2() {
        this.f35693x = hh.m.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.m.create64();
        q2.add(this.f35693x, ((r2) fVar).f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.m.create64();
        q2.addOne(this.f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2) {
            return hh.m.eq64(this.f35693x, ((r2) obj).f35693x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT571Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 571;
    }

    public int getK1() {
        return 2;
    }

    public int getK2() {
        return 5;
    }

    public int getK3() {
        return 10;
    }

    public int getM() {
        return 571;
    }

    public int getRepresentation() {
        return 3;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.m.create64();
        q2.halfTrace(this.f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35693x, 0, 9) ^ 5711052;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.m.create64();
        q2.invert(this.f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.m.isOne64(this.f35693x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.m.isZero64(this.f35693x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.m.create64();
        q2.multiply(this.f35693x, ((r2) fVar).f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35693x;
        long[] jArr2 = ((r2) fVar).f35693x;
        long[] jArr3 = ((r2) fVar2).f35693x;
        long[] jArr4 = ((r2) fVar3).f35693x;
        long[] jArrCreateExt64 = hh.m.createExt64();
        q2.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        q2.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = hh.m.create64();
        q2.reduce(jArrCreateExt64, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.m.create64();
        q2.sqrt(this.f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.m.create64();
        q2.square(this.f35693x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35693x;
        long[] jArr2 = ((r2) fVar).f35693x;
        long[] jArr3 = ((r2) fVar2).f35693x;
        long[] jArrCreateExt64 = hh.m.createExt64();
        q2.squareAddToExt(jArr, jArrCreateExt64);
        q2.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = hh.m.create64();
        q2.reduce(jArrCreateExt64, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.m.create64();
        q2.squareN(this.f35693x, i10, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35693x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.m.toBigInteger64(this.f35693x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return q2.trace(this.f35693x);
    }

    public r2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f35693x = q2.fromBigInteger(bigInteger);
    }

    public r2(long[] jArr) {
        this.f35693x = jArr;
    }
}
