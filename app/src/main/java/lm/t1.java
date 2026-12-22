package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t1 extends org.web3j.abi.datatypes.u {
    public static final t1 DEFAULT = new t1(BigInteger.ZERO);

    public t1(BigInteger bigInteger) {
        super(160, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public t1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
