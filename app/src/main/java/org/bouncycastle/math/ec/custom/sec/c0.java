package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends f.b {
    public static final BigInteger Q = new BigInteger(1, org.bouncycastle.util.encoders.d.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35577x;

    public c0() {
        this.f35577x = hh.g.create();
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        b0.multiply(iArr5, iArr3, iArr7);
        b0.multiply(iArr7, iArr, iArr7);
        b0.multiply(iArr4, iArr2, iArr6);
        b0.add(iArr6, iArr7, iArr6);
        b0.multiply(iArr4, iArr3, iArr7);
        hh.g.copy(iArr6, iArr4);
        b0.multiply(iArr5, iArr2, iArr5);
        b0.add(iArr5, iArr7, iArr5);
        b0.square(iArr5, iArr6);
        b0.multiply(iArr6, iArr, iArr6);
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        hh.g.copy(iArr, iArr4);
        int[] iArrCreate = hh.g.create();
        int[] iArrCreate2 = hh.g.create();
        for (int i10 = 0; i10 < 7; i10++) {
            hh.g.copy(iArr2, iArrCreate);
            hh.g.copy(iArr3, iArrCreate2);
            int i11 = 1 << i10;
            while (true) {
                i11--;
                if (i11 >= 0) {
                    c(iArr2, iArr3, iArr4, iArr5);
                }
            }
            a(iArr, iArrCreate, iArrCreate2, iArr2, iArr3, iArr4, iArr5);
        }
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        b0.multiply(iArr2, iArr, iArr2);
        b0.twice(iArr2, iArr2);
        b0.square(iArr, iArr4);
        b0.add(iArr3, iArr4, iArr);
        b0.multiply(iArr3, iArr4, iArr3);
        b0.reduce32(hh.n.shiftUpBits(7, iArr3, 2, 0), iArr3);
    }

    public static boolean d(int[] iArr) {
        int[] iArrCreate = hh.g.create();
        int[] iArrCreate2 = hh.g.create();
        hh.g.copy(iArr, iArrCreate);
        for (int i10 = 0; i10 < 7; i10++) {
            hh.g.copy(iArrCreate, iArrCreate2);
            b0.squareN(iArrCreate, 1 << i10, iArrCreate);
            b0.multiply(iArrCreate, iArrCreate2, iArrCreate);
        }
        b0.squareN(iArrCreate, 95, iArrCreate);
        return hh.g.isOne(iArrCreate);
    }

    public static boolean e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = hh.g.create();
        hh.g.copy(iArr2, iArrCreate);
        int[] iArrCreate2 = hh.g.create();
        iArrCreate2[0] = 1;
        int[] iArrCreate3 = hh.g.create();
        b(iArr, iArrCreate, iArrCreate2, iArrCreate3, iArr3);
        int[] iArrCreate4 = hh.g.create();
        int[] iArrCreate5 = hh.g.create();
        for (int i10 = 1; i10 < 96; i10++) {
            hh.g.copy(iArrCreate, iArrCreate4);
            hh.g.copy(iArrCreate2, iArrCreate5);
            c(iArrCreate, iArrCreate2, iArrCreate3, iArr3);
            if (hh.g.isZero(iArrCreate)) {
                b0.inv(iArrCreate5, iArr3);
                b0.multiply(iArr3, iArrCreate4, iArr3);
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f add(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        b0.add(this.f35577x, ((c0) fVar).f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f addOne() {
        int[] iArrCreate = hh.g.create();
        b0.addOne(this.f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f divide(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        b0.inv(((c0) fVar).f35577x, iArrCreate);
        b0.multiply(iArrCreate, this.f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            return hh.g.eq(this.f35577x, ((c0) obj).f35577x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.f
    public String getFieldName() {
        return "SecP224R1Field";
    }

    @Override // org.bouncycastle.math.ec.f
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.bouncycastle.util.a.hashCode(this.f35577x, 0, 7);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f invert() {
        int[] iArrCreate = hh.g.create();
        b0.inv(this.f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isOne() {
        return hh.g.isOne(this.f35577x);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean isZero() {
        return hh.g.isZero(this.f35577x);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f multiply(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        b0.multiply(this.f35577x, ((c0) fVar).f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f negate() {
        int[] iArrCreate = hh.g.create();
        b0.negate(this.f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f sqrt() {
        int[] iArr = this.f35577x;
        if (hh.g.isZero(iArr) || hh.g.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = hh.g.create();
        b0.negate(iArr, iArrCreate);
        int[] iArrRandom = hh.c.random(b0.f35571a);
        int[] iArrCreate2 = hh.g.create();
        if (!d(iArr)) {
            return null;
        }
        while (!e(iArrCreate, iArrRandom, iArrCreate2)) {
            b0.addOne(iArrRandom, iArrRandom);
        }
        b0.square(iArrCreate2, iArrRandom);
        if (hh.g.eq(iArr, iArrRandom)) {
            return new c0(iArrCreate2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f square() {
        int[] iArrCreate = hh.g.create();
        b0.square(this.f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public org.bouncycastle.math.ec.f subtract(org.bouncycastle.math.ec.f fVar) {
        int[] iArrCreate = hh.g.create();
        b0.subtract(this.f35577x, ((c0) fVar).f35577x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.bouncycastle.math.ec.f
    public boolean testBitZero() {
        return hh.g.getBit(this.f35577x, 0) == 1;
    }

    @Override // org.bouncycastle.math.ec.f
    public BigInteger toBigInteger() {
        return hh.g.toBigInteger(this.f35577x);
    }

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f35577x = b0.fromBigInteger(bigInteger);
    }

    public c0(int[] iArr) {
        this.f35577x = iArr;
    }
}
