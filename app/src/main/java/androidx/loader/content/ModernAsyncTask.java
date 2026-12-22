package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ModernAsyncTask {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Handler f14274e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Status f14276b = Status.PENDING;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f14277c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f14278d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FutureTask f14275a = new b(new a());

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            ModernAsyncTask.this.f14278d.set(true);
            Object objDoInBackground = null;
            try {
                Process.setThreadPriority(10);
                objDoInBackground = ModernAsyncTask.this.doInBackground();
                Binder.flushPendingCommands();
                return objDoInBackground;
            } finally {
            }
        }
    }

    public class b extends FutureTask {
        public b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                ModernAsyncTask.this.d(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.d(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f14281a;

        public c(Object obj) {
            this.f14281a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            ModernAsyncTask.this.a(this.f14281a);
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14283a;

        static {
            int[] iArr = new int[Status.values().length];
            f14283a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14283a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Handler b() {
        Handler handler;
        synchronized (ModernAsyncTask.class) {
            try {
                if (f14274e == null) {
                    f14274e = new Handler(Looper.getMainLooper());
                }
                handler = f14274e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public void a(Object obj) {
        if (isCancelled()) {
            onCancelled(obj);
        } else {
            onPostExecute(obj);
        }
        this.f14276b = Status.FINISHED;
    }

    public void c(Object obj) {
        b().post(new c(obj));
    }

    public final boolean cancel(boolean z10) {
        this.f14277c.set(true);
        return this.f14275a.cancel(z10);
    }

    public void d(Object obj) {
        if (this.f14278d.get()) {
            return;
        }
        c(obj);
    }

    public abstract Object doInBackground();

    public final void executeOnExecutor(@NonNull Executor executor) {
        if (this.f14276b == Status.PENDING) {
            this.f14276b = Status.RUNNING;
            executor.execute(this.f14275a);
            return;
        }
        int i10 = d.f14283a[this.f14276b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    public final boolean isCancelled() {
        return this.f14277c.get();
    }

    public void onCancelled(Object obj) {
    }

    public void onPostExecute(Object obj) {
    }
}
