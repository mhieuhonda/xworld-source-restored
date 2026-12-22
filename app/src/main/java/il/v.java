package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class v extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25783c;

    public v(BigInteger bigInteger, t tVar) {
        super(false, tVar);
        this.f25783c = bigInteger;
    }

    @Override // il.s
    public boolean equals(Object obj) {
        return (obj instanceof v) && ((v) obj).getY().equals(this.f25783c) && super.equals(obj);
    }

    public BigInteger getY() {
        return this.f25783c;
    }

    @Override // il.s
    public int hashCode() {
        return this.f25783c.hashCode() ^ super.hashCode();
    }
}
