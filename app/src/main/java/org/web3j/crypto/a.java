package org.web3j.crypto;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final BigInteger f37280r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final BigInteger f37281s;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f37280r = bigInteger;
        this.f37281s = bigInteger2;
    }

    public boolean isCanonical() {
        return this.f37281s.compareTo(g.f37289b) <= 0;
    }

    public a toCanonicalised() {
        return !isCanonical() ? new a(this.f37280r, g.f37288a.getN().subtract(this.f37281s)) : this;
    }
}
