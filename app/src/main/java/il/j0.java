package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class j0 extends i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f25756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f25757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f25758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f25759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f25760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f25761j;

    public j0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        super(true, bigInteger, bigInteger3);
        this.f25756e = bigInteger2;
        this.f25757f = bigInteger4;
        this.f25758g = bigInteger5;
        this.f25759h = bigInteger6;
        this.f25760i = bigInteger7;
        this.f25761j = bigInteger8;
    }

    public BigInteger getDP() {
        return this.f25759h;
    }

    public BigInteger getDQ() {
        return this.f25760i;
    }

    public BigInteger getP() {
        return this.f25757f;
    }

    public BigInteger getPublicExponent() {
        return this.f25756e;
    }

    public BigInteger getQ() {
        return this.f25758g;
    }

    public BigInteger getQInv() {
        return this.f25761j;
    }
}
