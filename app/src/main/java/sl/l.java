package sl;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class l implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f45671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f45672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f45673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f45674d;

    public l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f45671a = bigInteger;
        this.f45672b = bigInteger2;
        this.f45673c = bigInteger3;
        this.f45674d = bigInteger4;
    }

    public BigInteger getA() {
        return this.f45674d;
    }

    public BigInteger getP() {
        return this.f45672b;
    }

    public BigInteger getQ() {
        return this.f45673c;
    }

    public BigInteger getX() {
        return this.f45671a;
    }
}
