package org.bouncycastle.math.ec.custom.djb;

import hh.h;
import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f.b {
    public static final BigInteger Q = h.toBigInteger(b.f35545a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35547a = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35548x;

    public c() {
        this.f35548x = h.create();
    }

    @Override // org.bouncycastle.math.ec.f
    public f add(f fVar) {
        int[] iArrCreate = h.create();
        b.add(this.f35548x, ((c) fVar).f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f addOne() {
        int[] iArrCreate = h.create();
        b.addOne(this.f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f divide(f fVar) {
        int[] iArrCreate = h.create();
        b.inv(((c) fVar).f35548x, iArrCreate);
        b.multiply(iArrCreate, this.f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return h.eq(this.f35548x, ((c) obj).f35548x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "Curve25519Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35548x, 0, 8);
    }

    @Override // org.bouncycastle.math.ec.f
    public f invert() {
        int[] iArrCreate = h.create();
        b.inv(this.f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return h.isOne(this.f35548x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return h.isZero(this.f35548x);
    }

    @Override // org.bouncycastle.math.ec.f
    public f multiply(f fVar) {
        int[] iArrCreate = h.create();
        b.multiply(this.f35548x, ((c) fVar).f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f negate() {
        int[] iArrCreate = h.create();
        b.negate(this.f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f sqrt() {
        int[] iArr = this.f35548x;
        if (h.isZero(iArr) || h.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = h.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        b.square(iArrCreate, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = h.create();
        b.square(iArrCreate, iArrCreate2);
        b.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = h.create();
        b.squareN(iArrCreate2, 3, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        b.squareN(iArrCreate3, 4, iArrCreate);
        b.multiply(iArrCreate, iArrCreate2, iArrCreate);
        b.squareN(iArrCreate, 4, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        b.squareN(iArrCreate3, 15, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        b.squareN(iArrCreate2, 30, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        b.squareN(iArrCreate3, 60, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        b.squareN(iArrCreate2, 11, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        b.squareN(iArrCreate3, 120, iArrCreate);
        b.multiply(iArrCreate, iArrCreate2, iArrCreate);
        b.square(iArrCreate, iArrCreate);
        b.square(iArrCreate, iArrCreate2);
        if (h.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate);
        }
        b.multiply(iArrCreate, f35547a, iArrCreate);
        b.square(iArrCreate, iArrCreate2);
        if (h.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public f square() {
        int[] iArrCreate = h.create();
        b.square(this.f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public f subtract(f fVar) {
        int[] iArrCreate = h.create();
        b.subtract(this.f35548x, ((c) fVar).f35548x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return h.getBit(this.f35548x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return h.toBigInteger(this.f35548x);
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f35548x = b.fromBigInteger(bigInteger);
    }

    public c(int[] iArr) {
        this.f35548x = iArr;
    }
}
