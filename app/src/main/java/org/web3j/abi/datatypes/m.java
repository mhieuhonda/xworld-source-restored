package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37261c;

    public m(String str, int i10, BigInteger bigInteger) {
        super(str + i10, bigInteger);
        this.f37261c = i10;
        if (!valid()) {
            throw new UnsupportedOperationException("Bit size must be 8 bit aligned, and in range 0 < bitSize <= 256");
        }
    }

    public static boolean a(int i10, BigInteger bigInteger) {
        return bigInteger.bitLength() <= i10;
    }

    public static boolean b(int i10) {
        return i10 % 8 == 0 && i10 > 0 && i10 <= 256;
    }

    @Override // org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // org.web3j.abi.datatypes.n
    public int getBitSize() {
        return this.f37261c;
    }

    public boolean valid() {
        return b(this.f37261c) && a(this.f37261c, this.f37263b);
    }
}
