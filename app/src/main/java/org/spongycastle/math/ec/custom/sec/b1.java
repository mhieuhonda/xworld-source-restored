package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b1 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f36985x;

    public b1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f36985x = a1.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.e.create64();
        a1.add(this.f36985x, ((b1) eVar).f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.e.create64();
        a1.addOne(this.f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1) {
            return tl.e.eq64(this.f36985x, ((b1) obj).f36985x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT131Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36985x, 0, 3) ^ 131832;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.e.create64();
        a1.invert(this.f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.e.isOne64(this.f36985x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.e.isZero64(this.f36985x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.e.create64();
        a1.multiply(this.f36985x, ((b1) eVar).f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f36985x;
        long[] jArr2 = ((b1) eVar).f36985x;
        long[] jArr3 = ((b1) eVar2).f36985x;
        long[] jArr4 = ((b1) eVar3).f36985x;
        long[] jArrCreate64 = tl.m.create64(5);
        a1.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        a1.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = tl.e.create64();
        a1.reduce(jArrCreate64, jArrCreate642);
        return new b1(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.e.create64();
        a1.sqrt(this.f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.e.create64();
        a1.square(this.f36985x, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f36985x;
        long[] jArr2 = ((b1) eVar).f36985x;
        long[] jArr3 = ((b1) eVar2).f36985x;
        long[] jArrCreate64 = tl.m.create64(5);
        a1.squareAddToExt(jArr, jArrCreate64);
        a1.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = tl.e.create64();
        a1.reduce(jArrCreate64, jArrCreate642);
        return new b1(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.e.create64();
        a1.squareN(this.f36985x, i10, jArrCreate64);
        return new b1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f36985x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.e.toBigInteger64(this.f36985x);
    }

    public b1() {
        this.f36985x = tl.e.create64();
    }

    public b1(long[] jArr) {
        this.f36985x = jArr;
    }
}
