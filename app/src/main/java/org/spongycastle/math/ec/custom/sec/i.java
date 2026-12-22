package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class i extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = g.f36996q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37003x;

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f37003x = h.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        h.add(this.f37003x, ((i) eVar).f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.d.create();
        h.addOne(this.f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        tl.b.invert(h.f36999a, ((i) eVar).f37003x, iArrCreate);
        h.multiply(iArrCreate, this.f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return tl.d.eq(this.f37003x, ((i) obj).f37003x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP160R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37003x, 0, 5);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.d.create();
        tl.b.invert(h.f36999a, this.f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.d.isOne(this.f37003x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.d.isZero(this.f37003x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        h.multiply(this.f37003x, ((i) eVar).f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.d.create();
        h.negate(this.f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37003x;
        if (tl.d.isZero(iArr) || tl.d.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.d.create();
        h.square(iArr, iArrCreate);
        h.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.d.create();
        h.squareN(iArrCreate, 2, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 4, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.squareN(iArrCreate, 8, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 16, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.squareN(iArrCreate, 32, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 64, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.square(iArrCreate, iArrCreate2);
        h.multiply(iArrCreate2, iArr, iArrCreate2);
        h.squareN(iArrCreate2, 29, iArrCreate2);
        h.square(iArrCreate2, iArrCreate);
        if (tl.d.eq(iArr, iArrCreate)) {
            return new i(iArrCreate2);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.d.create();
        h.square(this.f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        h.subtract(this.f37003x, ((i) eVar).f37003x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.d.getBit(this.f37003x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.d.toBigInteger(this.f37003x);
    }

    public i() {
        this.f37003x = tl.d.create();
    }

    public i(int[] iArr) {
        this.f37003x = iArr;
    }
}
