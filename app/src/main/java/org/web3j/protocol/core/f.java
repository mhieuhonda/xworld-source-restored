package org.web3j.protocol.core;

import com.fasterxml.jackson.annotation.z;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f37314a;

    public f(BigInteger bigInteger) {
        this.f37314a = bigInteger;
    }

    public BigInteger getBlockNumber() {
        return this.f37314a;
    }

    @Override // org.web3j.protocol.core.e
    @z
    public String getValue() {
        return um.j.encodeQuantity(this.f37314a);
    }

    public f(long j10) {
        this(BigInteger.valueOf(j10));
    }
}
