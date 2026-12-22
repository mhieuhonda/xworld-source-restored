package org.apache.http.impl.conn.tsccm;

import java.io.IOException;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34743a;
    protected final we.b connPerRoute;
    protected final LinkedList<b> freeEntries;
    protected final int maxEntries;
    protected int numEntries;
    protected final org.apache.http.conn.routing.a route;
    protected final Queue<i> waitingThreads;

    public class a implements we.b {
        public a() {
        }

        @Override // we.b
        public int getMaxForRoute(org.apache.http.conn.routing.a aVar) {
            return g.this.maxEntries;
        }
    }

    @Deprecated
    public g(org.apache.http.conn.routing.a aVar, int i10) {
        this.f34743a = org.apache.commons.logging.h.getLog(getClass());
        this.route = aVar;
        this.maxEntries = i10;
        this.connPerRoute = new a();
        this.freeEntries = new LinkedList<>();
        this.waitingThreads = new LinkedList();
        this.numEntries = 0;
    }

    public b allocEntry(Object obj) {
        if (!this.freeEntries.isEmpty()) {
            LinkedList<b> linkedList = this.freeEntries;
            ListIterator<b> listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                b bVarPrevious = listIterator.previous();
                if (bVarPrevious.getState() == null || jf.f.equals(obj, bVarPrevious.getState())) {
                    listIterator.remove();
                    return bVarPrevious;
                }
            }
        }
        if (getCapacity() != 0 || this.freeEntries.isEmpty()) {
            return null;
        }
        b bVarRemove = this.freeEntries.remove();
        bVarRemove.shutdownEntry();
        try {
            bVarRemove.getConnection().close();
            return bVarRemove;
        } catch (IOException e10) {
            this.f34743a.debug("I/O error closing connection", e10);
            return bVarRemove;
        }
    }

    public void createdEntry(b bVar) {
        jf.a.check(this.route.equals(bVar.getPlannedRoute()), "Entry not planned for this pool");
        this.numEntries++;
    }

    public boolean deleteEntry(b bVar) {
        boolean zRemove = this.freeEntries.remove(bVar);
        if (zRemove) {
            this.numEntries--;
        }
        return zRemove;
    }

    public void dropEntry() {
        jf.b.check(this.numEntries > 0, "There is no entry that could be dropped");
        this.numEntries--;
    }

    public void freeEntry(b bVar) {
        int i10 = this.numEntries;
        if (i10 < 1) {
            throw new IllegalStateException("No entry created for this pool. " + this.route);
        }
        if (i10 > this.freeEntries.size()) {
            this.freeEntries.add(bVar);
            return;
        }
        throw new IllegalStateException("No entry allocated from this pool. " + this.route);
    }

    public int getCapacity() {
        return this.connPerRoute.getMaxForRoute(this.route) - this.numEntries;
    }

    public final int getEntryCount() {
        return this.numEntries;
    }

    public final int getMaxEntries() {
        return this.maxEntries;
    }

    public final org.apache.http.conn.routing.a getRoute() {
        return this.route;
    }

    public boolean hasThread() {
        return !this.waitingThreads.isEmpty();
    }

    public boolean isUnused() {
        return this.numEntries < 1 && this.waitingThreads.isEmpty();
    }

    public i nextThread() {
        return this.waitingThreads.peek();
    }

    public void queueThread(i iVar) {
        jf.a.notNull(iVar, "Waiting thread");
        this.waitingThreads.add(iVar);
    }

    public void removeThread(i iVar) {
        if (iVar == null) {
            return;
        }
        this.waitingThreads.remove(iVar);
    }

    public g(org.apache.http.conn.routing.a aVar, we.b bVar) {
        this.f34743a = org.apache.commons.logging.h.getLog(getClass());
        this.route = aVar;
        this.connPerRoute = bVar;
        this.maxEntries = bVar.getMaxForRoute(aVar);
        this.freeEntries = new LinkedList<>();
        this.waitingThreads = new LinkedList();
        this.numEntries = 0;
    }
}
