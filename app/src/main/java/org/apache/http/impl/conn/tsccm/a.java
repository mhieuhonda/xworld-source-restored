package org.apache.http.impl.conn.tsccm;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.q;
import org.apache.http.impl.conn.s;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    protected volatile boolean isShutDown;
    protected Set<c> issuedConnections;
    protected int numConnections;
    protected ReferenceQueue<Object> refQueue;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34729a = org.apache.commons.logging.h.getLog(getClass());
    protected Set<b> leasedConnections = new HashSet();
    protected s idleConnHandler = new s();
    protected final Lock poolLock = new ReentrantLock();

    public void closeConnection(q qVar) {
        if (qVar != null) {
            try {
                qVar.close();
            } catch (IOException e10) {
                this.f34729a.debug("I/O error closing connection", e10);
            }
        }
    }

    public void closeExpiredConnections() {
        this.poolLock.lock();
        try {
            this.idleConnHandler.closeExpiredConnections();
        } finally {
            this.poolLock.unlock();
        }
    }

    public void closeIdleConnections(long j10, TimeUnit timeUnit) {
        jf.a.notNull(timeUnit, "Time unit");
        this.poolLock.lock();
        try {
            this.idleConnHandler.closeIdleConnections(timeUnit.toMillis(j10));
        } finally {
            this.poolLock.unlock();
        }
    }

    public abstract void deleteClosedConnections();

    public void enableConnectionGC() throws IllegalStateException {
    }

    public abstract void freeEntry(b bVar, boolean z10, long j10, TimeUnit timeUnit);

    public final b getEntry(org.apache.http.conn.routing.a aVar, Object obj, long j10, TimeUnit timeUnit) throws ConnectionPoolTimeoutException, InterruptedException {
        return requestPoolEntry(aVar, obj).getPoolEntry(j10, timeUnit);
    }

    public abstract void handleLostEntry(org.apache.http.conn.routing.a aVar);

    public void handleReference(Reference<?> reference) {
    }

    public abstract f requestPoolEntry(org.apache.http.conn.routing.a aVar, Object obj);

    public void shutdown() {
        this.poolLock.lock();
        try {
            if (!this.isShutDown) {
                Iterator<b> it = this.leasedConnections.iterator();
                while (it.hasNext()) {
                    b next = it.next();
                    it.remove();
                    closeConnection(next.getConnection());
                }
                this.idleConnHandler.removeAll();
                this.isShutDown = true;
            }
            this.poolLock.unlock();
        } catch (Throwable th2) {
            this.poolLock.unlock();
            throw th2;
        }
    }
}
