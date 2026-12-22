package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class x1 extends org.web3j.abi.datatypes.u {
    public static final x1 DEFAULT = new x1(BigInteger.ZERO);

    public x1(BigInteger bigInteger) {
        super(184, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public x1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
