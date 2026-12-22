package n2;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class b extends d implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n2.a f33330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BlockingQueue f33331d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CountDownLatch f33332e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListenableFuture f33333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile ListenableFuture f33334g;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f33335a;

        public a(ListenableFuture listenableFuture) {
            this.f33335a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        b.this.a(n.getUninterruptibly(this.f33335a));
                    } catch (CancellationException unused) {
                        b.this.cancel(false);
                    }
                } catch (ExecutionException e10) {
                    b.this.b(e10.getCause());
                }
            } finally {
                b.this.f33334g = null;
            }
        }
    }

    public b(n2.a aVar, ListenableFuture listenableFuture) {
        this.f33330c = (n2.a) androidx.core.util.i.checkNotNull(aVar);
        this.f33333f = (ListenableFuture) androidx.core.util.i.checkNotNull(listenableFuture);
    }

    public final void c(Future future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    @Override // n2.d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        d(this.f33331d, Boolean.valueOf(z10));
        c(this.f33333f, z10);
        c(this.f33334g, z10);
        return true;
    }

    public final void d(BlockingQueue blockingQueue, Object obj) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(obj);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final Object e(BlockingQueue blockingQueue) {
        Object objTake;
        boolean z10 = false;
        while (true) {
            try {
                objTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // n2.d, java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            ListenableFuture listenableFuture = this.f33333f;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.f33332e.await();
            ListenableFuture listenableFuture2 = this.f33334g;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return super.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.util.concurrent.ListenableFuture, n2.a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.util.concurrent.ListenableFuture, n2.a] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.common.util.concurrent.ListenableFuture, n2.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r02;
        ?? r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        try {
            try {
                try {
                    try {
                        try {
                            ListenableFuture<Object> listenableFutureApply = this.f33330c.apply(n.getUninterruptibly(this.f33333f));
                            this.f33334g = listenableFutureApply;
                            if (isCancelled()) {
                                listenableFutureApply.cancel(((Boolean) e(this.f33331d)).booleanValue());
                                this.f33334g = null;
                            } else {
                                listenableFutureApply.addListener(new a(listenableFutureApply), androidx.camera.core.impl.utils.executor.c.directExecutor());
                            }
                        } catch (Exception e10) {
                            b(e10);
                            r02 = r03;
                        }
                    } catch (Error e11) {
                        b(e11);
                        r02 = r03;
                    }
                } finally {
                    this.f33330c = r03;
                    this.f33333f = r03;
                    this.f33332e.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e12) {
                b(e12.getCause());
            }
        } catch (UndeclaredThrowableException e13) {
            b(e13.getCause());
            r02 = r03;
        }
    }

    @Override // n2.d, java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            ListenableFuture listenableFuture = this.f33333f;
            if (listenableFuture != null) {
                long jNanoTime = System.nanoTime();
                listenableFuture.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f33332e.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                ListenableFuture listenableFuture2 = this.f33334g;
                if (listenableFuture2 != null) {
                    listenableFuture2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j10, timeUnit);
    }
}
