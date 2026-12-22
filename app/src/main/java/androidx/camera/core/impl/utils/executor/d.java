package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile d f2926a;

    public static Executor a() {
        if (f2926a != null) {
            return f2926a;
        }
        synchronized (d.class) {
            try {
                if (f2926a == null) {
                    f2926a = new d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f2926a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
