package org.spongycastle.math.ec.custom.gm;

import java.math.BigInteger;
import org.spongycastle.math.ec.e;
import tl.g;

/* JADX INFO: loaded from: classes7.dex */
public class c extends e {
    public static final BigInteger Q = a.f36972q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36975x;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f36975x = b.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public e add(e eVar) {
        int[] iArrCreate = g.create();
        b.add(this.f36975x, ((c) eVar).f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e addOne() {
        int[] iArrCreate = g.create();
        b.addOne(this.f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e divide(e eVar) {
        int[] iArrCreate = g.create();
        tl.b.invert(b.f36973a, ((c) eVar).f36975x, iArrCreate);
        b.multiply(iArrCreate, this.f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return g.eq(this.f36975x, ((c) obj).f36975x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SM2P256V1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f36975x, 0, 8);
    }

    @Override // org.spongycastle.math.ec.e
    public e invert() {
        int[] iArrCreate = g.create();
        tl.b.invert(b.f36973a, this.f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return g.isOne(this.f36975x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return g.isZero(this.f36975x);
    }

    @Override // org.spongycastle.math.ec.e
    public e multiply(e eVar) {
        int[] iArrCreate = g.create();
        b.multiply(this.f36975x, ((c) eVar).f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e negate() {
        int[] iArrCreate = g.create();
        b.negate(this.f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e sqrt() {
        int[] iArr = this.f36975x;
        if (g.isZero(iArr) || g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = g.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = g.create();
        b.squareN(iArrCreate, 2, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        int[] iArrCreate3 = g.create();
        b.squareN(iArrCreate2, 2, iArrCreate3);
        b.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        b.squareN(iArrCreate3, 6, iArrCreate);
        b.multiply(iArrCreate, iArrCreate3, iArrCreate);
        int[] iArrCreate4 = g.create();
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
        if (g.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate4);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public e square() {
        int[] iArrCreate = g.create();
        b.square(this.f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e subtract(e eVar) {
        int[] iArrCreate = g.create();
        b.subtract(this.f36975x, ((c) eVar).f36975x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return g.getBit(this.f36975x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return g.toBigInteger(this.f36975x);
    }

    public c() {
        this.f36975x = g.create();
    }

    public c(int[] iArr) {
        this.f36975x = iArr;
    }
}
