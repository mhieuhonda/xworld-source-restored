package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class i0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u1.b f14200a;

    public static class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g0 f14201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l0 f14202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14203c = -1;

        public a(g0 g0Var, l0 l0Var) {
            this.f14201a = g0Var;
            this.f14202b = l0Var;
        }

        public void a() {
            this.f14201a.observeForever(this);
        }

        public void b() {
            this.f14201a.removeObserver(this);
        }

        @Override // androidx.lifecycle.l0
        public void onChanged(Object obj) {
            if (this.f14203c != this.f14201a.getVersion()) {
                this.f14203c = this.f14201a.getVersion();
                this.f14202b.onChanged(obj);
            }
        }
    }

    public i0() {
        this.f14200a = new u1.b();
    }

    public <S> void addSource(g0 g0Var, l0 l0Var) {
        if (g0Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(g0Var, l0Var);
        a aVar2 = (a) this.f14200a.putIfAbsent(g0Var, aVar);
        if (aVar2 != null && aVar2.f14202b != l0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && hasActiveObservers()) {
            aVar.a();
        }
    }

    @Override // androidx.lifecycle.g0
    public void onActive() {
        Iterator<Map.Entry<Object, Object>> it = this.f14200a.iterator();
        while (it.hasNext()) {
            ((a) it.next().getValue()).a();
        }
    }

    @Override // androidx.lifecycle.g0
    public void onInactive() {
        Iterator<Map.Entry<Object, Object>> it = this.f14200a.iterator();
        while (it.hasNext()) {
            ((a) it.next().getValue()).b();
        }
    }

    public <S> void removeSource(g0 g0Var) {
        a aVar = (a) this.f14200a.remove(g0Var);
        if (aVar != null) {
            aVar.b();
        }
    }

    public i0(Object obj) {
        super(obj);
        this.f14200a = new u1.b();
    }
}
