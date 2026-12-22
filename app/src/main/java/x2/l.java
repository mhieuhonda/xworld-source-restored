package x2;

import androidx.camera.core.e2;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.w;
import androidx.camera.core.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.m0;
import androidx.lifecycle.z;
import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f47697f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static l f47698g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f47699a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f47700b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f47701c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f47702d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f2.b f47703e;

    public static abstract class a {
        public static a a(a0 a0Var, w wVar) {
            return new x2.a(System.identityHashCode(a0Var), wVar);
        }

        public abstract w getCameraIdentifier();

        public abstract int getLifecycleOwnerHash();
    }

    public static class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f47704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a0 f47705b;

        public b(a0 a0Var, l lVar) {
            this.f47705b = a0Var;
            this.f47704a = lVar;
        }

        public a0 a() {
            return this.f47705b;
        }

        @m0(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(a0 a0Var) {
            this.f47704a.p(a0Var);
        }

        @m0(Lifecycle.Event.ON_START)
        public void onStart(a0 a0Var) {
            this.f47704a.j(a0Var);
        }

        @m0(Lifecycle.Event.ON_STOP)
        public void onStop(a0 a0Var) {
            this.f47704a.k(a0Var);
        }
    }

    public static l c() {
        l lVar;
        synchronized (f47697f) {
            try {
                if (f47698g == null) {
                    f47698g = new l();
                }
                lVar = f47698g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    public void a(c cVar, y2 y2Var, f2.b bVar) {
        synchronized (this.f47699a) {
            try {
                androidx.core.util.i.checkArgument(!y2Var.getUseCases().isEmpty());
                this.f47703e = bVar;
                a0 lifecycleOwner = cVar.getLifecycleOwner();
                b bVarE = e(lifecycleOwner);
                if (bVarE == null) {
                    return;
                }
                Set set = (Set) this.f47701c.get(bVarE);
                f2.b bVar2 = this.f47703e;
                if (bVar2 == null || bVar2.getCameraOperatingMode() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        c cVar2 = (c) androidx.core.util.i.checkNotNull((c) this.f47700b.get((a) it.next()));
                        if (!cVar2.equals(cVar) && !cVar2.getUseCases().isEmpty()) {
                            if (cVar2.c() || y2Var.isLegacy()) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            cVar2.e();
                        }
                    }
                }
                try {
                    cVar.b(y2Var);
                    if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        j(lifecycleOwner);
                    }
                } catch (CameraUseCaseAdapter.CameraException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public c b(a0 a0Var, CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f47699a) {
            try {
                androidx.core.util.i.checkArgument(this.f47700b.get(a.a(a0Var, cameraUseCaseAdapter.getAdapterIdentifier())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                c cVar = new c(a0Var, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.getUseCases().isEmpty()) {
                    cVar.suspend();
                }
                if (a0Var.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    return cVar;
                }
                h(cVar);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public c d(a0 a0Var, w wVar) {
        c cVar;
        synchronized (this.f47699a) {
            cVar = (c) this.f47700b.get(a.a(a0Var, wVar));
        }
        return cVar;
    }

    public final b e(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                for (b bVar : this.f47701c.keySet()) {
                    if (a0Var.equals(bVar.a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Collection f() {
        Collection collectionUnmodifiableCollection;
        synchronized (this.f47699a) {
            collectionUnmodifiableCollection = DesugarCollections.unmodifiableCollection(this.f47700b.values());
        }
        return collectionUnmodifiableCollection;
    }

    public final boolean g(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                b bVarE = e(a0Var);
                if (bVarE == null) {
                    return false;
                }
                Iterator it = ((Set) this.f47701c.get(bVarE)).iterator();
                while (it.hasNext()) {
                    if (!((c) androidx.core.util.i.checkNotNull((c) this.f47700b.get((a) it.next()))).getUseCases().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(c cVar) {
        synchronized (this.f47699a) {
            try {
                a0 lifecycleOwner = cVar.getLifecycleOwner();
                a aVarA = a.a(lifecycleOwner, cVar.getCameraUseCaseAdapter().getAdapterIdentifier());
                b bVarE = e(lifecycleOwner);
                Set hashSet = bVarE != null ? (Set) this.f47701c.get(bVarE) : new HashSet();
                hashSet.add(aVarA);
                this.f47700b.put(aVarA, cVar);
                if (bVarE == null) {
                    b bVar = new b(lifecycleOwner, this);
                    this.f47701c.put(bVar, hashSet);
                    lifecycleOwner.getLifecycle().addObserver(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void i(Set set) {
        synchronized (this.f47699a) {
            if (set == null) {
                try {
                    set = this.f47700b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (a aVar : set) {
                if (this.f47700b.containsKey(aVar)) {
                    o((c) this.f47700b.get(aVar));
                }
            }
        }
    }

    public void j(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                if (g(a0Var)) {
                    if (this.f47702d.isEmpty()) {
                        this.f47702d.push(a0Var);
                    } else {
                        f2.b bVar = this.f47703e;
                        if (bVar == null || bVar.getCameraOperatingMode() != 2) {
                            a0 a0Var2 = (a0) this.f47702d.peek();
                            if (!a0Var.equals(a0Var2)) {
                                l(a0Var2);
                                this.f47702d.remove(a0Var);
                                this.f47702d.push(a0Var);
                            }
                        }
                    }
                    q(a0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                this.f47702d.remove(a0Var);
                l(a0Var);
                if (!this.f47702d.isEmpty()) {
                    q((a0) this.f47702d.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                b bVarE = e(a0Var);
                if (bVarE == null) {
                    return;
                }
                Iterator it = ((Set) this.f47701c.get(bVarE)).iterator();
                while (it.hasNext()) {
                    ((c) androidx.core.util.i.checkNotNull((c) this.f47700b.get((a) it.next()))).suspend();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void m(y2 y2Var, Set set) {
        synchronized (this.f47699a) {
            if (set == null) {
                try {
                    set = this.f47700b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (a aVar : set) {
                if (this.f47700b.containsKey(aVar)) {
                    c cVar = (c) this.f47700b.get(aVar);
                    boolean zIsEmpty = cVar.getUseCases().isEmpty();
                    cVar.d(y2Var);
                    if (!zIsEmpty && cVar.getUseCases().isEmpty()) {
                        k(cVar.getLifecycleOwner());
                    }
                } else {
                    e2.w("LifecycleCameraRepository", "Attempt to unbind use cases from an invalid camera.");
                }
            }
        }
    }

    public void n(Set set) {
        synchronized (this.f47699a) {
            if (set == null) {
                try {
                    set = this.f47700b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                c cVar = (c) this.f47700b.get((a) it.next());
                if (cVar != null) {
                    cVar.e();
                    k(cVar.getLifecycleOwner());
                }
            }
        }
    }

    public final void o(c cVar) {
        synchronized (this.f47699a) {
            try {
                a0 lifecycleOwner = cVar.getLifecycleOwner();
                a aVarA = a.a(lifecycleOwner, cVar.getCameraUseCaseAdapter().getAdapterIdentifier());
                this.f47700b.remove(aVarA);
                HashSet hashSet = new HashSet();
                for (b bVar : this.f47701c.keySet()) {
                    if (lifecycleOwner.equals(bVar.a())) {
                        Set set = (Set) this.f47701c.get(bVar);
                        set.remove(aVarA);
                        if (set.isEmpty()) {
                            hashSet.add(bVar.a());
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p((a0) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                b bVarE = e(a0Var);
                if (bVarE == null) {
                    return;
                }
                k(a0Var);
                Iterator it = ((Set) this.f47701c.get(bVarE)).iterator();
                while (it.hasNext()) {
                    this.f47700b.remove((a) it.next());
                }
                this.f47701c.remove(bVarE);
                bVarE.a().getLifecycle().removeObserver(bVarE);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q(a0 a0Var) {
        synchronized (this.f47699a) {
            try {
                Iterator it = ((Set) this.f47701c.get(e(a0Var))).iterator();
                while (it.hasNext()) {
                    c cVar = (c) this.f47700b.get((a) it.next());
                    if (!((c) androidx.core.util.i.checkNotNull(cVar)).getUseCases().isEmpty()) {
                        cVar.unsuspend();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
