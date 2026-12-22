package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e2 extends org.web3j.abi.datatypes.u {
    public static final e2 DEFAULT = new e2(BigInteger.ZERO);

    public e2(BigInteger bigInteger) {
        super(240, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public e2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
