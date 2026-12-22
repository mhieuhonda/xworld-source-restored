package dh;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class l implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f24242d;

    public l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f24239a = bigInteger;
        this.f24240b = bigInteger2;
        this.f24241c = bigInteger3;
        this.f24242d = bigInteger4;
    }

    public BigInteger getA() {
        return this.f24242d;
    }

    public BigInteger getP() {
        return this.f24240b;
    }

    public BigInteger getQ() {
        return this.f24241c;
    }

    public BigInteger getX() {
        return this.f24239a;
    }
}
