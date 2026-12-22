package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f14787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f14788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h.f f14789c;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Object f14790d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Executor f14791e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Executor f14792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Executor f14793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h.f f14794c;

        public a(@NonNull h.f fVar) {
            this.f14794c = fVar;
        }

        @NonNull
        public c build() {
            if (this.f14793b == null) {
                synchronized (f14790d) {
                    try {
                        if (f14791e == null) {
                            f14791e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f14793b = f14791e;
            }
            return new c(this.f14792a, this.f14793b, this.f14794c);
        }

        @NonNull
        public a setBackgroundThreadExecutor(Executor executor) {
            this.f14793b = executor;
            return this;
        }

        @NonNull
        public a setMainThreadExecutor(Executor executor) {
            this.f14792a = executor;
            return this;
        }
    }

    public c(Executor executor, Executor executor2, h.f fVar) {
        this.f14787a = executor;
        this.f14788b = executor2;
        this.f14789c = fVar;
    }

    @NonNull
    public Executor getBackgroundThreadExecutor() {
        return this.f14788b;
    }

    @NonNull
    public h.f getDiffCallback() {
        return this.f14789c;
    }

    public Executor getMainThreadExecutor() {
        return this.f14787a;
    }
}
