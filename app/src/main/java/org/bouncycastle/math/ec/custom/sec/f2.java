package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class f2 extends f.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f35604x;

    public f2() {
        this.f35604x = hh.i.create64();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.i.create64();
        e2.add(this.f35604x, ((f2) fVar).f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        long[] jArrCreate64 = hh.i.create64();
        e2.addOne(this.f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        return multiply(fVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f2) {
            return hh.i.eq64(this.f35604x, ((f2) obj).f35604x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecT283Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return 283;
    }

    public int getK1() {
        return 5;
    }

    public int getK2() {
        return 7;
    }

    public int getK3() {
        return 12;
    }

    public int getM() {
        return 283;
    }

    public int getRepresentation() {
        return 3;
    }

    @Override // org.bouncycastle.math.ec.f.a
    public org.bouncycastle.math.ec.f halfTrace() {
        long[] jArrCreate64 = hh.i.create64();
        e2.halfTrace(this.f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35604x, 0, 5) ^ 2831275;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        long[] jArrCreate64 = hh.i.create64();
        e2.invert(this.f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.i.isOne64(this.f35604x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.i.isZero64(this.f35604x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        long[] jArrCreate64 = hh.i.create64();
        e2.multiply(this.f35604x, ((f2) fVar).f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        return multiplyPlusProduct(fVar, fVar2, fVar3);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiplyPlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2, org.bouncycastle.math.ec.f fVar3) {
        long[] jArr = this.f35604x;
        long[] jArr2 = ((f2) fVar).f35604x;
        long[] jArr3 = ((f2) fVar2).f35604x;
        long[] jArr4 = ((f2) fVar3).f35604x;
        long[] jArrCreate64 = hh.n.create64(9);
        e2.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        e2.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = hh.i.create64();
        e2.reduce(jArrCreate64, jArrCreate642);
        return new f2(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        long[] jArrCreate64 = hh.i.create64();
        e2.sqrt(this.f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        long[] jArrCreate64 = hh.i.create64();
        e2.square(this.f35604x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squareMinusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        return squarePlusProduct(fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePlusProduct(org.bouncycastle.math.ec.f fVar, org.bouncycastle.math.ec.f fVar2) {
        long[] jArr = this.f35604x;
        long[] jArr2 = ((f2) fVar).f35604x;
        long[] jArr3 = ((f2) fVar2).f35604x;
        long[] jArrCreate64 = hh.n.create64(9);
        e2.squareAddToExt(jArr, jArrCreate64);
        e2.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = hh.i.create64();
        e2.reduce(jArrCreate64, jArrCreate642);
        return new f2(jArrCreate642);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = hh.i.create64();
        e2.squareN(this.f35604x, i10, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        return add(fVar);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return (this.f35604x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.i.toBigInteger64(this.f35604x);
    }

    @Override // org.bouncycastle.math.ec.f.a
    public int trace() {
        return e2.trace(this.f35604x);
    }

    public f2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f35604x = e2.fromBigInteger(bigInteger);
    }

    public f2(long[] jArr) {
        this.f35604x = jArr;
    }
}
