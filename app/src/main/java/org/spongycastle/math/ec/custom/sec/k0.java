package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class k0 extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = i0.f37004q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37008x;

    public k0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f37008x = j0.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        j0.add(this.f37008x, ((k0) eVar).f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.g.create();
        j0.addOne(this.f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        tl.b.invert(j0.f37005a, ((k0) eVar).f37008x, iArrCreate);
        j0.multiply(iArrCreate, this.f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            return tl.g.eq(this.f37008x, ((k0) obj).f37008x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP256R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37008x, 0, 8);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.g.create();
        tl.b.invert(j0.f37005a, this.f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.g.isOne(this.f37008x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.g.isZero(this.f37008x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        j0.multiply(this.f37008x, ((k0) eVar).f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.g.create();
        j0.negate(this.f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37008x;
        if (tl.g.isZero(iArr) || tl.g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.g.create();
        int[] iArrCreate2 = tl.g.create();
        j0.square(iArr, iArrCreate);
        j0.multiply(iArrCreate, iArr, iArrCreate);
        j0.squareN(iArrCreate, 2, iArrCreate2);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        j0.squareN(iArrCreate2, 4, iArrCreate);
        j0.multiply(iArrCreate, iArrCreate2, iArrCreate);
        j0.squareN(iArrCreate, 8, iArrCreate2);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        j0.squareN(iArrCreate2, 16, iArrCreate);
        j0.multiply(iArrCreate, iArrCreate2, iArrCreate);
        j0.squareN(iArrCreate, 32, iArrCreate);
        j0.multiply(iArrCreate, iArr, iArrCreate);
        j0.squareN(iArrCreate, 96, iArrCreate);
        j0.multiply(iArrCreate, iArr, iArrCreate);
        j0.squareN(iArrCreate, 94, iArrCreate);
        j0.square(iArrCreate, iArrCreate2);
        if (tl.g.eq(iArr, iArrCreate2)) {
            return new k0(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.g.create();
        j0.square(this.f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.g.create();
        j0.subtract(this.f37008x, ((k0) eVar).f37008x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.g.getBit(this.f37008x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.g.toBigInteger(this.f37008x);
    }

    public k0() {
        this.f37008x = tl.g.create();
    }

    public k0(int[] iArr) {
        this.f37008x = iArr;
    }
}
