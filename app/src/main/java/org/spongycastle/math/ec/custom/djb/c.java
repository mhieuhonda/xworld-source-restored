package org.spongycastle.math.ec.custom.djb;

import java.math.BigInteger;
import org.spongycastle.math.ec.e;
import tl.g;

/* JADX INFO: loaded from: classes7.dex */
public class c extends e {
    public static final BigInteger Q = a.f36967q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f36970a = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36971x;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f36971x = b.fromBigInteger(bigInteger);
    }

    @Override // org.spongycastle.math.ec.e
    public e add(e eVar) {
        int[] iArrCreate = g.create();
        b.add(this.f36971x, ((c) eVar).f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e addOne() {
        int[] iArrCreate = g.create();
        b.addOne(this.f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e divide(e eVar) {
        int[] iArrCreate = g.create();
        tl.b.invert(b.f36968a, ((c) eVar).f36971x, iArrCreate);
        b.multiply(iArrCreate, this.f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return g.eq(this.f36971x, ((c) obj).f36971x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "Curve25519Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f36971x, 0, 8);
    }

    @Override // org.spongycastle.math.ec.e
    public e invert() {
        int[] iArrCreate = g.create();
        tl.b.invert(b.f36968a, this.f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return g.isOne(this.f36971x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return g.isZero(this.f36971x);
    }

    @Override // org.spongycastle.math.ec.e
    public e multiply(e eVar) {
        int[] iArrCreate = g.create();
        b.multiply(this.f36971x, ((c) eVar).f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e negate() {
        int[] iArrCreate = g.create();
        b.negate(this.f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e sqrt() {
        int[] iArr = this.f36971x;
        if (g.isZero(iArr) || g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = g.create();
        b.square(iArr, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        b.square(iArrCreate, iArrCreate);
        b.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = g.create();
        b.square(iArrCreate, iArrCreate2);
        b.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = g.create();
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
        if (g.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate);
        }
        b.multiply(iArrCreate, f36970a, iArrCreate);
        b.square(iArrCreate, iArrCreate2);
        if (g.eq(iArr, iArrCreate2)) {
            return new c(iArrCreate);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public e square() {
        int[] iArrCreate = g.create();
        b.square(this.f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public e subtract(e eVar) {
        int[] iArrCreate = g.create();
        b.subtract(this.f36971x, ((c) eVar).f36971x, iArrCreate);
        return new c(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return g.getBit(this.f36971x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return g.toBigInteger(this.f36971x);
    }

    public c() {
        this.f36971x = g.create();
    }

    public c(int[] iArr) {
        this.f36971x = iArr;
    }
}
