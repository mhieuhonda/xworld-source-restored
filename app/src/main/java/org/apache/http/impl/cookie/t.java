package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class t extends d {
    public static boolean b(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        return upperCase.endsWith(".COM") || upperCase.endsWith(".EDU") || upperCase.endsWith(".NET") || upperCase.endsWith(".GOV") || upperCase.endsWith(".MIL") || upperCase.endsWith(".ORG") || upperCase.endsWith(".INT");
    }

    @Override // org.apache.http.impl.cookie.d, bf.b
    public String getAttributeName() {
        return bf.a.DOMAIN_ATTR;
    }

    @Override // org.apache.http.impl.cookie.d, bf.b, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        String host = eVar.getHost();
        String domain = cVar.getDomain();
        if (domain == null) {
            return false;
        }
        return host.endsWith(domain);
    }

    @Override // org.apache.http.impl.cookie.d, bf.b, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (jf.h.isBlank(str)) {
            throw new MalformedCookieException("Blank or null value for domain attribute");
        }
        lVar.setDomain(str);
    }

    @Override // org.apache.http.impl.cookie.d, bf.b, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        String host = eVar.getHost();
        String domain = cVar.getDomain();
        if (!host.equals(domain) && !d.a(domain, host)) {
            throw new CookieRestrictionViolationException("Illegal domain attribute \"" + domain + "\". Domain of origin: \"" + host + "\"");
        }
        if (host.contains(v8.a.JWT_DELIMITER)) {
            int iCountTokens = new StringTokenizer(domain, v8.a.JWT_DELIMITER).countTokens();
            if (!b(domain)) {
                if (iCountTokens >= 3) {
                    return;
                }
                throw new CookieRestrictionViolationException("Domain attribute \"" + domain + "\" violates the Netscape cookie specification");
            }
            if (iCountTokens >= 2) {
                return;
            }
            throw new CookieRestrictionViolationException("Domain attribute \"" + domain + "\" violates the Netscape cookie specification for special domains");
        }
    }
}
