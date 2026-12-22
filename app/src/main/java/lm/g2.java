package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class g2 extends org.web3j.abi.datatypes.u {
    public static final g2 DEFAULT = new g2(BigInteger.ZERO);

    public g2(BigInteger bigInteger) {
        super(24, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public g2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
