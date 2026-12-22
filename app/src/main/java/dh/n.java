package dh;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class n implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f24249d;

    public n(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f24246a = bigInteger;
        this.f24247b = bigInteger2;
        this.f24248c = bigInteger3;
        this.f24249d = bigInteger4;
    }

    public BigInteger getA() {
        return this.f24249d;
    }

    public BigInteger getP() {
        return this.f24247b;
    }

    public BigInteger getQ() {
        return this.f24248c;
    }

    public BigInteger getY() {
        return this.f24246a;
    }
}
