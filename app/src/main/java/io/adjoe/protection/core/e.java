package io.adjoe.protection.core;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f27460b = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f27461c = new AtomicInteger(0);

    public e(@NonNull String str) {
        this.f27459a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f27460b.newThread(runnable);
        threadNewThread.setName(this.f27459a + "-th-" + this.f27461c.incrementAndGet());
        return threadNewThread;
    }
}
