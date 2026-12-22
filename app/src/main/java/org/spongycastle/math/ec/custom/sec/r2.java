package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class r2 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f37028x;

    public r2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f37028x = q2.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.l.create64();
        q2.add(this.f37028x, ((r2) eVar).f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.l.create64();
        q2.addOne(this.f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2) {
            return tl.l.eq64(this.f37028x, ((r2) obj).f37028x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT571Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f37028x, 0, 9) ^ 5711052;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.l.create64();
        q2.invert(this.f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.l.isOne64(this.f37028x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.l.isZero64(this.f37028x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.l.create64();
        q2.multiply(this.f37028x, ((r2) eVar).f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f37028x;
        long[] jArr2 = ((r2) eVar).f37028x;
        long[] jArr3 = ((r2) eVar2).f37028x;
        long[] jArr4 = ((r2) eVar3).f37028x;
        long[] jArrCreateExt64 = tl.l.createExt64();
        q2.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        q2.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = tl.l.create64();
        q2.reduce(jArrCreateExt64, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.l.create64();
        q2.sqrt(this.f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.l.create64();
        q2.square(this.f37028x, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f37028x;
        long[] jArr2 = ((r2) eVar).f37028x;
        long[] jArr3 = ((r2) eVar2).f37028x;
        long[] jArrCreateExt64 = tl.l.createExt64();
        q2.squareAddToExt(jArr, jArrCreateExt64);
        q2.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = tl.l.create64();
        q2.reduce(jArrCreateExt64, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.l.create64();
        q2.squareN(this.f37028x, i10, jArrCreate64);
        return new r2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f37028x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.l.toBigInteger64(this.f37028x);
    }

    public r2() {
        this.f37028x = tl.l.create64();
    }

    public r2(long[] jArr) {
        this.f37028x = jArr;
    }
}
