package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class c0 extends a implements bf.b {
    @Override // bf.b
    public String getAttributeName() {
        return "version";
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (str == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        if (str.trim().isEmpty()) {
            throw new MalformedCookieException("Blank value for version attribute");
        }
        try {
            lVar.setVersion(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            throw new MalformedCookieException("Invalid version: " + e10.getMessage());
        }
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        if (cVar.getVersion() < 0) {
            throw new CookieRestrictionViolationException("Cookie version may not be negative");
        }
    }
}
