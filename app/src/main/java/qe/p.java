package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class p extends n {
    public static final String METHOD_NAME = "TRACE";

    public p() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "TRACE";
    }

    public p(URI uri) {
        setURI(uri);
    }

    public p(String str) {
        setURI(URI.create(str));
    }
}
