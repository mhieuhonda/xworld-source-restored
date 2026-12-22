package org.apache.http.impl.conn;

import org.apache.http.HttpHost;
import org.apache.http.conn.UnsupportedSchemeException;

/* JADX INFO: loaded from: classes7.dex */
public class q implements org.apache.http.conn.r {
    public static final q INSTANCE = new q();

    @Override // org.apache.http.conn.r
    public int resolve(HttpHost httpHost) throws UnsupportedSchemeException {
        jf.a.notNull(httpHost, "HTTP host");
        int port = httpHost.getPort();
        if (port > 0) {
            return port;
        }
        String schemeName = httpHost.getSchemeName();
        if (schemeName.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME)) {
            return 80;
        }
        if (schemeName.equalsIgnoreCase("https")) {
            return 443;
        }
        throw new UnsupportedSchemeException(schemeName + " protocol is not supported");
    }
}
