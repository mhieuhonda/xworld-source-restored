package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ScheduledExecutorService f2946a;

    public static ScheduledExecutorService a() {
        if (f2946a != null) {
            return f2946a;
        }
        synchronized (h.class) {
            try {
                if (f2946a == null) {
                    f2946a = new e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f2946a;
    }
}
