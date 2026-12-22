package s6;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f45505b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Runnable f45507d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f45504a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f45506c = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f45508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f45509b;

        public a(n nVar, Runnable runnable) {
            this.f45508a = nVar;
            this.f45509b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f45509b.run();
            } finally {
                this.f45508a.a();
            }
        }
    }

    public n(@NonNull Executor executor) {
        this.f45505b = executor;
    }

    public void a() {
        synchronized (this.f45506c) {
            try {
                Runnable runnable = (Runnable) this.f45504a.poll();
                this.f45507d = runnable;
                if (runnable != null) {
                    this.f45505b.execute(this.f45507d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        synchronized (this.f45506c) {
            try {
                this.f45504a.add(new a(this, runnable));
                if (this.f45507d == null) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public Executor getDelegatedExecutor() {
        return this.f45505b;
    }

    public boolean hasPendingTasks() {
        boolean z10;
        synchronized (this.f45506c) {
            z10 = !this.f45504a.isEmpty();
        }
        return z10;
    }
}
