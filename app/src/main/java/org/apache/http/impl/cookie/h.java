package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class h extends a implements bf.b {
    @Override // bf.b
    public String getAttributeName() {
        return bf.a.SECURE_ATTR;
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        return !cVar.isSecure() || eVar.isSecure();
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        lVar.setSecure(true);
    }
}
