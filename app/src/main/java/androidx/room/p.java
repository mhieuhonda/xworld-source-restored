package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f15087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f15088b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f15089c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f15090a;

        public a(Runnable runnable) {
            this.f15090a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f15090a.run();
            } finally {
                p.this.a();
            }
        }
    }

    public p(Executor executor) {
        this.f15087a = executor;
    }

    public synchronized void a() {
        Runnable runnable = (Runnable) this.f15088b.poll();
        this.f15089c = runnable;
        if (runnable != null) {
            this.f15087a.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f15088b.offer(new a(runnable));
        if (this.f15089c == null) {
            a();
        }
    }
}
