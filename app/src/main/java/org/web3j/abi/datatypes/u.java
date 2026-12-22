package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class u extends m {
    public static final u DEFAULT = new u(BigInteger.ZERO);
    public static final String TYPE_NAME = "uint";

    public u(int i10, BigInteger bigInteger) {
        super(TYPE_NAME, i10, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    @Override // org.web3j.abi.datatypes.m
    public boolean valid() {
        return super.valid() && this.f37263b.signum() >= 0;
    }

    public u(BigInteger bigInteger) {
        this(256, bigInteger);
    }
}
