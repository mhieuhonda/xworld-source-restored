package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35576x;

    public c() {
        this.f35576x = hh.d.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.d.create();
        b.add(this.f35576x, ((c) fVar).f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.d.create();
        b.addOne(this.f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.d.create();
        b.inv(((c) fVar).f35576x, iArrCreate);
        b.multiply(iArrCreate, this.f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return hh.d.eq(this.f35576x, ((c) obj).f35576x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP128R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35576x, 0, 4);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.d.create();
        b.inv(this.f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.d.isOne(this.f35576x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.d.isZero(this.f35576x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.d.create();
        b.multiply(this.f35576x, ((c) fVar).f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.d.create();
        b.negate(this.f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35576x;
        if (hh.d.isZero(iArr) || hh.d.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.d.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = hh.d.create();
        b.squareN(iArrCreate, 2, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        int[] iArrCreate3 = hh.d.create();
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
        if (hh.d.eq(iArr, iArrCreate3)) {
            return new c(iArrCreate2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.d.create();
        b.square(this.f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.d.create();
        b.subtract(this.f35576x, ((c) fVar).f35576x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.d.getBit(this.f35576x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.d.toBigInteger(this.f35576x);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f35576x = b.fromBigInteger(bigInteger);
    }

    public c(int[] iArr) {
        this.f35576x = iArr;
    }
}
