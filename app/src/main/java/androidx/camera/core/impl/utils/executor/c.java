package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Executor audioExecutor() {
        return b.a();
    }

    public static Executor directExecutor() {
        return d.a();
    }

    public static Executor highPriorityExecutor() {
        return f.a();
    }

    public static Executor ioExecutor() {
        return g.a();
    }

    public static boolean isSequentialExecutor(Executor executor) {
        return executor instanceof SequentialExecutor;
    }

    public static ScheduledExecutorService mainThreadExecutor() {
        return h.a();
    }

    public static ScheduledExecutorService myLooperExecutor() {
        return e.e();
    }

    public static ScheduledExecutorService newHandlerExecutor(Handler handler) {
        return new e(handler);
    }

    public static Executor newSequentialExecutor(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
