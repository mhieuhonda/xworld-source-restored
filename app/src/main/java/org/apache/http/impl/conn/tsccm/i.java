package org.apache.http.impl.conn.tsccm;

import java.util.Date;
import java.util.concurrent.locks.Condition;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Condition f34749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f34750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f34751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34752d;

    public i(Condition condition, g gVar) {
        jf.a.notNull(condition, "Condition");
        this.f34749a = condition;
        this.f34750b = gVar;
    }

    public boolean await(Date date) throws InterruptedException {
        boolean zAwaitUntil;
        if (this.f34751c != null) {
            throw new IllegalStateException("A thread is already waiting on this object.\ncaller: " + Thread.currentThread() + "\nwaiter: " + this.f34751c);
        }
        if (this.f34752d) {
            throw new InterruptedException("Operation interrupted");
        }
        this.f34751c = Thread.currentThread();
        try {
            if (date != null) {
                zAwaitUntil = this.f34749a.awaitUntil(date);
            } else {
                this.f34749a.await();
                zAwaitUntil = true;
            }
            if (this.f34752d) {
                throw new InterruptedException("Operation interrupted");
            }
            this.f34751c = null;
            return zAwaitUntil;
        } catch (Throwable th2) {
            this.f34751c = null;
            throw th2;
        }
    }

    public final Condition getCondition() {
        return this.f34749a;
    }

    public final g getPool() {
        return this.f34750b;
    }

    public final Thread getThread() {
        return this.f34751c;
    }

    public void interrupt() {
        this.f34752d = true;
        this.f34749a.signalAll();
    }

    public void wakeup() {
        if (this.f34751c == null) {
            throw new IllegalStateException("Nobody waiting on this object.");
        }
        this.f34749a.signalAll();
    }
}
