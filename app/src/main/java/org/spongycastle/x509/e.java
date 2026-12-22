package org.spongycastle.x509;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import org.spongycastle.util.k;

/* JADX INFO: loaded from: classes7.dex */
public class e extends X509CertSelector implements k {
    public static e getInstance(X509CertSelector x509CertSelector) {
        if (x509CertSelector == null) {
            throw new IllegalArgumentException("cannot create from null selector");
        }
        e eVar = new e();
        eVar.setAuthorityKeyIdentifier(x509CertSelector.getAuthorityKeyIdentifier());
        eVar.setBasicConstraints(x509CertSelector.getBasicConstraints());
        eVar.setCertificate(x509CertSelector.getCertificate());
        eVar.setCertificateValid(x509CertSelector.getCertificateValid());
        eVar.setMatchAllSubjectAltNames(x509CertSelector.getMatchAllSubjectAltNames());
        try {
            eVar.setPathToNames(x509CertSelector.getPathToNames());
            eVar.setExtendedKeyUsage(x509CertSelector.getExtendedKeyUsage());
            eVar.setNameConstraints(x509CertSelector.getNameConstraints());
            eVar.setPolicy(x509CertSelector.getPolicy());
            eVar.setSubjectPublicKeyAlgID(x509CertSelector.getSubjectPublicKeyAlgID());
            eVar.setSubjectAlternativeNames(x509CertSelector.getSubjectAlternativeNames());
            eVar.setIssuer(x509CertSelector.getIssuer());
            eVar.setKeyUsage(x509CertSelector.getKeyUsage());
            eVar.setPrivateKeyValid(x509CertSelector.getPrivateKeyValid());
            eVar.setSerialNumber(x509CertSelector.getSerialNumber());
            eVar.setSubject(x509CertSelector.getSubject());
            eVar.setSubjectKeyIdentifier(x509CertSelector.getSubjectKeyIdentifier());
            eVar.setSubjectPublicKey(x509CertSelector.getSubjectPublicKey());
            return eVar;
        } catch (IOException e10) {
            throw new IllegalArgumentException("error in passed in selector: " + e10);
        }
    }

    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector, org.spongycastle.util.k
    public Object clone() {
        return (e) super.clone();
    }

    @Override // org.spongycastle.util.k
    public boolean match(Object obj) {
        if (obj instanceof X509Certificate) {
            return super.match((Certificate) obj);
        }
        return false;
    }

    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
    public boolean match(Certificate certificate) {
        return match((Object) certificate);
    }
}
