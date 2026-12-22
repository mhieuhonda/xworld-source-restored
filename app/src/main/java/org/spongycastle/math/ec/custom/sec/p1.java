package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p1 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f37023x;

    public p1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f37023x = o1.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.g.create64();
        o1.add(this.f37023x, ((p1) eVar).f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.g.create64();
        o1.addOne(this.f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            return tl.g.eq64(this.f37023x, ((p1) obj).f37023x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT193Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f37023x, 0, 4) ^ 1930015;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.g.create64();
        o1.invert(this.f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.g.isOne64(this.f37023x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.g.isZero64(this.f37023x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.g.create64();
        o1.multiply(this.f37023x, ((p1) eVar).f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f37023x;
        long[] jArr2 = ((p1) eVar).f37023x;
        long[] jArr3 = ((p1) eVar2).f37023x;
        long[] jArr4 = ((p1) eVar3).f37023x;
        long[] jArrCreateExt64 = tl.g.createExt64();
        o1.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        o1.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = tl.g.create64();
        o1.reduce(jArrCreateExt64, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.g.create64();
        o1.sqrt(this.f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.g.create64();
        o1.square(this.f37023x, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f37023x;
        long[] jArr2 = ((p1) eVar).f37023x;
        long[] jArr3 = ((p1) eVar2).f37023x;
        long[] jArrCreateExt64 = tl.g.createExt64();
        o1.squareAddToExt(jArr, jArrCreateExt64);
        o1.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = tl.g.create64();
        o1.reduce(jArrCreateExt64, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.g.create64();
        o1.squareN(this.f37023x, i10, jArrCreate64);
        return new p1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f37023x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.g.toBigInteger64(this.f37023x);
    }

    public p1() {
        this.f37023x = tl.g.create64();
    }

    public p1(long[] jArr) {
        this.f37023x = jArr;
    }
}
