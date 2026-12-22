package d0;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final long Sudfor = TimeUnit.MILLISECONDS.toNanos(100);

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final HashMap f23815Suddo;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final HashMap f23816Sudif;

    public g() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        this.f23815Suddo = map;
        this.f23816Sudif = map2;
    }

    public final void Suddo(String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.f23815Suddo) {
            atomicInteger = (AtomicInteger) this.f23815Suddo.get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        synchronized (this.f23816Sudif) {
            try {
                thread = (Thread) this.f23816Sudif.get(str);
                if (thread != null) {
                    this.f23816Sudif.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (thread != null) {
            atomicInteger.toString();
            LockSupport.unpark(thread);
        }
        synchronized (this.f23815Suddo) {
            this.f23815Suddo.remove(str);
        }
    }

    public final void Sudfor(String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f23815Suddo) {
            atomicInteger = (AtomicInteger) this.f23815Suddo.get(str);
        }
        if (atomicInteger == null || atomicInteger.get() <= 0) {
            return;
        }
        synchronized (this.f23816Sudif) {
            this.f23816Sudif.put(str, Thread.currentThread());
        }
        while (atomicInteger.get() > 0) {
            LockSupport.park(Long.valueOf(Sudfor));
        }
    }

    public final void Sudif(String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f23815Suddo) {
            atomicInteger = (AtomicInteger) this.f23815Suddo.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.f23815Suddo) {
                this.f23815Suddo.put(str, atomicInteger);
            }
        }
        atomicInteger.incrementAndGet();
    }
}
