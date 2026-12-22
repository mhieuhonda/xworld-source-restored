package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.Map;
import u1.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private u1.b mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (g0.this.mDataLock) {
                obj = g0.this.mPendingData;
                g0.this.mPendingData = g0.NOT_SET;
            }
            g0.this.setValue(obj);
        }
    }

    public class b extends d {
        public b(l0 l0Var) {
            super(l0Var);
        }

        @Override // androidx.lifecycle.g0.d
        public boolean d() {
            return true;
        }
    }

    public class c extends d implements w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a0 f14190e;

        public c(a0 a0Var, l0 l0Var) {
            super(l0Var);
            this.f14190e = a0Var;
        }

        @Override // androidx.lifecycle.g0.d
        public void b() {
            this.f14190e.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.g0.d
        public boolean c(a0 a0Var) {
            return this.f14190e == a0Var;
        }

        @Override // androidx.lifecycle.g0.d
        public boolean d() {
            return this.f14190e.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.w
        public void onStateChanged(a0 a0Var, Lifecycle.Event event) {
            Lifecycle.State currentState = this.f14190e.getLifecycle().getCurrentState();
            if (currentState == Lifecycle.State.DESTROYED) {
                g0.this.removeObserver(this.f14192a);
                return;
            }
            Lifecycle.State state = null;
            while (state != currentState) {
                a(d());
                state = currentState;
                currentState = this.f14190e.getLifecycle().getCurrentState();
            }
        }
    }

    public abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0 f14192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14194c = -1;

        public d(l0 l0Var) {
            this.f14192a = l0Var;
        }

        public void a(boolean z10) {
            if (z10 == this.f14193b) {
                return;
            }
            this.f14193b = z10;
            g0.this.changeActiveCounter(z10 ? 1 : -1);
            if (this.f14193b) {
                g0.this.dispatchingValue(this);
            }
        }

        public void b() {
        }

        public boolean c(a0 a0Var) {
            return false;
        }

        public abstract boolean d();
    }

    public g0(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new u1.b();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        if (t1.c.getInstance().isMainThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public final void a(d dVar) {
        if (dVar.f14193b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i10 = dVar.f14194c;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            dVar.f14194c = i11;
            dVar.f14192a.onChanged(this.mData);
        }
    }

    public void changeActiveCounter(int i10) {
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i12 = this.mActiveCount;
                if (i11 == i12) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    onActive();
                } else if (z11) {
                    onInactive();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
            }
        }
    }

    public void dispatchingValue(androidx.lifecycle.g0.d dVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (dVar != null) {
                a(dVar);
                dVar = null;
            } else {
                b.d dVarIteratorWithAdditions = this.mObservers.iteratorWithAdditions();
                while (dVarIteratorWithAdditions.hasNext()) {
                    a((d) ((Map.Entry) dVarIteratorWithAdditions.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(a0 a0Var, l0 l0Var) {
        assertMainThread("observe");
        if (a0Var.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        c cVar = new c(a0Var, l0Var);
        d dVar = (d) this.mObservers.putIfAbsent(l0Var, cVar);
        if (dVar != null && !dVar.c(a0Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        a0Var.getLifecycle().addObserver(cVar);
    }

    public void observeForever(l0 l0Var) {
        assertMainThread("observeForever");
        b bVar = new b(l0Var);
        d dVar = (d) this.mObservers.putIfAbsent(l0Var, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.a(true);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(Object obj) {
        boolean z10;
        synchronized (this.mDataLock) {
            z10 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z10) {
            t1.c.getInstance().postToMainThread(this.mPostValueRunnable);
        }
    }

    public void removeObserver(l0 l0Var) {
        assertMainThread("removeObserver");
        d dVar = (d) this.mObservers.remove(l0Var);
        if (dVar == null) {
            return;
        }
        dVar.b();
        dVar.a(false);
    }

    public void removeObservers(a0 a0Var) {
        assertMainThread("removeObservers");
        for (Map.Entry<Object, Object> entry : this.mObservers) {
            if (((d) entry.getValue()).c(a0Var)) {
                removeObserver((l0) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public g0() {
        this.mDataLock = new Object();
        this.mObservers = new u1.b();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }
}
