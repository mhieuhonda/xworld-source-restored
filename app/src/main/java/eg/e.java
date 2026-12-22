package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f24433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f24436g;

    public e(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public static int a(int i10) {
        if (i10 != 0 && i10 < 160) {
            return i10;
        }
        return 160;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (getQ() != null) {
            if (!getQ().equals(eVar.getQ())) {
                return false;
            }
        } else if (eVar.getQ() != null) {
            return false;
        }
        return eVar.getP().equals(this.f24431b) && eVar.getG().equals(this.f24430a);
    }

    public BigInteger getG() {
        return this.f24430a;
    }

    public BigInteger getJ() {
        return this.f24433d;
    }

    public int getL() {
        return this.f24435f;
    }

    public int getM() {
        return this.f24434e;
    }

    public BigInteger getP() {
        return this.f24431b;
    }

    public BigInteger getQ() {
        return this.f24432c;
    }

    public h getValidationParameters() {
        return this.f24436g;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, a(i10), i10, null, null);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11) {
        this(bigInteger, bigInteger2, bigInteger3, i10, i11, null, null);
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, h hVar) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i10 > bigInteger.bitLength() && !org.bouncycastle.util.o.isOverrideSet("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f24430a = bigInteger2;
        this.f24431b = bigInteger;
        this.f24432c = bigInteger3;
        this.f24434e = i10;
        this.f24435f = i11;
        this.f24433d = bigInteger4;
        this.f24436g = hVar;
    }

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, h hVar) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, hVar);
    }
}
