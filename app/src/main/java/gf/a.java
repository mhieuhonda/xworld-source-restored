package gf;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.pool.PoolStats;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements gf.c, gf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lock f25217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Condition f25218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.b f25219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f25220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f25221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f25222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedList f25223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f25224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f25225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f25226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int f25227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile int f25228l;

    /* JADX INFO: renamed from: gf.a$a, reason: collision with other inner class name */
    public class C0380a extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f25229e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0380a(Object obj, Object obj2) {
            super(obj);
            this.f25229e = obj2;
        }

        @Override // gf.g
        public e createEntry(Object obj) {
            return a.this.createEntry(this.f25229e, obj);
        }
    }

    public class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f25237a;

        public c(long j10) {
            this.f25237a = j10;
        }

        @Override // gf.f
        public void process(e eVar) {
            if (eVar.getUpdated() <= this.f25237a) {
                eVar.close();
            }
        }
    }

    public class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f25239a;

        public d(long j10) {
            this.f25239a = j10;
        }

        @Override // gf.f
        public void process(e eVar) {
            if (eVar.isExpired(this.f25239a)) {
                eVar.close();
            }
        }
    }

    public a(gf.b bVar, int i10, int i11) {
        this.f25219c = (gf.b) jf.a.notNull(bVar, "Connection factory");
        this.f25226j = jf.a.positive(i10, "Max per route value");
        this.f25227k = jf.a.positive(i11, "Max total value");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f25217a = reentrantLock;
        this.f25218b = reentrantLock.newCondition();
        this.f25220d = new HashMap();
        this.f25221e = new HashSet();
        this.f25222f = new LinkedList();
        this.f25223g = new LinkedList();
        this.f25224h = new HashMap();
    }

    public static Exception i() {
        return new CancellationException("Operation aborted");
    }

    public void closeExpired() {
        enumAvailable(new d(System.currentTimeMillis()));
    }

    public void closeIdle(long j10, TimeUnit timeUnit) {
        jf.a.notNull(timeUnit, "Time unit");
        long millis = timeUnit.toMillis(j10);
        if (millis < 0) {
            millis = 0;
        }
        enumAvailable(new c(System.currentTimeMillis() - millis));
    }

    public abstract e createEntry(Object obj, Object obj2);

    public void enumAvailable(f fVar) {
        this.f25217a.lock();
        try {
            Iterator it = this.f25222f.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                fVar.process(eVar);
                if (eVar.isClosed()) {
                    g(eVar.getRoute()).remove(eVar);
                    it.remove();
                }
            }
            j();
            this.f25217a.unlock();
        } catch (Throwable th2) {
            this.f25217a.unlock();
            throw th2;
        }
    }

    public void enumLeased(f fVar) {
        this.f25217a.lock();
        try {
            Iterator it = this.f25221e.iterator();
            while (it.hasNext()) {
                fVar.process((e) it.next());
            }
        } finally {
            this.f25217a.unlock();
        }
    }

    public final int f(Object obj) {
        Integer num = (Integer) this.f25224h.get(obj);
        return num != null ? num.intValue() : this.f25226j;
    }

    public final g g(Object obj) {
        g gVar = (g) this.f25220d.get(obj);
        if (gVar != null) {
            return gVar;
        }
        C0380a c0380a = new C0380a(obj, obj);
        this.f25220d.put(obj, c0380a);
        return c0380a;
    }

    @Override // gf.d
    public int getDefaultMaxPerRoute() {
        this.f25217a.lock();
        try {
            return this.f25226j;
        } finally {
            this.f25217a.unlock();
        }
    }

    @Override // gf.d
    public int getMaxPerRoute(Object obj) {
        jf.a.notNull(obj, "Route");
        this.f25217a.lock();
        try {
            return f(obj);
        } finally {
            this.f25217a.unlock();
        }
    }

    @Override // gf.d
    public int getMaxTotal() {
        this.f25217a.lock();
        try {
            return this.f25227k;
        } finally {
            this.f25217a.unlock();
        }
    }

    public Set<Object> getRoutes() {
        this.f25217a.lock();
        try {
            return new HashSet(this.f25220d.keySet());
        } finally {
            this.f25217a.unlock();
        }
    }

    @Override // gf.d
    public PoolStats getStats(Object obj) {
        jf.a.notNull(obj, "Route");
        this.f25217a.lock();
        try {
            g gVarG = g(obj);
            return new PoolStats(gVarG.getLeasedCount(), gVarG.getPendingCount(), gVarG.getAvailableCount(), f(obj));
        } finally {
            this.f25217a.unlock();
        }
    }

    @Override // gf.d
    public PoolStats getTotalStats() {
        this.f25217a.lock();
        try {
            return new PoolStats(this.f25221e.size(), this.f25223g.size(), this.f25222f.size(), this.f25227k);
        } finally {
            this.f25217a.unlock();
        }
    }

    public int getValidateAfterInactivity() {
        return this.f25228l;
    }

    public final e h(Object obj, Object obj2, long j10, TimeUnit timeUnit, Future future) {
        e free;
        Date date = j10 > 0 ? new Date(System.currentTimeMillis() + timeUnit.toMillis(j10)) : null;
        this.f25217a.lock();
        while (true) {
            try {
                boolean zAwaitUntil = true;
                jf.b.check(!this.f25225i, "Connection pool shut down");
                if (future.isCancelled()) {
                    throw new ExecutionException(i());
                }
                g gVarG = g(obj);
                while (true) {
                    free = gVarG.getFree(obj2);
                    if (free == null) {
                        break;
                    }
                    if (free.isExpired(System.currentTimeMillis())) {
                        free.close();
                    }
                    if (!free.isClosed()) {
                        break;
                    }
                    this.f25222f.remove(free);
                    gVarG.free(free, false);
                }
                if (free != null) {
                    this.f25222f.remove(free);
                    this.f25221e.add(free);
                    onReuse(free);
                    this.f25217a.unlock();
                    return free;
                }
                int iF = f(obj);
                int iMax = Math.max(0, (gVarG.getAllocatedCount() + 1) - iF);
                if (iMax > 0) {
                    for (int i10 = 0; i10 < iMax; i10++) {
                        e lastUsed = gVarG.getLastUsed();
                        if (lastUsed == null) {
                            break;
                        }
                        lastUsed.close();
                        this.f25222f.remove(lastUsed);
                        gVarG.remove(lastUsed);
                    }
                }
                if (gVarG.getAllocatedCount() < iF) {
                    int iMax2 = Math.max(this.f25227k - this.f25221e.size(), 0);
                    if (iMax2 > 0) {
                        if (this.f25222f.size() > iMax2 - 1) {
                            e eVar = (e) this.f25222f.removeLast();
                            eVar.close();
                            g(eVar.getRoute()).remove(eVar);
                        }
                        e eVarAdd = gVarG.add(this.f25219c.create(obj));
                        this.f25221e.add(eVarAdd);
                        this.f25217a.unlock();
                        return eVarAdd;
                    }
                }
                try {
                    gVarG.queue(future);
                    this.f25223g.add(future);
                    if (date != null) {
                        zAwaitUntil = this.f25218b.awaitUntil(date);
                    } else {
                        this.f25218b.await();
                    }
                    if (future.isCancelled()) {
                        throw new ExecutionException(i());
                    }
                    gVarG.unqueue(future);
                    this.f25223g.remove(future);
                    if (!zAwaitUntil && date != null && date.getTime() <= System.currentTimeMillis()) {
                        throw new TimeoutException("Timeout waiting for connection");
                    }
                } finally {
                    gVarG.unqueue(future);
                    this.f25223g.remove(future);
                }
            } catch (Throwable th2) {
                this.f25217a.unlock();
                throw th2;
            }
        }
    }

    public boolean isShutdown() {
        return this.f25225i;
    }

    public final void j() {
        Iterator it = this.f25220d.entrySet().iterator();
        while (it.hasNext()) {
            g gVar = (g) ((Map.Entry) it.next()).getValue();
            if (gVar.getPendingCount() + gVar.getAllocatedCount() == 0) {
                it.remove();
            }
        }
    }

    @Override // gf.c
    public Future<e> lease(Object obj, Object obj2, ue.b bVar) {
        jf.a.notNull(obj, "Route");
        jf.b.check(!this.f25225i, "Connection pool shut down");
        return new b(bVar, obj, obj2);
    }

    @Override // gf.d
    public void setDefaultMaxPerRoute(int i10) {
        jf.a.positive(i10, "Max per route value");
        this.f25217a.lock();
        try {
            this.f25226j = i10;
        } finally {
            this.f25217a.unlock();
        }
    }

    @Override // gf.d
    public void setMaxPerRoute(Object obj, int i10) {
        jf.a.notNull(obj, "Route");
        this.f25217a.lock();
        try {
            if (i10 > -1) {
                this.f25224h.put(obj, Integer.valueOf(i10));
            } else {
                this.f25224h.remove(obj);
            }
            this.f25217a.unlock();
        } catch (Throwable th2) {
            this.f25217a.unlock();
            throw th2;
        }
    }

    @Override // gf.d
    public void setMaxTotal(int i10) {
        jf.a.positive(i10, "Max value");
        this.f25217a.lock();
        try {
            this.f25227k = i10;
        } finally {
            this.f25217a.unlock();
        }
    }

    public void setValidateAfterInactivity(int i10) {
        this.f25228l = i10;
    }

    public void shutdown() throws IOException {
        if (this.f25225i) {
            return;
        }
        this.f25225i = true;
        this.f25217a.lock();
        try {
            Iterator it = this.f25222f.iterator();
            while (it.hasNext()) {
                ((e) it.next()).close();
            }
            Iterator it2 = this.f25221e.iterator();
            while (it2.hasNext()) {
                ((e) it2.next()).close();
            }
            Iterator it3 = this.f25220d.values().iterator();
            while (it3.hasNext()) {
                ((g) it3.next()).shutdown();
            }
            this.f25220d.clear();
            this.f25221e.clear();
            this.f25222f.clear();
            this.f25217a.unlock();
        } catch (Throwable th2) {
            this.f25217a.unlock();
            throw th2;
        }
    }

    public String toString() {
        this.f25217a.lock();
        try {
            return "[leased: " + this.f25221e + "][available: " + this.f25222f + "][pending: " + this.f25223g + "]";
        } finally {
            this.f25217a.unlock();
        }
    }

    public boolean validate(e eVar) {
        return true;
    }

    public class b implements Future {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f25231a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f25232b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference f25233c = new AtomicReference(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Object f25234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f25235e;

        public b(ue.b bVar, Object obj, Object obj2) {
            this.f25234d = obj;
            this.f25235e = obj2;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            if (!this.f25232b.compareAndSet(false, true)) {
                return false;
            }
            this.f25231a.set(true);
            a.this.f25217a.lock();
            try {
                a.this.f25218b.signalAll();
                return true;
            } finally {
                a.this.f25217a.unlock();
            }
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f25231a.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f25232b.get();
        }

        @Override // java.util.concurrent.Future
        public e get() throws ExecutionException, InterruptedException {
            try {
                return get(0L, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e10) {
                throw new ExecutionException(e10);
            }
        }

        @Override // java.util.concurrent.Future
        public e get(long j10, TimeUnit timeUnit) throws Throwable {
            b bVar;
            Throwable th2;
            long j11;
            TimeUnit timeUnit2;
            e eVarH;
            while (true) {
                synchronized (this) {
                    try {
                        e eVar = (e) this.f25233c.get();
                        if (eVar != null) {
                            try {
                                return eVar;
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        if (!this.f25232b.get()) {
                            bVar = this;
                            j11 = j10;
                            timeUnit2 = timeUnit;
                            try {
                                try {
                                    eVarH = a.this.h(this.f25234d, this.f25235e, j11, timeUnit2, bVar);
                                    if (a.this.f25228l <= 0 || eVarH.getUpdated() + ((long) a.this.f25228l) > System.currentTimeMillis() || a.this.validate(eVarH)) {
                                        break;
                                    }
                                    eVarH.close();
                                    a.this.release(eVarH, false);
                                } catch (Throwable th4) {
                                    th = th4;
                                    th2 = th;
                                    throw th2;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                IOException iOException = e;
                                bVar.f25232b.compareAndSet(false, true);
                                throw new ExecutionException(iOException);
                            }
                        } else {
                            throw new ExecutionException(a.i());
                        }
                    } catch (IOException e11) {
                        e = e11;
                        bVar = this;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                j10 = j11;
                timeUnit = timeUnit2;
            }
            if (bVar.f25232b.compareAndSet(false, true)) {
                bVar.f25233c.set(eVarH);
                bVar.f25232b.set(true);
                a.this.onLease(eVarH);
                return eVarH;
            }
            a.this.release(eVarH, true);
            throw new ExecutionException(a.i());
        }
    }

    @Override // gf.c
    public void release(e eVar, boolean z10) {
        this.f25217a.lock();
        try {
            if (this.f25221e.remove(eVar)) {
                g gVarG = g(eVar.getRoute());
                gVarG.free(eVar, z10);
                if (!z10 || this.f25225i) {
                    eVar.close();
                } else {
                    this.f25222f.addFirst(eVar);
                }
                onRelease(eVar);
                Future<e> futureNextPending = gVarG.nextPending();
                if (futureNextPending != null) {
                    this.f25223g.remove(futureNextPending);
                } else {
                    futureNextPending = (Future) this.f25223g.poll();
                }
                if (futureNextPending != null) {
                    this.f25218b.signalAll();
                }
            }
            this.f25217a.unlock();
        } catch (Throwable th2) {
            this.f25217a.unlock();
            throw th2;
        }
    }

    public Future<e> lease(Object obj, Object obj2) {
        return lease(obj, obj2, null);
    }

    public void onLease(e eVar) {
    }

    public void onRelease(e eVar) {
    }

    public void onReuse(e eVar) {
    }
}
