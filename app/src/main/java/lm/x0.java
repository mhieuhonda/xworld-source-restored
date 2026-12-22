package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class x0 extends org.web3j.abi.datatypes.l {
    public static final x0 DEFAULT = new x0(BigInteger.ZERO);

    public x0(BigInteger bigInteger) {
        super(232, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public x0(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
