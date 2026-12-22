package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f25780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25781c;

    public t(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.getP().equals(this.f25780b) && tVar.getG().equals(this.f25779a) && tVar.getL() == this.f25781c;
    }

    public BigInteger getG() {
        return this.f25779a;
    }

    public int getL() {
        return this.f25781c;
    }

    public BigInteger getP() {
        return this.f25780b;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f25781c;
    }

    public t(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f25779a = bigInteger2;
        this.f25780b = bigInteger;
        this.f25781c = i10;
    }
}
