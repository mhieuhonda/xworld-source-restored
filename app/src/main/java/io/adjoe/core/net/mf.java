package io.adjoe.core.net;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class mf extends ThreadPoolExecutor implements AutoCloseable {
    public mf(PriorityBlockingQueue priorityBlockingQueue, lf lfVar) {
        super(1, 1, 1000L, TimeUnit.MILLISECONDS, priorityBlockingQueue, lfVar);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b0.q.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new of((wf) runnable);
    }
}
