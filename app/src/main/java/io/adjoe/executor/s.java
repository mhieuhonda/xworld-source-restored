package io.adjoe.executor;

import io.adjoe.executor.s;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s {
    public static final ThreadFactory a(final String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        final AtomicInteger atomicInteger = new AtomicInteger(1);
        return new ThreadFactory() { // from class: eb.l
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return s.a(prefix, atomicInteger, runnable);
            }
        };
    }

    public static final Thread a(String prefix, AtomicInteger n10, Runnable runnable) {
        Intrinsics.checkNotNullParameter(prefix, "$prefix");
        Intrinsics.checkNotNullParameter(n10, "$n");
        return new Thread(runnable, prefix + '-' + n10.getAndIncrement());
    }
}
