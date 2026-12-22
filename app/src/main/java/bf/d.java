package bf;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    boolean match(c cVar, e eVar);

    void parse(l lVar, String str) throws MalformedCookieException;

    void validate(c cVar, e eVar) throws MalformedCookieException;
}
