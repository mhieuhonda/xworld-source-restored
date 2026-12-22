package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class d1 extends org.web3j.abi.datatypes.l {
    public static final d1 DEFAULT = new d1(BigInteger.ZERO);

    public d1(BigInteger bigInteger) {
        super(40, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public d1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
