package se;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.q;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public class l implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f45629a = org.apache.commons.logging.h.getLog(getClass());

    public static String a(bf.c cVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.getName());
        sb2.append("=\"");
        String value = cVar.getValue();
        if (value != null) {
            if (value.length() > 100) {
                value = value.substring(0, 100) + "...";
            }
            sb2.append(value);
        }
        sb2.append("\"");
        sb2.append(", version:");
        sb2.append(Integer.toString(cVar.getVersion()));
        sb2.append(", domain:");
        sb2.append(cVar.getDomain());
        sb2.append(", path:");
        sb2.append(cVar.getPath());
        sb2.append(", expiry:");
        sb2.append(cVar.getExpiryDate());
        return sb2.toString();
    }

    public final void b(org.apache.http.g gVar, bf.g gVar2, bf.e eVar, ne.f fVar) {
        while (gVar.hasNext()) {
            org.apache.http.d dVarNextHeader = gVar.nextHeader();
            try {
                for (bf.c cVar : gVar2.parse(dVarNextHeader, eVar)) {
                    try {
                        gVar2.validate(cVar, eVar);
                        fVar.addCookie(cVar);
                        if (this.f45629a.isDebugEnabled()) {
                            this.f45629a.debug("Cookie accepted [" + a(cVar) + "]");
                        }
                    } catch (MalformedCookieException e10) {
                        if (this.f45629a.isWarnEnabled()) {
                            this.f45629a.warn("Cookie rejected [" + a(cVar) + "] " + e10.getMessage());
                        }
                    }
                }
            } catch (MalformedCookieException e11) {
                if (this.f45629a.isWarnEnabled()) {
                    this.f45629a.warn("Invalid cookie header: \"" + dVarNextHeader + "\". " + e11.getMessage());
                }
            }
        }
    }

    @Override // org.apache.http.s
    public void process(q qVar, org.apache.http.protocol.f fVar) throws HttpException, IOException {
        jf.a.notNull(qVar, "HTTP request");
        jf.a.notNull(fVar, "HTTP context");
        a aVarAdapt = a.adapt(fVar);
        bf.g cookieSpec = aVarAdapt.getCookieSpec();
        if (cookieSpec == null) {
            this.f45629a.debug("Cookie spec not specified in HTTP context");
            return;
        }
        ne.f cookieStore = aVarAdapt.getCookieStore();
        if (cookieStore == null) {
            this.f45629a.debug("Cookie store not specified in HTTP context");
            return;
        }
        bf.e cookieOrigin = aVarAdapt.getCookieOrigin();
        if (cookieOrigin == null) {
            this.f45629a.debug("Cookie origin not specified in HTTP context");
            return;
        }
        b(qVar.headerIterator(HttpHeaders.SET_COOKIE), cookieSpec, cookieOrigin, cookieStore);
        if (cookieSpec.getVersion() > 0) {
            b(qVar.headerIterator(HttpHeaders.SET_COOKIE2), cookieSpec, cookieOrigin, cookieStore);
        }
    }
}
