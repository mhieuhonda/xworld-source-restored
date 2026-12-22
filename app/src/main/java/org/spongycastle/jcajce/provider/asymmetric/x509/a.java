package org.spongycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.io.InputStream;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36887b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36890e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36888c = "-----BEGIN PKCS7-----";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36891f = "-----END PKCS7-----";

    public a(String str) {
        this.f36886a = "-----BEGIN " + str + "-----";
        this.f36887b = "-----BEGIN X509 " + str + "-----";
        this.f36889d = "-----END " + str + "-----";
        this.f36890e = "-----END X509 " + str + "-----";
    }

    public final String a(InputStream inputStream) throws IOException {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            i10 = inputStream.read();
            if (i10 != 13 && i10 != 10 && i10 >= 0) {
                stringBuffer.append((char) i10);
            } else if (i10 < 0 || stringBuffer.length() != 0) {
                break;
            }
        }
        if (i10 < 0) {
            return null;
        }
        if (i10 == 13) {
            inputStream.mark(1);
            int i11 = inputStream.read();
            if (i11 == 10) {
                inputStream.mark(1);
            }
            if (i11 > 0) {
                inputStream.reset();
            }
        }
        return stringBuffer.toString();
    }

    public s b(InputStream inputStream) throws IOException {
        String strA;
        StringBuffer stringBuffer = new StringBuffer();
        do {
            strA = a(inputStream);
            if (strA == null || strA.startsWith(this.f36886a) || strA.startsWith(this.f36887b)) {
                break;
            }
        } while (!strA.startsWith(this.f36888c));
        while (true) {
            String strA2 = a(inputStream);
            if (strA2 == null || strA2.startsWith(this.f36889d) || strA2.startsWith(this.f36890e) || strA2.startsWith(this.f36891f)) {
                break;
            }
            stringBuffer.append(strA2);
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        try {
            return s.getInstance(org.spongycastle.util.encoders.a.decode(stringBuffer.toString()));
        } catch (Exception unused) {
            throw new IOException("malformed PEM data encountered");
        }
    }
}
