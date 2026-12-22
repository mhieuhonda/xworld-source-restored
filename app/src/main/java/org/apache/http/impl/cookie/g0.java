package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.StringTokenizer;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class g0 implements bf.b {
    public static int[] a(String str) throws MalformedCookieException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                int i11 = Integer.parseInt(stringTokenizer.nextToken().trim());
                iArr[i10] = i11;
                if (i11 < 0) {
                    throw new MalformedCookieException("Invalid Port attribute.");
                }
                i10++;
            } catch (NumberFormatException e10) {
                throw new MalformedCookieException("Invalid Port attribute: " + e10.getMessage());
            }
        }
        return iArr;
    }

    public static boolean b(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    @Override // bf.b
    public String getAttributeName() {
        return "port";
    }

    @Override // bf.b, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        int port = eVar.getPort();
        if ((cVar instanceof bf.a) && ((bf.a) cVar).containsAttribute("port")) {
            return cVar.getPorts() != null && b(port, cVar.getPorts());
        }
        return true;
    }

    @Override // bf.b, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (lVar instanceof bf.k) {
            bf.k kVar = (bf.k) lVar;
            if (str == null || str.trim().isEmpty()) {
                return;
            }
            kVar.setPorts(a(str));
        }
    }

    @Override // bf.b, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        int port = eVar.getPort();
        if ((cVar instanceof bf.a) && ((bf.a) cVar).containsAttribute("port") && !b(port, cVar.getPorts())) {
            throw new CookieRestrictionViolationException("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
        }
    }
}
