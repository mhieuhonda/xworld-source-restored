package androidx.camera.core;

import android.os.Process;
import androidx.camera.core.t;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class t implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadFactory f3382c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3383a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ThreadPoolExecutor f3384b = b();

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f3385a = new AtomicInteger(0);

        public static /* synthetic */ void a(Runnable runnable) {
            Process.setThreadPriority(-3);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: androidx.camera.core.s
                @Override // java.lang.Runnable
                public final void run() {
                    t.a.a(runnable);
                }
            });
            thread.setPriority(7);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f3385a.getAndIncrement())));
            return thread;
        }
    }

    public static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f3382c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: androidx.camera.core.r
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                e2.e("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    public void c() {
        synchronized (this.f3383a) {
            try {
                if (!this.f3384b.isShutdown()) {
                    this.f3384b.shutdown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void d(androidx.camera.core.impl.g0 g0Var) {
        ThreadPoolExecutor threadPoolExecutor;
        androidx.core.util.i.checkNotNull(g0Var);
        synchronized (this.f3383a) {
            try {
                if (this.f3384b.isShutdown()) {
                    this.f3384b = b();
                }
                threadPoolExecutor = this.f3384b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, g0Var.getAvailableCameraIds().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        androidx.core.util.i.checkNotNull(runnable);
        synchronized (this.f3383a) {
            this.f3384b.execute(runnable);
        }
    }
}
