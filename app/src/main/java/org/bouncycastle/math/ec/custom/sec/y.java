package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class y extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35736a = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35737x;

    public y() {
        this.f35737x = hh.g.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        x.add(this.f35737x, ((y) fVar).f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.g.create();
        x.addOne(this.f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        x.inv(((y) fVar).f35737x, iArrCreate);
        x.multiply(iArrCreate, this.f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            return hh.g.eq(this.f35737x, ((y) obj).f35737x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP224K1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35737x, 0, 7);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.g.create();
        x.inv(this.f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.g.isOne(this.f35737x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.g.isZero(this.f35737x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        x.multiply(this.f35737x, ((y) fVar).f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.g.create();
        x.negate(this.f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35737x;
        if (hh.g.isZero(iArr) || hh.g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.g.create();
        x.square(iArr, iArrCreate);
        x.multiply(iArrCreate, iArr, iArrCreate);
        x.square(iArrCreate, iArrCreate);
        x.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = hh.g.create();
        x.square(iArrCreate, iArrCreate2);
        x.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = hh.g.create();
        x.squareN(iArrCreate2, 4, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        int[] iArrCreate4 = hh.g.create();
        x.squareN(iArrCreate3, 3, iArrCreate4);
        x.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        x.squareN(iArrCreate4, 8, iArrCreate4);
        x.multiply(iArrCreate4, iArrCreate3, iArrCreate4);
        x.squareN(iArrCreate4, 4, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        x.squareN(iArrCreate3, 19, iArrCreate2);
        x.multiply(iArrCreate2, iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = hh.g.create();
        x.squareN(iArrCreate2, 42, iArrCreate5);
        x.multiply(iArrCreate5, iArrCreate2, iArrCreate5);
        x.squareN(iArrCreate5, 23, iArrCreate2);
        x.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        x.squareN(iArrCreate2, 84, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate5, iArrCreate3);
        x.squareN(iArrCreate3, 20, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate4, iArrCreate3);
        x.squareN(iArrCreate3, 3, iArrCreate3);
        x.multiply(iArrCreate3, iArr, iArrCreate3);
        x.squareN(iArrCreate3, 2, iArrCreate3);
        x.multiply(iArrCreate3, iArr, iArrCreate3);
        x.squareN(iArrCreate3, 4, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        x.square(iArrCreate3, iArrCreate3);
        x.square(iArrCreate3, iArrCreate5);
        if (hh.g.eq(iArr, iArrCreate5)) {
            return new y(iArrCreate3);
        }
        x.multiply(iArrCreate3, f35736a, iArrCreate3);
        x.square(iArrCreate3, iArrCreate5);
        if (hh.g.eq(iArr, iArrCreate5)) {
            return new y(iArrCreate3);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.g.create();
        x.square(this.f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        x.subtract(this.f35737x, ((y) fVar).f35737x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.g.getBit(this.f35737x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.g.toBigInteger(this.f35737x);
    }

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f35737x = x.fromBigInteger(bigInteger);
    }

    public y(int[] iArr) {
        this.f35737x = iArr;
    }
}
