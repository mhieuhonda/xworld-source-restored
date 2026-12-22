package n2;

import androidx.camera.core.e2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements ListenableFuture {

    public static class a extends o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f33367a;

        public a(Throwable th2) {
            this.f33367a = th2;
        }

        @Override // n2.o, java.util.concurrent.Future
        public Object get() throws ExecutionException {
            throw new ExecutionException(this.f33367a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f33367a + "]]";
        }
    }

    public static final class b extends a implements ScheduledFuture {
        public b(Throwable th2) {
            super(th2);
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        @Override // java.lang.Comparable
        public int compareTo(Delayed delayed) {
            return -1;
        }
    }

    public static final class c extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f33368b = new c(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f33369a;

        public c(Object obj) {
            this.f33369a = obj;
        }

        @Override // n2.o, java.util.concurrent.Future
        public Object get() {
            return this.f33369a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f33369a + "]]";
        }
    }

    public static <V> ListenableFuture<V> nullFuture() {
        return c.f33368b;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        androidx.core.util.i.checkNotNull(runnable);
        androidx.core.util.i.checkNotNull(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            e2.e("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract Object get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException {
        androidx.core.util.i.checkNotNull(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
