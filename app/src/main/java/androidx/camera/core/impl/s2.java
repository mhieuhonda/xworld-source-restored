package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.impl.s2;
import androidx.camera.core.impl.y2;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s2 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.k0 f2866a = new androidx.lifecycle.k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2867b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.l0 f2868c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f2870b;

        public a(Object obj, Throwable th2) {
            this.f2869a = obj;
            this.f2870b = th2;
        }

        public static a a(Throwable th2) {
            return new a(null, (Throwable) androidx.core.util.i.checkNotNull(th2));
        }

        public static a b(Object obj) {
            return new a(obj, null);
        }

        public boolean completedSuccessfully() {
            return this.f2870b == null;
        }

        public Throwable getError() {
            return this.f2870b;
        }

        public Object getValue() {
            if (completedSuccessfully()) {
                return this.f2869a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (completedSuccessfully()) {
                str = "Value: " + this.f2869a;
            } else {
                str = "Error: " + this.f2870b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    public static /* synthetic */ void a(s2 s2Var, final a aVar) {
        HashMap map;
        synchronized (s2Var.f2867b) {
            map = new HashMap(s2Var.f2867b);
        }
        for (final Map.Entry entry : map.entrySet()) {
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: androidx.camera.core.impl.r2
                @Override // java.lang.Runnable
                public final void run() {
                    s2.b(entry, aVar);
                }
            });
        }
    }

    public static /* synthetic */ void b(Map.Entry entry, a aVar) {
        y2.a aVar2 = (y2.a) entry.getKey();
        if (aVar.completedSuccessfully()) {
            aVar2.onNewData(aVar.getValue());
        } else {
            androidx.core.util.i.checkNotNull(aVar.getError());
            aVar2.onError(aVar.getError());
        }
    }

    public static /* synthetic */ Object c(final s2 s2Var, final CallbackToFutureAdapter.a aVar) {
        s2Var.getClass();
        androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.p2
            @Override // java.lang.Runnable
            public final void run() {
                s2.g(this.f2835a, aVar);
            }
        });
        return s2Var + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    public static /* synthetic */ void d(final s2 s2Var) {
        if (s2Var.f2868c == null) {
            s2Var.f2868c = new androidx.lifecycle.l0() { // from class: androidx.camera.core.impl.q2
                @Override // androidx.lifecycle.l0
                public final void onChanged(Object obj) {
                    s2.a(this.f2853a, (s2.a) obj);
                }
            };
        }
        s2Var.f2866a.observeForever(s2Var.f2868c);
    }

    public static /* synthetic */ void e(s2 s2Var) {
        androidx.lifecycle.l0 l0Var = s2Var.f2868c;
        if (l0Var != null) {
            s2Var.f2866a.removeObserver(l0Var);
        }
    }

    public static /* synthetic */ void f(s2 s2Var, y2.a aVar) {
        a aVar2 = (a) s2Var.f2866a.getValue();
        if (aVar2 == null) {
            return;
        }
        if (aVar2.completedSuccessfully()) {
            aVar.onNewData(aVar2.getValue());
        } else {
            androidx.core.util.i.checkNotNull(aVar2.getError());
            aVar.onError(aVar2.getError());
        }
    }

    public static /* synthetic */ void g(s2 s2Var, CallbackToFutureAdapter.a aVar) {
        a aVar2 = (a) s2Var.f2866a.getValue();
        if (aVar2 == null) {
            aVar.setException(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (aVar2.completedSuccessfully()) {
            aVar.set(aVar2.getValue());
        } else {
            androidx.core.util.i.checkNotNull(aVar2.getError());
            aVar.setException(aVar2.getError());
        }
    }

    @Override // androidx.camera.core.impl.y2
    public void addObserver(Executor executor, final y2.a aVar) {
        synchronized (this.f2867b) {
            try {
                boolean zIsEmpty = this.f2867b.isEmpty();
                this.f2867b.put(aVar, executor);
                if (zIsEmpty) {
                    i();
                } else {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.impl.l2
                        @Override // java.lang.Runnable
                        public final void run() {
                            s2.f(this.f2772a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.y2
    public ListenableFuture<Object> fetchData() {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.impl.m2
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return s2.c(this.f2780a, aVar);
            }
        });
    }

    public androidx.lifecycle.g0 getLiveData() {
        return this.f2866a;
    }

    public final void h() {
        androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.n2
            @Override // java.lang.Runnable
            public final void run() {
                s2.e(this.f2796a);
            }
        });
    }

    public final void i() {
        androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.impl.o2
            @Override // java.lang.Runnable
            public final void run() {
                s2.d(this.f2816a);
            }
        });
    }

    public void postError(Throwable th2) {
        this.f2866a.postValue(a.a(th2));
    }

    public void postValue(Object obj) {
        this.f2866a.postValue(a.b(obj));
    }

    @Override // androidx.camera.core.impl.y2
    public void removeObserver(y2.a aVar) {
        synchronized (this.f2867b) {
            try {
                this.f2867b.remove(aVar);
                if (this.f2867b.isEmpty()) {
                    h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
