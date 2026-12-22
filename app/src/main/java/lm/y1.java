package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class y1 extends org.web3j.abi.datatypes.u {
    public static final y1 DEFAULT = new y1(BigInteger.ZERO);

    public y1(BigInteger bigInteger) {
        super(192, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public y1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
