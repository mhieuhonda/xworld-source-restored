package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class s0 extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35699x;

    public s0() {
        this.f35699x = hh.n.create(17);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(17);
        r0.add(this.f35699x, ((s0) fVar).f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.n.create(17);
        r0.addOne(this.f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(17);
        r0.inv(((s0) fVar).f35699x, iArrCreate);
        r0.multiply(iArrCreate, this.f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s0) {
            return hh.n.eq(17, this.f35699x, ((s0) obj).f35699x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP521R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35699x, 0, 17);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.n.create(17);
        r0.inv(this.f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.n.isOne(17, this.f35699x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.n.isZero(17, this.f35699x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(17);
        r0.multiply(this.f35699x, ((s0) fVar).f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.n.create(17);
        r0.negate(this.f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35699x;
        if (hh.n.isZero(17, iArr) || hh.n.isOne(17, iArr)) {
            return this;
        }
        int[] iArrCreate = hh.n.create(33);
        int[] iArrCreate2 = hh.n.create(17);
        int[] iArrCreate3 = hh.n.create(17);
        r0.squareN(iArr, 519, iArrCreate2, iArrCreate);
        r0.square(iArrCreate2, iArrCreate3, iArrCreate);
        if (hh.n.eq(17, iArr, iArrCreate3)) {
            return new s0(iArrCreate2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.n.create(17);
        r0.square(this.f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.n.create(17);
        r0.subtract(this.f35699x, ((s0) fVar).f35699x, iArrCreate);
        return new s0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.n.getBit(this.f35699x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.n.toBigInteger(17, this.f35699x);
    }

    public s0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f35699x = r0.fromBigInteger(bigInteger);
    }

    public s0(int[] iArr) {
        this.f35699x = iArr;
    }
}
