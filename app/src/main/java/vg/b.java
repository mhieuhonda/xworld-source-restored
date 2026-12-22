package vg;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.bouncycastle.util.p;

/* JADX INFO: loaded from: classes7.dex */
public class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CRLSelector f47148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BigInteger f47151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f47152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47153f;

    /* JADX INFO: renamed from: vg.b$b, reason: collision with other inner class name */
    public static class C0696b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CRLSelector f47154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47155b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f47156c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BigInteger f47157d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f47158e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f47159f = false;

        public C0696b(CRLSelector cRLSelector) {
            this.f47154a = (CRLSelector) cRLSelector.clone();
        }

        public b build() {
            return new b(this);
        }

        public C0696b setCompleteCRLEnabled(boolean z10) {
            this.f47156c = z10;
            return this;
        }

        public C0696b setDeltaCRLIndicatorEnabled(boolean z10) {
            this.f47155b = z10;
            return this;
        }

        public void setIssuingDistributionPoint(byte[] bArr) {
            this.f47158e = org.bouncycastle.util.a.clone(bArr);
        }

        public void setIssuingDistributionPointEnabled(boolean z10) {
            this.f47159f = z10;
        }

        public void setMaxBaseCRLNumber(BigInteger bigInteger) {
            this.f47157d = bigInteger;
        }
    }

    public static class c extends X509CRLSelector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f47160a;

        public c(b bVar) {
            this.f47160a = bVar;
            if (bVar.f47148a instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) bVar.f47148a;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        @Override // java.security.cert.X509CRLSelector, java.security.cert.CRLSelector
        public boolean match(CRL crl) {
            b bVar = this.f47160a;
            return bVar == null ? crl != null : bVar.match(crl);
        }
    }

    public b(C0696b c0696b) {
        this.f47148a = c0696b.f47154a;
        this.f47149b = c0696b.f47155b;
        this.f47150c = c0696b.f47156c;
        this.f47151d = c0696b.f47157d;
        this.f47152e = c0696b.f47158e;
        this.f47153f = c0696b.f47159f;
    }

    public static Collection<? extends CRL> getCRLs(b bVar, CertStore certStore) throws CertStoreException {
        return certStore.getCRLs(new c(bVar));
    }

    public X509Certificate getCertificateChecking() {
        CRLSelector cRLSelector = this.f47148a;
        if (cRLSelector instanceof X509CRLSelector) {
            return ((X509CRLSelector) cRLSelector).getCertificateChecking();
        }
        return null;
    }

    public byte[] getIssuingDistributionPoint() {
        return org.bouncycastle.util.a.clone(this.f47152e);
    }

    public BigInteger getMaxBaseCRLNumber() {
        return this.f47151d;
    }

    public boolean isCompleteCRLEnabled() {
        return this.f47150c;
    }

    public boolean isDeltaCRLIndicatorEnabled() {
        return this.f47149b;
    }

    public boolean isIssuingDistributionPointEnabled() {
        return this.f47153f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (org.bouncycastle.util.a.areEqual(r0, r2) == false) goto L34;
     */
    @Override // org.bouncycastle.util.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean match(java.security.cert.CRL r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.security.cert.X509CRL
            if (r0 != 0) goto Lb
        L4:
            java.security.cert.CRLSelector r0 = r4.f47148a
            boolean r5 = r0.match(r5)
            return r5
        Lb:
            r0 = r5
            java.security.cert.X509CRL r0 = (java.security.cert.X509CRL) r0
            r1 = 0
            org.bouncycastle.asn1.u r2 = wf.n.deltaCRLIndicator     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = r2.getId()     // Catch: java.lang.Exception -> L6a
            byte[] r2 = r0.getExtensionValue(r2)     // Catch: java.lang.Exception -> L6a
            if (r2 == 0) goto L28
            org.bouncycastle.asn1.v r2 = org.bouncycastle.asn1.v.getInstance(r2)     // Catch: java.lang.Exception -> L6a
            byte[] r2 = r2.getOctets()     // Catch: java.lang.Exception -> L6a
            org.bouncycastle.asn1.p r2 = org.bouncycastle.asn1.p.getInstance(r2)     // Catch: java.lang.Exception -> L6a
            goto L29
        L28:
            r2 = 0
        L29:
            boolean r3 = r4.isDeltaCRLIndicatorEnabled()
            if (r3 == 0) goto L32
            if (r2 != 0) goto L32
            return r1
        L32:
            boolean r3 = r4.isCompleteCRLEnabled()
            if (r3 == 0) goto L3b
            if (r2 == 0) goto L3b
            return r1
        L3b:
            if (r2 == 0) goto L4f
            java.math.BigInteger r3 = r4.f47151d
            if (r3 == 0) goto L4f
            java.math.BigInteger r2 = r2.getPositiveValue()
            java.math.BigInteger r3 = r4.f47151d
            int r2 = r2.compareTo(r3)
            r3 = 1
            if (r2 != r3) goto L4f
            return r1
        L4f:
            boolean r2 = r4.f47153f
            if (r2 == 0) goto L4
            org.bouncycastle.asn1.u r2 = wf.n.issuingDistributionPoint
            java.lang.String r2 = r2.getId()
            byte[] r0 = r0.getExtensionValue(r2)
            byte[] r2 = r4.f47152e
            if (r2 != 0) goto L64
            if (r0 == 0) goto L4
            return r1
        L64:
            boolean r0 = org.bouncycastle.util.a.areEqual(r0, r2)
            if (r0 != 0) goto L4
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vg.b.match(java.security.cert.CRL):boolean");
    }

    @Override // org.bouncycastle.util.p, java.security.cert.CertSelector
    public Object clone() {
        return this;
    }
}
