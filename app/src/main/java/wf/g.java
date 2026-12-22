package wf;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class g extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f47438a;

    public g(BigInteger bigInteger) {
        if (org.bouncycastle.util.b.ZERO.compareTo(bigInteger) > 0) {
            throw new IllegalArgumentException("Invalid CRL number : not in (0..MAX)");
        }
        this.f47438a = bigInteger;
    }

    public static g getInstance(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(org.bouncycastle.asn1.p.getInstance(obj).getValue());
        }
        return null;
    }

    public BigInteger getCRLNumber() {
        return this.f47438a;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        return new org.bouncycastle.asn1.p(this.f47438a);
    }

    public String toString() {
        return "CRLNumber: " + getCRLNumber();
    }
}
