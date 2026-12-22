package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class y extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = w.f37039q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f37043a = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f37044x;

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f37044x = x.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        x.add(this.f37044x, ((y) eVar).f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.f.create();
        x.addOne(this.f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        tl.b.invert(x.f37040a, ((y) eVar).f37044x, iArrCreate);
        x.multiply(iArrCreate, this.f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            return tl.f.eq(this.f37044x, ((y) obj).f37044x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP224K1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f37044x, 0, 7);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.f.create();
        tl.b.invert(x.f37040a, this.f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.f.isOne(this.f37044x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.f.isZero(this.f37044x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        x.multiply(this.f37044x, ((y) eVar).f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.f.create();
        x.negate(this.f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f37044x;
        if (tl.f.isZero(iArr) || tl.f.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.f.create();
        x.square(iArr, iArrCreate);
        x.multiply(iArrCreate, iArr, iArrCreate);
        x.square(iArrCreate, iArrCreate);
        x.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = tl.f.create();
        x.square(iArrCreate, iArrCreate2);
        x.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = tl.f.create();
        x.squareN(iArrCreate2, 4, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        int[] iArrCreate4 = tl.f.create();
        x.squareN(iArrCreate3, 3, iArrCreate4);
        x.multiply(iArrCreate4, iArrCreate, iArrCreate4);
        x.squareN(iArrCreate4, 8, iArrCreate4);
        x.multiply(iArrCreate4, iArrCreate3, iArrCreate4);
        x.squareN(iArrCreate4, 4, iArrCreate3);
        x.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        x.squareN(iArrCreate3, 19, iArrCreate2);
        x.multiply(iArrCreate2, iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = tl.f.create();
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
        if (tl.f.eq(iArr, iArrCreate5)) {
            return new y(iArrCreate3);
        }
        x.multiply(iArrCreate3, f37043a, iArrCreate3);
        x.square(iArrCreate3, iArrCreate5);
        if (tl.f.eq(iArr, iArrCreate5)) {
            return new y(iArrCreate3);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.f.create();
        x.square(this.f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        x.subtract(this.f37044x, ((y) eVar).f37044x, iArrCreate);
        return new y(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.f.getBit(this.f37044x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.f.toBigInteger(this.f37044x);
    }

    public y() {
        this.f37044x = tl.f.create();
    }

    public y(int[] iArr) {
        this.f37044x = iArr;
    }
}
