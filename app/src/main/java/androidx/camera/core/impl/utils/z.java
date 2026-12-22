package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static /* synthetic */ void a(Runnable runnable, CountDownLatch countDownLatch) {
        try {
            runnable.run();
        } finally {
            countDownLatch.countDown();
        }
    }

    public static Handler b() {
        return new Handler(Looper.getMainLooper());
    }

    public static void checkBackgroundThread() {
        androidx.core.util.i.checkState(isBackgroundThread(), "In application's main thread");
    }

    public static void checkMainThread() {
        androidx.core.util.i.checkState(isMainThread(), "Not in application's main thread");
    }

    public static boolean isBackgroundThread() {
        return !isMainThread();
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void runOnMain(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            androidx.core.util.i.checkState(b().post(runnable), "Unable to post to main thread");
        }
    }

    public static void runOnMainSync(final Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        androidx.core.util.i.checkState(b().post(new Runnable() { // from class: androidx.camera.core.impl.utils.y
            @Override // java.lang.Runnable
            public final void run() {
                z.a(runnable, countDownLatch);
            }
        }), "Unable to post to main thread");
        try {
            if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
            } else {
                throw new IllegalStateException("Timeout to wait main thread execution");
            }
        } catch (InterruptedException e10) {
            throw new InterruptedRuntimeException(e10);
        }
    }
}
