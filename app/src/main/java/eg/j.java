package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class j implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f24458d;

    public j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f24455a = bigInteger3;
        this.f24457c = bigInteger;
        this.f24456b = bigInteger2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.getP().equals(this.f24457c) && jVar.getQ().equals(this.f24456b) && jVar.getG().equals(this.f24455a);
    }

    public BigInteger getG() {
        return this.f24455a;
    }

    public BigInteger getP() {
        return this.f24457c;
    }

    public BigInteger getQ() {
        return this.f24456b;
    }

    public m getValidationParameters() {
        return this.f24458d;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }

    public j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, m mVar) {
        this.f24455a = bigInteger3;
        this.f24457c = bigInteger;
        this.f24456b = bigInteger2;
        this.f24458d = mVar;
    }
}
