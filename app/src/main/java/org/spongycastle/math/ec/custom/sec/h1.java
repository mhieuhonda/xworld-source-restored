package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h1 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f37002x;

    public h1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f37002x = g1.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.e.create64();
        g1.add(this.f37002x, ((h1) eVar).f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.e.create64();
        g1.addOne(this.f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h1) {
            return tl.e.eq64(this.f37002x, ((h1) obj).f37002x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT163Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f37002x, 0, 3) ^ 163763;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.e.create64();
        g1.invert(this.f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.e.isOne64(this.f37002x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.e.isZero64(this.f37002x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.e.create64();
        g1.multiply(this.f37002x, ((h1) eVar).f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f37002x;
        long[] jArr2 = ((h1) eVar).f37002x;
        long[] jArr3 = ((h1) eVar2).f37002x;
        long[] jArr4 = ((h1) eVar3).f37002x;
        long[] jArrCreateExt64 = tl.e.createExt64();
        g1.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        g1.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = tl.e.create64();
        g1.reduce(jArrCreateExt64, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.e.create64();
        g1.sqrt(this.f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.e.create64();
        g1.square(this.f37002x, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f37002x;
        long[] jArr2 = ((h1) eVar).f37002x;
        long[] jArr3 = ((h1) eVar2).f37002x;
        long[] jArrCreateExt64 = tl.e.createExt64();
        g1.squareAddToExt(jArr, jArrCreateExt64);
        g1.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = tl.e.create64();
        g1.reduce(jArrCreateExt64, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.e.create64();
        g1.squareN(this.f37002x, i10, jArrCreate64);
        return new h1(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f37002x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.e.toBigInteger64(this.f37002x);
    }

    public h1() {
        this.f37002x = tl.e.create64();
    }

    public h1(long[] jArr) {
        this.f37002x = jArr;
    }
}
