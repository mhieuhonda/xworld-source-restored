package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class m extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35650x;

    public m() {
        this.f35650x = hh.e.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        l.add(this.f35650x, ((m) fVar).f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.e.create();
        l.addOne(this.f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        l.inv(((m) fVar).f35650x, iArrCreate);
        l.multiply(iArrCreate, this.f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return hh.e.eq(this.f35650x, ((m) obj).f35650x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP160R2Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35650x, 0, 5);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.e.create();
        l.inv(this.f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.e.isOne(this.f35650x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.e.isZero(this.f35650x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        l.multiply(this.f35650x, ((m) fVar).f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.e.create();
        l.negate(this.f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35650x;
        if (hh.e.isZero(iArr) || hh.e.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.e.create();
        l.square(iArr, iArrCreate);
        l.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = hh.e.create();
        l.square(iArrCreate, iArrCreate2);
        l.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = hh.e.create();
        l.square(iArrCreate2, iArrCreate3);
        l.multiply(iArrCreate3, iArr, iArrCreate3);
        int[] iArrCreate4 = hh.e.create();
        l.squareN(iArrCreate3, 3, iArrCreate4);
        l.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        l.squareN(iArrCreate4, 7, iArrCreate3);
        l.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        l.squareN(iArrCreate3, 3, iArrCreate4);
        l.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        int[] iArrCreate5 = hh.e.create();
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
        if (hh.e.eq(iArr, iArrCreate)) {
            return new m(iArrCreate3);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.e.create();
        l.square(this.f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        l.subtract(this.f35650x, ((m) fVar).f35650x, iArrCreate);
        return new m(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.e.getBit(this.f35650x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.e.toBigInteger(this.f35650x);
    }

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f35650x = l.fromBigInteger(bigInteger);
    }

    public m(int[] iArr) {
        this.f35650x = iArr;
    }
}
