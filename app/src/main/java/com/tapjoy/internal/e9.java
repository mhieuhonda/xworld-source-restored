package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d9 f22642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f22643b;

    public static d9 a() {
        synchronized (e9.class) {
            try {
                d9 d9Var = f22642a;
                if (d9Var == null) {
                    return new d9();
                }
                f22642a = d9Var.f22556f;
                d9Var.f22556f = null;
                f22643b -= 8192;
                return d9Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void a(d9 d9Var) {
        if (d9Var.f22556f == null && d9Var.f22557g == null) {
            if (d9Var.f22554d) {
                return;
            }
            synchronized (e9.class) {
                try {
                    long j10 = f22643b;
                    if (j10 + 8192 > 65536) {
                        return;
                    }
                    f22643b = j10 + 8192;
                    d9Var.f22556f = f22642a;
                    d9Var.f22553c = 0;
                    d9Var.f22552b = 0;
                    f22642a = d9Var;
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
