package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class q2 extends org.web3j.abi.datatypes.u {
    public static final q2 DEFAULT = new q2(BigInteger.ZERO);

    public q2(BigInteger bigInteger) {
        super(8, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public q2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
