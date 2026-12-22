package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37260c;

    public k(String str, int i10, int i11, BigInteger bigInteger) {
        super(str + i10 + "x" + i11, bigInteger);
        this.f37260c = i10 + i11;
        if (!e(i10, i11, bigInteger)) {
            throw new UnsupportedOperationException("Bitsize must be 8 bit aligned, and in range 0 < bitSize <= 256");
        }
    }

    public static BigInteger a(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.shiftLeft(i11).or(bigInteger2.shiftLeft(i11 - ((bigInteger2.bitLength() + 3) & (-4))));
    }

    public static BigInteger b(BigInteger bigInteger, BigInteger bigInteger2) {
        return a(128, 128, bigInteger, bigInteger2);
    }

    public static boolean c(int i10, int i11, BigInteger bigInteger) {
        return bigInteger.bitCount() <= i10 + i11;
    }

    @Override // org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public final boolean d(int i10, int i11) {
        int i12;
        return i10 % 8 == 0 && i11 % 8 == 0 && (i12 = this.f37260c) > 0 && i12 <= 256;
    }

    public boolean e(int i10, int i11, BigInteger bigInteger) {
        return d(i10, i11) && c(i10, i11, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.n
    public int getBitSize() {
        return this.f37260c;
    }
}
