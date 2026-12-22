package org.apache.http.impl.conn;

import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.ProtocolException;
import org.apache.http.conn.UnsupportedSchemeException;

/* JADX INFO: loaded from: classes7.dex */
public class p implements xe.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.conn.r f34720a;

    public p(org.apache.http.conn.r rVar) {
        this.f34720a = rVar == null ? q.INSTANCE : rVar;
    }

    public HttpHost determineProxy(HttpHost httpHost, org.apache.http.o oVar, org.apache.http.protocol.f fVar) throws HttpException {
        return null;
    }

    @Override // xe.c
    public org.apache.http.conn.routing.a determineRoute(HttpHost httpHost, org.apache.http.o oVar, org.apache.http.protocol.f fVar) throws HttpException {
        jf.a.notNull(oVar, "Request");
        if (httpHost == null) {
            throw new ProtocolException("Target host is not specified");
        }
        oe.a requestConfig = se.a.adapt(fVar).getRequestConfig();
        InetAddress localAddress = requestConfig.getLocalAddress();
        HttpHost proxy = requestConfig.getProxy();
        if (proxy == null) {
            proxy = determineProxy(httpHost, oVar, fVar);
        }
        if (httpHost.getPort() <= 0) {
            try {
                httpHost = new HttpHost(httpHost.getHostName(), this.f34720a.resolve(httpHost), httpHost.getSchemeName());
            } catch (UnsupportedSchemeException e10) {
                throw new HttpException(e10.getMessage());
            }
        }
        boolean zEqualsIgnoreCase = httpHost.getSchemeName().equalsIgnoreCase("https");
        return proxy == null ? new org.apache.http.conn.routing.a(httpHost, localAddress, zEqualsIgnoreCase) : new org.apache.http.conn.routing.a(httpHost, localAddress, proxy, zEqualsIgnoreCase);
    }
}
