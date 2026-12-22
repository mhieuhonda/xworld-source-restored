package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25733c;

    public e(BigInteger bigInteger, d dVar) {
        super(true, dVar);
        this.f25733c = bigInteger;
    }

    @Override // il.c
    public boolean equals(Object obj) {
        return (obj instanceof e) && ((e) obj).getX().equals(this.f25733c) && super.equals(obj);
    }

    public BigInteger getX() {
        return this.f25733c;
    }

    @Override // il.c
    public int hashCode() {
        return this.f25733c.hashCode() ^ super.hashCode();
    }
}
