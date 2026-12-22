package bf;

import java.util.List;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public interface g {
    List<org.apache.http.d> formatCookies(List<c> list);

    int getVersion();

    org.apache.http.d getVersionHeader();

    boolean match(c cVar, e eVar);

    List<c> parse(org.apache.http.d dVar, e eVar) throws MalformedCookieException;

    void validate(c cVar, e eVar) throws MalformedCookieException;
}
