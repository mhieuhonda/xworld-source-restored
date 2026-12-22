package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class u extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25782c;

    public u(BigInteger bigInteger, t tVar) {
        super(true, tVar);
        this.f25782c = bigInteger;
    }

    @Override // il.s
    public boolean equals(Object obj) {
        if ((obj instanceof u) && ((u) obj).getX().equals(this.f25782c)) {
            return super.equals(obj);
        }
        return false;
    }

    public BigInteger getX() {
        return this.f25782c;
    }

    @Override // il.s
    public int hashCode() {
        return getX().hashCode();
    }
}
