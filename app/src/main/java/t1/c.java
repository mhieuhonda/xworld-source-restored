package t1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f45813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Executor f45814d = new Executor() { // from class: t1.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.getInstance().postToMainThread(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Executor f45815e = new Executor() { // from class: t1.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.getInstance().executeOnDiskIO(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f45816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f45817b;

    public c() {
        d dVar = new d();
        this.f45817b = dVar;
        this.f45816a = dVar;
    }

    @NonNull
    public static Executor getIOThreadExecutor() {
        return f45815e;
    }

    @NonNull
    public static c getInstance() {
        if (f45813c != null) {
            return f45813c;
        }
        synchronized (c.class) {
            try {
                if (f45813c == null) {
                    f45813c = new c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f45813c;
    }

    @NonNull
    public static Executor getMainThreadExecutor() {
        return f45814d;
    }

    @Override // t1.e
    public void executeOnDiskIO(@NonNull Runnable runnable) {
        this.f45816a.executeOnDiskIO(runnable);
    }

    @Override // t1.e
    public boolean isMainThread() {
        return this.f45816a.isMainThread();
    }

    @Override // t1.e
    public void postToMainThread(@NonNull Runnable runnable) {
        this.f45816a.postToMainThread(runnable);
    }

    public void setDelegate(e eVar) {
        if (eVar == null) {
            eVar = this.f45817b;
        }
        this.f45816a = eVar;
    }
}
