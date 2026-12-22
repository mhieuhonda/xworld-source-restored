package org.apache.http.conn.ssl;

import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f34488b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34489a = org.apache.commons.logging.h.getLog(getClass());

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", TJAdUnitConstants.String.VIDEO_INFO, "lg", "ne", "net", "or", "org"};
        f34488b = strArr;
        Arrays.sort(strArr);
    }

    public static boolean a(String str, String str2, boolean z10) {
        boolean zEndsWith;
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        String[] strArrSplit = lowerCase2.split("\\.");
        if (strArrSplit.length < 3 || !strArrSplit[0].endsWith(Marker.ANY_MARKER) || (z10 && !b(strArrSplit))) {
            return lowerCase.equals(lowerCase2);
        }
        String str3 = strArrSplit[0];
        if (str3.length() > 1) {
            String strSubstring = str3.substring(0, str3.length() - 1);
            zEndsWith = lowerCase.startsWith(strSubstring) && lowerCase.substring(strSubstring.length()).endsWith(lowerCase2.substring(str3.length()));
        } else {
            zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
        }
        return zEndsWith && (!z10 || countDots(lowerCase) == countDots(lowerCase2));
    }

    public static boolean acceptableCountryWildcard(String str) {
        return b(str.split("\\."));
    }

    public static boolean b(String[] strArr) {
        return (strArr.length == 3 && strArr[2].length() == 2 && Arrays.binarySearch(f34488b, strArr[1]) >= 0) ? false : true;
    }

    public static int countDots(String str) {
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == '.') {
                i10++;
            }
        }
        return i10;
    }

    public static String[] getCNs(X509Certificate x509Certificate) {
        try {
            String strB = DefaultHostnameVerifier.b(x509Certificate.getSubjectX500Principal().toString());
            if (strB != null) {
                return new String[]{strB};
            }
        } catch (SSLException unused) {
        }
        return null;
    }

    public static String[] getDNSSubjectAlts(X509Certificate x509Certificate) {
        List<k> listC = DefaultHostnameVerifier.c(x509Certificate);
        if (listC == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (k kVar : listC) {
            if (kVar.getType() == 2) {
                arrayList.add(kVar.getValue());
            }
        }
        if (arrayList.isEmpty()) {
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return null;
    }

    @Override // org.apache.http.conn.ssl.m
    public final void verify(String str, SSLSocket sSLSocket) throws IOException {
        jf.a.notNull(str, "Host");
        SSLSession session = sSLSocket.getSession();
        if (session == null) {
            sSLSocket.getInputStream().available();
            session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.startHandshake();
                session = sSLSocket.getSession();
            }
        }
        verify(str, (X509Certificate) session.getPeerCertificates()[0]);
    }

    @Override // org.apache.http.conn.ssl.m
    public abstract /* synthetic */ void verify(String str, String[] strArr, String[] strArr2) throws SSLException;

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            verify(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException e10) {
            if (this.f34489a.isDebugEnabled()) {
                this.f34489a.debug(e10.getMessage(), e10);
            }
            return false;
        }
    }

    @Override // org.apache.http.conn.ssl.m
    public final void verify(String str, X509Certificate x509Certificate) throws SSLException {
        List<k> listC = DefaultHostnameVerifier.c(x509Certificate);
        ArrayList arrayList = new ArrayList();
        if (!af.b.isIPv4Address(str) && !af.b.isIPv6Address(str)) {
            for (k kVar : listC) {
                if (kVar.getType() == 2) {
                    arrayList.add(kVar.getValue());
                }
            }
        } else {
            for (k kVar2 : listC) {
                if (kVar2.getType() == 7) {
                    arrayList.add(kVar2.getValue());
                }
            }
        }
        String strB = DefaultHostnameVerifier.b(x509Certificate.getSubjectX500Principal().getName("RFC2253"));
        verify(str, strB != null ? new String[]{strB} : null, arrayList.isEmpty() ? null : (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void verify(String str, String[] strArr, String[] strArr2, boolean z10) throws SSLException {
        List<String> listAsList = null;
        String str2 = (strArr == null || strArr.length <= 0) ? null : strArr[0];
        if (strArr2 != null && strArr2.length > 0) {
            listAsList = Arrays.asList(strArr2);
        }
        String strK = af.b.isIPv6Address(str) ? DefaultHostnameVerifier.k(str.toLowerCase(Locale.ROOT)) : str;
        if (listAsList != null) {
            for (String strK2 : listAsList) {
                if (af.b.isIPv6Address(strK2)) {
                    strK2 = DefaultHostnameVerifier.k(strK2);
                }
                if (a(strK, strK2, z10)) {
                    return;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + listAsList);
        }
        if (str2 != null) {
            if (a(strK, af.b.isIPv6Address(str2) ? DefaultHostnameVerifier.k(str2) : str2, z10)) {
                return;
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
        }
        throw new SSLException("Certificate subject for <" + str + "> doesn't contain a common name and does not have alternative names");
    }
}
