package n2;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class p implements ListenableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f33370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f33371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f33373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ListenableFuture f33374e = CallbackToFutureAdapter.getFuture(new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CallbackToFutureAdapter.a f33375f;

    public class a implements CallbackToFutureAdapter.b {
        public a() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
        public Object attachCompleter(CallbackToFutureAdapter.a aVar) {
            androidx.core.util.i.checkState(p.this.f33375f == null, "The result can only set once!");
            p.this.f33375f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f33371b = null;
            pVar.f33370a = null;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f33378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f33379b;

        public c(int i10, ListenableFuture listenableFuture) {
            this.f33378a = i10;
            this.f33379b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.c(this.f33378a, this.f33379b);
        }
    }

    public p(List list, boolean z10, Executor executor) {
        this.f33370a = (List) androidx.core.util.i.checkNotNull(list);
        this.f33371b = new ArrayList(list.size());
        this.f33372c = z10;
        this.f33373d = new AtomicInteger(list.size());
        b(executor);
    }

    public final void a() throws InterruptedException {
        List<ListenableFuture> list = this.f33370a;
        if (list == null || isDone()) {
            return;
        }
        for (ListenableFuture listenableFuture : list) {
            while (!listenableFuture.isDone()) {
                try {
                    listenableFuture.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f33372c) {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.f33374e.addListener(runnable, executor);
    }

    public final void b(Executor executor) {
        addListener(new b(), androidx.camera.core.impl.utils.executor.c.directExecutor());
        if (this.f33370a.isEmpty()) {
            this.f33375f.set(new ArrayList(this.f33371b));
            return;
        }
        for (int i10 = 0; i10 < this.f33370a.size(); i10++) {
            this.f33371b.add(null);
        }
        List list = this.f33370a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ListenableFuture listenableFuture = (ListenableFuture) list.get(i11);
            listenableFuture.addListener(new c(i11, listenableFuture), executor);
        }
    }

    public void c(int i10, Future future) {
        CallbackToFutureAdapter.a aVar;
        ArrayList arrayList;
        List list = this.f33371b;
        if (isDone() || list == null) {
            androidx.core.util.i.checkState(this.f33372c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            androidx.core.util.i.checkState(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, n.getUninterruptibly(future));
                            int iDecrementAndGet = this.f33373d.decrementAndGet();
                            androidx.core.util.i.checkState(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List list2 = this.f33371b;
                                if (list2 != null) {
                                    this.f33375f.set(new ArrayList(list2));
                                } else {
                                    androidx.core.util.i.checkState(isDone());
                                }
                            }
                        } catch (ExecutionException e10) {
                            if (this.f33372c) {
                                this.f33375f.setException(e10.getCause());
                            }
                            int iDecrementAndGet2 = this.f33373d.decrementAndGet();
                            androidx.core.util.i.checkState(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List list3 = this.f33371b;
                                if (list3 != null) {
                                    aVar = this.f33375f;
                                    arrayList = new ArrayList(list3);
                                    aVar.set(arrayList);
                                    return;
                                }
                                androidx.core.util.i.checkState(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.f33372c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.f33373d.decrementAndGet();
                        androidx.core.util.i.checkState(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List list4 = this.f33371b;
                            if (list4 != null) {
                                aVar = this.f33375f;
                                arrayList = new ArrayList(list4);
                                aVar.set(arrayList);
                                return;
                            }
                            androidx.core.util.i.checkState(isDone());
                        }
                    }
                } catch (Error e11) {
                    this.f33375f.setException(e11);
                    int iDecrementAndGet4 = this.f33373d.decrementAndGet();
                    androidx.core.util.i.checkState(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List list5 = this.f33371b;
                        if (list5 != null) {
                            aVar = this.f33375f;
                            arrayList = new ArrayList(list5);
                            aVar.set(arrayList);
                            return;
                        }
                        androidx.core.util.i.checkState(isDone());
                    }
                }
            } catch (RuntimeException e12) {
                if (this.f33372c) {
                    this.f33375f.setException(e12);
                }
                int iDecrementAndGet5 = this.f33373d.decrementAndGet();
                androidx.core.util.i.checkState(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List list6 = this.f33371b;
                    if (list6 != null) {
                        aVar = this.f33375f;
                        arrayList = new ArrayList(list6);
                        aVar.set(arrayList);
                        return;
                    }
                    androidx.core.util.i.checkState(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.f33373d.decrementAndGet();
            androidx.core.util.i.checkState(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.f33371b;
                if (list7 != null) {
                    this.f33375f.set(new ArrayList(list7));
                } else {
                    androidx.core.util.i.checkState(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List list = this.f33370a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(z10);
            }
        }
        return this.f33374e.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f33374e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f33374e.isDone();
    }

    @Override // java.util.concurrent.Future
    public List<Object> get() throws ExecutionException, InterruptedException {
        a();
        return (List) this.f33374e.get();
    }

    @Override // java.util.concurrent.Future
    public List<Object> get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (List) this.f33374e.get(j10, timeUnit);
    }
}
