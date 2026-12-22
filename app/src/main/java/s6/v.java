package s6;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f45556f = androidx.work.j.tagWithPrefix("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f45557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f45558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f45559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f45560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f45561e;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45562a = 0;

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f45562a);
            this.f45562a = this.f45562a + 1;
            return threadNewThread;
        }
    }

    public interface b {
        void onTimeLimitExceeded(@NonNull String str);
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f45564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45565b;

        public c(v vVar, String str) {
            this.f45564a = vVar;
            this.f45565b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f45564a.f45561e) {
                try {
                    if (((c) this.f45564a.f45559c.remove(this.f45565b)) != null) {
                        b bVar = (b) this.f45564a.f45560d.remove(this.f45565b);
                        if (bVar != null) {
                            bVar.onTimeLimitExceeded(this.f45565b);
                        }
                    } else {
                        androidx.work.j.get().debug("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f45565b), new Throwable[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public v() {
        a aVar = new a();
        this.f45557a = aVar;
        this.f45559c = new HashMap();
        this.f45560d = new HashMap();
        this.f45561e = new Object();
        this.f45558b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    @NonNull
    public ScheduledExecutorService getExecutorService() {
        return this.f45558b;
    }

    @NonNull
    public synchronized Map<String, b> getListeners() {
        return this.f45560d;
    }

    @NonNull
    public synchronized Map<String, c> getTimerMap() {
        return this.f45559c;
    }

    public void onDestroy() {
        if (this.f45558b.isShutdown()) {
            return;
        }
        this.f45558b.shutdownNow();
    }

    public void startTimer(@NonNull String str, long j10, @NonNull b bVar) {
        synchronized (this.f45561e) {
            androidx.work.j.get().debug(f45556f, String.format("Starting timer for %s", str), new Throwable[0]);
            stopTimer(str);
            c cVar = new c(this, str);
            this.f45559c.put(str, cVar);
            this.f45560d.put(str, bVar);
            this.f45558b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    public void stopTimer(@NonNull String str) {
        synchronized (this.f45561e) {
            try {
                if (((c) this.f45559c.remove(str)) != null) {
                    androidx.work.j.get().debug(f45556f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f45560d.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
