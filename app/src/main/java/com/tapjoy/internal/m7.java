package com.tapjoy.internal;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x6 f22926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f22927b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f22928c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture<?> f22929d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m7.this.f22927b.compareAndSet(true, false)) {
                com.tapjoy.internal.a.e("The session ended");
                m7.this.f22926a.c();
                s5.f23174d.notifyObservers();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m7.this.f22926a.d();
        }
    }

    public m7(x6 x6Var) {
        new b();
        this.f22926a = x6Var;
    }

    public void a() {
        if (this.f22927b.get()) {
            this.f22928c.run();
        }
    }
}
