package androidx.camera.core.impl.utils.executor;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Executor f2942b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f2943a = Executors.newFixedThreadPool(2, new a());

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f2944a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f2944a.getAndIncrement())));
            return thread;
        }
    }

    public static Executor a() {
        if (f2942b != null) {
            return f2942b;
        }
        synchronized (g.class) {
            try {
                if (f2942b == null) {
                    f2942b = new g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f2942b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2943a.execute(runnable);
    }
}
