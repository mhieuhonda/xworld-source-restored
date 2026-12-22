package io.adjoe.executor;

import io.adjoe.executor.AbstractC1102r;
import io.adjoe.utils.Time;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.executor.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1102r extends ScheduledThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f26890a;

    public AbstractC1102r(int i10, i iVar) {
        super(i10);
        this.f26890a = iVar;
    }

    public static final void a(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th2) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        super.afterExecute(runnable, th2);
        if (th2 == null && (runnable instanceof Future)) {
            try {
                if (((Future) runnable).isDone()) {
                    ((Future) runnable).get();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException e10) {
                th2 = e10;
            } catch (ExecutionException e11) {
                th2 = e11.getCause();
            }
        }
        if (th2 != null) {
            try {
                this.f26890a.invoke(th2);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b0.q.a(this);
    }

    public void schedule(Time delay, final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(delay, "delay");
        Intrinsics.checkNotNullParameter(task, "task");
        super.schedule(new Runnable() { // from class: eb.k
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1102r.a(task);
            }
        }, delay.toMillis(), TimeUnit.MILLISECONDS);
    }
}
