package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f24466d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f24467e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24468c;

    public l(BigInteger bigInteger, j jVar) {
        super(false, jVar);
        this.f24468c = a(bigInteger, jVar);
    }

    public final BigInteger a(BigInteger bigInteger, j jVar) {
        if (jVar == null) {
            return bigInteger;
        }
        BigInteger bigInteger2 = f24467e;
        if (bigInteger2.compareTo(bigInteger) > 0 || jVar.getP().subtract(bigInteger2).compareTo(bigInteger) < 0 || !f24466d.equals(bigInteger.modPow(jVar.getQ(), jVar.getP()))) {
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        return bigInteger;
    }

    public BigInteger getY() {
        return this.f24468c;
    }
}
