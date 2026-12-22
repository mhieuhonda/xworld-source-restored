package xi;

import cj.h;
import java.lang.Thread;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.TestTimedOutException;

/* JADX INFO: loaded from: classes7.dex */
public class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TimeUnit f47737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ThreadGroup f47740e;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f47742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TimeUnit f47743c;

        public c build(h hVar) {
            if (hVar != null) {
                return new c(this, hVar);
            }
            throw new NullPointerException("statement cannot be null");
        }

        public b withLookingForStuckThread(boolean z10) {
            this.f47741a = z10;
            return this;
        }

        public b withTimeout(long j10, TimeUnit timeUnit) {
            if (j10 < 0) {
                throw new IllegalArgumentException("timeout must be non-negative");
            }
            if (timeUnit == null) {
                throw new NullPointerException("TimeUnit cannot be null");
            }
            this.f47742b = j10;
            this.f47743c = timeUnit;
            return this;
        }

        public b() {
            this.f47741a = false;
            this.f47742b = 0L;
            this.f47743c = TimeUnit.SECONDS;
        }
    }

    /* JADX INFO: renamed from: xi.c$c, reason: collision with other inner class name */
    public class CallableC0709c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f47744a;

        public CallableC0709c() {
            this.f47744a = new CountDownLatch(1);
        }

        public void awaitStarted() throws InterruptedException {
            this.f47744a.await();
        }

        @Override // java.util.concurrent.Callable
        public Throwable call() throws Exception {
            try {
                this.f47744a.countDown();
                c.this.f47736a.evaluate();
                return null;
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    public static b builder() {
        return new b();
    }

    public final Thread[] b(Thread[] threadArr, int i10) {
        int iMin = Math.min(i10, threadArr.length);
        Thread[] threadArr2 = new Thread[iMin];
        for (int i11 = 0; i11 < iMin; i11++) {
            threadArr2[i11] = threadArr[i11];
        }
        return threadArr2;
    }

    public final long c(Thread thread) {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        if (!threadMXBean.isThreadCpuTimeSupported()) {
            return 0L;
        }
        try {
            return threadMXBean.getThreadCpuTime(thread.getId());
        } catch (UnsupportedOperationException unused) {
            return 0L;
        }
    }

    public final Exception d(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        Thread threadG = this.f47739d ? g(thread) : null;
        TestTimedOutException testTimedOutException = new TestTimedOutException(this.f47738c, this.f47737b);
        if (stackTrace != null) {
            testTimedOutException.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if (threadG == null) {
            return testTimedOutException;
        }
        Exception exc = new Exception("Appears to be stuck in thread " + threadG.getName());
        exc.setStackTrace(f(threadG));
        return new MultipleFailureException(Arrays.asList(testTimedOutException, exc));
    }

    public final Throwable e(FutureTask futureTask, Thread thread) {
        try {
            long j10 = this.f47738c;
            return j10 > 0 ? (Throwable) futureTask.get(j10, this.f47737b) : (Throwable) futureTask.get();
        } catch (InterruptedException e10) {
            return e10;
        } catch (ExecutionException e11) {
            return e11.getCause();
        } catch (TimeoutException unused) {
            return d(thread);
        }
    }

    @Override // cj.h
    public void evaluate() throws Throwable {
        CallableC0709c callableC0709c = new CallableC0709c();
        FutureTask futureTask = new FutureTask(callableC0709c);
        this.f47740e = new ThreadGroup("FailOnTimeoutGroup");
        Thread thread = new Thread(this.f47740e, futureTask, "Time-limited test");
        thread.setDaemon(true);
        thread.start();
        callableC0709c.awaitStarted();
        Throwable thE = e(futureTask, thread);
        if (thE != null) {
            throw thE;
        }
    }

    public final StackTraceElement[] f(Thread thread) {
        try {
            return thread.getStackTrace();
        } catch (SecurityException unused) {
            return new StackTraceElement[0];
        }
    }

    public final Thread g(Thread thread) {
        Thread[] threadArrH;
        if (this.f47740e == null || (threadArrH = h(this.f47740e)) == null) {
            return null;
        }
        long j10 = 0;
        Thread thread2 = null;
        for (Thread thread3 : threadArrH) {
            if (thread3.getState() == Thread.State.RUNNABLE) {
                long jC = c(thread3);
                if (thread2 == null || jC > j10) {
                    thread2 = thread3;
                    j10 = jC;
                }
            }
        }
        if (thread2 == thread) {
            return null;
        }
        return thread2;
    }

    public final Thread[] h(ThreadGroup threadGroup) {
        int iMax = Math.max(threadGroup.activeCount() * 2, 100);
        int i10 = 0;
        do {
            Thread[] threadArr = new Thread[iMax];
            int iEnumerate = threadGroup.enumerate(threadArr);
            if (iEnumerate < iMax) {
                return b(threadArr, iEnumerate);
            }
            iMax += 100;
            i10++;
        } while (i10 < 5);
        return null;
    }

    @Deprecated
    public c(h hVar, long j10) {
        this(builder().withTimeout(j10, TimeUnit.MILLISECONDS), hVar);
    }

    public c(b bVar, h hVar) {
        this.f47740e = null;
        this.f47736a = hVar;
        this.f47738c = bVar.f47742b;
        this.f47737b = bVar.f47743c;
        this.f47739d = bVar.f47741a;
    }
}
