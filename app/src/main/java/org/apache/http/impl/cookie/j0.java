package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class j0 implements bf.b {
    @Override // bf.b
    public String getAttributeName() {
        return "version";
    }

    @Override // bf.b, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        return true;
    }

    @Override // bf.b, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        int i10;
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (str == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        try {
            i10 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            i10 = -1;
        }
        if (i10 < 0) {
            throw new MalformedCookieException("Invalid cookie version.");
        }
        lVar.setVersion(i10);
    }

    @Override // bf.b, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        if ((cVar instanceof bf.k) && (cVar instanceof bf.a) && !((bf.a) cVar).containsAttribute("version")) {
            throw new CookieRestrictionViolationException("Violates RFC 2965. Version attribute is required.");
        }
    }
}
