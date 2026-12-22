package n2;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import n2.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v1.a f33360a = new b();

    public class a implements n2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v1.a f33361a;

        public a(v1.a aVar) {
            this.f33361a = aVar;
        }

        @Override // n2.a
        public ListenableFuture<O> apply(I i10) {
            return n.immediateFuture(this.f33361a.apply(i10));
        }
    }

    public class c implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CallbackToFutureAdapter.a f33362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ v1.a f33363b;

        public c(CallbackToFutureAdapter.a aVar, v1.a aVar2) {
            this.f33362a = aVar;
            this.f33363b = aVar2;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            this.f33362a.setException(th2);
        }

        @Override // n2.c
        public void onSuccess(Object obj) {
            try {
                this.f33362a.set(this.f33363b.apply(obj));
            } catch (Throwable th2) {
                this.f33362a.setException(th2);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f33364a;

        public d(ListenableFuture listenableFuture) {
            this.f33364a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33364a.cancel(true);
        }
    }

    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Future f33365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n2.c f33366b;

        public e(Future future, n2.c cVar) {
            this.f33365a = future;
            this.f33366b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f33366b.onSuccess(n.getDone(this.f33365a));
            } catch (Error e10) {
                e = e10;
                this.f33366b.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f33366b.onFailure(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f33366b.onFailure(e12);
                } else {
                    this.f33366b.onFailure(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f33366b;
        }
    }

    public static /* synthetic */ Object a(final ListenableFuture listenableFuture, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final CallbackToFutureAdapter.a aVar) {
        propagate(listenableFuture, aVar);
        if (!listenableFuture.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: n2.j
                @Override // java.lang.Runnable
                public final void run() {
                    n.h(aVar, obj, z10, listenableFuture);
                }
            }, j10, TimeUnit.MILLISECONDS);
            listenableFuture.addListener(new Runnable() { // from class: n2.k
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        }
        return "TimeoutFuture[" + listenableFuture + "]";
    }

    public static <V> void addCallback(ListenableFuture<V> listenableFuture, n2.c cVar, Executor executor) {
        androidx.core.util.i.checkNotNull(cVar);
        listenableFuture.addListener(new e(listenableFuture, cVar), executor);
    }

    public static <V> ListenableFuture<List<V>> allAsList(Collection<? extends ListenableFuture<? extends V>> collection) {
        return new p(new ArrayList(collection), true, androidx.camera.core.impl.utils.executor.c.directExecutor());
    }

    public static /* synthetic */ Object c(ListenableFuture listenableFuture, CallbackToFutureAdapter.a aVar) {
        j(false, listenableFuture, f33360a, aVar, androidx.camera.core.impl.utils.executor.c.directExecutor());
        return "nonCancellationPropagating[" + listenableFuture + "]";
    }

    public static /* synthetic */ Object d(final ListenableFuture listenableFuture, ScheduledExecutorService scheduledExecutorService, final long j10, final CallbackToFutureAdapter.a aVar) {
        propagate(listenableFuture, aVar);
        if (!listenableFuture.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: n2.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.setException(new TimeoutException("Future[" + listenableFuture + "] is not done within " + j10 + " ms.")));
                }
            }, j10, TimeUnit.MILLISECONDS);
            listenableFuture.addListener(new Runnable() { // from class: n2.m
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        }
        return "TimeoutFuture[" + listenableFuture + "]";
    }

    public static /* synthetic */ Object f(ListenableFuture listenableFuture, final CallbackToFutureAdapter.a aVar) {
        listenableFuture.addListener(new Runnable() { // from class: n2.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.set(null);
            }
        }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        return "transformVoidFuture [" + listenableFuture + "]";
    }

    public static <V> V getDone(Future<V> future) throws ExecutionException {
        androidx.core.util.i.checkState(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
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
        return v10;
    }

    public static /* synthetic */ void h(CallbackToFutureAdapter.a aVar, Object obj, boolean z10, ListenableFuture listenableFuture) {
        aVar.set(obj);
        if (z10) {
            listenableFuture.cancel(true);
        }
    }

    public static <V> ListenableFuture<V> immediateFailedFuture(Throwable th2) {
        return new o.a(th2);
    }

    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(Throwable th2) {
        return new o.b(th2);
    }

    public static <V> ListenableFuture<V> immediateFuture(V v10) {
        return v10 == null ? o.nullFuture() : new o.c(v10);
    }

    public static void j(boolean z10, ListenableFuture listenableFuture, v1.a aVar, CallbackToFutureAdapter.a aVar2, Executor executor) {
        androidx.core.util.i.checkNotNull(listenableFuture);
        androidx.core.util.i.checkNotNull(aVar);
        androidx.core.util.i.checkNotNull(aVar2);
        androidx.core.util.i.checkNotNull(executor);
        addCallback(listenableFuture, new c(aVar2, aVar), executor);
        if (z10) {
            aVar2.addCancellationListener(new d(listenableFuture), androidx.camera.core.impl.utils.executor.c.directExecutor());
        }
    }

    public static <V> ListenableFuture<V> makeTimeoutFuture(final long j10, final ScheduledExecutorService scheduledExecutorService, final ListenableFuture<V> listenableFuture) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: n2.e
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return n.d(listenableFuture, scheduledExecutorService, j10, aVar);
            }
        });
    }

    public static <V> ListenableFuture<V> nonCancellationPropagating(final ListenableFuture<V> listenableFuture) {
        androidx.core.util.i.checkNotNull(listenableFuture);
        return listenableFuture.isDone() ? listenableFuture : CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: n2.g
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return n.c(listenableFuture, aVar);
            }
        });
    }

    public static <V> void propagate(ListenableFuture<V> listenableFuture, CallbackToFutureAdapter.a aVar) {
        propagateTransform(listenableFuture, f33360a, aVar, androidx.camera.core.impl.utils.executor.c.directExecutor());
    }

    public static <I, O> void propagateTransform(ListenableFuture<I> listenableFuture, v1.a aVar, CallbackToFutureAdapter.a aVar2, Executor executor) {
        j(true, listenableFuture, aVar, aVar2, executor);
    }

    public static <V> ListenableFuture<List<V>> successfulAsList(Collection<? extends ListenableFuture<? extends V>> collection) {
        return new p(new ArrayList(collection), false, androidx.camera.core.impl.utils.executor.c.directExecutor());
    }

    public static <I, O> ListenableFuture<O> transform(ListenableFuture<I> listenableFuture, v1.a aVar, Executor executor) {
        androidx.core.util.i.checkNotNull(aVar);
        return transformAsync(listenableFuture, new a(aVar), executor);
    }

    public static <I, O> ListenableFuture<O> transformAsync(ListenableFuture<I> listenableFuture, n2.a aVar, Executor executor) {
        n2.b bVar = new n2.b(aVar, listenableFuture);
        listenableFuture.addListener(bVar, executor);
        return bVar;
    }

    public static <V> ListenableFuture<Void> transformAsyncOnCompletion(final ListenableFuture<V> listenableFuture) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: n2.f
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return n.f(listenableFuture, aVar);
            }
        });
    }

    public static <V> ListenableFuture<V> makeTimeoutFuture(final long j10, final ScheduledExecutorService scheduledExecutorService, final V v10, final boolean z10, final ListenableFuture<V> listenableFuture) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: n2.h
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return n.a(listenableFuture, scheduledExecutorService, v10, z10, j10, aVar);
            }
        });
    }

    public class b implements v1.a {
        @Override // v1.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
