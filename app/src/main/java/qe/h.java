package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class h extends n {
    public static final String METHOD_NAME = "GET";

    public h() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "GET";
    }

    public h(URI uri) {
        setURI(uri);
    }

    public h(String str) {
        setURI(URI.create(str));
    }
}
