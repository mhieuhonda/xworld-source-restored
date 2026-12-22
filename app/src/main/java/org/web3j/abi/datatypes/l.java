package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l extends m {
    public static final l DEFAULT = new l(BigInteger.ZERO);
    public static final String TYPE_NAME = "int";

    public l(BigInteger bigInteger) {
        this(256, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.m, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public l(int i10, BigInteger bigInteger) {
        super(TYPE_NAME, i10, bigInteger);
    }
}
