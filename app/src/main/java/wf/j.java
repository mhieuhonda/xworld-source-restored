package wf;

import java.util.Enumeration;
import org.bouncycastle.asn1.w1;
import wf.e0;

/* JADX INFO: loaded from: classes7.dex */
public class j extends org.bouncycastle.asn1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f47449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f47450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.asn1.b f47451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47452d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47453e;

    public j(org.bouncycastle.asn1.b0 b0Var) {
        if (b0Var.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for CertificateList");
        }
        this.f47449a = e0.getInstance(b0Var.getObjectAt(0));
        this.f47450b = b.getInstance(b0Var.getObjectAt(1));
        this.f47451c = org.bouncycastle.asn1.b.getInstance(b0Var.getObjectAt(2));
    }

    public static j getInstance(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(org.bouncycastle.asn1.b0.getInstance(obj));
        }
        return null;
    }

    public vf.c getIssuer() {
        return this.f47449a.getIssuer();
    }

    public g0 getNextUpdate() {
        return this.f47449a.getNextUpdate();
    }

    public Enumeration getRevokedCertificateEnumeration() {
        return this.f47449a.getRevokedCertificateEnumeration();
    }

    public e0.b[] getRevokedCertificates() {
        return this.f47449a.getRevokedCertificates();
    }

    public org.bouncycastle.asn1.b getSignature() {
        return this.f47451c;
    }

    public b getSignatureAlgorithm() {
        return this.f47450b;
    }

    public e0 getTBSCertList() {
        return this.f47449a;
    }

    public g0 getThisUpdate() {
        return this.f47449a.getThisUpdate();
    }

    public int getVersionNumber() {
        return this.f47449a.getVersionNumber();
    }

    @Override // org.bouncycastle.asn1.s
    public int hashCode() {
        if (!this.f47452d) {
            this.f47453e = super.hashCode();
            this.f47452d = true;
        }
        return this.f47453e;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.add(this.f47449a);
        gVar.add(this.f47450b);
        gVar.add(this.f47451c);
        return new w1(gVar);
    }

    public static j getInstance(org.bouncycastle.asn1.j0 j0Var, boolean z10) {
        return getInstance(org.bouncycastle.asn1.b0.getInstance(j0Var, z10));
    }
}
