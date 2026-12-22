package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24438c;

    public f(BigInteger bigInteger, e eVar) {
        super(true, eVar);
        this.f24438c = bigInteger;
    }

    @Override // eg.d
    public boolean equals(Object obj) {
        return (obj instanceof f) && ((f) obj).getX().equals(this.f24438c) && super.equals(obj);
    }

    public BigInteger getX() {
        return this.f24438c;
    }

    @Override // eg.d
    public int hashCode() {
        return this.f24438c.hashCode() ^ super.hashCode();
    }
}
