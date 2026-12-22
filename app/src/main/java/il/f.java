package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class f extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f25736d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f25737e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25738c;

    public f(BigInteger bigInteger, d dVar) {
        super(false, dVar);
        this.f25738c = a(bigInteger, dVar);
    }

    public final BigInteger a(BigInteger bigInteger, d dVar) {
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger bigInteger2 = f25737e;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(dVar.getP().subtract(bigInteger2)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        if (dVar.getQ() == null || f25736d.equals(bigInteger.modPow(dVar.getQ(), dVar.getP()))) {
            return bigInteger;
        }
        throw new IllegalArgumentException("Y value does not appear to be in correct group");
    }

    @Override // il.c
    public boolean equals(Object obj) {
        return (obj instanceof f) && ((f) obj).getY().equals(this.f25738c) && super.equals(obj);
    }

    public BigInteger getY() {
        return this.f25738c;
    }

    @Override // il.c
    public int hashCode() {
        return this.f25738c.hashCode() ^ super.hashCode();
    }
}
