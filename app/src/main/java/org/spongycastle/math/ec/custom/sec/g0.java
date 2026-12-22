package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class g0 extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = e0.f36990q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36997x;

    public g0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f36997x = f0.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        f0.add(this.f36997x, ((g0) eVar).f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.g.create();
        f0.addOne(this.f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        tl.b.invert(f0.f36992a, ((g0) eVar).f36997x, iArrCreate);
        f0.multiply(iArrCreate, this.f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            return tl.g.eq(this.f36997x, ((g0) obj).f36997x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP256K1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f36997x, 0, 8);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.g.create();
        tl.b.invert(f0.f36992a, this.f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.g.isOne(this.f36997x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.g.isZero(this.f36997x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        f0.multiply(this.f36997x, ((g0) eVar).f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.g.create();
        f0.negate(this.f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f36997x;
        if (tl.g.isZero(iArr) || tl.g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.g.create();
        f0.square(iArr, iArrCreate);
        f0.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.g.create();
        f0.square(iArrCreate, iArrCreate2);
        f0.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = tl.g.create();
        f0.squareN(iArrCreate2, 3, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        f0.squareN(iArrCreate3, 3, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        f0.squareN(iArrCreate3, 2, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        int[] iArrCreate4 = tl.g.create();
        f0.squareN(iArrCreate3, 11, iArrCreate4);
        f0.multiply(iArrCreate4, iArrCreate3, iArrCreate4);
        f0.squareN(iArrCreate4, 22, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        int[] iArrCreate5 = tl.g.create();
        f0.squareN(iArrCreate3, 44, iArrCreate5);
        f0.multiply(iArrCreate5, iArrCreate3, iArrCreate5);
        int[] iArrCreate6 = tl.g.create();
        f0.squareN(iArrCreate5, 88, iArrCreate6);
        f0.multiply(iArrCreate6, iArrCreate5, iArrCreate6);
        f0.squareN(iArrCreate6, 44, iArrCreate5);
        f0.multiply(iArrCreate5, iArrCreate3, iArrCreate5);
        f0.squareN(iArrCreate5, 3, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        f0.squareN(iArrCreate3, 23, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        f0.squareN(iArrCreate3, 6, iArrCreate3);
        f0.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        f0.squareN(iArrCreate3, 2, iArrCreate3);
        f0.square(iArrCreate3, iArrCreate);
        if (tl.g.eq(iArr, iArrCreate)) {
            return new g0(iArrCreate3);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.g.create();
        f0.square(this.f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        f0.subtract(this.f36997x, ((g0) eVar).f36997x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.g.getBit(this.f36997x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.g.toBigInteger(this.f36997x);
    }

    public g0() {
        this.f36997x = tl.g.create();
    }

    public g0(int[] iArr) {
        this.f36997x = iArr;
    }
}
