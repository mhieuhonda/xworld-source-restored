package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m1 extends org.web3j.abi.datatypes.u {
    public static final m1 DEFAULT = new m1(BigInteger.ZERO);

    public m1(BigInteger bigInteger) {
        super(104, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public m1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
