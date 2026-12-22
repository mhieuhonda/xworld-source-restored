package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    protected final org.apache.http.conn.c connOperator;
    protected final org.apache.http.conn.q connection;
    protected volatile org.apache.http.conn.routing.a route;
    protected volatile Object state;
    protected volatile org.apache.http.conn.routing.b tracker;

    public b(org.apache.http.conn.c cVar, org.apache.http.conn.routing.a aVar) {
        jf.a.notNull(cVar, "Connection operator");
        this.connOperator = cVar;
        this.connection = cVar.createConnection();
        this.route = aVar;
        this.tracker = null;
    }

    public Object getState() {
        return this.state;
    }

    public void layerProtocol(org.apache.http.protocol.f fVar, ff.d dVar) throws IOException {
        jf.a.notNull(dVar, "HTTP parameters");
        jf.b.notNull(this.tracker, "Route tracker");
        jf.b.check(this.tracker.isConnected(), "Connection not open");
        jf.b.check(this.tracker.isTunnelled(), "Protocol layering without a tunnel not supported");
        jf.b.check(!this.tracker.isLayered(), "Multiple protocol layering not supported");
        this.connOperator.updateSecureConnection(this.connection, this.tracker.getTargetHost(), fVar, dVar);
        this.tracker.layerProtocol(this.connection.isSecure());
    }

    public void open(org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException {
        jf.a.notNull(aVar, "Route");
        jf.a.notNull(dVar, "HTTP parameters");
        if (this.tracker != null) {
            jf.b.check(!this.tracker.isConnected(), "Connection already open");
        }
        this.tracker = new org.apache.http.conn.routing.b(aVar);
        HttpHost proxyHost = aVar.getProxyHost();
        this.connOperator.openConnection(this.connection, proxyHost != null ? proxyHost : aVar.getTargetHost(), aVar.getLocalAddress(), fVar, dVar);
        org.apache.http.conn.routing.b bVar = this.tracker;
        if (bVar == null) {
            throw new InterruptedIOException("Request aborted");
        }
        if (proxyHost == null) {
            bVar.connectTarget(this.connection.isSecure());
        } else {
            bVar.connectProxy(proxyHost, this.connection.isSecure());
        }
    }

    public void setState(Object obj) {
        this.state = obj;
    }

    public void shutdownEntry() {
        this.tracker = null;
        this.state = null;
    }

    public void tunnelProxy(HttpHost httpHost, boolean z10, ff.d dVar) throws IOException {
        jf.a.notNull(httpHost, "Next proxy");
        jf.a.notNull(dVar, "Parameters");
        jf.b.notNull(this.tracker, "Route tracker");
        jf.b.check(this.tracker.isConnected(), "Connection not open");
        this.connection.update(null, httpHost, z10, dVar);
        this.tracker.tunnelProxy(httpHost, z10);
    }

    public void tunnelTarget(boolean z10, ff.d dVar) throws IOException {
        jf.a.notNull(dVar, "HTTP parameters");
        jf.b.notNull(this.tracker, "Route tracker");
        jf.b.check(this.tracker.isConnected(), "Connection not open");
        jf.b.check(!this.tracker.isTunnelled(), "Connection is already tunnelled");
        this.connection.update(null, this.tracker.getTargetHost(), z10, dVar);
        this.tracker.tunnelTarget(z10);
    }
}
