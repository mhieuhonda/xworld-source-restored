package sl;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f45675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f45676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f45677c;

    public m(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f45675a = bigInteger;
        this.f45676b = bigInteger2;
        this.f45677c = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f45677c.equals(mVar.f45677c) && this.f45675a.equals(mVar.f45675a) && this.f45676b.equals(mVar.f45676b)) {
                return true;
            }
        }
        return false;
    }

    public BigInteger getA() {
        return this.f45677c;
    }

    public BigInteger getP() {
        return this.f45675a;
    }

    public BigInteger getQ() {
        return this.f45676b;
    }

    public int hashCode() {
        return (this.f45677c.hashCode() ^ this.f45675a.hashCode()) ^ this.f45676b.hashCode();
    }
}
