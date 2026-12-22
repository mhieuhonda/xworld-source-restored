package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class g0 extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35610x;

    public g0() {
        this.f35610x = hh.h.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        f0.add(this.f35610x, ((g0) fVar).f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.h.create();
        f0.addOne(this.f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        f0.inv(((g0) fVar).f35610x, iArrCreate);
        f0.multiply(iArrCreate, this.f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            return hh.h.eq(this.f35610x, ((g0) obj).f35610x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP256K1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35610x, 0, 8);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.h.create();
        f0.inv(this.f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.h.isOne(this.f35610x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.h.isZero(this.f35610x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        f0.multiply(this.f35610x, ((g0) fVar).f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.h.create();
        f0.negate(this.f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35610x;
        if (hh.h.isZero(iArr) || hh.h.isOne(iArr)) {
            return this;
        }
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        f0.square(iArr, iArrCreate, iArrCreateExt);
        f0.multiply(iArrCreate, iArr, iArrCreate, iArrCreateExt);
        int[] iArrCreate2 = hh.h.create();
        f0.square(iArrCreate, iArrCreate2, iArrCreateExt);
        f0.multiply(iArrCreate2, iArr, iArrCreate2, iArrCreateExt);
        int[] iArrCreate3 = hh.h.create();
        f0.squareN(iArrCreate2, 3, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreateExt);
        f0.squareN(iArrCreate3, 3, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreateExt);
        f0.squareN(iArrCreate3, 2, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate, iArrCreate3, iArrCreateExt);
        int[] iArrCreate4 = hh.h.create();
        f0.squareN(iArrCreate3, 11, iArrCreate4, iArrCreateExt);
        f0.multiply(iArrCreate4, iArrCreate3, iArrCreate4, iArrCreateExt);
        f0.squareN(iArrCreate4, 22, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate4, iArrCreate3, iArrCreateExt);
        int[] iArrCreate5 = hh.h.create();
        f0.squareN(iArrCreate3, 44, iArrCreate5, iArrCreateExt);
        f0.multiply(iArrCreate5, iArrCreate3, iArrCreate5, iArrCreateExt);
        int[] iArrCreate6 = hh.h.create();
        f0.squareN(iArrCreate5, 88, iArrCreate6, iArrCreateExt);
        f0.multiply(iArrCreate6, iArrCreate5, iArrCreate6, iArrCreateExt);
        f0.squareN(iArrCreate6, 44, iArrCreate5, iArrCreateExt);
        f0.multiply(iArrCreate5, iArrCreate3, iArrCreate5, iArrCreateExt);
        f0.squareN(iArrCreate5, 3, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate2, iArrCreate3, iArrCreateExt);
        f0.squareN(iArrCreate3, 23, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate4, iArrCreate3, iArrCreateExt);
        f0.squareN(iArrCreate3, 6, iArrCreate3, iArrCreateExt);
        f0.multiply(iArrCreate3, iArrCreate, iArrCreate3, iArrCreateExt);
        f0.squareN(iArrCreate3, 2, iArrCreate3, iArrCreateExt);
        f0.square(iArrCreate3, iArrCreate, iArrCreateExt);
        if (hh.h.eq(iArr, iArrCreate)) {
            return new g0(iArrCreate3);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.h.create();
        f0.square(this.f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        f0.subtract(this.f35610x, ((g0) fVar).f35610x, iArrCreate);
        return new g0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.h.getBit(this.f35610x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.h.toBigInteger(this.f35610x);
    }

    public g0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f35610x = f0.fromBigInteger(bigInteger);
    }

    public g0(int[] iArr) {
        this.f35610x = iArr;
    }
}
