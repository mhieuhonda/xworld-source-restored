package androidx.camera.core.impl;

import androidx.camera.core.impl.y2;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class n3 implements y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f2798b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2797a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2799c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2800d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f2801e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f2802f = new CopyOnWriteArraySet();

    public static abstract class a {
        public static a a(Throwable th2) {
            return new o(th2);
        }

        public abstract Throwable getError();
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f2803h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f2804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y2.a f2805b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference f2807d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f2806c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f2808e = f2803h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2809f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2810g = false;

        public b(AtomicReference atomicReference, Executor executor, y2.a aVar) {
            this.f2807d = atomicReference;
            this.f2804a = executor;
            this.f2805b = aVar;
        }

        public void a() {
            this.f2806c.set(false);
        }

        public void b(int i10) {
            synchronized (this) {
                try {
                    if (this.f2806c.get()) {
                        if (i10 <= this.f2809f) {
                            return;
                        }
                        this.f2809f = i10;
                        if (this.f2810g) {
                            return;
                        }
                        this.f2810g = true;
                        try {
                            this.f2804a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f2810g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f2806c.get()) {
                        this.f2810g = false;
                        return;
                    }
                    Object obj = this.f2807d.get();
                    int i10 = this.f2809f;
                    while (true) {
                        if (!Objects.equals(this.f2808e, obj)) {
                            this.f2808e = obj;
                            if (obj instanceof a) {
                                this.f2805b.onError(((a) obj).getError());
                            } else {
                                this.f2805b.onNewData(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f2809f || !this.f2806c.get()) {
                                    break;
                                }
                                obj = this.f2807d.get();
                                i10 = this.f2809f;
                            } finally {
                            }
                        }
                    }
                    this.f2810g = false;
                } finally {
                }
            }
        }
    }

    public n3(Object obj, boolean z10) {
        if (!z10) {
            this.f2798b = new AtomicReference(obj);
        } else {
            androidx.core.util.i.checkArgument(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f2798b = new AtomicReference(a.a((Throwable) obj));
        }
    }

    public final void a(y2.a aVar) {
        b bVar = (b) this.f2801e.remove(aVar);
        if (bVar != null) {
            bVar.a();
            this.f2802f.remove(bVar);
        }
    }

    @Override // androidx.camera.core.impl.y2
    public void addObserver(Executor executor, y2.a aVar) {
        b bVar;
        synchronized (this.f2797a) {
            a(aVar);
            bVar = new b(this.f2798b, executor, aVar);
            this.f2801e.put(aVar, bVar);
            this.f2802f.add(bVar);
        }
        bVar.b(0);
    }

    public void b(Object obj) {
        d(obj);
    }

    public void c(Throwable th2) {
        d(a.a(th2));
    }

    public final void d(Object obj) {
        Iterator it;
        int i10;
        synchronized (this.f2797a) {
            try {
                if (Objects.equals(this.f2798b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f2799c + 1;
                this.f2799c = i11;
                if (this.f2800d) {
                    return;
                }
                this.f2800d = true;
                Iterator it2 = this.f2802f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((b) it2.next()).b(i11);
                    } else {
                        synchronized (this.f2797a) {
                            try {
                                if (this.f2799c == i11) {
                                    this.f2800d = false;
                                    return;
                                } else {
                                    it = this.f2802f.iterator();
                                    i10 = this.f2799c;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.y2
    public ListenableFuture<Object> fetchData() {
        Object obj = this.f2798b.get();
        return obj instanceof a ? n2.n.immediateFailedFuture(((a) obj).getError()) : n2.n.immediateFuture(obj);
    }

    @Override // androidx.camera.core.impl.y2
    public void removeObserver(y2.a aVar) {
        synchronized (this.f2797a) {
            a(aVar);
        }
    }

    public void removeObservers() {
        synchronized (this.f2797a) {
            try {
                Iterator it = new HashSet(this.f2801e.keySet()).iterator();
                while (it.hasNext()) {
                    a((y2.a) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
