package com.tapjoy.internal;

import android.util.Log;
import com.tapjoy.TapjoyLog;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public class l5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f22891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n5 f22892b;

    public l5(n5 n5Var, CountDownLatch countDownLatch) {
        this.f22892b = n5Var;
        this.f22891a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                this.f22892b.f22962a = n5.b();
            } catch (Exception e10) {
                TapjoyLog.w("Tapjoy.ActivityTracker", Log.getStackTraceString(e10));
            }
        } finally {
            this.f22891a.countDown();
        }
    }
}
