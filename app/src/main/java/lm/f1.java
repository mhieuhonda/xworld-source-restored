package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f1 extends org.web3j.abi.datatypes.l {
    public static final f1 DEFAULT = new f1(BigInteger.ZERO);

    public f1(BigInteger bigInteger) {
        super(56, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public f1(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
