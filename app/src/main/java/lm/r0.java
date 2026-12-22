package lm;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class r0 extends org.web3j.abi.datatypes.l {
    public static final r0 DEFAULT = new r0(BigInteger.ZERO);

    public r0(BigInteger bigInteger) {
        super(184, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.l, org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return org.web3j.abi.datatypes.r.a(this);
    }

    public r0(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
