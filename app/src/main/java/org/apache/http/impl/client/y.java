package org.apache.http.impl.client;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.conn.k f34637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f34638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread f34639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Exception f34642f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ org.apache.http.conn.k f34643a;

        public a(org.apache.http.conn.k kVar) {
            this.f34643a = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(y.this.f34640d);
                    this.f34643a.closeExpiredConnections();
                    if (y.this.f34641e > 0) {
                        this.f34643a.closeIdleConnections(y.this.f34641e, TimeUnit.MILLISECONDS);
                    }
                } catch (Exception e10) {
                    y.this.f34642f = e10;
                    return;
                }
            }
        }
    }

    public static class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Connection evictor");
            thread.setDaemon(true);
            return thread;
        }
    }

    public y(org.apache.http.conn.k kVar, ThreadFactory threadFactory, long j10, TimeUnit timeUnit, long j11, TimeUnit timeUnit2) {
        this.f34637a = (org.apache.http.conn.k) jf.a.notNull(kVar, "Connection manager");
        threadFactory = threadFactory == null ? new b() : threadFactory;
        this.f34638b = threadFactory;
        this.f34640d = timeUnit != null ? timeUnit.toMillis(j10) : j10;
        this.f34641e = timeUnit2 != null ? timeUnit2.toMillis(j11) : j11;
        this.f34639c = threadFactory.newThread(new a(kVar));
    }

    public void awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        Thread thread = this.f34639c;
        if (timeUnit == null) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        thread.join(timeUnit.toMillis(j10));
    }

    public boolean isRunning() {
        return this.f34639c.isAlive();
    }

    public void shutdown() {
        this.f34639c.interrupt();
    }

    public void start() {
        this.f34639c.start();
    }

    public y(org.apache.http.conn.k kVar, long j10, TimeUnit timeUnit, long j11, TimeUnit timeUnit2) {
        this(kVar, null, j10, timeUnit, j11, timeUnit2);
    }

    public y(org.apache.http.conn.k kVar, long j10, TimeUnit timeUnit) {
        this(kVar, null, j10 > 0 ? j10 : 5L, timeUnit != null ? timeUnit : TimeUnit.SECONDS, j10, timeUnit);
    }
}
