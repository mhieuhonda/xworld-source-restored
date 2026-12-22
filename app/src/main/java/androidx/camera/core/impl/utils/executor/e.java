package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import b0.q;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import n2.n;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal f2927b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2928a;

    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return androidx.camera.core.impl.utils.executor.c.mainThreadExecutor();
            }
            if (Looper.myLooper() != null) {
                return new e(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    public class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f2929a;

        public b(Runnable runnable) {
            this.f2929a = runnable;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            this.f2929a.run();
            return null;
        }
    }

    public static class c implements RunnableScheduledFuture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference f2931a = new AtomicReference(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Callable f2933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ListenableFuture f2934d;

        public class a implements CallbackToFutureAdapter.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Handler f2935a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Callable f2936b;

            /* JADX INFO: renamed from: androidx.camera.core.impl.utils.executor.e$c$a$a, reason: collision with other inner class name */
            public class RunnableC0022a implements Runnable {
                public RunnableC0022a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f2931a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f2935a.removeCallbacks(c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.f2935a = handler;
                this.f2936b = callable;
            }

            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public Object attachCompleter(CallbackToFutureAdapter.a aVar) throws RejectedExecutionException {
                aVar.addCancellationListener(new RunnableC0022a(), androidx.camera.core.impl.utils.executor.c.directExecutor());
                c.this.f2931a.set(aVar);
                return "HandlerScheduledFuture-" + this.f2936b.toString();
            }
        }

        public c(Handler handler, long j10, Callable callable) {
            this.f2932b = j10;
            this.f2933c = callable;
            this.f2934d = CallbackToFutureAdapter.getFuture(new a(handler, callable));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f2934d.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public Object get() throws ExecutionException, InterruptedException {
            return this.f2934d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f2932b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f2934d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f2934d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            CallbackToFutureAdapter.a aVar = (CallbackToFutureAdapter.a) this.f2931a.getAndSet(null);
            if (aVar != null) {
                try {
                    aVar.set(this.f2933c.call());
                } catch (Exception e10) {
                    aVar.setException(e10);
                }
            }
        }

        @Override // java.lang.Comparable
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f2934d.get(j10, timeUnit);
        }
    }

    public e(Handler handler) {
        this.f2928a = handler;
    }

    public static ScheduledExecutorService e() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) f2927b.get();
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("Current thread has no looper!");
        }
        e eVar = new e(new Handler(looperMyLooper));
        f2927b.set(eVar);
        return eVar;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        q.a(this);
    }

    public final RejectedExecutionException d() {
        return new RejectedExecutionException(this.f2928a + " is shutting down");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f2928a.post(runnable)) {
            throw d();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(e.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(e.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        c cVar = new c(this.f2928a, jUptimeMillis, callable);
        return this.f2928a.postAtTime(cVar, jUptimeMillis) ? cVar : n.immediateFailedScheduledFuture(d());
    }
}
