package dh;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24245c;

    public m(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f24243a = bigInteger;
        this.f24244b = bigInteger2;
        this.f24245c = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f24245c.equals(mVar.f24245c) && this.f24243a.equals(mVar.f24243a) && this.f24244b.equals(mVar.f24244b)) {
                return true;
            }
        }
        return false;
    }

    public BigInteger getA() {
        return this.f24245c;
    }

    public BigInteger getP() {
        return this.f24243a;
    }

    public BigInteger getQ() {
        return this.f24244b;
    }

    public int hashCode() {
        return (this.f24245c.hashCode() ^ this.f24243a.hashCode()) ^ this.f24244b.hashCode();
    }
}
