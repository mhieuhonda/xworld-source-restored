package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class j extends k {
    public static final j DEFAULT = new j(BigInteger.ZERO);
    public static final String TYPE_NAME = "fixed";

    public j(int i10, int i11, BigInteger bigInteger) {
        super(TYPE_NAME, i10, i11, bigInteger);
    }

    @Override // org.web3j.abi.datatypes.k, org.web3j.abi.datatypes.n, org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public j(BigInteger bigInteger) {
        this(128, 128, bigInteger);
    }

    public j(BigInteger bigInteger, BigInteger bigInteger2) {
        this(k.b(bigInteger, bigInteger2));
    }

    public j(int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        this(k.a(i10, i11, bigInteger, bigInteger2));
    }
}
