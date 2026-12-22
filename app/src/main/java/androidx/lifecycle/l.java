package androidx.lifecycle;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14218c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14216a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Queue f14219d = new ArrayDeque();

    public static final void b(l lVar, Runnable runnable) {
        lVar.c(runnable);
    }

    public final void c(Runnable runnable) {
        if (!this.f14219d.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        drainQueue();
    }

    public final boolean canRun() {
        return this.f14217b || !this.f14216a;
    }

    public final void dispatchAndEnqueue(@NotNull CoroutineContext context, @NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        if (immediate.isDispatchNeeded(context) || canRun()) {
            immediate.mo5265dispatch(context, new Runnable() { // from class: androidx.lifecycle.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.b(this.f14210a, runnable);
                }
            });
        } else {
            c(runnable);
        }
    }

    public final void drainQueue() {
        if (this.f14218c) {
            return;
        }
        try {
            this.f14218c = true;
            while (!this.f14219d.isEmpty() && canRun()) {
                Runnable runnable = (Runnable) this.f14219d.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.f14218c = false;
        }
    }

    public final void finish() {
        this.f14217b = true;
        drainQueue();
    }

    public final void pause() {
        this.f14216a = true;
    }

    public final void resume() {
        if (this.f14216a) {
            if (this.f14217b) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.f14216a = false;
            drainQueue();
        }
    }
}
