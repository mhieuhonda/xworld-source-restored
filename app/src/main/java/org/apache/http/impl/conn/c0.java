package org.apache.http.impl.conn;

import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 {
    public static ye.j createDefault() {
        ye.j jVar = new ye.j();
        jVar.register(new ye.f(HttpHost.DEFAULT_SCHEME_NAME, 80, ye.e.getSocketFactory()));
        jVar.register(new ye.f("https", 443, org.apache.http.conn.ssl.i.getSocketFactory()));
        return jVar;
    }

    public static ye.j createSystemDefault() {
        ye.j jVar = new ye.j();
        jVar.register(new ye.f(HttpHost.DEFAULT_SCHEME_NAME, 80, ye.e.getSocketFactory()));
        jVar.register(new ye.f("https", 443, org.apache.http.conn.ssl.i.getSystemSocketFactory()));
        return jVar;
    }
}
