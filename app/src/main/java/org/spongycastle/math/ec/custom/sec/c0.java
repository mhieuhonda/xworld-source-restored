package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends org.spongycastle.math.ec.e {
    public static final BigInteger Q = a0.f36977q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36988x;

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f36988x = b0.fromBigInteger(bigInteger);
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        b0.multiply(iArr5, iArr3, iArr7);
        b0.multiply(iArr7, iArr, iArr7);
        b0.multiply(iArr4, iArr2, iArr6);
        b0.add(iArr6, iArr7, iArr6);
        b0.multiply(iArr4, iArr3, iArr7);
        tl.f.copy(iArr6, iArr4);
        b0.multiply(iArr5, iArr2, iArr5);
        b0.add(iArr5, iArr7, iArr5);
        b0.square(iArr5, iArr6);
        b0.multiply(iArr6, iArr, iArr6);
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        tl.f.copy(iArr, iArr4);
        int[] iArrCreate = tl.f.create();
        int[] iArrCreate2 = tl.f.create();
        for (int i10 = 0; i10 < 7; i10++) {
            tl.f.copy(iArr2, iArrCreate);
            tl.f.copy(iArr3, iArrCreate2);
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
        b0.reduce32(tl.m.shiftUpBits(7, iArr3, 2, 0), iArr3);
    }

    public static boolean d(int[] iArr) {
        int[] iArrCreate = tl.f.create();
        int[] iArrCreate2 = tl.f.create();
        tl.f.copy(iArr, iArrCreate);
        for (int i10 = 0; i10 < 7; i10++) {
            tl.f.copy(iArrCreate, iArrCreate2);
            b0.squareN(iArrCreate, 1 << i10, iArrCreate);
            b0.multiply(iArrCreate, iArrCreate2, iArrCreate);
        }
        b0.squareN(iArrCreate, 95, iArrCreate);
        return tl.f.isOne(iArrCreate);
    }

    public static boolean e(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = tl.f.create();
        tl.f.copy(iArr2, iArrCreate);
        int[] iArrCreate2 = tl.f.create();
        iArrCreate2[0] = 1;
        int[] iArrCreate3 = tl.f.create();
        b(iArr, iArrCreate, iArrCreate2, iArrCreate3, iArr3);
        int[] iArrCreate4 = tl.f.create();
        int[] iArrCreate5 = tl.f.create();
        for (int i10 = 1; i10 < 96; i10++) {
            tl.f.copy(iArrCreate, iArrCreate4);
            tl.f.copy(iArrCreate2, iArrCreate5);
            c(iArrCreate, iArrCreate2, iArrCreate3, iArr3);
            if (tl.f.isZero(iArrCreate)) {
                tl.b.invert(b0.f36982a, iArrCreate5, iArr3);
                b0.multiply(iArr3, iArrCreate4, iArr3);
                return true;
            }
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e add(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        b0.add(this.f36988x, ((c0) eVar).f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e addOne() {
        int[] iArrCreate = tl.f.create();
        b0.addOne(this.f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e divide(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        tl.b.invert(b0.f36982a, ((c0) eVar).f36988x, iArrCreate);
        b0.multiply(iArrCreate, this.f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            return tl.f.eq(this.f36988x, ((c0) obj).f36988x);
        }
        return false;
    }

    @Override // org.spongycastle.math.ec.e
    public String getFieldName() {
        return "SecP224R1Field";
    }

    @Override // org.spongycastle.math.ec.e
    public int getFieldSize() {
        return Q.bitLength();
    }

    public int hashCode() {
        return Q.hashCode() ^ org.spongycastle.util.a.hashCode(this.f36988x, 0, 7);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e invert() {
        int[] iArrCreate = tl.f.create();
        tl.b.invert(b0.f36982a, this.f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isOne() {
        return tl.f.isOne(this.f36988x);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean isZero() {
        return tl.f.isZero(this.f36988x);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e multiply(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        b0.multiply(this.f36988x, ((c0) eVar).f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e negate() {
        int[] iArrCreate = tl.f.create();
        b0.negate(this.f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e sqrt() {
        int[] iArr = this.f36988x;
        if (tl.f.isZero(iArr) || tl.f.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = tl.f.create();
        b0.negate(iArr, iArrCreate);
        int[] iArrRandom = tl.b.random(b0.f36982a);
        int[] iArrCreate2 = tl.f.create();
        if (!d(iArr)) {
            return null;
        }
        while (!e(iArrCreate, iArrRandom, iArrCreate2)) {
            b0.addOne(iArrRandom, iArrRandom);
        }
        b0.square(iArrCreate2, iArrRandom);
        if (tl.f.eq(iArr, iArrRandom)) {
            return new c0(iArrCreate2);
        }
        return null;
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e square() {
        int[] iArrCreate = tl.f.create();
        b0.square(this.f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public org.spongycastle.math.ec.e subtract(org.spongycastle.math.ec.e eVar) {
        int[] iArrCreate = tl.f.create();
        b0.subtract(this.f36988x, ((c0) eVar).f36988x, iArrCreate);
        return new c0(iArrCreate);
    }

    @Override // org.spongycastle.math.ec.e
    public boolean testBitZero() {
        return tl.f.getBit(this.f36988x, 0) == 1;
    }

    @Override // org.spongycastle.math.ec.e
    public BigInteger toBigInteger() {
        return tl.f.toBigInteger(this.f36988x);
    }

    public c0() {
        this.f36988x = tl.f.create();
    }

    public c0(int[] iArr) {
        this.f36988x = iArr;
    }
}
