package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c1 extends org.web3j.abi.datatypes.l {
    public static final c1 DEFAULT = new c1(BigInteger.ZERO);

    public c1(BigInteger bigInteger) {
        super(32, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public c1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
