package sl;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class n implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f45678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f45679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f45680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f45681d;

    public n(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f45678a = bigInteger;
        this.f45679b = bigInteger2;
        this.f45680c = bigInteger3;
        this.f45681d = bigInteger4;
    }

    public BigInteger getA() {
        return this.f45681d;
    }

    public BigInteger getP() {
        return this.f45679b;
    }

    public BigInteger getQ() {
        return this.f45680c;
    }

    public BigInteger getY() {
        return this.f45678a;
    }
}
