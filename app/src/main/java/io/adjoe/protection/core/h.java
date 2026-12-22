package io.adjoe.protection.core;

import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class h<T> extends FutureTask<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f27462a;

    public h(Runnable runnable) {
        super(runnable, null);
        this.f27462a = new AtomicBoolean(false);
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final T get() throws ExecutionException {
        try {
            return (T) super.get();
        } catch (InterruptedException unused) {
            Thread.currentThread().getName();
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public h(Callable<T> callable) {
        super(callable);
        this.f27462a = new AtomicBoolean(false);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final T get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        try {
            return (T) super.get(j10, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().getName();
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
