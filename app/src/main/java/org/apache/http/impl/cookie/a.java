package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements bf.d {
    @Override // bf.d
    public boolean match(bf.c cVar, bf.e eVar) {
        return true;
    }

    @Override // bf.d
    public abstract /* synthetic */ void parse(bf.l lVar, String str) throws MalformedCookieException;

    @Override // bf.d
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
    }
}
