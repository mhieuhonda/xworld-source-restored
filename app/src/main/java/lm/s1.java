package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class s1 extends org.web3j.abi.datatypes.u {
    public static final s1 DEFAULT = new s1(BigInteger.ZERO);

    public s1(BigInteger bigInteger) {
        super(152, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public s1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
