package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class q extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = o.f37018q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37024x;

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f37024x = p.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        p.add(this.f37024x, ((q) eVar).f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.e.create();
        p.addOne(this.f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        tl.b.invert(p.f37020a, ((q) eVar).f37024x, iArrCreate);
        p.multiply(iArrCreate, this.f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return tl.e.eq(this.f37024x, ((q) obj).f37024x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP192K1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37024x, 0, 6);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.e.create();
        tl.b.invert(p.f37020a, this.f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.e.isOne(this.f37024x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.e.isZero(this.f37024x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        p.multiply(this.f37024x, ((q) eVar).f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.e.create();
        p.negate(this.f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37024x;
        if (tl.e.isZero(iArr) || tl.e.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.e.create();
        p.square(iArr, iArrCreate);
        p.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.e.create();
        p.square(iArrCreate, iArrCreate2);
        p.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = tl.e.create();
        p.squareN(iArrCreate2, 3, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        p.squareN(iArrCreate3, 2, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        p.squareN(iArrCreate3, 8, iArrCreate);
        p.multiply(iArrCreate, iArrCreate3, iArrCreate);
        p.squareN(iArrCreate, 3, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        int[] iArrCreate4 = tl.e.create();
        p.squareN(iArrCreate3, 16, iArrCreate4);
        p.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        p.squareN(iArrCreate4, 35, iArrCreate);
        p.multiply(iArrCreate, iArrCreate4, iArrCreate);
        p.squareN(iArrCreate, 70, iArrCreate4);
        p.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        p.squareN(iArrCreate4, 19, iArrCreate);
        p.multiply(iArrCreate, iArrCreate3, iArrCreate);
        p.squareN(iArrCreate, 20, iArrCreate);
        p.multiply(iArrCreate, iArrCreate3, iArrCreate);
        p.squareN(iArrCreate, 4, iArrCreate);
        p.multiply(iArrCreate, iArrCreate2, iArrCreate);
        p.squareN(iArrCreate, 6, iArrCreate);
        p.multiply(iArrCreate, iArrCreate2, iArrCreate);
        p.square(iArrCreate, iArrCreate);
        p.square(iArrCreate, iArrCreate2);
        if (tl.e.eq(iArr, iArrCreate2)) {
            return new q(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.e.create();
        p.square(this.f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        p.subtract(this.f37024x, ((q) eVar).f37024x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.e.getBit(this.f37024x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.e.toBigInteger(this.f37024x);
    }

    public q() {
        this.f37024x = tl.e.create();
    }

    public q(int[] iArr) {
        this.f37024x = iArr;
    }
}
