package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f24443d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f24444e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24445c;

    public g(BigInteger bigInteger, e eVar) {
        super(false, eVar);
        this.f24445c = b(bigInteger, eVar);
    }

    public static int a(BigInteger bigInteger, BigInteger bigInteger2) {
        int iBitLength = bigInteger2.bitLength();
        int[] iArrFromBigInteger = hh.n.fromBigInteger(iBitLength, bigInteger);
        int[] iArrFromBigInteger2 = hh.n.fromBigInteger(iBitLength, bigInteger2);
        int length = iArrFromBigInteger2.length;
        int i10 = 0;
        while (true) {
            int i11 = iArrFromBigInteger[0];
            if (i11 == 0) {
                hh.n.shiftDownWord(length, iArrFromBigInteger, 0);
            } else {
                int iNumberOfTrailingZeros = org.bouncycastle.util.i.numberOfTrailingZeros(i11);
                if (iNumberOfTrailingZeros > 0) {
                    hh.n.shiftDownBits(length, iArrFromBigInteger, iNumberOfTrailingZeros, 0);
                    int i12 = iArrFromBigInteger2[0];
                    i10 ^= (iNumberOfTrailingZeros << 1) & (i12 ^ (i12 >>> 1));
                }
                int iCompare = hh.n.compare(length, iArrFromBigInteger, iArrFromBigInteger2);
                if (iCompare == 0) {
                    break;
                }
                if (iCompare < 0) {
                    i10 ^= iArrFromBigInteger[0] & iArrFromBigInteger2[0];
                    int[] iArr = iArrFromBigInteger2;
                    iArrFromBigInteger2 = iArrFromBigInteger;
                    iArrFromBigInteger = iArr;
                }
                while (true) {
                    int i13 = length - 1;
                    if (iArrFromBigInteger[i13] != 0) {
                        break;
                    }
                    length = i13;
                }
                hh.n.sub(length, iArrFromBigInteger, iArrFromBigInteger2, iArrFromBigInteger);
            }
        }
        if (hh.n.isOne(length, iArrFromBigInteger2)) {
            return 1 - (i10 & 2);
        }
        return 0;
    }

    public final BigInteger b(BigInteger bigInteger, e eVar) {
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger p10 = eVar.getP();
        BigInteger bigInteger2 = f24444e;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(p10.subtract(bigInteger2)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        BigInteger q10 = eVar.getQ();
        if (q10 != null && (!(p10.testBit(0) && p10.bitLength() - 1 == q10.bitLength() && p10.shiftRight(1).equals(q10)) ? f24443d.equals(bigInteger.modPow(q10, p10)) : 1 == a(bigInteger, p10))) {
            throw new IllegalArgumentException("Y value does not appear to be in correct group");
        }
        return bigInteger;
    }

    @Override // eg.d
    public boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).getY().equals(this.f24445c) && super.equals(obj);
    }

    public BigInteger getY() {
        return this.f24445c;
    }

    @Override // eg.d
    public int hashCode() {
        return this.f24445c.hashCode() ^ super.hashCode();
    }
}
