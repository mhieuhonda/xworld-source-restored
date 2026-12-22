package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class s0 extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = q0.f37025q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37030x;

    public s0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f37030x = r0.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(17);
        r0.add(this.f37030x, ((s0) eVar).f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.m.create(17);
        r0.addOne(this.f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(17);
        tl.b.invert(r0.f37027a, ((s0) eVar).f37030x, iArrCreate);
        r0.multiply(iArrCreate, this.f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0) {
            return tl.m.eq(17, this.f37030x, ((s0) obj).f37030x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP521R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37030x, 0, 17);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.m.create(17);
        tl.b.invert(r0.f37027a, this.f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.m.isOne(17, this.f37030x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.m.isZero(17, this.f37030x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(17);
        r0.multiply(this.f37030x, ((s0) eVar).f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.m.create(17);
        r0.negate(this.f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37030x;
        if (tl.m.isZero(17, iArr) || tl.m.isOne(17, iArr)) {
            return this;
        }
        int[] iArrCreate = tl.m.create(17);
        int[] iArrCreate2 = tl.m.create(17);
        r0.squareN(iArr, 519, iArrCreate);
        r0.square(iArrCreate, iArrCreate2);
        if (tl.m.eq(17, iArr, iArrCreate2)) {
            return new s0(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.m.create(17);
        r0.square(this.f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.m.create(17);
        r0.subtract(this.f37030x, ((s0) eVar).f37030x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.m.getBit(this.f37030x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.m.toBigInteger(17, this.f37030x);
    }

    public s0() {
        this.f37030x = tl.m.create(17);
    }

    public s0(int[] iArr) {
        this.f37030x = iArr;
    }
}
