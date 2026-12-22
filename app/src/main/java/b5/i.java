package b5;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16123b;

        /* JADX INFO: renamed from: b5.i$a$a, reason: collision with other inner class name */
        public static class C0242a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f16124a;

            public C0242a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f16124a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f16124a);
                super.run();
            }
        }

        public a(String str, int i10) {
            this.f16122a = str;
            this.f16123b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0242a(runnable, this.f16122a, this.f16123b);
        }
    }

    public static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f16125a;

        public b(Handler handler) {
            this.f16125a = (Handler) androidx.core.util.i.checkNotNull(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (this.f16125a.post((Runnable) androidx.core.util.i.checkNotNull(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f16125a + " is shutting down");
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Callable f16126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.core.util.b f16127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Handler f16128c;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.core.util.b f16129a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Object f16130b;

            public a(androidx.core.util.b bVar, Object obj) {
                this.f16129a = bVar;
                this.f16130b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f16129a.accept(this.f16130b);
            }
        }

        public c(Handler handler, Callable callable, androidx.core.util.b bVar) {
            this.f16126a = callable;
            this.f16127b = bVar;
            this.f16128c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f16126a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f16128c.post(new a(this.f16127b, objCall));
        }
    }

    public static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor b(Handler handler) {
        return new b(handler);
    }

    public static void c(Executor executor, Callable callable, androidx.core.util.b bVar) {
        executor.execute(new c(b5.b.a(), callable, bVar));
    }

    public static Object d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
