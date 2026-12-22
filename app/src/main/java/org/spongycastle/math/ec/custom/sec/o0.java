package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class o0 extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = m0.f37014q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37019x;

    public o0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f37019x = n0.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(12);
        n0.add(this.f37019x, ((o0) eVar).f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.m.create(12);
        n0.addOne(this.f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(12);
        tl.b.invert(n0.f37015a, ((o0) eVar).f37019x, iArrCreate);
        n0.multiply(iArrCreate, this.f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o0) {
            return tl.m.eq(12, this.f37019x, ((o0) obj).f37019x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP384R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37019x, 0, 12);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.m.create(12);
        tl.b.invert(n0.f37015a, this.f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.m.isOne(12, this.f37019x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.m.isZero(12, this.f37019x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(12);
        n0.multiply(this.f37019x, ((o0) eVar).f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.m.create(12);
        n0.negate(this.f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37019x;
        if (tl.m.isZero(12, iArr) || tl.m.isOne(12, iArr)) {
            return this;
        }
        int[] iArrCreate = tl.m.create(12);
        int[] iArrCreate2 = tl.m.create(12);
        int[] iArrCreate3 = tl.m.create(12);
        int[] iArrCreate4 = tl.m.create(12);
        n0.square(iArr, iArrCreate);
        n0.multiply(iArrCreate, iArr, iArrCreate);
        n0.squareN(iArrCreate, 2, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        n0.square(iArrCreate2, iArrCreate2);
        n0.multiply(iArrCreate2, iArr, iArrCreate2);
        n0.squareN(iArrCreate2, 5, iArrCreate3);
        n0.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        n0.squareN(iArrCreate3, 5, iArrCreate4);
        n0.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        n0.squareN(iArrCreate4, 15, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate4, iArrCreate2);
        n0.squareN(iArrCreate2, 2, iArrCreate3);
        n0.multiply(iArrCreate, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 28, iArrCreate3);
        n0.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        n0.squareN(iArrCreate2, 60, iArrCreate3);
        n0.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        n0.squareN(iArrCreate3, 120, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        n0.squareN(iArrCreate2, 15, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate4, iArrCreate2);
        n0.squareN(iArrCreate2, 33, iArrCreate2);
        n0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        n0.squareN(iArrCreate2, 64, iArrCreate2);
        n0.multiply(iArrCreate2, iArr, iArrCreate2);
        n0.squareN(iArrCreate2, 30, iArrCreate);
        n0.square(iArrCreate, iArrCreate2);
        if (tl.m.eq(12, iArr, iArrCreate2)) {
            return new o0(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.m.create(12);
        n0.square(this.f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(12);
        n0.subtract(this.f37019x, ((o0) eVar).f37019x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.m.getBit(this.f37019x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.m.toBigInteger(12, this.f37019x);
    }

    public o0() {
        this.f37019x = tl.m.create(12);
    }

    public o0(int[] iArr) {
        this.f37019x = iArr;
    }
}
