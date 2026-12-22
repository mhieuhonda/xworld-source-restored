package io.adjoe.core.net;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f26708b = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f26709c = new AtomicInteger(0);

    public x(String str) {
        this.f26707a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f26708b.newThread(runnable);
        threadNewThread.setName(this.f26707a + "-th-" + this.f26709c.incrementAndGet());
        return threadNewThread;
    }
}
