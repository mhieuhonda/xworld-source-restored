package androidx.camera.core.impl;

import androidx.camera.core.impl.y2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {
    public static final d3 DEFAULT = d3.withDefaultBehavior();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e3 f2709b = new e3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w2 f2710a = w2.withInitialState(DEFAULT);

    public static class a implements y2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.core.util.b f2711a;

        public a(androidx.core.util.b bVar) {
            this.f2711a = bVar;
        }

        @Override // androidx.camera.core.impl.y2.a
        public void onError(Throwable th2) {
            androidx.camera.core.e2.e("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }

        @Override // androidx.camera.core.impl.y2.a
        public void onNewData(Object obj) {
            this.f2711a.accept(obj);
        }
    }

    public static e3 instance() {
        return f2709b;
    }

    public d3 get() {
        try {
            return (d3) this.f2710a.fetchData().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void observe(Executor executor, androidx.core.util.b bVar) {
        this.f2710a.addObserver(executor, new a(bVar));
    }

    public void reset() {
        this.f2710a.removeObservers();
        this.f2710a.setState(DEFAULT);
    }

    public void set(d3 d3Var) {
        this.f2710a.setState(d3Var);
    }
}
