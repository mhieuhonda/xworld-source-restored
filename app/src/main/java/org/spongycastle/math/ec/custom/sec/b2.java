package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b2 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f36986x;

    public b2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f36986x = a2.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.g.create64();
        a2.add(this.f36986x, ((b2) eVar).f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.g.create64();
        a2.addOne(this.f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            return tl.g.eq64(this.f36986x, ((b2) obj).f36986x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT239Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36986x, 0, 4) ^ 23900158;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.g.create64();
        a2.invert(this.f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.g.isOne64(this.f36986x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.g.isZero64(this.f36986x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.g.create64();
        a2.multiply(this.f36986x, ((b2) eVar).f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f36986x;
        long[] jArr2 = ((b2) eVar).f36986x;
        long[] jArr3 = ((b2) eVar2).f36986x;
        long[] jArr4 = ((b2) eVar3).f36986x;
        long[] jArrCreateExt64 = tl.g.createExt64();
        a2.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        a2.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = tl.g.create64();
        a2.reduce(jArrCreateExt64, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.g.create64();
        a2.sqrt(this.f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.g.create64();
        a2.square(this.f36986x, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f36986x;
        long[] jArr2 = ((b2) eVar).f36986x;
        long[] jArr3 = ((b2) eVar2).f36986x;
        long[] jArrCreateExt64 = tl.g.createExt64();
        a2.squareAddToExt(jArr, jArrCreateExt64);
        a2.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = tl.g.create64();
        a2.reduce(jArrCreateExt64, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.g.create64();
        a2.squareN(this.f36986x, i10, jArrCreate64);
        return new b2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f36986x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.g.toBigInteger64(this.f36986x);
    }

    public b2() {
        this.f36986x = tl.g.create64();
    }

    public b2(long[] jArr) {
        this.f36986x = jArr;
    }
}
