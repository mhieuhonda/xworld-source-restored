package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24425c;

    public b0(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return b0Var.getP().equals(this.f24424b) && b0Var.getG().equals(this.f24423a) && b0Var.getL() == this.f24425c;
    }

    public BigInteger getG() {
        return this.f24423a;
    }

    public int getL() {
        return this.f24425c;
    }

    public BigInteger getP() {
        return this.f24424b;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f24425c;
    }

    public b0(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f24423a = bigInteger2;
        this.f24424b = bigInteger;
        this.f24425c = i10;
    }
}
