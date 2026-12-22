package vg;

import java.io.IOException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import org.bouncycastle.util.p;

/* JADX INFO: loaded from: classes7.dex */
public class f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CertSelector f47167a;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CertSelector f47168a;

        public b(CertSelector certSelector) {
            this.f47168a = (CertSelector) certSelector.clone();
        }

        public f build() {
            return new f(this.f47168a);
        }
    }

    public static class c extends X509CertSelector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f47169a;

        public c(f fVar) {
            this.f47169a = fVar;
            if (fVar.f47167a instanceof X509CertSelector) {
                X509CertSelector x509CertSelector = (X509CertSelector) fVar.f47167a;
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
            f fVar = this.f47169a;
            return fVar == null ? certificate != null : fVar.match(certificate);
        }
    }

    public f(CertSelector certSelector) {
        this.f47167a = certSelector;
    }

    public static Collection<? extends Certificate> getCertificates(f fVar, CertStore certStore) throws CertStoreException {
        return certStore.getCertificates(new c(fVar));
    }

    @Override // org.bouncycastle.util.p, java.security.cert.CertSelector
    public Object clone() {
        return new f(this.f47167a);
    }

    public Certificate getCertificate() {
        CertSelector certSelector = this.f47167a;
        if (certSelector instanceof X509CertSelector) {
            return ((X509CertSelector) certSelector).getCertificate();
        }
        return null;
    }

    @Override // org.bouncycastle.util.p
    public boolean match(Certificate certificate) {
        return this.f47167a.match(certificate);
    }
}
