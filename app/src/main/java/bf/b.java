package bf;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends d {
    String getAttributeName();

    @Override // bf.d
    /* synthetic */ boolean match(c cVar, e eVar);

    @Override // bf.d
    /* synthetic */ void parse(l lVar, String str) throws MalformedCookieException;

    @Override // bf.d
    /* synthetic */ void validate(c cVar, e eVar) throws MalformedCookieException;
}
