package androidx.camera.core.impl.utils.executor;

import android.os.Process;
import androidx.camera.core.impl.utils.executor.b;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Executor f2922b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f2923a = Executors.newFixedThreadPool(2, new a());

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f2924a = new AtomicInteger(0);

        public a() {
        }

        public static /* synthetic */ void a(Runnable runnable) {
            Process.setThreadPriority(-16);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: androidx.camera.core.impl.utils.executor.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a.a(runnable);
                }
            });
            thread.setName(String.format(Locale.US, "CameraX-camerax_audio_%d", Integer.valueOf(this.f2924a.getAndIncrement())));
            return thread;
        }
    }

    public static Executor a() {
        if (f2922b != null) {
            return f2922b;
        }
        synchronized (b.class) {
            try {
                if (f2922b == null) {
                    f2922b = new b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f2922b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2923a.execute(runnable);
    }
}
