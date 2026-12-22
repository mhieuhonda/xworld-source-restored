package ml;

import java.io.IOException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import org.spongycastle.util.k;

/* JADX INFO: loaded from: classes7.dex */
public class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CertSelector f33219a;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CertSelector f33220a;

        public b(CertSelector certSelector) {
            this.f33220a = (CertSelector) certSelector.clone();
        }

        public d build() {
            return new d(this.f33220a);
        }
    }

    public static class c extends X509CertSelector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f33221a;

        public c(d dVar) {
            this.f33221a = dVar;
            if (dVar.f33219a instanceof X509CertSelector) {
                X509CertSelector x509CertSelector = (X509CertSelector) dVar.f33219a;
                setAuthorityKeyIdentifier(x509CertSelector.getAuthorityKeyIdentifier());
                setBasicConstraints(x509CertSelector.getBasicConstraints());
                setCertificate(x509CertSelector.getCertificate());
                setCertificateValid(x509CertSelector.getCertificateValid());
                setKeyUsage(x509CertSelector.getKeyUsage());
                setMatchAllSubjectAltNames(x509CertSelector.getMatchAllSubjectAltNames());
                setPrivateKeyValid(x509CertSelector.getPrivateKeyValid());
                setSerialNumber(x509CertSelector.getSerialNumber());
                setSubjectKeyIdentifier(x509CertSelector.getSubjectKeyIdentifier());
                setSubjectPublicKey(x509CertSelector.getSubjectPublicKey());
                try {
                    setExtendedKeyUsage(x509CertSelector.getExtendedKeyUsage());
                    setIssuer(x509CertSelector.getIssuerAsBytes());
                    setNameConstraints(x509CertSelector.getNameConstraints());
                    setPathToNames(x509CertSelector.getPathToNames());
                    setPolicy(x509CertSelector.getPolicy());
                    setSubject(x509CertSelector.getSubjectAsBytes());
                    setSubjectAlternativeNames(x509CertSelector.getSubjectAlternativeNames());
                    setSubjectPublicKeyAlgID(x509CertSelector.getSubjectPublicKeyAlgID());
                } catch (IOException e10) {
                    throw new IllegalStateException("base selector invalid: " + e10.getMessage(), e10);
                }
            }
        }

        @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
        public boolean match(Certificate certificate) {
            d dVar = this.f33221a;
            return dVar == null ? certificate != null : dVar.match(certificate);
        }
    }

    public static Collection<? extends Certificate> getCertificates(d dVar, CertStore certStore) throws CertStoreException {
        return certStore.getCertificates(new c(dVar));
    }

    @Override // org.spongycastle.util.k
    public Object clone() {
        return new d(this.f33219a);
    }

    public d(CertSelector certSelector) {
        this.f33219a = certSelector;
    }

    @Override // org.spongycastle.util.k
    public boolean match(Certificate certificate) {
        return this.f33219a.match(certificate);
    }
}
