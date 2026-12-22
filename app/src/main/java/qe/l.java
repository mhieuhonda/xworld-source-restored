package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class l extends f {
    public static final String METHOD_NAME = "POST";

    public l() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "POST";
    }

    public l(URI uri) {
        setURI(uri);
    }

    public l(String str) {
        setURI(URI.create(str));
    }
}
