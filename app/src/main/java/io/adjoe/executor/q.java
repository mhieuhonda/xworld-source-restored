package io.adjoe.executor;

import android.os.Handler;
import android.os.Looper;
import io.adjoe.executor.q;
import io.adjoe.utils.Time;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends JoExecutor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f26889c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n onError) {
        super(m.f26882a, 0, onError, 2, null);
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f26889c = new Handler(Looper.getMainLooper());
    }

    public static final void a(Runnable command, q this$0) {
        Intrinsics.checkNotNullParameter(command, "$command");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            command.run();
        } catch (Throwable th2) {
            this$0.f26890a.invoke(th2);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.f26889c.post(new Runnable() { // from class: eb.i
            @Override // java.lang.Runnable
            public final void run() {
                q.a(command, this);
            }
        });
    }

    @Override // io.adjoe.executor.AbstractC1102r
    public final void schedule(Time delay, final Function0 task) {
        Intrinsics.checkNotNullParameter(delay, "delay");
        Intrinsics.checkNotNullParameter(task, "task");
        this.f26889c.postDelayed(new Runnable() { // from class: eb.j
            @Override // java.lang.Runnable
            public final void run() {
                q.a(task, this);
            }
        }, delay.toMillis());
    }

    public static final void a(Function0 task, q this$0) {
        Intrinsics.checkNotNullParameter(task, "$task");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            task.invoke();
        } catch (Throwable th2) {
            this$0.f26890a.invoke(th2);
        }
    }
}
