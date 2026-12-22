package org.bouncycastle.jce.provider;

import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes7.dex */
public abstract class r {
    public static vf.c a(TrustAnchor trustAnchor) {
        return g(h(trustAnchor).getCA());
    }

    public static byte[] b(X500Principal x500Principal) {
        return m(k(x500Principal).getEncoded());
    }

    public static vf.c c(Object obj) {
        if (obj instanceof X509Certificate) {
            return e((X509Certificate) obj);
        }
        androidx.appcompat.app.d0.a(obj);
        throw null;
    }

    public static vf.c d(X509CRL x509crl) {
        return g(i(x509crl).getIssuerX500Principal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static vf.c e(X509Certificate x509Certificate) {
        return x509Certificate instanceof wg.a ? l(((wg.a) x509Certificate).getIssuerX500Name()) : g(j(x509Certificate).getIssuerX500Principal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static vf.c f(X509Certificate x509Certificate) {
        return x509Certificate instanceof wg.a ? l(((wg.a) x509Certificate).getSubjectX500Name()) : g(j(x509Certificate).getSubjectX500Principal());
    }

    public static vf.c g(X500Principal x500Principal) {
        return l(vf.c.getInstance(b(x500Principal)));
    }

    public static TrustAnchor h(TrustAnchor trustAnchor) {
        if (trustAnchor != null) {
            return trustAnchor;
        }
        throw new IllegalStateException();
    }

    public static X509CRL i(X509CRL x509crl) {
        if (x509crl != null) {
            return x509crl;
        }
        throw new IllegalStateException();
    }

    public static X509Certificate j(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            return x509Certificate;
        }
        throw new IllegalStateException();
    }

    public static X500Principal k(X500Principal x500Principal) {
        if (x500Principal != null) {
            return x500Principal;
        }
        throw new IllegalStateException();
    }

    public static vf.c l(vf.c cVar) {
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException();
    }

    public static byte[] m(byte[] bArr) {
        if (bArr != null) {
            return bArr;
        }
        throw new IllegalStateException();
    }
}
