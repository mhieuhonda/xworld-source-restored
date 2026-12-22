package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f25762d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f25763e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25764c;

    public k(BigInteger bigInteger, i iVar) {
        super(false, iVar);
        this.f25764c = a(bigInteger, iVar);
    }

    public final BigInteger a(BigInteger bigInteger, i iVar) {
        if (iVar == null) {
            return bigInteger;
        }
        BigInteger bigInteger2 = f25763e;
        if (bigInteger2.compareTo(bigInteger) > 0 || iVar.getP().subtract(bigInteger2).compareTo(bigInteger) < 0 || !f25762d.equals(bigInteger.modPow(iVar.getQ(), iVar.getP()))) {
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        return bigInteger;
    }

    public BigInteger getY() {
        return this.f25764c;
    }
}
