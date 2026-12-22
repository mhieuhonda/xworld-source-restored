package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class t0 extends s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f24506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f24507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f24508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f24509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f24510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BigInteger f24511k;

    public t0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8, false);
    }

    public BigInteger getDP() {
        return this.f24509i;
    }

    public BigInteger getDQ() {
        return this.f24510j;
    }

    public BigInteger getP() {
        return this.f24507g;
    }

    public BigInteger getPublicExponent() {
        return this.f24506f;
    }

    public BigInteger getQ() {
        return this.f24508h;
    }

    public BigInteger getQInv() {
        return this.f24511k;
    }

    public t0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8, boolean z10) {
        super(true, bigInteger, bigInteger3, z10);
        this.f24506f = bigInteger2;
        this.f24507g = bigInteger4;
        this.f24508h = bigInteger5;
        this.f24509i = bigInteger6;
        this.f24510j = bigInteger7;
        this.f24511k = bigInteger8;
    }
}
