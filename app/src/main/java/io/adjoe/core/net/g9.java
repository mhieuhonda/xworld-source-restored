package io.adjoe.core.net;

import io.adjoe.executor.JoExecutor;
import io.adjoe.executor.JoExecutorScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.i f26138a = kotlin.j.lazy(f9.f26085a);

    public static final JoExecutor a() {
        return ((JoExecutorScope) f26138a.getValue()).getIo();
    }

    public static final void a(Function0 t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) f26138a.getValue()).io(t10);
    }
}
