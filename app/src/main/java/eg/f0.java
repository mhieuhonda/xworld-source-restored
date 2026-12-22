package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i0 f24442d;

    public f0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f24439a = bigInteger;
        this.f24440b = bigInteger2;
        this.f24441c = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return f0Var.getP().equals(this.f24439a) && f0Var.getQ().equals(this.f24440b) && f0Var.getA().equals(this.f24441c);
    }

    public BigInteger getA() {
        return this.f24441c;
    }

    public BigInteger getP() {
        return this.f24439a;
    }

    public BigInteger getQ() {
        return this.f24440b;
    }

    public i0 getValidationParameters() {
        return this.f24442d;
    }

    public int hashCode() {
        return (this.f24439a.hashCode() ^ this.f24440b.hashCode()) ^ this.f24441c.hashCode();
    }

    public f0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, i0 i0Var) {
        this.f24441c = bigInteger3;
        this.f24439a = bigInteger;
        this.f24440b = bigInteger2;
        this.f24442d = i0Var;
    }
}
