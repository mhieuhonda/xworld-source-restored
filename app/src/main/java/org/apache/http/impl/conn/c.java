package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends a {
    protected volatile b poolEntry;

    public c(org.apache.http.conn.b bVar, b bVar2) {
        super(bVar, bVar2.connection);
        this.poolEntry = bVar2;
    }

    @Deprecated
    public final void assertAttached() {
        if (this.poolEntry == null) {
            throw new ConnectionShutdownException();
        }
    }

    public void assertValid(b bVar) {
        if (isReleased() || bVar == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b poolEntry = getPoolEntry();
        if (poolEntry != null) {
            poolEntry.shutdownEntry();
        }
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        if (wrappedConnection != null) {
            wrappedConnection.close();
        }
    }

    @Override // org.apache.http.impl.conn.a
    public synchronized void detach() {
        this.poolEntry = null;
        super.detach();
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o, org.apache.http.conn.p
    public String getId() {
        return null;
    }

    @Deprecated
    public b getPoolEntry() {
        return this.poolEntry;
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o, org.apache.http.conn.n
    public org.apache.http.conn.routing.a getRoute() {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        if (poolEntry.tracker == null) {
            return null;
        }
        return poolEntry.tracker.toRoute();
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public Object getState() {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        return poolEntry.getState();
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public void layerProtocol(org.apache.http.protocol.f fVar, ff.d dVar) throws IOException {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        poolEntry.layerProtocol(fVar, dVar);
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public void open(org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        poolEntry.open(aVar, fVar, dVar);
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public void setState(Object obj) {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        poolEntry.setState(obj);
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public void shutdown() throws IOException {
        b poolEntry = getPoolEntry();
        if (poolEntry != null) {
            poolEntry.shutdownEntry();
        }
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        if (wrappedConnection != null) {
            wrappedConnection.shutdown();
        }
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public void tunnelProxy(HttpHost httpHost, boolean z10, ff.d dVar) throws IOException {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        poolEntry.tunnelProxy(httpHost, z10, dVar);
    }

    @Override // org.apache.http.impl.conn.a, org.apache.http.conn.o
    public void tunnelTarget(boolean z10, ff.d dVar) throws IOException {
        b poolEntry = getPoolEntry();
        assertValid(poolEntry);
        poolEntry.tunnelTarget(z10, dVar);
    }
}
