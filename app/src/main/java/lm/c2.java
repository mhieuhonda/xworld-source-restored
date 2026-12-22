package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c2 extends org.web3j.abi.datatypes.u {
    public static final c2 DEFAULT = new c2(BigInteger.ZERO);

    public c2(BigInteger bigInteger) {
        super(224, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public c2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
