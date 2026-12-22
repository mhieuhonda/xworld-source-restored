package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f2 extends org.spongycastle.math.ec.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected long[] f36995x;

    public f2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f36995x = e2.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.h.create64();
        e2.add(this.f36995x, ((f2) eVar).f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        long[] jArrCreate64 = tl.h.create64();
        e2.addOne(this.f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        return multiply(eVar.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f2) {
            return tl.h.eq64(this.f36995x, ((f2) obj).f36995x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecT283Field";
    }

    @Override // org.spongycastle.math.ec.e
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

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36995x, 0, 5) ^ 2831275;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        long[] jArrCreate64 = tl.h.create64();
        e2.invert(this.f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.h.isOne64(this.f36995x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.h.isZero64(this.f36995x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        long[] jArrCreate64 = tl.h.create64();
        e2.multiply(this.f36995x, ((f2) eVar).f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        return multiplyPlusProduct(eVar, eVar2, eVar3);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiplyPlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e eVar3) {
        long[] jArr = this.f36995x;
        long[] jArr2 = ((f2) eVar).f36995x;
        long[] jArr3 = ((f2) eVar2).f36995x;
        long[] jArr4 = ((f2) eVar3).f36995x;
        long[] jArrCreate64 = tl.m.create64(9);
        e2.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        e2.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = tl.h.create64();
        e2.reduce(jArrCreate64, jArrCreate642);
        return new f2(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        return this;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        long[] jArrCreate64 = tl.h.create64();
        e2.sqrt(this.f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        long[] jArrCreate64 = tl.h.create64();
        e2.square(this.f36995x, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squareMinusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        return squarePlusProduct(eVar, eVar2);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePlusProduct(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2) {
        long[] jArr = this.f36995x;
        long[] jArr2 = ((f2) eVar).f36995x;
        long[] jArr3 = ((f2) eVar2).f36995x;
        long[] jArrCreate64 = tl.m.create64(9);
        e2.squareAddToExt(jArr, jArrCreate64);
        e2.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = tl.h.create64();
        e2.reduce(jArrCreate64, jArrCreate642);
        return new f2(jArrCreate642);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = tl.h.create64();
        e2.squareN(this.f36995x, i10, jArrCreate64);
        return new f2(jArrCreate64);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        return add(eVar);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return (this.f36995x[0] & 1) != 0;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.h.toBigInteger64(this.f36995x);
    }

    public f2() {
        this.f36995x = tl.h.create64();
    }

    public f2(long[] jArr) {
        this.f36995x = jArr;
    }
}
