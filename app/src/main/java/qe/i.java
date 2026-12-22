package qe;

import java.net.URI;

/* JADX INFO: loaded from: classes7.dex */
public class i extends n {
    public static final String METHOD_NAME = "HEAD";

    public i() {
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return "HEAD";
    }

    public i(URI uri) {
        setURI(uri);
    }

    public i(String str) {
        setURI(URI.create(str));
    }
}
