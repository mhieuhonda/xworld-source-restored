package org.spongycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements c {

    public static class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BigInteger f37061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BigInteger f37062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger f37063c;

        public b(BigInteger bigInteger, BigInteger bigInteger2) {
            this(bigInteger, a(bigInteger), bigInteger2);
        }

        public static BigInteger a(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return c.ONE.shiftLeft(iBitLength).subtract(bigInteger);
        }

        @Override // org.spongycastle.math.ec.e
        public e add(e eVar) {
            return new b(this.f37061a, this.f37062b, modAdd(this.f37063c, eVar.toBigInteger()));
        }

        @Override // org.spongycastle.math.ec.e
        public e addOne() {
            BigInteger bigIntegerAdd = this.f37063c.add(c.ONE);
            if (bigIntegerAdd.compareTo(this.f37061a) == 0) {
                bigIntegerAdd = c.ZERO;
            }
            return new b(this.f37061a, this.f37062b, bigIntegerAdd);
        }

        public final e b(e eVar) {
            if (eVar.square().equals(this)) {
                return eVar;
            }
            return null;
        }

        public final BigInteger[] c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerModMult = c.ONE;
            BigInteger bigIntegerModReduce = bigInteger;
            BigInteger bigIntegerModMult2 = bigIntegerModMult;
            BigInteger bigIntegerModReduce2 = c.TWO;
            BigInteger bigIntegerModMult3 = bigIntegerModMult2;
            for (int i10 = iBitLength - 1; i10 >= lowestSetBit + 1; i10--) {
                bigIntegerModMult = modMult(bigIntegerModMult, bigIntegerModMult3);
                if (bigInteger3.testBit(i10)) {
                    bigIntegerModMult3 = modMult(bigIntegerModMult, bigInteger2);
                    bigIntegerModMult2 = modMult(bigIntegerModMult2, bigIntegerModReduce);
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce).subtract(bigIntegerModMult3.shiftLeft(1)));
                } else {
                    BigInteger bigIntegerModReduce3 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult));
                    BigInteger bigIntegerModReduce4 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult.shiftLeft(1)));
                    bigIntegerModReduce = bigIntegerModReduce4;
                    bigIntegerModMult2 = bigIntegerModReduce3;
                    bigIntegerModMult3 = bigIntegerModMult;
                }
            }
            BigInteger bigIntegerModMult4 = modMult(bigIntegerModMult, bigIntegerModMult3);
            BigInteger bigIntegerModMult5 = modMult(bigIntegerModMult4, bigInteger2);
            BigInteger bigIntegerModReduce5 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult4));
            BigInteger bigIntegerModReduce6 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult4)));
            BigInteger bigIntegerModMult6 = modMult(bigIntegerModMult4, bigIntegerModMult5);
            for (int i11 = 1; i11 <= lowestSetBit; i11++) {
                bigIntegerModReduce5 = modMult(bigIntegerModReduce5, bigIntegerModReduce6);
                bigIntegerModReduce6 = modReduce(bigIntegerModReduce6.multiply(bigIntegerModReduce6).subtract(bigIntegerModMult6.shiftLeft(1)));
                bigIntegerModMult6 = modMult(bigIntegerModMult6, bigIntegerModMult6);
            }
            return new BigInteger[]{bigIntegerModReduce5, bigIntegerModReduce6};
        }

        @Override // org.spongycastle.math.ec.e
        public e divide(e eVar) {
            return new b(this.f37061a, this.f37062b, modMult(this.f37063c, modInverse(eVar.toBigInteger())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f37061a.equals(bVar.f37061a) && this.f37063c.equals(bVar.f37063c);
        }

        @Override // org.spongycastle.math.ec.e
        public String getFieldName() {
            return "Fp";
        }

        @Override // org.spongycastle.math.ec.e
        public int getFieldSize() {
            return this.f37061a.bitLength();
        }

        public BigInteger getQ() {
            return this.f37061a;
        }

        public int hashCode() {
            return this.f37061a.hashCode() ^ this.f37063c.hashCode();
        }

        @Override // org.spongycastle.math.ec.e
        public e invert() {
            return new b(this.f37061a, this.f37062b, modInverse(this.f37063c));
        }

        public BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f37061a) >= 0 ? bigIntegerAdd.subtract(this.f37061a) : bigIntegerAdd;
        }

        public BigInteger modDouble(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f37061a) >= 0 ? bigIntegerShiftLeft.subtract(this.f37061a) : bigIntegerShiftLeft;
        }

        public BigInteger modHalf(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f37061a.add(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modHalfAbs(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f37061a.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modInverse(BigInteger bigInteger) {
            int fieldSize = getFieldSize();
            int i10 = (fieldSize + 31) >> 5;
            int[] iArrFromBigInteger = tl.m.fromBigInteger(fieldSize, this.f37061a);
            int[] iArrFromBigInteger2 = tl.m.fromBigInteger(fieldSize, bigInteger);
            int[] iArrCreate = tl.m.create(i10);
            tl.b.invert(iArrFromBigInteger, iArrFromBigInteger2, iArrCreate);
            return tl.m.toBigInteger(i10, iArrCreate);
        }

        public BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        public BigInteger modReduce(BigInteger bigInteger) {
            if (this.f37062b == null) {
                return bigInteger.mod(this.f37061a);
            }
            boolean z10 = bigInteger.signum() < 0;
            if (z10) {
                bigInteger = bigInteger.abs();
            }
            int iBitLength = this.f37061a.bitLength();
            boolean zEquals = this.f37062b.equals(c.ONE);
            while (bigInteger.bitLength() > iBitLength + 1) {
                BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                if (!zEquals) {
                    bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.f37062b);
                }
                bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
            }
            while (bigInteger.compareTo(this.f37061a) >= 0) {
                bigInteger = bigInteger.subtract(this.f37061a);
            }
            return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.f37061a.subtract(bigInteger);
        }

        public BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f37061a) : bigIntegerSubtract;
        }

        @Override // org.spongycastle.math.ec.e
        public e multiply(e eVar) {
            return new b(this.f37061a, this.f37062b, modMult(this.f37063c, eVar.toBigInteger()));
        }

        @Override // org.spongycastle.math.ec.e
        public e multiplyMinusProduct(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f37063c;
            BigInteger bigInteger2 = eVar.toBigInteger();
            BigInteger bigInteger3 = eVar2.toBigInteger();
            BigInteger bigInteger4 = eVar3.toBigInteger();
            return new b(this.f37061a, this.f37062b, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.spongycastle.math.ec.e
        public e multiplyPlusProduct(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f37063c;
            BigInteger bigInteger2 = eVar.toBigInteger();
            BigInteger bigInteger3 = eVar2.toBigInteger();
            BigInteger bigInteger4 = eVar3.toBigInteger();
            return new b(this.f37061a, this.f37062b, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.spongycastle.math.ec.e
        public e negate() {
            if (this.f37063c.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f37061a;
            return new b(bigInteger, this.f37062b, bigInteger.subtract(this.f37063c));
        }

        @Override // org.spongycastle.math.ec.e
        public e sqrt() {
            if (isZero() || isOne()) {
                return this;
            }
            if (!this.f37061a.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.f37061a.testBit(1)) {
                BigInteger bigIntegerAdd = this.f37061a.shiftRight(2).add(c.ONE);
                BigInteger bigInteger = this.f37061a;
                return b(new b(bigInteger, this.f37062b, this.f37063c.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.f37061a.testBit(2)) {
                BigInteger bigIntegerModPow = this.f37063c.modPow(this.f37061a.shiftRight(3), this.f37061a);
                BigInteger bigIntegerModMult = modMult(bigIntegerModPow, this.f37063c);
                if (modMult(bigIntegerModMult, bigIntegerModPow).equals(c.ONE)) {
                    return b(new b(this.f37061a, this.f37062b, bigIntegerModMult));
                }
                return b(new b(this.f37061a, this.f37062b, modMult(bigIntegerModMult, c.TWO.modPow(this.f37061a.shiftRight(2), this.f37061a))));
            }
            BigInteger bigIntegerShiftRight = this.f37061a.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.f37063c.modPow(bigIntegerShiftRight, this.f37061a);
            BigInteger bigInteger2 = c.ONE;
            if (!bigIntegerModPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.f37063c;
            BigInteger bigIntegerModDouble = modDouble(modDouble(bigInteger3));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger2);
            BigInteger bigIntegerSubtract = this.f37061a.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.f37061a.bitLength(), random);
                if (bigInteger4.compareTo(this.f37061a) < 0 && modReduce(bigInteger4.multiply(bigInteger4).subtract(bigIntegerModDouble)).modPow(bigIntegerShiftRight, this.f37061a).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrC = c(bigInteger4, bigInteger3, bigIntegerAdd2);
                    BigInteger bigInteger5 = bigIntegerArrC[0];
                    BigInteger bigInteger6 = bigIntegerArrC[1];
                    if (modMult(bigInteger6, bigInteger6).equals(bigIntegerModDouble)) {
                        return new b(this.f37061a, this.f37062b, modHalfAbs(bigInteger6));
                    }
                    if (!bigInteger5.equals(c.ONE) && !bigInteger5.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // org.spongycastle.math.ec.e
        public e square() {
            BigInteger bigInteger = this.f37061a;
            BigInteger bigInteger2 = this.f37062b;
            BigInteger bigInteger3 = this.f37063c;
            return new b(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // org.spongycastle.math.ec.e
        public e squareMinusProduct(e eVar, e eVar2) {
            BigInteger bigInteger = this.f37063c;
            BigInteger bigInteger2 = eVar.toBigInteger();
            BigInteger bigInteger3 = eVar2.toBigInteger();
            return new b(this.f37061a, this.f37062b, modReduce(bigInteger.multiply(bigInteger).subtract(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.spongycastle.math.ec.e
        public e squarePlusProduct(e eVar, e eVar2) {
            BigInteger bigInteger = this.f37063c;
            BigInteger bigInteger2 = eVar.toBigInteger();
            BigInteger bigInteger3 = eVar2.toBigInteger();
            return new b(this.f37061a, this.f37062b, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.spongycastle.math.ec.e
        public e subtract(e eVar) {
            return new b(this.f37061a, this.f37062b, modSubtract(this.f37063c, eVar.toBigInteger()));
        }

        @Override // org.spongycastle.math.ec.e
        public BigInteger toBigInteger() {
            return this.f37063c;
        }

        public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f37061a = bigInteger;
            this.f37062b = bigInteger2;
            this.f37063c = bigInteger3;
        }
    }

    public abstract e add(e eVar);

    public abstract e addOne();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public abstract e divide(e eVar);

    public byte[] getEncoded() {
        return org.spongycastle.util.b.asUnsignedByteArray((getFieldSize() + 7) / 8, toBigInteger());
    }

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract e invert();

    public boolean isOne() {
        return bitLength() == 1;
    }

    public boolean isZero() {
        return toBigInteger().signum() == 0;
    }

    public abstract e multiply(e eVar);

    public e multiplyMinusProduct(e eVar, e eVar2, e eVar3) {
        return multiply(eVar).subtract(eVar2.multiply(eVar3));
    }

    public e multiplyPlusProduct(e eVar, e eVar2, e eVar3) {
        return multiply(eVar).add(eVar2.multiply(eVar3));
    }

    public abstract e negate();

    public abstract e sqrt();

    public abstract e square();

    public e squareMinusProduct(e eVar, e eVar2) {
        return square().subtract(eVar.multiply(eVar2));
    }

    public e squarePlusProduct(e eVar, e eVar2) {
        return square().add(eVar.multiply(eVar2));
    }

    public e squarePow(int i10) {
        e eVarSquare = this;
        for (int i11 = 0; i11 < i10; i11++) {
            eVarSquare = eVarSquare.square();
        }
        return eVarSquare;
    }

    public abstract e subtract(e eVar);

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public abstract BigInteger toBigInteger();

    public String toString() {
        return toBigInteger().toString(16);
    }

    public static class a extends e {
        public static final int GNB = 1;
        public static final int PPB = 3;
        public static final int TPB = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f37059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public m f37060d;

        public a(int i10, int i11, int i12, int i13, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i10) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i12 == 0 && i13 == 0) {
                this.f37057a = 2;
                this.f37059c = new int[]{i11};
            } else {
                if (i12 >= i13) {
                    throw new IllegalArgumentException("k2 must be smaller than k3");
                }
                if (i12 <= 0) {
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                this.f37057a = 3;
                this.f37059c = new int[]{i11, i12, i13};
            }
            this.f37058b = i10;
            this.f37060d = new m(bigInteger);
        }

        public static void checkFieldElements(e eVar, e eVar2) {
            if (!(eVar instanceof a) || !(eVar2 instanceof a)) {
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            a aVar = (a) eVar;
            a aVar2 = (a) eVar2;
            if (aVar.f37057a != aVar2.f37057a) {
                throw new IllegalArgumentException("One of the F2m field elements has incorrect representation");
            }
            if (aVar.f37058b != aVar2.f37058b || !org.spongycastle.util.a.areEqual(aVar.f37059c, aVar2.f37059c)) {
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // org.spongycastle.math.ec.e
        public e add(e eVar) {
            m mVar = (m) this.f37060d.clone();
            mVar.addShiftedByWords(((a) eVar).f37060d, 0);
            return new a(this.f37058b, this.f37059c, mVar);
        }

        @Override // org.spongycastle.math.ec.e
        public e addOne() {
            return new a(this.f37058b, this.f37059c, this.f37060d.addOne());
        }

        @Override // org.spongycastle.math.ec.e
        public int bitLength() {
            return this.f37060d.degree();
        }

        @Override // org.spongycastle.math.ec.e
        public e divide(e eVar) {
            return multiply(eVar.invert());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f37058b == aVar.f37058b && this.f37057a == aVar.f37057a && org.spongycastle.util.a.areEqual(this.f37059c, aVar.f37059c) && this.f37060d.equals(aVar.f37060d);
        }

        @Override // org.spongycastle.math.ec.e
        public String getFieldName() {
            return "F2m";
        }

        @Override // org.spongycastle.math.ec.e
        public int getFieldSize() {
            return this.f37058b;
        }

        public int getK1() {
            return this.f37059c[0];
        }

        public int getK2() {
            int[] iArr = this.f37059c;
            if (iArr.length >= 2) {
                return iArr[1];
            }
            return 0;
        }

        public int getK3() {
            int[] iArr = this.f37059c;
            if (iArr.length >= 3) {
                return iArr[2];
            }
            return 0;
        }

        public int getM() {
            return this.f37058b;
        }

        public int getRepresentation() {
            return this.f37057a;
        }

        public int hashCode() {
            return (this.f37060d.hashCode() ^ this.f37058b) ^ org.spongycastle.util.a.hashCode(this.f37059c);
        }

        @Override // org.spongycastle.math.ec.e
        public e invert() {
            int i10 = this.f37058b;
            int[] iArr = this.f37059c;
            return new a(i10, iArr, this.f37060d.modInverse(i10, iArr));
        }

        @Override // org.spongycastle.math.ec.e
        public boolean isOne() {
            return this.f37060d.isOne();
        }

        @Override // org.spongycastle.math.ec.e
        public boolean isZero() {
            return this.f37060d.isZero();
        }

        @Override // org.spongycastle.math.ec.e
        public e multiply(e eVar) {
            int i10 = this.f37058b;
            int[] iArr = this.f37059c;
            return new a(i10, iArr, this.f37060d.modMultiply(((a) eVar).f37060d, i10, iArr));
        }

        @Override // org.spongycastle.math.ec.e
        public e multiplyMinusProduct(e eVar, e eVar2, e eVar3) {
            return multiplyPlusProduct(eVar, eVar2, eVar3);
        }

        @Override // org.spongycastle.math.ec.e
        public e multiplyPlusProduct(e eVar, e eVar2, e eVar3) {
            m mVar = this.f37060d;
            m mVar2 = ((a) eVar).f37060d;
            m mVar3 = ((a) eVar2).f37060d;
            m mVar4 = ((a) eVar3).f37060d;
            m mVarMultiply = mVar.multiply(mVar2, this.f37058b, this.f37059c);
            m mVarMultiply2 = mVar3.multiply(mVar4, this.f37058b, this.f37059c);
            if (mVarMultiply == mVar || mVarMultiply == mVar2) {
                mVarMultiply = (m) mVarMultiply.clone();
            }
            mVarMultiply.addShiftedByWords(mVarMultiply2, 0);
            mVarMultiply.reduce(this.f37058b, this.f37059c);
            return new a(this.f37058b, this.f37059c, mVarMultiply);
        }

        @Override // org.spongycastle.math.ec.e
        public e negate() {
            return this;
        }

        @Override // org.spongycastle.math.ec.e
        public e sqrt() {
            return (this.f37060d.isZero() || this.f37060d.isOne()) ? this : squarePow(this.f37058b - 1);
        }

        @Override // org.spongycastle.math.ec.e
        public e square() {
            int i10 = this.f37058b;
            int[] iArr = this.f37059c;
            return new a(i10, iArr, this.f37060d.modSquare(i10, iArr));
        }

        @Override // org.spongycastle.math.ec.e
        public e squareMinusProduct(e eVar, e eVar2) {
            return squarePlusProduct(eVar, eVar2);
        }

        @Override // org.spongycastle.math.ec.e
        public e squarePlusProduct(e eVar, e eVar2) {
            m mVar = this.f37060d;
            m mVar2 = ((a) eVar).f37060d;
            m mVar3 = ((a) eVar2).f37060d;
            m mVarSquare = mVar.square(this.f37058b, this.f37059c);
            m mVarMultiply = mVar2.multiply(mVar3, this.f37058b, this.f37059c);
            if (mVarSquare == mVar) {
                mVarSquare = (m) mVarSquare.clone();
            }
            mVarSquare.addShiftedByWords(mVarMultiply, 0);
            mVarSquare.reduce(this.f37058b, this.f37059c);
            return new a(this.f37058b, this.f37059c, mVarSquare);
        }

        @Override // org.spongycastle.math.ec.e
        public e squarePow(int i10) {
            if (i10 < 1) {
                return this;
            }
            int i11 = this.f37058b;
            int[] iArr = this.f37059c;
            return new a(i11, iArr, this.f37060d.modSquareN(i10, i11, iArr));
        }

        @Override // org.spongycastle.math.ec.e
        public e subtract(e eVar) {
            return add(eVar);
        }

        @Override // org.spongycastle.math.ec.e
        public boolean testBitZero() {
            return this.f37060d.testBitZero();
        }

        @Override // org.spongycastle.math.ec.e
        public BigInteger toBigInteger() {
            return this.f37060d.toBigInteger();
        }

        public a(int i10, int i11, BigInteger bigInteger) {
            this(i10, i11, 0, 0, bigInteger);
        }

        public a(int i10, int[] iArr, m mVar) {
            this.f37058b = i10;
            this.f37057a = iArr.length == 1 ? 2 : 3;
            this.f37059c = iArr;
            this.f37060d = mVar;
        }
    }
}
