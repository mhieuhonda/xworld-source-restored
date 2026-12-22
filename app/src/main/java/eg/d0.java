package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class d0 extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24429c;

    public d0(BigInteger bigInteger, b0 b0Var) {
        super(false, b0Var);
        this.f24429c = bigInteger;
    }

    @Override // eg.a0
    public boolean equals(Object obj) {
        return (obj instanceof d0) && ((d0) obj).getY().equals(this.f24429c) && super.equals(obj);
    }

    public BigInteger getY() {
        return this.f24429c;
    }

    @Override // eg.a0
    public int hashCode() {
        return this.f24429c.hashCode() ^ super.hashCode();
    }
}
