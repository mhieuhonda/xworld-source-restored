package org.apache.http.impl.cookie;

import java.util.Collections;
import java.util.List;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class o extends m {
    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<org.apache.http.d> formatCookies(List<bf.c> list) {
        return Collections.EMPTY_LIST;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public int getVersion() {
        return 0;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public org.apache.http.d getVersionHeader() {
        return null;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public boolean match(bf.c cVar, bf.e eVar) {
        return false;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<bf.c> parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException {
        return Collections.EMPTY_LIST;
    }
}
