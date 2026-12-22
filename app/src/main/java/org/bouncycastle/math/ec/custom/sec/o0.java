package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class o0 extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35672x;

    public o0() {
        this.f35672x = hh.n.create(12);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(12);
        n0.add(this.f35672x, ((o0) fVar).f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.n.create(12);
        n0.addOne(this.f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(12);
        n0.inv(((o0) fVar).f35672x, iArrCreate);
        n0.multiply(iArrCreate, this.f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o0) {
            return hh.n.eq(12, this.f35672x, ((o0) obj).f35672x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP384R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35672x, 0, 12);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.n.create(12);
        n0.inv(this.f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.n.isOne(12, this.f35672x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.n.isZero(12, this.f35672x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(12);
        n0.multiply(this.f35672x, ((o0) fVar).f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.n.create(12);
        n0.negate(this.f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35672x;
        if (hh.n.isZero(12, iArr) || hh.n.isOne(12, iArr)) {
            return this;
        }
        int[] iArrCreate = hh.n.create(24);
        int[] iArrCreate2 = hh.n.create(12);
        int[] iArrCreate3 = hh.n.create(12);
        int[] iArrCreate4 = hh.n.create(12);
        int[] iArrCreate5 = hh.n.create(12);
        n0.square(iArr, iArrCreate2, iArrCreate);
        n0.multiply(iArrCreate2, iArr, iArrCreate2, iArrCreate);
        n0.squareN(iArrCreate2, 2, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreate);
        n0.square(iArrCreate3, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArr, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 5, iArrCreate4, iArrCreate);
        n0.multiply(iArrCreate4, iArrCreate3, iArrCreate4, iArrCreate);
        n0.squareN(iArrCreate4, 5, iArrCreate5, iArrCreate);
        n0.multiply(iArrCreate5, iArrCreate3, iArrCreate5, iArrCreate);
        n0.squareN(iArrCreate5, 15, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate5, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 2, iArrCreate4, iArrCreate);
        n0.multiply(iArrCreate2, iArrCreate4, iArrCreate2, iArrCreate);
        n0.squareN(iArrCreate4, 28, iArrCreate4, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate4, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 60, iArrCreate4, iArrCreate);
        n0.multiply(iArrCreate4, iArrCreate3, iArrCreate4, iArrCreate);
        n0.squareN(iArrCreate4, 120, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate4, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 15, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate5, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 33, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 64, iArrCreate3, iArrCreate);
        n0.multiply(iArrCreate3, iArr, iArrCreate3, iArrCreate);
        n0.squareN(iArrCreate3, 30, iArrCreate2, iArrCreate);
        n0.square(iArrCreate2, iArrCreate3, iArrCreate);
        if (hh.n.eq(12, iArr, iArrCreate3)) {
            return new o0(iArrCreate2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.n.create(12);
        n0.square(this.f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(12);
        n0.subtract(this.f35672x, ((o0) fVar).f35672x, iArrCreate);
        return new o0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.n.getBit(this.f35672x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.n.toBigInteger(12, this.f35672x);
    }

    public o0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f35672x = n0.fromBigInteger(bigInteger);
    }

    public o0(int[] iArr) {
        this.f35672x = iArr;
    }
}
