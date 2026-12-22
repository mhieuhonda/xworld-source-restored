package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class y0 extends org.web3j.abi.datatypes.l {
    public static final y0 DEFAULT = new y0(BigInteger.ZERO);

    public y0(BigInteger bigInteger) {
        super(240, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public y0(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
