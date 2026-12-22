package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b2 extends org.web3j.abi.datatypes.u {
    public static final b2 DEFAULT = new b2(BigInteger.ZERO);

    public b2(BigInteger bigInteger) {
        super(216, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public b2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
