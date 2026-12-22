package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class d0 implements bf.b {
    @Override // bf.b
    public String getAttributeName() {
        return bf.a.COMMENTURL_ATTR;
    }

    @Override // bf.b, bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        return true;
    }

    @Override // bf.b, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        if (lVar instanceof bf.k) {
            ((bf.k) lVar).setCommentURL(str);
        }
    }

    @Override // bf.b, bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
    }
}
