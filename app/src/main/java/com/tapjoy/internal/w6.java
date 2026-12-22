package com.tapjoy.internal;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class w6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l7 f23357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread f23359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q1 f23360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23361e;

    public w6(File file) {
        l7 l7Var = new l7(file);
        this.f23357a = l7Var;
        this.f23358b = l7Var;
        l7Var.c();
        Thread thread = new Thread(this, "5Rocks");
        this.f23359c = thread;
        thread.start();
    }

    public final void a(long j10) {
        if (j10 > 0) {
            synchronized (this.f23358b) {
                this.f23361e = false;
                this.f23358b.wait(j10);
            }
            return;
        }
        synchronized (this.f23358b) {
            try {
                this.f23361e = false;
                if (this.f23360d == null || this.f23357a.a()) {
                    this.f23358b.wait();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            long j10 = 0;
            while (this.f23360d != null && this.f23357a.c() > 0 && j10 <= 0) {
                try {
                    if (this.f23357a.c() > 10000) {
                        l7 l7Var = this.f23357a;
                        l7Var.b(l7Var.c() - ModuleDescriptor.MODULE_VERSION);
                    }
                    w4 w4VarC = this.f23357a.c(0);
                    if (w4VarC == null) {
                        break;
                    }
                    i5 i5Var = w4VarC.f23312l;
                    if (i5Var != null && i5Var.f22762q == null) {
                        n7.f22970f.await(3L, TimeUnit.SECONDS);
                    }
                    if (!p.f23037a) {
                        n7.f22966b.await(3L, TimeUnit.SECONDS);
                    }
                    long jMin = (this.f23361e || w4VarC.f23303c == z4.APP || this.f23357a.c() >= 100 || w4VarC.f23305e.longValue() > System.currentTimeMillis()) ? 0L : Math.min(Math.max((w4VarC.f23305e.longValue() + 60000) - System.currentTimeMillis(), 0L), 60000L);
                    if (jMin <= 0) {
                        l8 l8Var = new l8();
                        l8Var.a(w4VarC);
                        for (int i10 = 1; i10 < 100 && i10 < this.f23357a.c(); i10++) {
                            w4 w4VarC2 = this.f23357a.c(i10);
                            if (w4VarC2 != null && l8Var.a(w4VarC2)) {
                            }
                        }
                        try {
                            l8Var.e();
                            ((r1) this.f23360d).a(l8Var);
                            this.f23357a.b(l8Var.e());
                            l8Var.e();
                        } catch (Exception unused) {
                            l8Var.e();
                            j10 = androidx.work.m.MIN_PERIODIC_FLEX_MILLIS;
                        }
                    }
                    j10 = jMin;
                } catch (InterruptedException | Exception unused2) {
                    return;
                }
            }
            this.f23357a.flush();
            a(j10);
        }
    }

    public final void a(boolean z10) {
        synchronized (this.f23358b) {
            this.f23361e = z10;
            this.f23358b.notify();
        }
    }

    public void a() {
        if (this.f23360d == null || this.f23357a.a()) {
            return;
        }
        a(true);
    }

    public void a(w4 w4Var) {
        try {
            this.f23357a.a(w4Var);
            if (this.f23360d != null) {
                if (!a.f22314b && w4Var.f23303c == z4.CUSTOM) {
                    a(false);
                    return;
                } else {
                    a(true);
                    return;
                }
            }
            this.f23357a.flush();
        } catch (Exception unused) {
        }
    }
}
