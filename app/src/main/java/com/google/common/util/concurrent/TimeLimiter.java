package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import j$.time.Duration;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@DoNotMock("Use FakeTimeLimiter")
public interface TimeLimiter {
    @CanIgnoreReturnValue
    <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException;

    @CanIgnoreReturnValue
    <T> T callUninterruptiblyWithTimeout(Callable<T> callable, Duration duration) throws ExecutionException, TimeoutException;

    @CanIgnoreReturnValue
    <T> T callWithTimeout(Callable<T> callable, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException;

    @CanIgnoreReturnValue
    <T> T callWithTimeout(Callable<T> callable, Duration duration) throws ExecutionException, InterruptedException, TimeoutException;

    <T> T newProxy(T t10, Class<T> cls, long j10, TimeUnit timeUnit);

    <T> T newProxy(T t10, Class<T> cls, Duration duration);

    void runUninterruptiblyWithTimeout(Runnable runnable, long j10, TimeUnit timeUnit) throws TimeoutException;

    void runUninterruptiblyWithTimeout(Runnable runnable, Duration duration) throws TimeoutException;

    void runWithTimeout(Runnable runnable, long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException;

    void runWithTimeout(Runnable runnable, Duration duration) throws InterruptedException, TimeoutException;
}
