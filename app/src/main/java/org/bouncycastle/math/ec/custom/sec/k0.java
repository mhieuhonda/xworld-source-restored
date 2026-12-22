package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class k0 extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35641x;

    public k0() {
        this.f35641x = hh.h.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        j0.add(this.f35641x, ((k0) fVar).f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.h.create();
        j0.addOne(this.f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        j0.inv(((k0) fVar).f35641x, iArrCreate);
        j0.multiply(iArrCreate, this.f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            return hh.h.eq(this.f35641x, ((k0) obj).f35641x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP256R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35641x, 0, 8);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.h.create();
        j0.inv(this.f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.h.isOne(this.f35641x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.h.isZero(this.f35641x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        j0.multiply(this.f35641x, ((k0) fVar).f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.h.create();
        j0.negate(this.f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35641x;
        if (hh.h.isZero(iArr) || hh.h.isOne(iArr)) {
            return this;
        }
        int[] iArrCreateExt = hh.h.createExt();
        int[] iArrCreate = hh.h.create();
        int[] iArrCreate2 = hh.h.create();
        j0.square(iArr, iArrCreate, iArrCreateExt);
        j0.multiply(iArrCreate, iArr, iArrCreate, iArrCreateExt);
        j0.squareN(iArrCreate, 2, iArrCreate2, iArrCreateExt);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2, iArrCreateExt);
        j0.squareN(iArrCreate2, 4, iArrCreate, iArrCreateExt);
        j0.multiply(iArrCreate, iArrCreate2, iArrCreate, iArrCreateExt);
        j0.squareN(iArrCreate, 8, iArrCreate2, iArrCreateExt);
        j0.multiply(iArrCreate2, iArrCreate, iArrCreate2, iArrCreateExt);
        j0.squareN(iArrCreate2, 16, iArrCreate, iArrCreateExt);
        j0.multiply(iArrCreate, iArrCreate2, iArrCreate, iArrCreateExt);
        j0.squareN(iArrCreate, 32, iArrCreate, iArrCreateExt);
        j0.multiply(iArrCreate, iArr, iArrCreate, iArrCreateExt);
        j0.squareN(iArrCreate, 96, iArrCreate, iArrCreateExt);
        j0.multiply(iArrCreate, iArr, iArrCreate, iArrCreateExt);
        j0.squareN(iArrCreate, 94, iArrCreate, iArrCreateExt);
        j0.square(iArrCreate, iArrCreate2, iArrCreateExt);
        if (hh.h.eq(iArr, iArrCreate2)) {
            return new k0(iArrCreate);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.h.create();
        j0.square(this.f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.h.create();
        j0.subtract(this.f35641x, ((k0) fVar).f35641x, iArrCreate);
        return new k0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.h.getBit(this.f35641x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.h.toBigInteger(this.f35641x);
    }

    public k0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f35641x = j0.fromBigInteger(bigInteger);
    }

    public k0(int[] iArr) {
        this.f35641x = iArr;
    }
}
