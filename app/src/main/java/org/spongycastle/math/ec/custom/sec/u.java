package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class u extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = s.f37029q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37034x;

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f37034x = t.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        t.add(this.f37034x, ((u) eVar).f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.e.create();
        t.addOne(this.f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        tl.b.invert(t.f37031a, ((u) eVar).f37034x, iArrCreate);
        t.multiply(iArrCreate, this.f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return tl.e.eq(this.f37034x, ((u) obj).f37034x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP192R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37034x, 0, 6);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.e.create();
        tl.b.invert(t.f37031a, this.f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.e.isOne(this.f37034x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.e.isZero(this.f37034x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        t.multiply(this.f37034x, ((u) eVar).f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.e.create();
        t.negate(this.f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37034x;
        if (tl.e.isZero(iArr) || tl.e.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.e.create();
        int[] iArrCreate2 = tl.e.create();
        t.square(iArr, iArrCreate);
        t.multiply(iArrCreate, iArr, iArrCreate);
        t.squareN(iArrCreate, 2, iArrCreate2);
        t.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        t.squareN(iArrCreate2, 4, iArrCreate);
        t.multiply(iArrCreate, iArrCreate2, iArrCreate);
        t.squareN(iArrCreate, 8, iArrCreate2);
        t.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        t.squareN(iArrCreate2, 16, iArrCreate);
        t.multiply(iArrCreate, iArrCreate2, iArrCreate);
        t.squareN(iArrCreate, 32, iArrCreate2);
        t.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        t.squareN(iArrCreate2, 64, iArrCreate);
        t.multiply(iArrCreate, iArrCreate2, iArrCreate);
        t.squareN(iArrCreate, 62, iArrCreate);
        t.square(iArrCreate, iArrCreate2);
        if (tl.e.eq(iArr, iArrCreate2)) {
            return new u(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.e.create();
        t.square(this.f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.e.create();
        t.subtract(this.f37034x, ((u) eVar).f37034x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.e.getBit(this.f37034x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.e.toBigInteger(this.f37034x);
    }

    public u() {
        this.f37034x = tl.e.create();
    }

    public u(int[] iArr) {
        this.f37034x = iArr;
    }
}
