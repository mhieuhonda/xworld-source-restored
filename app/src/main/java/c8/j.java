package c8;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static j f16531e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f16532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f16533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16534c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16535d = new Object();

    public static j getInstance() {
        if (f16531e == null) {
            f16531e = new j();
        }
        return f16531e;
    }

    public final void a() {
        synchronized (this.f16535d) {
            try {
                if (this.f16532a == null) {
                    if (this.f16534c <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f16533b = handlerThread;
                    handlerThread.start();
                    this.f16532a = new Handler(this.f16533b.getLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this.f16535d) {
            this.f16533b.quit();
            this.f16533b = null;
            this.f16532a = null;
        }
    }

    public void decrementInstances() {
        synchronized (this.f16535d) {
            try {
                int i10 = this.f16534c - 1;
                this.f16534c = i10;
                if (i10 == 0) {
                    b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void enqueue(Runnable runnable) {
        synchronized (this.f16535d) {
            a();
            this.f16532a.post(runnable);
        }
    }

    public void enqueueDelayed(Runnable runnable, long j10) {
        synchronized (this.f16535d) {
            a();
            this.f16532a.postDelayed(runnable, j10);
        }
    }

    public void incrementAndEnqueue(Runnable runnable) {
        synchronized (this.f16535d) {
            this.f16534c++;
            enqueue(runnable);
        }
    }
}
