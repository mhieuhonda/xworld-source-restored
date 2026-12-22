package net.mikaelzero.mojito.view.sketch.core.request;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a0 {
    public static final int DEFAULT_LOCAL_THREAD_POOL_SIZE = 3;
    public static final int DEFAULT_NET_THREAD_POOL_SIZE = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f33643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f33644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f33645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f33646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33649g;

    public static class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f33650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f33651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f33652c;

        @Override // java.util.concurrent.ThreadFactory
        @NonNull
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(this.f33650a, runnable, this.f33652c + this.f33651b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }

        public b(String str) {
            this.f33651b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            this.f33650a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f33652c = str;
        }
    }

    public static final class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            ((Runnable) message.obj).run();
            return true;
        }
    }

    public static final class d extends HandlerThread {
        public d(String str) {
            super(str, 10);
        }
    }

    public a0(int i10, int i11) {
        this.f33648f = i10;
        this.f33649g = i11;
    }

    public boolean isShutdown() {
        return this.f33647e;
    }

    public void setLocalTaskExecutor(@NonNull ExecutorService executorService) {
        if (this.f33647e) {
            return;
        }
        this.f33644b = executorService;
    }

    public void setNetTaskExecutor(@NonNull ExecutorService executorService) {
        if (this.f33647e) {
            return;
        }
        this.f33643a = executorService;
    }

    public void shutdown() {
        if (this.f33645c != null) {
            this.f33645c = null;
        }
        d dVar = this.f33646d;
        if (dVar != null) {
            dVar.quitSafely();
            this.f33646d = null;
        }
        ExecutorService executorService = this.f33643a;
        if (executorService != null) {
            executorService.shutdown();
            this.f33643a = null;
        }
        ExecutorService executorService2 = this.f33644b;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f33644b = null;
        }
        this.f33647e = true;
    }

    public void submitDispatch(@NonNull Runnable runnable) {
        if (this.f33647e) {
            return;
        }
        if (this.f33645c == null || this.f33646d == null) {
            synchronized (this) {
                try {
                    if (this.f33645c == null) {
                        d dVar = new d("DispatchThread");
                        this.f33646d = dVar;
                        dVar.start();
                        this.f33645c = new Handler(this.f33646d.getLooper(), new c());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f33645c.obtainMessage(0, runnable).sendToTarget();
    }

    public void submitDownload(@NonNull Runnable runnable) {
        if (this.f33647e) {
            return;
        }
        if (this.f33643a == null) {
            synchronized (this) {
                try {
                    if (this.f33643a == null) {
                        int i10 = this.f33649g;
                        this.f33643a = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new b("DownloadThread"), new ThreadPoolExecutor.DiscardOldestPolicy());
                    }
                } finally {
                }
            }
        }
        this.f33643a.execute(runnable);
    }

    public void submitLoad(@NonNull Runnable runnable) {
        if (this.f33647e) {
            return;
        }
        if (this.f33644b == null) {
            synchronized (this) {
                try {
                    if (this.f33644b == null) {
                        int i10 = this.f33648f;
                        this.f33644b = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new b("LoadThread"), new ThreadPoolExecutor.DiscardOldestPolicy());
                    }
                } finally {
                }
            }
        }
        this.f33644b.execute(runnable);
    }

    @NonNull
    public String toString() {
        return String.format("%s(%s", "RequestExecutor", this.f33647e ? "shutdown" : "running)");
    }

    public a0() {
        this(3, 3);
    }
}
