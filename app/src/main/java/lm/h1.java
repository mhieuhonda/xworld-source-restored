package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h1 extends org.web3j.abi.datatypes.l {
    public static final h1 DEFAULT = new h1(BigInteger.ZERO);

    public h1(BigInteger bigInteger) {
        super(72, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public h1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
