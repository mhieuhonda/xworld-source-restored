package eh;

import androidx.appcompat.app.f;
import java.math.BigInteger;
import java.security.SecureRandom;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final int SMALL_FACTOR_LIMIT = 211;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f24523a = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f24524b = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f24525c = BigInteger.valueOf(3);

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f24526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BigInteger f24527b;

        public b(boolean z10, BigInteger bigInteger) {
            this.f24526a = z10;
            this.f24527b = bigInteger;
        }

        public static b d() {
            return new b(false, null);
        }

        public static b e() {
            return new b(true, null);
        }

        public static b f(BigInteger bigInteger) {
            return new b(true, bigInteger);
        }

        public BigInteger getFactor() {
            return this.f24527b;
        }

        public boolean isNotPrimePower() {
            return this.f24526a && this.f24527b == null;
        }

        public boolean isProvablyComposite() {
            return this.f24526a;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BigInteger f24528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f24529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24530c;

        public c(BigInteger bigInteger, byte[] bArr, int i10) {
            this.f24528a = bigInteger;
            this.f24529b = bArr;
            this.f24530c = i10;
        }

        public BigInteger getPrime() {
            return this.f24528a;
        }

        public int getPrimeGenCounter() {
            return this.f24530c;
        }

        public byte[] getPrimeSeed() {
            return this.f24529b;
        }
    }

    public static void a(BigInteger bigInteger, String str) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'" + str + "' must be non-null and >= 2");
        }
    }

    public static int b(byte[] bArr) {
        int iMin = Math.min(4, bArr.length);
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMin) {
            int i12 = i10 + 1;
            i11 |= (bArr[bArr.length - i12] & 255) << (i10 * 8);
            i10 = i12;
        }
        return i11;
    }

    public static void c(o oVar, byte[] bArr, byte[] bArr2, int i10) {
        oVar.update(bArr, 0, bArr.length);
        oVar.doFinal(bArr2, i10);
    }

    public static BigInteger d(o oVar, byte[] bArr, int i10) {
        int digestSize = oVar.getDigestSize();
        int i11 = i10 * digestSize;
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            i11 -= digestSize;
            c(oVar, bArr, bArr2, i11);
            h(bArr, 1);
        }
        return new BigInteger(1, bArr2);
    }

    public static boolean e(BigInteger bigInteger) {
        int iIntValue = bigInteger.mod(BigInteger.valueOf(223092870)).intValue();
        if (iIntValue % 2 != 0 && iIntValue % 3 != 0 && iIntValue % 5 != 0 && iIntValue % 7 != 0 && iIntValue % 11 != 0 && iIntValue % 13 != 0 && iIntValue % 17 != 0 && iIntValue % 19 != 0 && iIntValue % 23 != 0) {
            int iIntValue2 = bigInteger.mod(BigInteger.valueOf(58642669)).intValue();
            if (iIntValue2 % 29 != 0 && iIntValue2 % 31 != 0 && iIntValue2 % 37 != 0 && iIntValue2 % 41 != 0 && iIntValue2 % 43 != 0) {
                int iIntValue3 = bigInteger.mod(BigInteger.valueOf(600662303)).intValue();
                if (iIntValue3 % 47 != 0 && iIntValue3 % 53 != 0 && iIntValue3 % 59 != 0 && iIntValue3 % 61 != 0 && iIntValue3 % 67 != 0) {
                    int iIntValue4 = bigInteger.mod(BigInteger.valueOf(33984931)).intValue();
                    if (iIntValue4 % 71 != 0 && iIntValue4 % 73 != 0 && iIntValue4 % 79 != 0 && iIntValue4 % 83 != 0) {
                        int iIntValue5 = bigInteger.mod(BigInteger.valueOf(89809099)).intValue();
                        if (iIntValue5 % 89 != 0 && iIntValue5 % 97 != 0 && iIntValue5 % 101 != 0 && iIntValue5 % HttpStatusCodesKt.HTTP_EARLY_HINTS != 0) {
                            int iIntValue6 = bigInteger.mod(BigInteger.valueOf(167375713)).intValue();
                            if (iIntValue6 % 107 != 0 && iIntValue6 % f.FEATURE_SUPPORT_ACTION_BAR_OVERLAY != 0 && iIntValue6 % 113 != 0 && iIntValue6 % 127 != 0) {
                                int iIntValue7 = bigInteger.mod(BigInteger.valueOf(371700317)).intValue();
                                if (iIntValue7 % 131 != 0 && iIntValue7 % 137 != 0 && iIntValue7 % 139 != 0 && iIntValue7 % 149 != 0) {
                                    int iIntValue8 = bigInteger.mod(BigInteger.valueOf(645328247)).intValue();
                                    if (iIntValue8 % 151 != 0 && iIntValue8 % 157 != 0 && iIntValue8 % 163 != 0 && iIntValue8 % 167 != 0) {
                                        int iIntValue9 = bigInteger.mod(BigInteger.valueOf(1070560157)).intValue();
                                        if (iIntValue9 % 173 != 0 && iIntValue9 % 179 != 0 && iIntValue9 % 181 != 0 && iIntValue9 % 191 != 0) {
                                            int iIntValue10 = bigInteger.mod(BigInteger.valueOf(1596463769)).intValue();
                                            if (iIntValue10 % 193 != 0 && iIntValue10 % 197 != 0 && iIntValue10 % 199 != 0 && iIntValue10 % SMALL_FACTOR_LIMIT != 0) {
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static b enhancedMRProbablePrimeTest(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        boolean z10;
        BigInteger bigIntegerModPow;
        a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() == 2) {
            return b.d();
        }
        if (!bigInteger.testBit(0)) {
            return b.f(f24524b);
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(f24523a);
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(f24524b);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
        for (int i11 = 0; i11 < i10; i11++) {
            BigInteger bigIntegerCreateRandomInRange = org.bouncycastle.util.b.createRandomInRange(f24524b, bigIntegerSubtract2, secureRandom);
            BigInteger bigIntegerGcd = bigIntegerCreateRandomInRange.gcd(bigInteger);
            BigInteger bigInteger2 = f24523a;
            if (bigIntegerGcd.compareTo(bigInteger2) > 0) {
                return b.f(bigIntegerGcd);
            }
            BigInteger bigIntegerModPow2 = bigIntegerCreateRandomInRange.modPow(bigIntegerShiftRight, bigInteger);
            if (!bigIntegerModPow2.equals(bigInteger2) && !bigIntegerModPow2.equals(bigIntegerSubtract)) {
                int i12 = 1;
                while (true) {
                    if (i12 >= lowestSetBit) {
                        z10 = false;
                        bigIntegerModPow = bigIntegerModPow2;
                        break;
                    }
                    bigIntegerModPow = bigIntegerModPow2.modPow(f24524b, bigInteger);
                    if (bigIntegerModPow.equals(bigIntegerSubtract)) {
                        z10 = true;
                        break;
                    }
                    if (bigIntegerModPow.equals(f24523a)) {
                        z10 = false;
                        break;
                    }
                    i12++;
                    bigIntegerModPow2 = bigIntegerModPow;
                }
                if (!z10) {
                    BigInteger bigInteger3 = f24523a;
                    if (!bigIntegerModPow.equals(bigInteger3)) {
                        bigIntegerModPow2 = bigIntegerModPow.modPow(f24524b, bigInteger);
                        if (bigIntegerModPow2.equals(bigInteger3)) {
                            bigIntegerModPow2 = bigIntegerModPow;
                        }
                    }
                    BigInteger bigIntegerGcd2 = bigIntegerModPow2.subtract(bigInteger3).gcd(bigInteger);
                    return bigIntegerGcd2.compareTo(bigInteger3) > 0 ? b.f(bigIntegerGcd2) : b.e();
                }
            }
        }
        return b.d();
    }

    public static boolean f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, BigInteger bigInteger4) {
        BigInteger bigIntegerModPow = bigInteger4.modPow(bigInteger3, bigInteger);
        if (bigIntegerModPow.equals(f24523a) || bigIntegerModPow.equals(bigInteger2)) {
            return true;
        }
        for (int i11 = 1; i11 < i10; i11++) {
            bigIntegerModPow = bigIntegerModPow.modPow(f24524b, bigInteger);
            if (bigIntegerModPow.equals(bigInteger2)) {
                return true;
            }
            if (bigIntegerModPow.equals(f24523a)) {
                return false;
            }
        }
        return false;
    }

    public static c g(o oVar, int i10, byte[] bArr) {
        C0354a c0354a;
        int digestSize = oVar.getDigestSize();
        C0354a c0354a2 = null;
        int i11 = 1;
        if (i10 < 33) {
            byte[] bArr2 = new byte[digestSize];
            byte[] bArr3 = new byte[digestSize];
            int i12 = 0;
            do {
                c(oVar, bArr, bArr2, 0);
                h(bArr, 1);
                c(oVar, bArr, bArr3, 0);
                h(bArr, 1);
                i12++;
                long jB = ((long) (((b(bArr2) ^ b(bArr3)) & ((-1) >>> (32 - i10))) | (1 << (i10 - 1)) | 1)) & 4294967295L;
                if (i(jB)) {
                    return new c(BigInteger.valueOf(jB), bArr, i12);
                }
            } while (i12 <= i10 * 4);
            throw new IllegalStateException("Too many iterations in Shawe-Taylor Random_Prime Routine");
        }
        c cVarG = g(oVar, (i10 + 3) / 2, bArr);
        BigInteger prime = cVarG.getPrime();
        byte[] primeSeed = cVarG.getPrimeSeed();
        int primeGenCounter = cVarG.getPrimeGenCounter();
        int i13 = i10 - 1;
        int i14 = (i13 / (digestSize * 8)) + 1;
        BigInteger bigIntegerD = d(oVar, primeSeed, i14);
        BigInteger bigInteger = f24523a;
        BigInteger bit = bigIntegerD.mod(bigInteger.shiftLeft(i13)).setBit(i13);
        BigInteger bigIntegerShiftLeft = prime.shiftLeft(1);
        BigInteger bigIntegerShiftLeft2 = bit.subtract(bigInteger).divide(bigIntegerShiftLeft).add(bigInteger).shiftLeft(1);
        BigInteger bigIntegerAdd = bigIntegerShiftLeft2.multiply(prime).add(bigInteger);
        int i15 = primeGenCounter;
        int i16 = 0;
        while (true) {
            if (bigIntegerAdd.bitLength() > i10) {
                BigInteger bigInteger2 = f24523a;
                bigIntegerShiftLeft2 = bigInteger2.shiftLeft(i13).subtract(bigInteger2).divide(bigIntegerShiftLeft).add(bigInteger2).shiftLeft(i11);
                bigIntegerAdd = bigIntegerShiftLeft2.multiply(prime).add(bigInteger2);
            }
            i15 += i11;
            if (e(bigIntegerAdd)) {
                c0354a = c0354a2;
                h(primeSeed, i14);
            } else {
                BigInteger bigIntegerAdd2 = d(oVar, primeSeed, i14).mod(bigIntegerAdd.subtract(f24525c)).add(f24524b);
                BigInteger bigIntegerAdd3 = bigIntegerShiftLeft2.add(BigInteger.valueOf(i16));
                BigInteger bigIntegerModPow = bigIntegerAdd2.modPow(bigIntegerAdd3, bigIntegerAdd);
                BigInteger bigInteger3 = f24523a;
                if (bigIntegerAdd.gcd(bigIntegerModPow.subtract(bigInteger3)).equals(bigInteger3) && bigIntegerModPow.modPow(prime, bigIntegerAdd).equals(bigInteger3)) {
                    return new c(bigIntegerAdd, primeSeed, i15);
                }
                c0354a = null;
                bigIntegerShiftLeft2 = bigIntegerAdd3;
                i16 = 0;
            }
            if (i15 >= (i10 * 4) + primeGenCounter) {
                throw new IllegalStateException("Too many iterations in Shawe-Taylor Random_Prime Routine");
            }
            i16 += 2;
            bigIntegerAdd = bigIntegerAdd.add(bigIntegerShiftLeft);
            c0354a2 = c0354a;
            i11 = 1;
        }
    }

    public static c generateSTRandomPrime(o oVar, int i10, byte[] bArr) {
        if (oVar == null) {
            throw new IllegalArgumentException("'hash' cannot be null");
        }
        if (i10 < 2) {
            throw new IllegalArgumentException("'length' must be >= 2");
        }
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("'inputSeed' cannot be null or empty");
        }
        return g(oVar, i10, org.bouncycastle.util.a.clone(bArr));
    }

    public static void h(byte[] bArr, int i10) {
        int length = bArr.length;
        while (i10 > 0) {
            length--;
            if (length < 0) {
                return;
            }
            int i11 = i10 + (bArr[length] & 255);
            bArr[length] = (byte) i11;
            i10 = i11 >>> 8;
        }
    }

    public static boolean hasAnySmallFactors(BigInteger bigInteger) {
        a(bigInteger, "candidate");
        return e(bigInteger);
    }

    public static boolean i(long j10) {
        if ((j10 >>> 32) != 0) {
            throw new IllegalArgumentException("Size limit exceeded");
        }
        if (j10 <= 5) {
            return j10 == 2 || j10 == 3 || j10 == 5;
        }
        if ((1 & j10) == 0 || j10 % 3 == 0 || j10 % 5 == 0) {
            return false;
        }
        long[] jArr = {1, 7, 11, 13, 17, 19, 23, 29};
        long j11 = 0;
        int i10 = 1;
        while (true) {
            if (i10 >= 8) {
                j11 += 30;
                if (j11 * j11 >= j10) {
                    return true;
                }
                i10 = 0;
            } else {
                if (j10 % (jArr[i10] + j11) == 0) {
                    return j10 < 30;
                }
                i10++;
            }
        }
    }

    public static boolean isMRProbablePrime(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() == 2) {
            return true;
        }
        if (!bigInteger.testBit(0)) {
            return false;
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(f24523a);
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(f24524b);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
        for (int i11 = 0; i11 < i10; i11++) {
            if (!f(bigInteger, bigIntegerSubtract, bigIntegerShiftRight, lowestSetBit, org.bouncycastle.util.b.createRandomInRange(f24524b, bigIntegerSubtract2, secureRandom))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isMRProbablePrimeToBase(BigInteger bigInteger, BigInteger bigInteger2) {
        a(bigInteger, "candidate");
        a(bigInteger2, "base");
        BigInteger bigInteger3 = f24523a;
        if (bigInteger2.compareTo(bigInteger.subtract(bigInteger3)) >= 0) {
            throw new IllegalArgumentException("'base' must be < ('candidate' - 1)");
        }
        if (bigInteger.bitLength() == 2) {
            return true;
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger3);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        return f(bigInteger, bigIntegerSubtract, bigIntegerSubtract.shiftRight(lowestSetBit), lowestSetBit, bigInteger2);
    }
}
