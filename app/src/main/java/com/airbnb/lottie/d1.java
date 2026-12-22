package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class d1 {
    public static Executor EXECUTOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f17213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f17214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f17215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile b1 f17216d;

    public static class a extends FutureTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d1 f17217a;

        public a(d1 d1Var, Callable callable) {
            super(callable);
            this.f17217a = d1Var;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f17217a.g((b1) get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.f17217a.g(new b1(e10));
                }
            } finally {
                this.f17217a = null;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            EXECUTOR = new androidx.credentials.k();
        } else {
            EXECUTOR = Executors.newCachedThreadPool(new com.airbnb.lottie.utils.h());
        }
    }

    public d1(Callable<b1> callable) {
        this(callable, false);
    }

    public synchronized d1 addFailureListener(x0 x0Var) {
        try {
            b1 b1Var = this.f17216d;
            if (b1Var != null && b1Var.getException() != null) {
                x0Var.onResult(b1Var.getException());
            }
            this.f17214b.add(x0Var);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public synchronized d1 addListener(x0 x0Var) {
        try {
            b1 b1Var = this.f17216d;
            if (b1Var != null && b1Var.getValue() != null) {
                x0Var.onResult(b1Var.getValue());
            }
            this.f17213a.add(x0Var);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    public final synchronized void c(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f17214b);
        if (arrayList.isEmpty()) {
            com.airbnb.lottie.utils.g.warning("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((x0) it.next()).onResult(th2);
        }
    }

    public final void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            e();
        } else {
            this.f17215c.post(new Runnable() { // from class: com.airbnb.lottie.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17200a.e();
                }
            });
        }
    }

    public final void e() {
        b1 b1Var = this.f17216d;
        if (b1Var == null) {
            return;
        }
        if (b1Var.getValue() != null) {
            f(b1Var.getValue());
        } else {
            c(b1Var.getException());
        }
    }

    public final synchronized void f(Object obj) {
        Iterator it = new ArrayList(this.f17213a).iterator();
        while (it.hasNext()) {
            ((x0) it.next()).onResult(obj);
        }
    }

    public final void g(b1 b1Var) {
        if (this.f17216d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f17216d = b1Var;
        d();
    }

    public b1 getResult() {
        return this.f17216d;
    }

    public synchronized d1 removeFailureListener(x0 x0Var) {
        this.f17214b.remove(x0Var);
        return this;
    }

    public synchronized d1 removeListener(x0 x0Var) {
        this.f17213a.remove(x0Var);
        return this;
    }

    public d1(Object obj) {
        this.f17213a = new LinkedHashSet(1);
        this.f17214b = new LinkedHashSet(1);
        this.f17215c = new Handler(Looper.getMainLooper());
        this.f17216d = null;
        g(new b1(obj));
    }

    public d1(Callable callable, boolean z10) {
        this.f17213a = new LinkedHashSet(1);
        this.f17214b = new LinkedHashSet(1);
        this.f17215c = new Handler(Looper.getMainLooper());
        this.f17216d = null;
        if (z10) {
            try {
                g((b1) callable.call());
                return;
            } catch (Throwable th2) {
                g(new b1(th2));
                return;
            }
        }
        EXECUTOR.execute(new a(this, callable));
    }
}
