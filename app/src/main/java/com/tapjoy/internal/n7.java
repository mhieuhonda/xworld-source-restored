package com.tapjoy.internal;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class n7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f22968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f22969e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScheduledExecutorService f22965a = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CountDownLatch f22966b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Runnable f22967c = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CountDownLatch f22970f = new CountDownLatch(1);

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (p.f23037a) {
                n7.f22966b.countDown();
                return;
            }
            j6 j6Var = new j6();
            if (!j6Var.a("pool.ntp.org", (int) 20000)) {
                n7.f22965a.schedule(this, 300L, TimeUnit.SECONDS);
            } else {
                p.a(true, "SNTP", j6Var.f22819a, j6Var.f22820b, j6Var.f22821c / 2);
                n7.f22966b.countDown();
            }
        }
    }
}
