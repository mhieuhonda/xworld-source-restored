package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class k extends f {
    public static final String METHOD_NAME = "PATCH";

    public k() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "PATCH";
    }

    public k(URI uri) {
        setURI(uri);
    }

    public k(String str) {
        setURI(URI.create(str));
    }
}
