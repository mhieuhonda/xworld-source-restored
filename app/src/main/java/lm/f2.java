package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f2 extends org.web3j.abi.datatypes.u {
    public static final f2 DEFAULT = new f2(BigInteger.ZERO);

    public f2(BigInteger bigInteger) {
        super(248, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.u, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public f2(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
