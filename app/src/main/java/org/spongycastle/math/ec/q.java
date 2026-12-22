package org.spongycastle.math.ec;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q {
    public static final byte POW_2_WIDTH = 16;
    public static final byte WIDTH = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f37077a;
    public static final w[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final w[] alpha1;
    public static final byte[][] alpha1Tnaf;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f37078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f37079c;

    static {
        BigInteger bigInteger = c.ONE;
        BigInteger bigIntegerNegate = bigInteger.negate();
        f37077a = bigIntegerNegate;
        f37078b = c.TWO.negate();
        BigInteger bigIntegerNegate2 = c.THREE.negate();
        f37079c = bigIntegerNegate2;
        BigInteger bigInteger2 = c.ZERO;
        alpha0 = new w[]{null, new w(bigInteger, bigInteger2), null, new w(bigIntegerNegate2, bigIntegerNegate), null, new w(bigIntegerNegate, bigIntegerNegate), null, new w(bigInteger, bigIntegerNegate), null};
        alpha0Tnaf = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        alpha1 = new w[]{null, new w(bigInteger, bigInteger2), null, new w(bigIntegerNegate2, bigInteger), null, new w(bigIntegerNegate, bigInteger), null, new w(bigInteger, bigInteger), null};
        alpha1Tnaf = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static p approximateDivisionByN(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b10, int i10, int i11) {
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i10 - r0) - 2) + b10));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i10)));
        int i12 = (((i10 + 5) / 2) + i11) - i11;
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i12);
        if (bigIntegerAdd.testBit(i12 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(c.ONE);
        }
        return new p(bigIntegerShiftRight, i11);
    }

    public static BigInteger[] getLucas(byte b10, int i10, boolean z10) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z10) {
            bigInteger = c.TWO;
            bigIntegerSubtract = BigInteger.valueOf(b10);
        } else {
            bigInteger = c.ZERO;
            bigIntegerSubtract = c.ONE;
        }
        int i11 = 1;
        while (i11 < i10) {
            i11++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b10 == 1 ? bigIntegerSubtract : bigIntegerSubtract.negate()).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static byte getMu(int i10) {
        return (byte) (i10 == 0 ? -1 : 1);
    }

    public static g.a[] getPreComp(g.a aVar, byte b10) {
        byte[][] bArr = b10 == 0 ? alpha0Tnaf : alpha1Tnaf;
        g.a[] aVarArr = new g.a[(bArr.length + 1) >>> 1];
        aVarArr[0] = aVar;
        int length = bArr.length;
        for (int i10 = 3; i10 < length; i10 += 2) {
            aVarArr[i10 >>> 1] = multiplyFromTnaf(aVar, bArr[i10]);
        }
        aVar.getCurve().normalizeAll(aVarArr);
        return aVarArr;
    }

    public static int getShiftsForCofactor(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(c.TWO)) {
                return 1;
            }
            if (bigInteger.equals(c.FOUR)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] getSi(d.a aVar) {
        if (!aVar.isKoblitz()) {
            throw new IllegalArgumentException("si is defined for Koblitz curves only");
        }
        int fieldSize = aVar.getFieldSize();
        int iIntValue = aVar.getA().toBigInteger().intValue();
        byte mu = getMu(iIntValue);
        int shiftsForCofactor = getShiftsForCofactor(aVar.getCofactor());
        BigInteger[] lucas = getLucas(mu, (fieldSize + 3) - iIntValue, false);
        if (mu == 1) {
            lucas[0] = lucas[0].negate();
            lucas[1] = lucas[1].negate();
        }
        BigInteger bigInteger = c.ONE;
        return new BigInteger[]{bigInteger.add(lucas[1]).shiftRight(shiftsForCofactor), bigInteger.add(lucas[0]).shiftRight(shiftsForCofactor).negate()};
    }

    public static BigInteger getTw(byte b10, int i10) {
        if (i10 == 4) {
            return b10 == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
        }
        BigInteger[] lucas = getLucas(b10, i10, false);
        BigInteger bit = c.ZERO.setBit(i10);
        return c.TWO.multiply(lucas[0]).multiply(lucas[1].modInverse(bit)).mod(bit);
    }

    public static g.a multiplyFromTnaf(g.a aVar, byte[] bArr) {
        g.a aVar2 = (g.a) aVar.getCurve().getInfinity();
        g.a aVar3 = (g.a) aVar.negate();
        int i10 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i10++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                aVar2 = (g.a) aVar2.tauPow(i10).add(b10 > 0 ? aVar : aVar3);
                i10 = 0;
            }
        }
        return i10 > 0 ? aVar2.tauPow(i10) : aVar2;
    }

    public static g.a multiplyRTnaf(g.a aVar, BigInteger bigInteger) {
        d.a aVar2 = (d.a) aVar.getCurve();
        int fieldSize = aVar2.getFieldSize();
        int iIntValue = aVar2.getA().toBigInteger().intValue();
        return multiplyTnaf(aVar, partModReduction(bigInteger, fieldSize, (byte) iIntValue, aVar2.b(), getMu(iIntValue), (byte) 10));
    }

    public static g.a multiplyTnaf(g.a aVar, w wVar) {
        return multiplyFromTnaf(aVar, tauAdicNaf(getMu(((d.a) aVar.getCurve()).getA()), wVar));
    }

    public static BigInteger norm(byte b10, w wVar) {
        BigInteger bigInteger = wVar.f37084u;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger);
        BigInteger bigIntegerMultiply2 = wVar.f37084u.multiply(wVar.f37085v);
        BigInteger bigInteger2 = wVar.f37085v;
        BigInteger bigIntegerShiftLeft = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b10 == 1) {
            return bigIntegerMultiply.add(bigIntegerMultiply2).add(bigIntegerShiftLeft);
        }
        if (b10 == -1) {
            return bigIntegerMultiply.subtract(bigIntegerMultiply2).add(bigIntegerShiftLeft);
        }
        throw new IllegalArgumentException("mu must be 1 or -1");
    }

    public static w partModReduction(BigInteger bigInteger, int i10, byte b10, BigInteger[] bigIntegerArr, byte b11, byte b12) {
        BigInteger bigIntegerAdd = b11 == 1 ? bigIntegerArr[0].add(bigIntegerArr[1]) : bigIntegerArr[0].subtract(bigIntegerArr[1]);
        BigInteger bigInteger2 = getLucas(b11, i10, true)[1];
        w wVarRound = round(approximateDivisionByN(bigInteger, bigIntegerArr[0], bigInteger2, b10, i10, b12), approximateDivisionByN(bigInteger, bigIntegerArr[1], bigInteger2, b10, i10, b12), b11);
        return new w(bigInteger.subtract(bigIntegerAdd.multiply(wVarRound.f37084u)).subtract(BigInteger.valueOf(2L).multiply(bigIntegerArr[1]).multiply(wVarRound.f37085v)), bigIntegerArr[1].multiply(wVarRound.f37084u).subtract(bigIntegerArr[0].multiply(wVarRound.f37085v)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r5.compareTo(r9) >= 0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.spongycastle.math.ec.w round(org.spongycastle.math.ec.p r8, org.spongycastle.math.ec.p r9, byte r10) {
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
            org.spongycastle.math.ec.p r8 = r8.subtract(r2)
            org.spongycastle.math.ec.p r9 = r9.subtract(r3)
            org.spongycastle.math.ec.p r4 = r8.add(r8)
            if (r10 != r1) goto L34
            org.spongycastle.math.ec.p r4 = r4.add(r9)
            goto L38
        L34:
            org.spongycastle.math.ec.p r4 = r4.subtract(r9)
        L38:
            org.spongycastle.math.ec.p r5 = r9.add(r9)
            org.spongycastle.math.ec.p r5 = r5.add(r9)
            org.spongycastle.math.ec.p r9 = r5.add(r9)
            if (r10 != r1) goto L4f
            org.spongycastle.math.ec.p r5 = r8.subtract(r5)
            org.spongycastle.math.ec.p r8 = r8.add(r9)
            goto L57
        L4f:
            org.spongycastle.math.ec.p r5 = r8.add(r5)
            org.spongycastle.math.ec.p r8 = r8.subtract(r9)
        L57:
            java.math.BigInteger r9 = org.spongycastle.math.ec.c.ONE
            int r6 = r4.compareTo(r9)
            r7 = 0
            if (r6 < 0) goto L69
            java.math.BigInteger r6 = org.spongycastle.math.ec.q.f37077a
            int r6 = r5.compareTo(r6)
            if (r6 >= 0) goto L75
            goto L71
        L69:
            java.math.BigInteger r1 = org.spongycastle.math.ec.c.TWO
            int r1 = r8.compareTo(r1)
            if (r1 < 0) goto L74
        L71:
            r1 = r7
            r7 = r10
            goto L75
        L74:
            r1 = r7
        L75:
            java.math.BigInteger r6 = org.spongycastle.math.ec.q.f37077a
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
            java.math.BigInteger r9 = org.spongycastle.math.ec.q.f37078b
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
            org.spongycastle.math.ec.w r10 = new org.spongycastle.math.ec.w
            r10.<init>(r8, r9)
            return r10
        La8:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.math.ec.q.round(org.spongycastle.math.ec.p, org.spongycastle.math.ec.p, byte):org.spongycastle.math.ec.w");
    }

    public static g.a tau(g.a aVar) {
        return aVar.tau();
    }

    public static byte[] tauAdicNaf(byte b10, w wVar) {
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = norm(b10, wVar).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 : 34];
        BigInteger bigIntegerClearBit = wVar.f37084u;
        BigInteger bigInteger = wVar.f37085v;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            BigInteger bigInteger2 = c.ZERO;
            if (bigIntegerClearBit.equals(bigInteger2) && bigInteger.equals(bigInteger2)) {
                int i12 = i10 + 1;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, 0, bArr2, 0, i12);
                return bArr2;
            }
            if (bigIntegerClearBit.testBit(0)) {
                byte bIntValue = (byte) c.TWO.subtract(bigIntegerClearBit.subtract(bigInteger.shiftLeft(1)).mod(c.FOUR)).intValue();
                bArr[i11] = bIntValue;
                bigIntegerClearBit = bIntValue == 1 ? bigIntegerClearBit.clearBit(0) : bigIntegerClearBit.add(c.ONE);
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

    public static byte[] tauAdicWNaf(byte b10, w wVar, byte b11, BigInteger bigInteger, BigInteger bigInteger2, w[] wVarArr) {
        boolean z10;
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = norm(b10, wVar).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 + b11 : b11 + 34];
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(1);
        BigInteger bigIntegerAdd = wVar.f37084u;
        BigInteger bigIntegerAdd2 = wVar.f37085v;
        int i10 = 0;
        while (true) {
            BigInteger bigInteger3 = c.ZERO;
            if (bigIntegerAdd.equals(bigInteger3) && bigIntegerAdd2.equals(bigInteger3)) {
                return bArr;
            }
            if (bigIntegerAdd.testBit(0)) {
                BigInteger bigIntegerMod = bigIntegerAdd.add(bigIntegerAdd2.multiply(bigInteger2)).mod(bigInteger);
                byte bIntValue = (byte) (bigIntegerMod.compareTo(bigIntegerShiftRight) >= 0 ? bigIntegerMod.subtract(bigInteger).intValue() : bigIntegerMod.intValue());
                bArr[i10] = bIntValue;
                if (bIntValue < 0) {
                    bIntValue = (byte) (-bIntValue);
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    bigIntegerAdd = bigIntegerAdd.subtract(wVarArr[bIntValue].f37084u);
                    bigIntegerAdd2 = bigIntegerAdd2.subtract(wVarArr[bIntValue].f37085v);
                } else {
                    bigIntegerAdd = bigIntegerAdd.add(wVarArr[bIntValue].f37084u);
                    bigIntegerAdd2 = bigIntegerAdd2.add(wVarArr[bIntValue].f37085v);
                }
            } else {
                bArr[i10] = 0;
            }
            BigInteger bigIntegerAdd3 = b10 == 1 ? bigIntegerAdd2.add(bigIntegerAdd.shiftRight(1)) : bigIntegerAdd2.subtract(bigIntegerAdd.shiftRight(1));
            BigInteger bigIntegerNegate = bigIntegerAdd.shiftRight(1).negate();
            i10++;
            bigIntegerAdd = bigIntegerAdd3;
            bigIntegerAdd2 = bigIntegerNegate;
        }
    }

    public static byte getMu(d.a aVar) {
        if (aVar.isKoblitz()) {
            return aVar.getA().isZero() ? (byte) -1 : (byte) 1;
        }
        throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
    }

    public static byte getMu(e eVar) {
        return (byte) (eVar.isZero() ? -1 : 1);
    }

    public static p norm(byte b10, p pVar, p pVar2) {
        p pVarMultiply = pVar.multiply(pVar);
        p pVarMultiply2 = pVar.multiply(pVar2);
        p pVarShiftLeft = pVar2.multiply(pVar2).shiftLeft(1);
        if (b10 == 1) {
            return pVarMultiply.add(pVarMultiply2).add(pVarShiftLeft);
        }
        if (b10 == -1) {
            return pVarMultiply.subtract(pVarMultiply2).add(pVarShiftLeft);
        }
        throw new IllegalArgumentException("mu must be 1 or -1");
    }

    public static BigInteger[] getSi(int i10, int i11, BigInteger bigInteger) {
        byte mu = getMu(i11);
        int shiftsForCofactor = getShiftsForCofactor(bigInteger);
        BigInteger[] lucas = getLucas(mu, (i10 + 3) - i11, false);
        if (mu == 1) {
            lucas[0] = lucas[0].negate();
            lucas[1] = lucas[1].negate();
        }
        BigInteger bigInteger2 = c.ONE;
        return new BigInteger[]{bigInteger2.add(lucas[1]).shiftRight(shiftsForCofactor), bigInteger2.add(lucas[0]).shiftRight(shiftsForCofactor).negate()};
    }
}
