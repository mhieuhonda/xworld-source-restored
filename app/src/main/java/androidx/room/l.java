package androidx.room;

import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import androidx.room.f;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class l extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f15061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f15063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f15064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f.c f15065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f15066f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f15067g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f15068h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f15069i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f15070j = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            if (l.this.f15068h.compareAndSet(false, true)) {
                l.this.f15061a.getInvalidationTracker().addWeakObserver(l.this.f15065e);
            }
            do {
                if (l.this.f15067g.compareAndSet(false, true)) {
                    Object objCall = null;
                    z10 = false;
                    while (l.this.f15066f.compareAndSet(true, false)) {
                        try {
                            try {
                                objCall = l.this.f15063c.call();
                                z10 = true;
                            } catch (Exception e10) {
                                throw new RuntimeException("Exception while computing database live data.", e10);
                            }
                        } finally {
                            l.this.f15067g.set(false);
                        }
                    }
                    if (z10) {
                        l.this.postValue(objCall);
                    }
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return;
                }
            } while (l.this.f15066f.get());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zHasActiveObservers = l.this.hasActiveObservers();
            if (l.this.f15066f.compareAndSet(false, true) && zHasActiveObservers) {
                l.this.c().execute(l.this.f15069i);
            }
        }
    }

    public class c extends f.c {
        public c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.f.c
        public void onInvalidated(@NonNull Set<String> set) {
            t1.c.getInstance().executeOnMainThread(l.this.f15070j);
        }
    }

    public l(RoomDatabase roomDatabase, e eVar, boolean z10, Callable callable, String[] strArr) {
        this.f15061a = roomDatabase;
        this.f15062b = z10;
        this.f15063c = callable;
        this.f15064d = eVar;
        this.f15065e = new c(strArr);
    }

    public Executor c() {
        return this.f15062b ? this.f15061a.getTransactionExecutor() : this.f15061a.getQueryExecutor();
    }

    @Override // androidx.lifecycle.g0
    public void onActive() {
        super.onActive();
        this.f15064d.b(this);
        c().execute(this.f15069i);
    }

    @Override // androidx.lifecycle.g0
    public void onInactive() {
        super.onInactive();
        this.f15064d.c(this);
    }
}
