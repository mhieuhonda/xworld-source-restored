package bl;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f16241a;

    public e(BigInteger bigInteger) {
        this.f16241a = bigInteger;
    }

    public static e getInstance(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(org.spongycastle.asn1.k.getInstance(obj).getValue());
        }
        return null;
    }

    public BigInteger getCRLNumber() {
        return this.f16241a;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        return new org.spongycastle.asn1.k(this.f16241a);
    }

    public String toString() {
        return "CRLNumber: " + getCRLNumber();
    }
}
