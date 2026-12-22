package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m0 extends org.web3j.abi.datatypes.l {
    public static final m0 DEFAULT = new m0(BigInteger.ZERO);

    public m0(BigInteger bigInteger) {
        super(152, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public m0(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
