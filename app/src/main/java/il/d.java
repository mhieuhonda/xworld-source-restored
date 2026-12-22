package il;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class d implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f25724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f25725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f25726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f25729g;

    public d(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public static int a(int i10) {
        if (i10 != 0 && i10 < 160) {
            return i10;
        }
        return 160;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (getQ() != null) {
            if (!getQ().equals(dVar.getQ())) {
                return false;
            }
        } else if (dVar.getQ() != null) {
            return false;
        }
        return dVar.getP().equals(this.f25724b) && dVar.getG().equals(this.f25723a);
    }

    public BigInteger getG() {
        return this.f25723a;
    }

    public BigInteger getJ() {
        return this.f25726d;
    }

    public int getL() {
        return this.f25728f;
    }

    public int getM() {
        return this.f25727e;
    }

    public BigInteger getP() {
        return this.f25724b;
    }

    public BigInteger getQ() {
        return this.f25725c;
    }

    public g getValidationParameters() {
        return this.f25729g;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, a(i10), i10, null, null);
    }

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, i10, i11, null, null);
    }

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, g gVar) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, gVar);
    }

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, g gVar) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        this.f25723a = bigInteger2;
        this.f25724b = bigInteger;
        this.f25725c = bigInteger3;
        this.f25727e = i10;
        this.f25728f = i11;
        this.f25726d = bigInteger4;
        this.f25729g = gVar;
    }
}
