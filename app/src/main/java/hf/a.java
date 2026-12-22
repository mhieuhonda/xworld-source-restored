package hf;

import java.security.cert.X509Certificate;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509Certificate[] f25489b;

    public a(String str, X509Certificate[] x509CertificateArr) {
        this.f25488a = (String) jf.a.notNull(str, "Private key type");
        this.f25489b = x509CertificateArr;
    }

    public X509Certificate[] getCertChain() {
        return this.f25489b;
    }

    public String getType() {
        return this.f25488a;
    }

    public String toString() {
        return this.f25488a + kotlinx.serialization.json.internal.b.COLON + Arrays.toString(this.f25489b);
    }
}
