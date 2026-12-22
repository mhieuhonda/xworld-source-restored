package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static k7 f22869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f22870b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j5 f22873c;
    }

    public static void a(k7 k7Var) {
        synchronized (k7.class) {
            try {
                f22869a = k7Var;
                a aVar = f22870b;
                if (aVar != null) {
                    f22870b = null;
                    ((u5) k7Var).f23220c.c(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract boolean a();
}
