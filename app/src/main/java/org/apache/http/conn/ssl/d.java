package org.apache.http.conn.ssl;

import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509Certificate[] f34491b;

    public d(String str, X509Certificate[] x509CertificateArr) {
        this.f34490a = (String) jf.a.notNull(str, "Private key type");
        this.f34491b = x509CertificateArr;
    }

    public X509Certificate[] getCertChain() {
        return this.f34491b;
    }

    public String getType() {
        return this.f34490a;
    }

    public String toString() {
        return this.f34490a + kotlinx.serialization.json.internal.b.COLON + Arrays.toString(this.f34491b);
    }
}
