package org.apache.http.impl.client;

import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: loaded from: classes7.dex */
public class o extends a {
    @Override // org.apache.http.impl.client.a
    public List<String> getAuthPreferences(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        List<String> list = (List) qVar.getParams().getParameter("http.auth.proxy-scheme-pref");
        return list != null ? list : super.getAuthPreferences(qVar, fVar);
    }

    @Override // org.apache.http.impl.client.a, ne.b
    public Map<String, org.apache.http.d> getChallenges(org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws MalformedChallengeException {
        jf.a.notNull(qVar, "HTTP response");
        return parseChallenges(qVar.getHeaders(HttpHeaders.PROXY_AUTHENTICATE));
    }

    @Override // org.apache.http.impl.client.a, ne.b
    public boolean isAuthenticationRequested(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(qVar, "HTTP response");
        return qVar.getStatusLine().getStatusCode() == 407;
    }
}
