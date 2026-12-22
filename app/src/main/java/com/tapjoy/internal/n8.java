package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22971a;

    public n8(long j10) {
        this.f22971a = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.f22971a;
        while (((v6) this).f23272b.f23357a.a() && jElapsedRealtime - SystemClock.elapsedRealtime() > 0) {
            try {
                Thread.sleep(0L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
