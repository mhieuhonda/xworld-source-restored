package ml;

import bl.l;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.spongycastle.asn1.o;
import org.spongycastle.util.k;

/* JADX INFO: loaded from: classes7.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CRLSelector f33206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BigInteger f33209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f33210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33211f;

    /* JADX INFO: renamed from: ml.b$b, reason: collision with other inner class name */
    public static class C0478b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CRLSelector f33212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33213b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33214c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BigInteger f33215d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f33216e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33217f = false;

        public C0478b(CRLSelector cRLSelector) {
            this.f33212a = (CRLSelector) cRLSelector.clone();
        }

        public b build() {
            return new b(this);
        }

        public C0478b setCompleteCRLEnabled(boolean z10) {
            this.f33214c = z10;
            return this;
        }

        public C0478b setDeltaCRLIndicatorEnabled(boolean z10) {
            this.f33213b = z10;
            return this;
        }

        public void setIssuingDistributionPoint(byte[] bArr) {
            this.f33216e = org.spongycastle.util.a.clone(bArr);
        }

        public void setIssuingDistributionPointEnabled(boolean z10) {
            this.f33217f = z10;
        }

        public void setMaxBaseCRLNumber(BigInteger bigInteger) {
            this.f33215d = bigInteger;
        }
    }

    public static class c extends X509CRLSelector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f33218a;

        public c(b bVar) {
            this.f33218a = bVar;
            if (bVar.f33206a instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) bVar.f33206a;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        @Override // java.security.cert.X509CRLSelector, java.security.cert.CRLSelector
        public boolean match(CRL crl) {
            b bVar = this.f33218a;
            return bVar == null ? crl != null : bVar.match(crl);
        }
    }

    public static Collection<? extends CRL> getCRLs(b bVar, CertStore certStore) throws CertStoreException {
        return certStore.getCRLs(new c(bVar));
    }

    public X509Certificate getCertificateChecking() {
        CRLSelector cRLSelector = this.f33206a;
        if (cRLSelector instanceof X509CRLSelector) {
            return ((X509CRLSelector) cRLSelector).getCertificateChecking();
        }
        return null;
    }

    public byte[] getIssuingDistributionPoint() {
        return org.spongycastle.util.a.clone(this.f33210e);
    }

    public BigInteger getMaxBaseCRLNumber() {
        return this.f33209d;
    }

    public boolean isCompleteCRLEnabled() {
        return this.f33208c;
    }

    public boolean isDeltaCRLIndicatorEnabled() {
        return this.f33207b;
    }

    public boolean isIssuingDistributionPointEnabled() {
        return this.f33211f;
    }

    public b(C0478b c0478b) {
        this.f33206a = c0478b.f33212a;
        this.f33207b = c0478b.f33213b;
        this.f33208c = c0478b.f33214c;
        this.f33209d = c0478b.f33215d;
        this.f33210e = c0478b.f33216e;
        this.f33211f = c0478b.f33217f;
    }

    @Override // org.spongycastle.util.k
    public boolean match(CRL crl) {
        if (!(crl instanceof X509CRL)) {
            return this.f33206a.match(crl);
        }
        X509CRL x509crl = (X509CRL) crl;
        try {
            byte[] extensionValue = x509crl.getExtensionValue(l.deltaCRLIndicator.getId());
            org.spongycastle.asn1.k kVar = extensionValue != null ? org.spongycastle.asn1.k.getInstance(o.getInstance(extensionValue).getOctets()) : null;
            if (isDeltaCRLIndicatorEnabled() && kVar == null) {
                return false;
            }
            if (isCompleteCRLEnabled() && kVar != null) {
                return false;
            }
            if (kVar != null && this.f33209d != null && kVar.getPositiveValue().compareTo(this.f33209d) == 1) {
                return false;
            }
            if (this.f33211f) {
                byte[] extensionValue2 = x509crl.getExtensionValue(l.issuingDistributionPoint.getId());
                byte[] bArr = this.f33210e;
                if (bArr == null) {
                    if (extensionValue2 != null) {
                        return false;
                    }
                } else if (!org.spongycastle.util.a.areEqual(extensionValue2, bArr)) {
                    return false;
                }
            }
            return this.f33206a.match(crl);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // org.spongycastle.util.k
    public Object clone() {
        return this;
    }
}
