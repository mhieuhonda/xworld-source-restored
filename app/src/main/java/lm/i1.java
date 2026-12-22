package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class i1 extends org.web3j.abi.datatypes.l {
    public static final i1 DEFAULT = new i1(BigInteger.ZERO);

    public i1(BigInteger bigInteger) {
        super(80, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public i1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
