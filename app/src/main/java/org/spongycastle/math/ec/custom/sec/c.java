package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = a.f36976q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36987x;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f36987x = b.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.c.create();
        b.add(this.f36987x, ((c) eVar).f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.c.create();
        b.addOne(this.f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.c.create();
        tl.b.invert(b.f36979a, ((c) eVar).f36987x, iArrCreate);
        b.multiply(iArrCreate, this.f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return tl.c.eq(this.f36987x, ((c) obj).f36987x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP128R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f36987x, 0, 4);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.c.create();
        tl.b.invert(b.f36979a, this.f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.c.isOne(this.f36987x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.c.isZero(this.f36987x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.c.create();
        b.multiply(this.f36987x, ((c) eVar).f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.c.create();
        b.negate(this.f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f36987x;
        if (tl.c.isZero(iArr) || tl.c.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.c.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.c.create();
        b.squareN(iArrCreate, 2, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        int[] iArrCreate3 = tl.c.create();
        b.squareN(iArrCreate2, 4, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        b.squareN(iArrCreate3, 2, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        b.squareN(iArrCreate2, 10, iArrCreate);
        b.multiply(iArrCreate, iArrCreate2, iArrCreate);
        b.squareN(iArrCreate, 10, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        b.square(iArrCreate3, iArrCreate2);
        b.multiply(iArrCreate2, iArr, iArrCreate2);
        b.squareN(iArrCreate2, 95, iArrCreate2);
        b.square(iArrCreate2, iArrCreate3);
        if (tl.c.eq(iArr, iArrCreate3)) {
            return new c(iArrCreate2);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.c.create();
        b.square(this.f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.c.create();
        b.subtract(this.f36987x, ((c) eVar).f36987x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.c.getBit(this.f36987x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.c.toBigInteger(this.f36987x);
    }

    public c() {
        this.f36987x = tl.c.create();
    }

    public c(int[] iArr) {
        this.f36987x = iArr;
    }
}
