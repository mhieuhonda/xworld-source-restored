package androidx.camera.camera2.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f2122b;

    public n6(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f2121a = executor;
        this.f2122b = new AtomicInteger(0);
    }

    public static final void d(n6 n6Var) {
        int iDecrementAndGet = n6Var.f2122b.decrementAndGet();
        if (iDecrementAndGet >= 0) {
            androidx.camera.core.e2.d("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet);
            return;
        }
        androidx.camera.core.e2.w("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet + ", which is less than 0!");
    }

    public static final void e(n6 n6Var) {
        androidx.camera.core.e2.d("VideoUsageControl", "incrementUsage: mVideoUsage = " + n6Var.f2122b.incrementAndGet());
    }

    public static final void f(n6 n6Var) {
        n6Var.resetDirectly();
    }

    public final void decrementUsage() {
        this.f2121a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k6
            @Override // java.lang.Runnable
            public final void run() {
                n6.d(this.f2087a);
            }
        });
    }

    public final int getUsage() {
        return this.f2122b.get();
    }

    public final void incrementUsage() {
        this.f2121a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m6
            @Override // java.lang.Runnable
            public final void run() {
                n6.e(this.f2108a);
            }
        });
    }

    public final void reset() {
        this.f2121a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l6
            @Override // java.lang.Runnable
            public final void run() {
                n6.f(this.f2097a);
            }
        });
    }

    public final void resetDirectly() {
        this.f2122b.set(0);
        androidx.camera.core.e2.d("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
