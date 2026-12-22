package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = k.f37007q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37013x;

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f37013x = l.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        l.add(this.f37013x, ((m) eVar).f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.d.create();
        l.addOne(this.f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        tl.b.invert(l.f37009a, ((m) eVar).f37013x, iArrCreate);
        l.multiply(iArrCreate, this.f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return tl.d.eq(this.f37013x, ((m) obj).f37013x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP160R2Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37013x, 0, 5);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.d.create();
        tl.b.invert(l.f37009a, this.f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.d.isOne(this.f37013x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.d.isZero(this.f37013x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        l.multiply(this.f37013x, ((m) eVar).f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.d.create();
        l.negate(this.f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37013x;
        if (tl.d.isZero(iArr) || tl.d.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.d.create();
        l.square(iArr, iArrCreate);
        l.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.d.create();
        l.square(iArrCreate, iArrCreate2);
        l.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = tl.d.create();
        l.square(iArrCreate2, iArrCreate3);
        l.multiply(iArrCreate3, iArr, iArrCreate3);
        int[] iArrCreate4 = tl.d.create();
        l.squareN(iArrCreate3, 3, iArrCreate4);
        l.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        l.squareN(iArrCreate4, 7, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        l.squareN(iArrCreate3, 3, iArrCreate4);
        l.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        int[] iArrCreate5 = tl.d.create();
        l.squareN(iArrCreate4, 14, iArrCreate5);
        l.multiply(iArrCreate5, iArrCreate3, iArrCreate5);
        l.squareN(iArrCreate5, 31, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate5, iArrCreate3);
        l.squareN(iArrCreate3, 62, iArrCreate5);
        l.multiply(iArrCreate5, iArrCreate3, iArrCreate5);
        l.squareN(iArrCreate5, 3, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        l.squareN(iArrCreate3, 18, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        l.squareN(iArrCreate3, 2, iArrCreate3);
        l.multiply(iArrCreate3, iArr, iArrCreate3);
        l.squareN(iArrCreate3, 3, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        l.squareN(iArrCreate3, 6, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        l.squareN(iArrCreate3, 2, iArrCreate3);
        l.multiply(iArrCreate3, iArr, iArrCreate3);
        l.square(iArrCreate3, iArrCreate);
        if (tl.d.eq(iArr, iArrCreate)) {
            return new m(iArrCreate3);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.d.create();
        l.square(this.f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.d.create();
        l.subtract(this.f37013x, ((m) eVar).f37013x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.d.getBit(this.f37013x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.d.toBigInteger(this.f37013x);
    }

    public m() {
        this.f37013x = tl.d.create();
    }

    public m(int[] iArr) {
        this.f37013x = iArr;
    }
}
