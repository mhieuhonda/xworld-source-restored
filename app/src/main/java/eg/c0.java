package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24427c;

    public c0(BigInteger bigInteger, b0 b0Var) {
        super(true, b0Var);
        this.f24427c = bigInteger;
    }

    @Override // eg.a0
    public boolean equals(Object obj) {
        if ((obj instanceof c0) && ((c0) obj).getX().equals(this.f24427c)) {
            return super.equals(obj);
        }
        return false;
    }

    public BigInteger getX() {
        return this.f24427c;
    }

    @Override // eg.a0
    public int hashCode() {
        return getX().hashCode();
    }
}
