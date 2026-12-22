package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h2 extends org.web3j.abi.datatypes.u {
    public static final h2 DEFAULT = new h2(BigInteger.ZERO);

    public h2(BigInteger bigInteger) {
        super(256, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public h2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
