package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public class p1<Result> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f23041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1<Result> f23042b;

    public p1(n1 n1Var, s1<Result> s1Var) {
        this.f23041a = n1Var;
        this.f23042b = s1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        try {
            Object objA = this.f23041a.a();
            s1<Result> s1Var = this.f23042b;
            if (s1Var != 0) {
                if (s1Var instanceof t1) {
                    ((t1) s1Var).a(this.f23041a, objA);
                } else {
                    s1Var.a(this.f23041a, objA);
                }
            }
        } catch (Throwable th2) {
            s1<Result> s1Var2 = this.f23042b;
            if (s1Var2 != null) {
                if (s1Var2 instanceof t1) {
                    ((t1) s1Var2).a(this.f23041a, th2);
                } else {
                    s1Var2.a(this.f23041a, th2);
                }
            }
        }
    }
}
