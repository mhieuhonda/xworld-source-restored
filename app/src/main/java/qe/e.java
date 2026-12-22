package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class e extends n {
    public static final String METHOD_NAME = "DELETE";

    public e() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "DELETE";
    }

    public e(URI uri) {
        setURI(uri);
    }

    public e(String str) {
        setURI(URI.create(str));
    }
}
