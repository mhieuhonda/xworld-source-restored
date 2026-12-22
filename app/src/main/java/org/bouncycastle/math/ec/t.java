package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class t {
    public static final byte WIDTH = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f35796a;
    public static final a0[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final a0[] alpha1;
    public static final byte[][] alpha1Tnaf;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f35797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f35798c;

    static {
        BigInteger bigInteger = d.ONE;
        BigInteger bigIntegerNegate = bigInteger.negate();
        f35796a = bigIntegerNegate;
        f35797b = d.TWO.negate();
        BigInteger bigInteger2 = d.THREE;
        BigInteger bigIntegerNegate2 = bigInteger2.negate();
        f35798c = bigIntegerNegate2;
        BigInteger bigInteger3 = d.ZERO;
        alpha0 = new a0[]{null, new a0(bigInteger, bigInteger3), null, new a0(bigIntegerNegate2, bigIntegerNegate), null, new a0(bigIntegerNegate, bigIntegerNegate), null, new a0(bigInteger, bigIntegerNegate), null, new a0(bigIntegerNegate, bigInteger), null, new a0(bigInteger, bigInteger), null, new a0(bigInteger2, bigInteger), null, new a0(bigIntegerNegate, bigInteger3)};
        alpha0Tnaf = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        alpha1 = new a0[]{null, new a0(bigInteger, bigInteger3), null, new a0(bigIntegerNegate2, bigInteger), null, new a0(bigIntegerNegate, bigInteger), null, new a0(bigInteger, bigInteger), null, new a0(bigIntegerNegate, bigIntegerNegate), null, new a0(bigInteger, bigIntegerNegate), null, new a0(bigInteger2, bigIntegerNegate), null, new a0(bigIntegerNegate, bigInteger3)};
        alpha1Tnaf = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static s approximateDivisionByN(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b10, int i10, int i11) {
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i10 - r0) - 2) + b10));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i10)));
        int i12 = (((i10 + 5) / 2) + i11) - i11;
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i12);
        if (bigIntegerAdd.testBit(i12 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(d.ONE);
        }
        return new s(bigIntegerShiftRight, i11);
    }

    public static BigInteger[] getLucas(byte b10, int i10, boolean z10) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z10) {
            bigInteger = d.TWO;
            bigIntegerSubtract = BigInteger.valueOf(b10);
        } else {
            bigInteger = d.ZERO;
            bigIntegerSubtract = d.ONE;
        }
        int i11 = 1;
        while (i11 < i10) {
            i11++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b10 < 0 ? bigIntegerSubtract.negate() : bigIntegerSubtract).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static byte getMu(int i10) {
        return (byte) (i10 == 0 ? -1 : 1);
    }

    public static i.b[] getPreComp(i.b bVar, byte b10) {
        i.b bVar2 = (i.b) bVar.negate();
        byte[][] bArr = b10 == 0 ? alpha0Tnaf : alpha1Tnaf;
        i.b[] bVarArr = new i.b[(bArr.length + 1) >>> 1];
        bVarArr[0] = bVar;
        int length = bArr.length;
        for (int i10 = 3; i10 < length; i10 += 2) {
            bVarArr[i10 >>> 1] = multiplyFromTnaf(bVar, bVar2, bArr[i10]);
        }
        bVar.getCurve().normalizeAll(bVarArr);
        return bVarArr;
    }

    public static int getShiftsForCofactor(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(d.TWO)) {
                return 1;
            }
            if (bigInteger.equals(d.FOUR)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] getSi(int i10, int i11, BigInteger bigInteger) {
        byte mu = getMu(i11);
        int shiftsForCofactor = getShiftsForCofactor(bigInteger);
        BigInteger[] lucas = getLucas(mu, (i10 + 3) - i11, false);
        if (mu == 1) {
            lucas[0] = lucas[0].negate();
            lucas[1] = lucas[1].negate();
        }
        BigInteger bigInteger2 = d.ONE;
        return new BigInteger[]{bigInteger2.add(lucas[1]).shiftRight(shiftsForCofactor), bigInteger2.add(lucas[0]).shiftRight(shiftsForCofactor).negate()};
    }

    public static BigInteger getTw(byte b10, int i10) {
        if (i10 == 4) {
            return b10 == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
        }
        BigInteger[] lucas = getLucas(b10, i10, false);
        BigInteger bit = d.ZERO.setBit(i10);
        return lucas[0].shiftLeft(1).multiply(lucas[1].modInverse(bit)).mod(bit);
    }

    public static i.b multiplyFromTnaf(i.b bVar, i.b bVar2, byte[] bArr) {
        i.b bVar3 = (i.b) bVar.getCurve().getInfinity();
        int i10 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i10++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                bVar3 = (i.b) bVar3.tauPow(i10).add(b10 > 0 ? bVar : bVar2);
                i10 = 0;
            }
        }
        return i10 > 0 ? bVar3.tauPow(i10) : bVar3;
    }

    public static i.b multiplyRTnaf(i.b bVar, BigInteger bigInteger) {
        e.b bVar2 = (e.b) bVar.getCurve();
        int iIntValue = bVar2.getA().toBigInteger().intValue();
        return multiplyTnaf(bVar, partModReduction(bVar2, bigInteger, (byte) iIntValue, getMu(iIntValue), (byte) 10));
    }

    public static i.b multiplyTnaf(i.b bVar, a0 a0Var) {
        return multiplyFromTnaf(bVar, (i.b) bVar.negate(), tauAdicNaf(getMu(((e.b) bVar.getCurve()).getA()), a0Var));
    }

    public static BigInteger norm(byte b10, a0 a0Var) {
        BigInteger bigIntegerSubtract;
        BigInteger bigInteger = a0Var.f35536u;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger);
        if (b10 == 1) {
            bigIntegerSubtract = a0Var.f35537v.shiftLeft(1).add(a0Var.f35536u);
        } else {
            if (b10 != -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
            bigIntegerSubtract = a0Var.f35537v.shiftLeft(1).subtract(a0Var.f35536u);
        }
        return bigIntegerSubtract.multiply(a0Var.f35537v).add(bigIntegerMultiply);
    }

    public static a0 partModReduction(e.b bVar, BigInteger bigInteger, byte b10, byte b11, byte b12) {
        BigInteger bigIntegerSubtract;
        int fieldSize = bVar.getFieldSize();
        BigInteger[] bigIntegerArrD = bVar.d();
        BigInteger bigIntegerAdd = b11 == 1 ? bigIntegerArrD[0].add(bigIntegerArrD[1]) : bigIntegerArrD[0].subtract(bigIntegerArrD[1]);
        if (bVar.isKoblitz()) {
            BigInteger bigInteger2 = d.ONE;
            bigIntegerSubtract = bigInteger2.shiftLeft(fieldSize).add(bigInteger2).subtract(bVar.getOrder().multiply(bVar.getCofactor()));
        } else {
            bigIntegerSubtract = getLucas(b11, fieldSize, true)[1];
        }
        BigInteger bigInteger3 = bigIntegerSubtract;
        a0 a0VarRound = round(approximateDivisionByN(bigInteger, bigIntegerArrD[0], bigInteger3, b10, fieldSize, b12), approximateDivisionByN(bigInteger, bigIntegerArrD[1], bigInteger3, b10, fieldSize, b12), b11);
        return new a0(bigInteger.subtract(bigIntegerAdd.multiply(a0VarRound.f35536u)).subtract(bigIntegerArrD[1].multiply(a0VarRound.f35537v).shiftLeft(1)), bigIntegerArrD[1].multiply(a0VarRound.f35536u).subtract(bigIntegerArrD[0].multiply(a0VarRound.f35537v)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r5.compareTo(r9) >= 0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.bouncycastle.math.ec.a0 round(org.bouncycastle.math.ec.s r8, org.bouncycastle.math.ec.s r9, byte r10) {
        /*
            int r0 = r8.getScale()
            int r1 = r9.getScale()
            if (r1 != r0) goto La8
            r0 = -1
            r1 = 1
            if (r10 == r1) goto L19
            if (r10 != r0) goto L11
            goto L19
        L11:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L19:
            java.math.BigInteger r2 = r8.round()
            java.math.BigInteger r3 = r9.round()
            org.bouncycastle.math.ec.s r8 = r8.subtract(r2)
            org.bouncycastle.math.ec.s r9 = r9.subtract(r3)
            org.bouncycastle.math.ec.s r4 = r8.add(r8)
            if (r10 != r1) goto L34
            org.bouncycastle.math.ec.s r4 = r4.add(r9)
            goto L38
        L34:
            org.bouncycastle.math.ec.s r4 = r4.subtract(r9)
        L38:
            org.bouncycastle.math.ec.s r5 = r9.add(r9)
            org.bouncycastle.math.ec.s r5 = r5.add(r9)
            org.bouncycastle.math.ec.s r9 = r5.add(r9)
            if (r10 != r1) goto L4f
            org.bouncycastle.math.ec.s r5 = r8.subtract(r5)
            org.bouncycastle.math.ec.s r8 = r8.add(r9)
            goto L57
        L4f:
            org.bouncycastle.math.ec.s r5 = r8.add(r5)
            org.bouncycastle.math.ec.s r8 = r8.subtract(r9)
        L57:
            java.math.BigInteger r9 = org.bouncycastle.math.ec.d.ONE
            int r6 = r4.compareTo(r9)
            r7 = 0
            if (r6 < 0) goto L69
            java.math.BigInteger r6 = org.bouncycastle.math.ec.t.f35796a
            int r6 = r5.compareTo(r6)
            if (r6 >= 0) goto L75
            goto L71
        L69:
            java.math.BigInteger r1 = org.bouncycastle.math.ec.d.TWO
            int r1 = r8.compareTo(r1)
            if (r1 < 0) goto L74
        L71:
            r1 = r7
            r7 = r10
            goto L75
        L74:
            r1 = r7
        L75:
            java.math.BigInteger r6 = org.bouncycastle.math.ec.t.f35796a
            int r4 = r4.compareTo(r6)
            if (r4 >= 0) goto L87
            int r8 = r5.compareTo(r9)
            if (r8 < 0) goto L90
        L83:
            int r8 = -r10
            byte r7 = (byte) r8
        L85:
            r0 = r1
            goto L90
        L87:
            java.math.BigInteger r9 = org.bouncycastle.math.ec.t.f35797b
            int r8 = r8.compareTo(r9)
            if (r8 >= 0) goto L85
            goto L83
        L90:
            long r8 = (long) r0
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r2.add(r8)
            long r9 = (long) r7
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r9)
            java.math.BigInteger r9 = r3.add(r9)
            org.bouncycastle.math.ec.a0 r10 = new org.bouncycastle.math.ec.a0
            r10.<init>(r8, r9)
            return r10
        La8:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.t.round(org.bouncycastle.math.ec.s, org.bouncycastle.math.ec.s, byte):org.bouncycastle.math.ec.a0");
    }

    public static i.b tau(i.b bVar) {
        return bVar.tau();
    }

    public static byte[] tauAdicNaf(byte b10, a0 a0Var) {
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = norm(b10, a0Var).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 : 34];
        BigInteger bigIntegerClearBit = a0Var.f35536u;
        BigInteger bigInteger = a0Var.f35537v;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            BigInteger bigInteger2 = d.ZERO;
            if (bigIntegerClearBit.equals(bigInteger2) && bigInteger.equals(bigInteger2)) {
                int i12 = i10 + 1;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, 0, bArr2, 0, i12);
                return bArr2;
            }
            if (bigIntegerClearBit.testBit(0)) {
                byte bIntValue = (byte) d.TWO.subtract(bigIntegerClearBit.subtract(bigInteger.shiftLeft(1)).mod(d.FOUR)).intValue();
                bArr[i11] = bIntValue;
                bigIntegerClearBit = bIntValue == 1 ? bigIntegerClearBit.clearBit(0) : bigIntegerClearBit.add(d.ONE);
                i10 = i11;
            } else {
                bArr[i11] = 0;
            }
            BigInteger bigIntegerShiftRight = bigIntegerClearBit.shiftRight(1);
            BigInteger bigIntegerAdd = b10 == 1 ? bigInteger.add(bigIntegerShiftRight) : bigInteger.subtract(bigIntegerShiftRight);
            BigInteger bigIntegerNegate = bigIntegerClearBit.shiftRight(1).negate();
            i11++;
            bigIntegerClearBit = bigIntegerAdd;
            bigInteger = bigIntegerNegate;
        }
    }

    public static byte[] tauAdicWNaf(byte b10, a0 a0Var, int i10, int i11, a0[] a0VarArr) {
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = norm(b10, a0Var).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 + i10 : i10 + 34];
        int i12 = (1 << i10) - 1;
        int i13 = 32 - i10;
        BigInteger bigIntegerSubtract = a0Var.f35536u;
        BigInteger bigIntegerSubtract2 = a0Var.f35537v;
        int i14 = 0;
        while (true) {
            if (bigIntegerSubtract.bitLength() <= 62 && bigIntegerSubtract2.bitLength() <= 62) {
                break;
            }
            if (bigIntegerSubtract.testBit(0)) {
                int iIntValue = bigIntegerSubtract.intValue() + (bigIntegerSubtract2.intValue() * i11);
                int i15 = iIntValue & i12;
                bArr[i14] = (byte) ((iIntValue << i13) >> i13);
                bigIntegerSubtract = bigIntegerSubtract.subtract(a0VarArr[i15].f35536u);
                bigIntegerSubtract2 = bigIntegerSubtract2.subtract(a0VarArr[i15].f35537v);
            }
            i14++;
            BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(1);
            BigInteger bigIntegerAdd = b10 == 1 ? bigIntegerSubtract2.add(bigIntegerShiftRight) : bigIntegerSubtract2.subtract(bigIntegerShiftRight);
            BigInteger bigIntegerNegate = bigIntegerShiftRight.negate();
            bigIntegerSubtract = bigIntegerAdd;
            bigIntegerSubtract2 = bigIntegerNegate;
        }
        long jLongValueExact = org.bouncycastle.util.b.longValueExact(bigIntegerSubtract);
        long jLongValueExact2 = org.bouncycastle.util.b.longValueExact(bigIntegerSubtract2);
        while ((jLongValueExact | jLongValueExact2) != 0) {
            if ((1 & jLongValueExact) != 0) {
                int i16 = ((int) jLongValueExact) + (((int) jLongValueExact2) * i11);
                int i17 = i16 & i12;
                bArr[i14] = (byte) ((i16 << i13) >> i13);
                jLongValueExact -= (long) a0VarArr[i17].f35536u.intValue();
                jLongValueExact2 -= (long) a0VarArr[i17].f35537v.intValue();
            }
            i14++;
            long j10 = jLongValueExact >> 1;
            long j11 = b10 == 1 ? jLongValueExact2 + j10 : jLongValueExact2 - j10;
            jLongValueExact2 = -j10;
            jLongValueExact = j11;
        }
        return bArr;
    }

    public static byte getMu(e.b bVar) {
        if (bVar.isKoblitz()) {
            return bVar.getA().isZero() ? (byte) -1 : (byte) 1;
        }
        throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
    }

    public static BigInteger[] getSi(e.b bVar) {
        if (bVar.isKoblitz()) {
            return getSi(bVar.getFieldSize(), bVar.getA().toBigInteger().intValue(), bVar.getCofactor());
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static s norm(byte b10, s sVar, s sVar2) {
        s sVarSubtract;
        s sVarMultiply = sVar.multiply(sVar);
        s sVarMultiply2 = sVar.multiply(sVar2);
        s sVarShiftLeft = sVar2.multiply(sVar2).shiftLeft(1);
        if (b10 == 1) {
            sVarSubtract = sVarMultiply.add(sVarMultiply2);
        } else {
            if (b10 != -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
            sVarSubtract = sVarMultiply.subtract(sVarMultiply2);
        }
        return sVarSubtract.add(sVarShiftLeft);
    }

    public static byte getMu(f fVar) {
        return (byte) (fVar.isZero() ? -1 : 1);
    }
}
