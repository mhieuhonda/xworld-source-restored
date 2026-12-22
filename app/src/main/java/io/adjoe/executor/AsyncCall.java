package io.adjoe.executor;

import io.adjoe.executor.AsyncCall;
import io.adjoe.utils.Time;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002$\u0010\u0011\u001a \u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u000f0\u000ej\f\u0012\b\u0012\u00060\u0014j\u0002`\u0015`\u0010¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u000f0\u0017j\u0002`\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ[\u0010\u001c\u001a\u00020\u001d2L\u0010\u001c\u001aH\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u0010\u0012\"\u0012 \u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u000f0\u000ej\f\u0012\b\u0012\u00060\u0014j\u0002`\u0015`\u0010\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lio/adjoe/executor/AsyncCall;", "R", "", "Lio/adjoe/executor/JoExecutorScope;", "scope", "Lio/adjoe/utils/Time;", "timeout", "<init>", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/utils/Time;)V", "Lio/adjoe/executor/JoExecutor;", "executor", "runOn", "(Lio/adjoe/executor/JoExecutor;)Lio/adjoe/executor/AsyncCall;", "dispatchOn", "Lkotlin/Function1;", "", "Lio/adjoe/utils/Action;", "cb", "onSuccess", "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/executor/AsyncCall;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onFailure", "Lkotlin/Function0;", "Lio/adjoe/utils/Task;", "onTimeout", "(Lkotlin/jvm/functions/Function0;)Lio/adjoe/executor/AsyncCall;", "Lkotlin/Function2;", "register", "Lio/adjoe/executor/Cancellable;", "(Lkotlin/jvm/functions/Function2;)Lio/adjoe/executor/Cancellable;", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AsyncCall<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoExecutorScope f26848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Time f26849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JoExecutor f26850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JoExecutor f26851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f26852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f26853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f26854g;

    public AsyncCall(JoExecutorScope scope, Time timeout) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f26848a = scope;
        this.f26849b = timeout;
        this.f26850c = scope.getIo();
        this.f26851d = scope.getCpu();
    }

    public static final void a(AtomicBoolean done, AsyncCall this$0) {
        Intrinsics.checkNotNullParameter(done, "$done");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (done.compareAndSet(false, true)) {
            this$0.f26851d.invoke(new h(this$0));
        }
    }

    public final AsyncCall<R> dispatchOn(JoExecutor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f26851d = executor;
        return this;
    }

    public final AsyncCall<R> onFailure(Function1<? super Exception, Unit> cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        this.f26853f = cb2;
        return this;
    }

    public final AsyncCall<R> onSuccess(Function1<? super R, Unit> cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        this.f26852e = cb2;
        return this;
    }

    public final AsyncCall<R> onTimeout(Function0<Unit> cb2) {
        Intrinsics.checkNotNullParameter(cb2, "cb");
        this.f26854g = cb2;
        return this;
    }

    public final Cancellable register(Function2<? super Function1<? super R, Unit>, ? super Function1<? super Exception, Unit>, Unit> register) {
        Intrinsics.checkNotNullParameter(register, "register");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Runnable runnable = new Runnable() { // from class: eb.a
            @Override // java.lang.Runnable
            public final void run() {
                AsyncCall.a(atomicBoolean, this);
            }
        };
        this.f26848a.getCpu().schedule(this.f26849b, new a(runnable));
        this.f26850c.invoke(new b(register, new g(atomicBoolean, this, runnable), new e(atomicBoolean, this, runnable)));
        return new c(atomicBoolean, this, runnable);
    }

    public final AsyncCall<R> runOn(JoExecutor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f26850c = executor;
        return this;
    }
}
