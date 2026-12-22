package qe;

import com.google.common.net.HttpHeaders;
import java.net.URI;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class j extends n {
    public static final String METHOD_NAME = "OPTIONS";

    public j() {
    }

    public Set<String> getAllowedMethods(org.apache.http.q qVar) {
        jf.a.notNull(qVar, "HTTP response");
        org.apache.http.g gVarHeaderIterator = qVar.headerIterator(HttpHeaders.ALLOW);
        HashSet hashSet = new HashSet();
        while (gVarHeaderIterator.hasNext()) {
            for (org.apache.http.e eVar : gVarHeaderIterator.nextHeader().getElements()) {
                hashSet.add(eVar.getName());
            }
        }
        return hashSet;
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "OPTIONS";
    }

    public j(URI uri) {
        setURI(uri);
    }

    public j(String str) {
        setURI(URI.create(str));
    }
}
