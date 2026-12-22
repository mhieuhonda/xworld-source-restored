package org.apache.http.impl.conn;

import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public class m implements xe.c {
    protected final ye.j schemeRegistry;

    public m(ye.j jVar) {
        jf.a.notNull(jVar, "Scheme registry");
        this.schemeRegistry = jVar;
    }

    @Override // xe.c
    public org.apache.http.conn.routing.a determineRoute(HttpHost httpHost, org.apache.http.o oVar, org.apache.http.protocol.f fVar) throws HttpException {
        jf.a.notNull(oVar, "HTTP request");
        org.apache.http.conn.routing.a forcedRoute = we.d.getForcedRoute(oVar.getParams());
        if (forcedRoute != null) {
            return forcedRoute;
        }
        jf.b.notNull(httpHost, "Target host");
        InetAddress localAddress = we.d.getLocalAddress(oVar.getParams());
        HttpHost defaultProxy = we.d.getDefaultProxy(oVar.getParams());
        try {
            boolean zIsLayered = this.schemeRegistry.getScheme(httpHost.getSchemeName()).isLayered();
            return defaultProxy == null ? new org.apache.http.conn.routing.a(httpHost, localAddress, zIsLayered) : new org.apache.http.conn.routing.a(httpHost, localAddress, defaultProxy, zIsLayered);
        } catch (IllegalStateException e10) {
            throw new HttpException(e10.getMessage());
        }
    }
}
