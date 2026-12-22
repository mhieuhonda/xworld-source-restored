package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f14153a;

    public c(Object obj) {
        this.f14153a = new AtomicReference(obj);
    }

    public final boolean compareAndSet(Object obj, Object obj2) {
        return g3.w.a(this.f14153a, obj, obj2);
    }

    public final Object get() {
        return this.f14153a.get();
    }
}
