package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class o1 extends org.web3j.abi.datatypes.u {
    public static final o1 DEFAULT = new o1(BigInteger.ZERO);

    public o1(BigInteger bigInteger) {
        super(120, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public o1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
