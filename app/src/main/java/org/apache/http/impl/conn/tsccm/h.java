package org.apache.http.impl.conn.tsccm;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.o;
import org.apache.http.impl.conn.c0;

/* JADX INFO: loaded from: classes7.dex */
public class h implements org.apache.http.conn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34745a;
    protected final org.apache.http.conn.c connOperator;
    protected final we.c connPerRoute;
    protected final org.apache.http.impl.conn.tsccm.a connectionPool;
    protected final e pool;
    protected final ye.j schemeRegistry;

    public class a implements org.apache.http.conn.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f34746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ org.apache.http.conn.routing.a f34747b;

        public a(f fVar, org.apache.http.conn.routing.a aVar) {
            this.f34746a = fVar;
            this.f34747b = aVar;
        }

        @Override // org.apache.http.conn.d
        public void abortRequest() {
            this.f34746a.abortRequest();
        }

        @Override // org.apache.http.conn.d
        public o getConnection(long j10, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
            jf.a.notNull(this.f34747b, "Route");
            if (h.this.f34745a.isDebugEnabled()) {
                h.this.f34745a.debug("Get connection: " + this.f34747b + ", timeout = " + j10);
            }
            return new d(h.this, this.f34746a.getPoolEntry(j10, timeUnit));
        }
    }

    public h(ye.j jVar) {
        this(jVar, -1L, TimeUnit.MILLISECONDS);
    }

    @Override // org.apache.http.conn.b
    public void closeExpiredConnections() {
        this.f34745a.debug("Closing expired connections");
        this.pool.closeExpiredConnections();
    }

    @Override // org.apache.http.conn.b
    public void closeIdleConnections(long j10, TimeUnit timeUnit) {
        if (this.f34745a.isDebugEnabled()) {
            this.f34745a.debug("Closing connections idle longer than " + j10 + " " + timeUnit);
        }
        this.pool.closeIdleConnections(j10, timeUnit);
    }

    public org.apache.http.conn.c createConnectionOperator(ye.j jVar) {
        return new org.apache.http.impl.conn.i(jVar);
    }

    @Deprecated
    public org.apache.http.impl.conn.tsccm.a createConnectionPool(ff.d dVar) {
        return new e(this.connOperator, dVar);
    }

    public void finalize() throws Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    public int getConnectionsInPool(org.apache.http.conn.routing.a aVar) {
        return this.pool.getConnectionsInPool(aVar);
    }

    public int getDefaultMaxPerRoute() {
        return this.connPerRoute.getDefaultMaxPerRoute();
    }

    public int getMaxForRoute(org.apache.http.conn.routing.a aVar) {
        return this.connPerRoute.getMaxForRoute(aVar);
    }

    public int getMaxTotal() {
        return this.pool.getMaxTotalConnections();
    }

    @Override // org.apache.http.conn.b
    public ye.j getSchemeRegistry() {
        return this.schemeRegistry;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    @Override // org.apache.http.conn.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void releaseConnection(org.apache.http.conn.o r8, long r9, java.util.concurrent.TimeUnit r11) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.tsccm.h.releaseConnection(org.apache.http.conn.o, long, java.util.concurrent.TimeUnit):void");
    }

    @Override // org.apache.http.conn.b
    public org.apache.http.conn.d requestConnection(org.apache.http.conn.routing.a aVar, Object obj) {
        return new a(this.pool.requestPoolEntry(aVar, obj), aVar);
    }

    public void setDefaultMaxPerRoute(int i10) {
        this.connPerRoute.setDefaultMaxPerRoute(i10);
    }

    public void setMaxForRoute(org.apache.http.conn.routing.a aVar, int i10) {
        this.connPerRoute.setMaxForRoute(aVar, i10);
    }

    public void setMaxTotal(int i10) {
        this.pool.setMaxTotalConnections(i10);
    }

    @Override // org.apache.http.conn.b
    public void shutdown() {
        this.f34745a.debug("Shutting down");
        this.pool.shutdown();
    }

    public h() {
        this(c0.createDefault());
    }

    public e createConnectionPool(long j10, TimeUnit timeUnit) {
        return new e(this.connOperator, this.connPerRoute, 20, j10, timeUnit);
    }

    public int getConnectionsInPool() {
        return this.pool.getConnectionsInPool();
    }

    public h(ye.j jVar, long j10, TimeUnit timeUnit) {
        this(jVar, j10, timeUnit, new we.c());
    }

    public h(ye.j jVar, long j10, TimeUnit timeUnit, we.c cVar) {
        jf.a.notNull(jVar, "Scheme registry");
        this.f34745a = org.apache.commons.logging.h.getLog(getClass());
        this.schemeRegistry = jVar;
        this.connPerRoute = cVar;
        this.connOperator = createConnectionOperator(jVar);
        e eVarCreateConnectionPool = createConnectionPool(j10, timeUnit);
        this.pool = eVarCreateConnectionPool;
        this.connectionPool = eVarCreateConnectionPool;
    }

    @Deprecated
    public h(ff.d dVar, ye.j jVar) {
        jf.a.notNull(jVar, "Scheme registry");
        this.f34745a = org.apache.commons.logging.h.getLog(getClass());
        this.schemeRegistry = jVar;
        this.connPerRoute = new we.c();
        this.connOperator = createConnectionOperator(jVar);
        e eVar = (e) createConnectionPool(dVar);
        this.pool = eVar;
        this.connectionPool = eVar;
    }
}
