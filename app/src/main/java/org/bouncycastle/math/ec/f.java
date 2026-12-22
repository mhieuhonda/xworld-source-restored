package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements org.bouncycastle.math.ec.d {

    public static abstract class a extends f {
        public f halfTrace() {
            int fieldSize = getFieldSize();
            if ((fieldSize & 1) == 0) {
                throw new IllegalStateException("Half-trace only defined for odd m");
            }
            int i10 = (fieldSize + 1) >>> 1;
            int iNumberOfLeadingZeros = 31 - org.bouncycastle.util.i.numberOfLeadingZeros(i10);
            f fVarAdd = this;
            int i11 = 1;
            while (iNumberOfLeadingZeros > 0) {
                fVarAdd = fVarAdd.squarePow(i11 << 1).add(fVarAdd);
                iNumberOfLeadingZeros--;
                i11 = i10 >>> iNumberOfLeadingZeros;
                if ((i11 & 1) != 0) {
                    fVarAdd = fVarAdd.squarePow(2).add(this);
                }
            }
            return fVarAdd;
        }

        public boolean hasFastTrace() {
            return false;
        }

        public int trace() {
            int fieldSize = getFieldSize();
            int iNumberOfLeadingZeros = 31 - org.bouncycastle.util.i.numberOfLeadingZeros(fieldSize);
            f fVarAdd = this;
            int i10 = 1;
            while (iNumberOfLeadingZeros > 0) {
                fVarAdd = fVarAdd.squarePow(i10).add(fVarAdd);
                iNumberOfLeadingZeros--;
                i10 = fieldSize >>> iNumberOfLeadingZeros;
                if ((i10 & 1) != 0) {
                    fVarAdd = fVarAdd.square().add(this);
                }
            }
            if (fVarAdd.isZero()) {
                return 0;
            }
            if (fVarAdd.isOne()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }
    }

    public static abstract class b extends f {
    }

    public static class c extends a {
        public static final int GNB = 1;
        public static final int PPB = 3;
        public static final int TPB = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f35775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public o f35776d;

        public c(int i10, int[] iArr, o oVar) {
            this.f35774b = i10;
            this.f35773a = iArr.length == 1 ? 2 : 3;
            this.f35775c = iArr;
            this.f35776d = oVar;
        }

        @Override // org.bouncycastle.math.ec.f
        public f add(f fVar) {
            o oVar = (o) this.f35776d.clone();
            oVar.addShiftedByWords(((c) fVar).f35776d, 0);
            return new c(this.f35774b, this.f35775c, oVar);
        }

        @Override // org.bouncycastle.math.ec.f
        public f addOne() {
            return new c(this.f35774b, this.f35775c, this.f35776d.addOne());
        }

        @Override // org.bouncycastle.math.ec.f
        public int bitLength() {
            return this.f35776d.degree();
        }

        @Override // org.bouncycastle.math.ec.f
        public f divide(f fVar) {
            return multiply(fVar.invert());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f35774b == cVar.f35774b && this.f35773a == cVar.f35773a && org.bouncycastle.util.a.areEqual(this.f35775c, cVar.f35775c) && this.f35776d.equals(cVar.f35776d);
        }

        @Override // org.bouncycastle.math.ec.f
        public String getFieldName() {
            return "F2m";
        }

        @Override // org.bouncycastle.math.ec.f
        public int getFieldSize() {
            return this.f35774b;
        }

        public int getK1() {
            return this.f35775c[0];
        }

        public int getK2() {
            int[] iArr = this.f35775c;
            if (iArr.length >= 2) {
                return iArr[1];
            }
            return 0;
        }

        public int getK3() {
            int[] iArr = this.f35775c;
            if (iArr.length >= 3) {
                return iArr[2];
            }
            return 0;
        }

        public int getM() {
            return this.f35774b;
        }

        public int getRepresentation() {
            return this.f35773a;
        }

        public int hashCode() {
            return (this.f35776d.hashCode() ^ this.f35774b) ^ org.bouncycastle.util.a.hashCode(this.f35775c);
        }

        @Override // org.bouncycastle.math.ec.f
        public f invert() {
            int i10 = this.f35774b;
            int[] iArr = this.f35775c;
            return new c(i10, iArr, this.f35776d.modInverse(i10, iArr));
        }

        @Override // org.bouncycastle.math.ec.f
        public boolean isOne() {
            return this.f35776d.isOne();
        }

        @Override // org.bouncycastle.math.ec.f
        public boolean isZero() {
            return this.f35776d.isZero();
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiply(f fVar) {
            int i10 = this.f35774b;
            int[] iArr = this.f35775c;
            return new c(i10, iArr, this.f35776d.modMultiply(((c) fVar).f35776d, i10, iArr));
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiplyMinusProduct(f fVar, f fVar2, f fVar3) {
            return multiplyPlusProduct(fVar, fVar2, fVar3);
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiplyPlusProduct(f fVar, f fVar2, f fVar3) {
            o oVar = this.f35776d;
            o oVar2 = ((c) fVar).f35776d;
            o oVar3 = ((c) fVar2).f35776d;
            o oVar4 = ((c) fVar3).f35776d;
            o oVarMultiply = oVar.multiply(oVar2, this.f35774b, this.f35775c);
            o oVarMultiply2 = oVar3.multiply(oVar4, this.f35774b, this.f35775c);
            if (oVarMultiply == oVar || oVarMultiply == oVar2) {
                oVarMultiply = (o) oVarMultiply.clone();
            }
            oVarMultiply.addShiftedByWords(oVarMultiply2, 0);
            oVarMultiply.reduce(this.f35774b, this.f35775c);
            return new c(this.f35774b, this.f35775c, oVarMultiply);
        }

        @Override // org.bouncycastle.math.ec.f
        public f negate() {
            return this;
        }

        @Override // org.bouncycastle.math.ec.f
        public f sqrt() {
            return (this.f35776d.isZero() || this.f35776d.isOne()) ? this : squarePow(this.f35774b - 1);
        }

        @Override // org.bouncycastle.math.ec.f
        public f square() {
            int i10 = this.f35774b;
            int[] iArr = this.f35775c;
            return new c(i10, iArr, this.f35776d.modSquare(i10, iArr));
        }

        @Override // org.bouncycastle.math.ec.f
        public f squareMinusProduct(f fVar, f fVar2) {
            return squarePlusProduct(fVar, fVar2);
        }

        @Override // org.bouncycastle.math.ec.f
        public f squarePlusProduct(f fVar, f fVar2) {
            o oVar = this.f35776d;
            o oVar2 = ((c) fVar).f35776d;
            o oVar3 = ((c) fVar2).f35776d;
            o oVarSquare = oVar.square(this.f35774b, this.f35775c);
            o oVarMultiply = oVar2.multiply(oVar3, this.f35774b, this.f35775c);
            if (oVarSquare == oVar) {
                oVarSquare = (o) oVarSquare.clone();
            }
            oVarSquare.addShiftedByWords(oVarMultiply, 0);
            oVarSquare.reduce(this.f35774b, this.f35775c);
            return new c(this.f35774b, this.f35775c, oVarSquare);
        }

        @Override // org.bouncycastle.math.ec.f
        public f squarePow(int i10) {
            if (i10 < 1) {
                return this;
            }
            int i11 = this.f35774b;
            int[] iArr = this.f35775c;
            return new c(i11, iArr, this.f35776d.modSquareN(i10, i11, iArr));
        }

        @Override // org.bouncycastle.math.ec.f
        public f subtract(f fVar) {
            return add(fVar);
        }

        @Override // org.bouncycastle.math.ec.f
        public boolean testBitZero() {
            return this.f35776d.testBitZero();
        }

        @Override // org.bouncycastle.math.ec.f
        public BigInteger toBigInteger() {
            return this.f35776d.toBigInteger();
        }
    }

    public static class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BigInteger f35777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BigInteger f35778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BigInteger f35779c;

        public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this.f35777a = bigInteger;
            this.f35778b = bigInteger2;
            this.f35779c = bigInteger3;
        }

        public static BigInteger a(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return org.bouncycastle.math.ec.d.ONE.shiftLeft(iBitLength).subtract(bigInteger);
        }

        @Override // org.bouncycastle.math.ec.f
        public f add(f fVar) {
            return new d(this.f35777a, this.f35778b, modAdd(this.f35779c, fVar.toBigInteger()));
        }

        @Override // org.bouncycastle.math.ec.f
        public f addOne() {
            BigInteger bigIntegerAdd = this.f35779c.add(org.bouncycastle.math.ec.d.ONE);
            if (bigIntegerAdd.compareTo(this.f35777a) == 0) {
                bigIntegerAdd = org.bouncycastle.math.ec.d.ZERO;
            }
            return new d(this.f35777a, this.f35778b, bigIntegerAdd);
        }

        public final f b(f fVar) {
            if (fVar.square().equals(this)) {
                return fVar;
            }
            return null;
        }

        public final BigInteger[] c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerModMult = org.bouncycastle.math.ec.d.ONE;
            BigInteger bigIntegerModReduce = bigInteger;
            BigInteger bigIntegerModMult2 = bigIntegerModMult;
            BigInteger bigIntegerModReduce2 = org.bouncycastle.math.ec.d.TWO;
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

        @Override // org.bouncycastle.math.ec.f
        public f divide(f fVar) {
            return new d(this.f35777a, this.f35778b, modMult(this.f35779c, modInverse(fVar.toBigInteger())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f35777a.equals(dVar.f35777a) && this.f35779c.equals(dVar.f35779c);
        }

        @Override // org.bouncycastle.math.ec.f
        public String getFieldName() {
            return "Fp";
        }

        @Override // org.bouncycastle.math.ec.f
        public int getFieldSize() {
            return this.f35777a.bitLength();
        }

        public BigInteger getQ() {
            return this.f35777a;
        }

        public int hashCode() {
            return this.f35777a.hashCode() ^ this.f35779c.hashCode();
        }

        @Override // org.bouncycastle.math.ec.f
        public f invert() {
            return new d(this.f35777a, this.f35778b, modInverse(this.f35779c));
        }

        public BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f35777a) >= 0 ? bigIntegerAdd.subtract(this.f35777a) : bigIntegerAdd;
        }

        public BigInteger modDouble(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f35777a) >= 0 ? bigIntegerShiftLeft.subtract(this.f35777a) : bigIntegerShiftLeft;
        }

        public BigInteger modHalf(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f35777a.add(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modHalfAbs(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f35777a.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modInverse(BigInteger bigInteger) {
            return org.bouncycastle.util.b.modOddInverse(this.f35777a, bigInteger);
        }

        public BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        public BigInteger modReduce(BigInteger bigInteger) {
            if (this.f35778b == null) {
                return bigInteger.mod(this.f35777a);
            }
            boolean z10 = bigInteger.signum() < 0;
            if (z10) {
                bigInteger = bigInteger.abs();
            }
            int iBitLength = this.f35777a.bitLength();
            boolean zEquals = this.f35778b.equals(org.bouncycastle.math.ec.d.ONE);
            while (bigInteger.bitLength() > iBitLength + 1) {
                BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                if (!zEquals) {
                    bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.f35778b);
                }
                bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
            }
            while (bigInteger.compareTo(this.f35777a) >= 0) {
                bigInteger = bigInteger.subtract(this.f35777a);
            }
            return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.f35777a.subtract(bigInteger);
        }

        public BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f35777a) : bigIntegerSubtract;
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiply(f fVar) {
            return new d(this.f35777a, this.f35778b, modMult(this.f35779c, fVar.toBigInteger()));
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiplyMinusProduct(f fVar, f fVar2, f fVar3) {
            BigInteger bigInteger = this.f35779c;
            BigInteger bigInteger2 = fVar.toBigInteger();
            BigInteger bigInteger3 = fVar2.toBigInteger();
            BigInteger bigInteger4 = fVar3.toBigInteger();
            return new d(this.f35777a, this.f35778b, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.ec.f
        public f multiplyPlusProduct(f fVar, f fVar2, f fVar3) {
            BigInteger bigInteger = this.f35779c;
            BigInteger bigInteger2 = fVar.toBigInteger();
            BigInteger bigInteger3 = fVar2.toBigInteger();
            BigInteger bigInteger4 = fVar3.toBigInteger();
            return new d(this.f35777a, this.f35778b, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.ec.f
        public f negate() {
            if (this.f35779c.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f35777a;
            return new d(bigInteger, this.f35778b, bigInteger.subtract(this.f35779c));
        }

        @Override // org.bouncycastle.math.ec.f
        public f sqrt() {
            if (isZero() || isOne()) {
                return this;
            }
            if (!this.f35777a.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.f35777a.testBit(1)) {
                BigInteger bigIntegerAdd = this.f35777a.shiftRight(2).add(org.bouncycastle.math.ec.d.ONE);
                BigInteger bigInteger = this.f35777a;
                return b(new d(bigInteger, this.f35778b, this.f35779c.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.f35777a.testBit(2)) {
                BigInteger bigIntegerModPow = this.f35779c.modPow(this.f35777a.shiftRight(3), this.f35777a);
                BigInteger bigIntegerModMult = modMult(bigIntegerModPow, this.f35779c);
                if (modMult(bigIntegerModMult, bigIntegerModPow).equals(org.bouncycastle.math.ec.d.ONE)) {
                    return b(new d(this.f35777a, this.f35778b, bigIntegerModMult));
                }
                return b(new d(this.f35777a, this.f35778b, modMult(bigIntegerModMult, org.bouncycastle.math.ec.d.TWO.modPow(this.f35777a.shiftRight(2), this.f35777a))));
            }
            BigInteger bigIntegerShiftRight = this.f35777a.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.f35779c.modPow(bigIntegerShiftRight, this.f35777a);
            BigInteger bigInteger2 = org.bouncycastle.math.ec.d.ONE;
            if (!bigIntegerModPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.f35779c;
            BigInteger bigIntegerModDouble = modDouble(modDouble(bigInteger3));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger2);
            BigInteger bigIntegerSubtract = this.f35777a.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.f35777a.bitLength(), random);
                if (bigInteger4.compareTo(this.f35777a) < 0 && modReduce(bigInteger4.multiply(bigInteger4).subtract(bigIntegerModDouble)).modPow(bigIntegerShiftRight, this.f35777a).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrC = c(bigInteger4, bigInteger3, bigIntegerAdd2);
                    BigInteger bigInteger5 = bigIntegerArrC[0];
                    BigInteger bigInteger6 = bigIntegerArrC[1];
                    if (modMult(bigInteger6, bigInteger6).equals(bigIntegerModDouble)) {
                        return new d(this.f35777a, this.f35778b, modHalfAbs(bigInteger6));
                    }
                    if (!bigInteger5.equals(org.bouncycastle.math.ec.d.ONE) && !bigInteger5.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // org.bouncycastle.math.ec.f
        public f square() {
            BigInteger bigInteger = this.f35777a;
            BigInteger bigInteger2 = this.f35778b;
            BigInteger bigInteger3 = this.f35779c;
            return new d(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // org.bouncycastle.math.ec.f
        public f squareMinusProduct(f fVar, f fVar2) {
            BigInteger bigInteger = this.f35779c;
            BigInteger bigInteger2 = fVar.toBigInteger();
            BigInteger bigInteger3 = fVar2.toBigInteger();
            return new d(this.f35777a, this.f35778b, modReduce(bigInteger.multiply(bigInteger).subtract(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.ec.f
        public f squarePlusProduct(f fVar, f fVar2) {
            BigInteger bigInteger = this.f35779c;
            BigInteger bigInteger2 = fVar.toBigInteger();
            BigInteger bigInteger3 = fVar2.toBigInteger();
            return new d(this.f35777a, this.f35778b, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.ec.f
        public f subtract(f fVar) {
            return new d(this.f35777a, this.f35778b, modSubtract(this.f35779c, fVar.toBigInteger()));
        }

        @Override // org.bouncycastle.math.ec.f
        public BigInteger toBigInteger() {
            return this.f35779c;
        }
    }

    public abstract f add(f fVar);

    public abstract f addOne();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public abstract f divide(f fVar);

    public byte[] getEncoded() {
        return org.bouncycastle.util.b.asUnsignedByteArray((getFieldSize() + 7) / 8, toBigInteger());
    }

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract f invert();

    public boolean isOne() {
        return bitLength() == 1;
    }

    public boolean isZero() {
        return toBigInteger().signum() == 0;
    }

    public abstract f multiply(f fVar);

    public f multiplyMinusProduct(f fVar, f fVar2, f fVar3) {
        return multiply(fVar).subtract(fVar2.multiply(fVar3));
    }

    public f multiplyPlusProduct(f fVar, f fVar2, f fVar3) {
        return multiply(fVar).add(fVar2.multiply(fVar3));
    }

    public abstract f negate();

    public abstract f sqrt();

    public abstract f square();

    public f squareMinusProduct(f fVar, f fVar2) {
        return square().subtract(fVar.multiply(fVar2));
    }

    public f squarePlusProduct(f fVar, f fVar2) {
        return square().add(fVar.multiply(fVar2));
    }

    public f squarePow(int i10) {
        f fVarSquare = this;
        for (int i11 = 0; i11 < i10; i11++) {
            fVarSquare = fVarSquare.square();
        }
        return fVarSquare;
    }

    public abstract f subtract(f fVar);

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public abstract BigInteger toBigInteger();

    public String toString() {
        return toBigInteger().toString(16);
    }
}
