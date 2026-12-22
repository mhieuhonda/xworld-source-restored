package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class q extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35681x;

    public q() {
        this.f35681x = hh.f.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        p.add(this.f35681x, ((q) fVar).f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.f.create();
        p.addOne(this.f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        p.inv(((q) fVar).f35681x, iArrCreate);
        p.multiply(iArrCreate, this.f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return hh.f.eq(this.f35681x, ((q) obj).f35681x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP192K1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35681x, 0, 6);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.f.create();
        p.inv(this.f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.f.isOne(this.f35681x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.f.isZero(this.f35681x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        p.multiply(this.f35681x, ((q) fVar).f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.f.create();
        p.negate(this.f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35681x;
        if (hh.f.isZero(iArr) || hh.f.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.f.create();
        p.square(iArr, iArrCreate);
        p.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = hh.f.create();
        p.square(iArrCreate, iArrCreate2);
        p.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = hh.f.create();
        p.squareN(iArrCreate2, 3, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        p.squareN(iArrCreate3, 2, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        p.squareN(iArrCreate3, 8, iArrCreate);
        p.multiply(iArrCreate, iArrCreate3, iArrCreate);
        p.squareN(iArrCreate, 3, iArrCreate3);
        p.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        int[] iArrCreate4 = hh.f.create();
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
        if (hh.f.eq(iArr, iArrCreate2)) {
            return new q(iArrCreate);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.f.create();
        p.square(this.f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.f.create();
        p.subtract(this.f35681x, ((q) fVar).f35681x, iArrCreate);
        return new q(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.f.getBit(this.f35681x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.f.toBigInteger(this.f35681x);
    }

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f35681x = p.fromBigInteger(bigInteger);
    }

    public q(int[] iArr) {
        this.f35681x = iArr;
    }
}
