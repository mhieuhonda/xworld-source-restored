package io.adjoe.executor;

import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"awaitCallbackWithTimeout", "Lio/adjoe/executor/AsyncCall;", "R", "Lio/adjoe/executor/JoExecutorScope;", "timeout", "Lio/adjoe/utils/Time;", "joexecutor_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class AsyncCallKt {
    public static final <R> AsyncCall<R> awaitCallbackWithTimeout(JoExecutorScope joExecutorScope, Time timeout) {
        Intrinsics.checkNotNullParameter(joExecutorScope, "<this>");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        return new AsyncCall<>(joExecutorScope, timeout);
    }
}
