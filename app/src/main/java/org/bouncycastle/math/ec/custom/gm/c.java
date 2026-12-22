package org.bouncycastle.math.ec.custom.gm;

import hh.h;
import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35556x;

    public c() {
        this.f35556x = h.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public f add(f fVar) {
        int[] iArrCreate = h.create();
        b.add(this.f35556x, ((c) fVar).f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f addOne() {
        int[] iArrCreate = h.create();
        b.addOne(this.f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f divide(f fVar) {
        int[] iArrCreate = h.create();
        b.inv(((c) fVar).f35556x, iArrCreate);
        b.multiply(iArrCreate, this.f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return h.eq(this.f35556x, ((c) obj).f35556x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SM2P256V1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35556x, 0, 8);
    }

    @Override // org.bouncycastle.math.ec.f
    public f invert() {
        int[] iArrCreate = h.create();
        b.inv(this.f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return h.isOne(this.f35556x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return h.isZero(this.f35556x);
    }

    @Override // org.bouncycastle.math.ec.f
    public f multiply(f fVar) {
        int[] iArrCreate = h.create();
        b.multiply(this.f35556x, ((c) fVar).f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f negate() {
        int[] iArrCreate = h.create();
        b.negate(this.f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f sqrt() {
        int[] iArr = this.f35556x;
        if (h.isZero(iArr) || h.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = h.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = h.create();
        b.squareN(iArrCreate, 2, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        int[] iArrCreate3 = h.create();
        b.squareN(iArrCreate2, 2, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        b.squareN(iArrCreate3, 6, iArrCreate);
        b.multiply(iArrCreate, iArrCreate3, iArrCreate);
        int[] iArrCreate4 = h.create();
        b.squareN(iArrCreate, 12, iArrCreate4);
        b.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        b.squareN(iArrCreate4, 6, iArrCreate);
        b.multiply(iArrCreate, iArrCreate3, iArrCreate);
        b.square(iArrCreate, iArrCreate3);
        b.multiply(iArrCreate3, iArr, iArrCreate3);
        b.squareN(iArrCreate3, 31, iArrCreate4);
        b.multiply(iArrCreate4, iArrCreate3, iArrCreate);
        b.squareN(iArrCreate4, 32, iArrCreate4);
        b.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        b.squareN(iArrCreate4, 62, iArrCreate4);
        b.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        b.squareN(iArrCreate4, 4, iArrCreate4);
        b.multiply(iArrCreate4, iArrCreate2, iArrCreate4);
        b.squareN(iArrCreate4, 32, iArrCreate4);
        b.multiply(iArrCreate4, iArr, iArrCreate4);
        b.squareN(iArrCreate4, 62, iArrCreate4);
        b.square(iArrCreate4, iArrCreate2);
        if (h.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate4);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public f square() {
        int[] iArrCreate = h.create();
        b.square(this.f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f subtract(f fVar) {
        int[] iArrCreate = h.create();
        b.subtract(this.f35556x, ((c) fVar).f35556x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return h.getBit(this.f35556x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return h.toBigInteger(this.f35556x);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f35556x = b.fromBigInteger(bigInteger);
    }

    public c(int[] iArr) {
        this.f35556x = iArr;
    }
}
