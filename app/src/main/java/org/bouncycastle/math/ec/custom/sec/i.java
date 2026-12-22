package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class i extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35620x;

    public i() {
        this.f35620x = hh.e.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        h.add(this.f35620x, ((i) fVar).f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.e.create();
        h.addOne(this.f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        h.inv(((i) fVar).f35620x, iArrCreate);
        h.multiply(iArrCreate, this.f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return hh.e.eq(this.f35620x, ((i) obj).f35620x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP160R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35620x, 0, 5);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.e.create();
        h.inv(this.f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.e.isOne(this.f35620x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.e.isZero(this.f35620x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        h.multiply(this.f35620x, ((i) fVar).f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.e.create();
        h.negate(this.f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35620x;
        if (hh.e.isZero(iArr) || hh.e.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.e.create();
        h.square(iArr, iArrCreate);
        h.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = hh.e.create();
        h.squareN(iArrCreate, 2, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 4, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.squareN(iArrCreate, 8, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 16, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.squareN(iArrCreate, 32, iArrCreate2);
        h.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        h.squareN(iArrCreate2, 64, iArrCreate);
        h.multiply(iArrCreate, iArrCreate2, iArrCreate);
        h.square(iArrCreate, iArrCreate2);
        h.multiply(iArrCreate2, iArr, iArrCreate2);
        h.squareN(iArrCreate2, 29, iArrCreate2);
        h.square(iArrCreate2, iArrCreate);
        if (hh.e.eq(iArr, iArrCreate)) {
            return new i(iArrCreate2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.e.create();
        h.square(this.f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.e.create();
        h.subtract(this.f35620x, ((i) fVar).f35620x, iArrCreate);
        return new i(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.e.getBit(this.f35620x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.e.toBigInteger(this.f35620x);
    }

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f35620x = h.fromBigInteger(bigInteger);
    }

    public i(int[] iArr) {
        this.f35620x = iArr;
    }
}
