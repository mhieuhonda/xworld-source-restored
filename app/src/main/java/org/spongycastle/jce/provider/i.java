package org.spongycastle.jce.provider;

import androidx.appcompat.app.d0;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    public static al.c a(TrustAnchor trustAnchor) {
        return al.c.getInstance(trustAnchor.getCA().getEncoded());
    }

    public static al.c b(Object obj) {
        if (obj instanceof X509Certificate) {
            return d((X509Certificate) obj);
        }
        d0.a(obj);
        throw null;
    }

    public static al.c c(X509CRL x509crl) {
        return al.c.getInstance(x509crl.getIssuerX500Principal().getEncoded());
    }

    public static al.c d(X509Certificate x509Certificate) {
        return al.c.getInstance(x509Certificate.getIssuerX500Principal().getEncoded());
    }

    public static al.c e(X509Certificate x509Certificate) {
        return al.c.getInstance(x509Certificate.getSubjectX500Principal().getEncoded());
    }
}
