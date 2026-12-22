package io.adjoe.core.net;

import io.adjoe.executor.JoExecutor;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e9 extends Lambda implements ub.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e9 f26034a = new e9();

    public e9() {
        super(3);
    }

    @Override // ub.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        JoExecutor.Type type = (JoExecutor.Type) obj;
        String threadName = (String) obj2;
        Throwable error = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(error, "error");
        ((JoeLogger) e7.f26033a.getValue()).info("Uncaught exception in executor scope").withData(kotlin.m.to("Type", type), kotlin.m.to("Name", threadName)).withError(error).log();
        return Unit.INSTANCE;
    }
}
