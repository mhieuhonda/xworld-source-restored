package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class u extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35711x;

    public u() {
        this.f35711x = hh.f.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        t.add(this.f35711x, ((u) fVar).f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.f.create();
        t.addOne(this.f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        t.inv(((u) fVar).f35711x, iArrCreate);
        t.multiply(iArrCreate, this.f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return hh.f.eq(this.f35711x, ((u) obj).f35711x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP192R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35711x, 0, 6);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.f.create();
        t.inv(this.f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.f.isOne(this.f35711x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.f.isZero(this.f35711x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        t.multiply(this.f35711x, ((u) fVar).f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.f.create();
        t.negate(this.f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35711x;
        if (hh.f.isZero(iArr) || hh.f.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.f.create();
        int[] iArrCreate2 = hh.f.create();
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
        if (hh.f.eq(iArr, iArrCreate2)) {
            return new u(iArrCreate);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.f.create();
        t.square(this.f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        t.subtract(this.f35711x, ((u) fVar).f35711x, iArrCreate);
        return new u(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.f.getBit(this.f35711x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.f.toBigInteger(this.f35711x);
    }

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f35711x = t.fromBigInteger(bigInteger);
    }

    public u(int[] iArr) {
        this.f35711x = iArr;
    }
}
