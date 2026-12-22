package com.google.common.util.concurrent;

import j$.time.Duration;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class l0 {
    public static Object a(TimeLimiter timeLimiter, Callable callable, Duration duration) {
        return timeLimiter.callUninterruptiblyWithTimeout(callable, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public static Object b(TimeLimiter timeLimiter, Callable callable, Duration duration) {
        return timeLimiter.callWithTimeout(callable, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public static Object c(TimeLimiter timeLimiter, Object obj, Class cls, Duration duration) {
        return timeLimiter.newProxy(obj, cls, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public static void d(TimeLimiter timeLimiter, Runnable runnable, Duration duration) throws TimeoutException {
        timeLimiter.runUninterruptiblyWithTimeout(runnable, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public static void e(TimeLimiter timeLimiter, Runnable runnable, Duration duration) throws InterruptedException, TimeoutException {
        timeLimiter.runWithTimeout(runnable, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }
}
