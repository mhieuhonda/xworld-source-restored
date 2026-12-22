package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a1 extends org.web3j.abi.datatypes.l {
    public static final a1 DEFAULT = new a1(BigInteger.ZERO);

    public a1(BigInteger bigInteger) {
        super(24, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public a1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
