package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t extends k {
    public static final t DEFAULT = new t(BigInteger.ZERO);
    public static final String TYPE_NAME = "ufixed";

    public t(int i10, int i11, BigInteger bigInteger) {
        super(TYPE_NAME, i10, i11, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.k, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // org.web3j.abi.datatypes.k
    public boolean e(int i10, int i11, BigInteger bigInteger) {
        return super.e(i10, i11, bigInteger) && bigInteger.signum() != -1;
    }

    public t(BigInteger bigInteger) {
        this(128, 128, bigInteger);
    }

    public t(BigInteger bigInteger, BigInteger bigInteger2) {
        this(k.b(bigInteger, bigInteger2));
    }

    public t(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        this(k.a(i10, i11, bigInteger, bigInteger2));
    }
}
