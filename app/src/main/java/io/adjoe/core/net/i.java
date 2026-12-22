package io.adjoe.core.net;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f26192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f26193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q6 f26194c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f26192a = Executors.newFixedThreadPool(iAvailableProcessors, new x("io"));
        f26193b = Executors.newSingleThreadExecutor(new x("diskIO"));
        Executors.newScheduledThreadPool(iAvailableProcessors, new x("scheduled"));
        f26194c = new q6();
    }
}
