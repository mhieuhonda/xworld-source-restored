package n2;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class d implements ListenableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListenableFuture f33337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CallbackToFutureAdapter.a f33338b;

    public class a implements CallbackToFutureAdapter.b {
        public a() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
        public Object attachCompleter(CallbackToFutureAdapter.a aVar) {
            androidx.core.util.i.checkState(d.this.f33338b == null, "The result can only set once!");
            d.this.f33338b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    public d(ListenableFuture listenableFuture) {
        this.f33337a = (ListenableFuture) androidx.core.util.i.checkNotNull(listenableFuture);
    }

    public static <V> d from(ListenableFuture<V> listenableFuture) {
        return listenableFuture instanceof d ? (d) listenableFuture : new d(listenableFuture);
    }

    public boolean a(Object obj) {
        CallbackToFutureAdapter.a aVar = this.f33338b;
        if (aVar != null) {
            return aVar.set(obj);
        }
        return false;
    }

    public final void addCallback(c cVar, Executor executor) {
        n.addCallback(this, cVar, executor);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.f33337a.addListener(runnable, executor);
    }

    public boolean b(Throwable th2) {
        CallbackToFutureAdapter.a aVar = this.f33338b;
        if (aVar != null) {
            return aVar.setException(th2);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f33337a.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        return this.f33337a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f33337a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f33337a.isDone();
    }

    public final <T> d transform(v1.a aVar, Executor executor) {
        return (d) n.transform(this, aVar, executor);
    }

    public final <T> d transformAsync(n2.a aVar, Executor executor) {
        return (d) n.transformAsync(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f33337a.get(j10, timeUnit);
    }

    public d() {
        this.f33337a = CallbackToFutureAdapter.getFuture(new a());
    }
}
