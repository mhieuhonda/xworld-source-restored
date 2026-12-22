package io.adjoe.protection.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f27454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f27455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f27456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final n f27457d;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f27454a = Executors.newFixedThreadPool(iAvailableProcessors, new e("io"));
        f27455b = Executors.newSingleThreadExecutor(new e("diskIO"));
        f27456c = Executors.newScheduledThreadPool(iAvailableProcessors, new e("scheduled"));
        f27457d = new n();
    }

    public final ExecutorService a() {
        return f27455b;
    }

    public final ExecutorService b() {
        return f27457d;
    }

    public final ExecutorService c() {
        return f27454a;
    }

    public final ScheduledExecutorService d() {
        return f27456c;
    }
}
