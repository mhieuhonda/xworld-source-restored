package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class m extends f {
    public static final String METHOD_NAME = "PUT";

    public m() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "PUT";
    }

    public m(URI uri) {
        setURI(uri);
    }

    public m(String str) {
        setURI(URI.create(str));
    }
}
