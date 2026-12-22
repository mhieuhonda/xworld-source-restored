package eo;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f24596a;

    public static final void executeOnMain(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            queueOnMain(runnable, 0L);
        }
    }

    public static final Handler getMainThreadHandler() {
        if (f24596a == null) {
            f24596a = new Handler(Looper.getMainLooper());
        }
        return f24596a;
    }

    public static final boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static final void queueOnMain(Runnable runnable, long j10) {
        getMainThreadHandler().postDelayed(runnable, j10);
    }
}
