package bl;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;

/* JADX INFO: loaded from: classes7.dex */
public class i extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.k f16258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.k f16259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.asn1.k f16260c;

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f16258a = new org.spongycastle.asn1.k(bigInteger);
        this.f16259b = new org.spongycastle.asn1.k(bigInteger2);
        this.f16260c = new org.spongycastle.asn1.k(bigInteger3);
    }

    public static i getInstance(org.spongycastle.asn1.y yVar, boolean z10) {
        return getInstance(org.spongycastle.asn1.s.getInstance(yVar, z10));
    }

    public BigInteger getG() {
        return this.f16260c.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f16258a.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f16259b.getPositiveValue();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f16258a);
        gVar.add(this.f16259b);
        gVar.add(this.f16260c);
        return new d1(gVar);
    }

    public static i getInstance(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(org.spongycastle.asn1.s.getInstance(obj));
        }
        return null;
    }

    public i(org.spongycastle.asn1.s sVar) {
        if (sVar.size() == 3) {
            Enumeration objects = sVar.getObjects();
            this.f16258a = org.spongycastle.asn1.k.getInstance(objects.nextElement());
            this.f16259b = org.spongycastle.asn1.k.getInstance(objects.nextElement());
            this.f16260c = org.spongycastle.asn1.k.getInstance(objects.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
    }
}
