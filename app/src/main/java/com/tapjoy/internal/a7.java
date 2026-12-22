package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public class a7 implements m6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a7 f22342c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m6 f22343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f22344b;

    public static class a extends a7 {
        public a() {
            super((a) null);
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void a(String str) {
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void b(String str) {
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void c(String str) {
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void d(String str) {
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void a(String str, k6 k6Var) {
        }

        @Override // com.tapjoy.internal.a7, com.tapjoy.internal.m6
        public void a(String str, String str2, k6 k6Var) {
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22345a;

        public b(String str) {
            this.f22345a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.c(this.f22345a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22347a;

        public c(String str) {
            this.f22347a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.b(this.f22347a);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22349a;

        public d(String str) {
            this.f22349a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.d(this.f22349a);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22351a;

        public e(String str) {
            this.f22351a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.a(this.f22351a);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k6 f22354b;

        public f(String str, k6 k6Var) {
            this.f22353a = str;
            this.f22354b = k6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.a(this.f22353a, this.f22354b);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f22357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ k6 f22358c;

        public g(String str, String str2, k6 k6Var) {
            this.f22356a = str;
            this.f22357b = str2;
            this.f22358c = k6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            a7.this.f22343a.a(this.f22356a, this.f22357b, this.f22358c);
        }
    }

    public /* synthetic */ a7(a aVar) {
        this.f22343a = null;
        this.f22344b = null;
    }

    public static a7 a(m6 m6Var) {
        if (m6Var instanceof a7) {
            throw new IllegalArgumentException();
        }
        return m6Var != null ? new a7(m6Var) : f22342c;
    }

    @Override // com.tapjoy.internal.m6
    public void b(String str) {
        this.f22344b.a(new c(str));
    }

    @Override // com.tapjoy.internal.m6
    public void c(String str) {
        this.f22344b.a(new b(str));
    }

    @Override // com.tapjoy.internal.m6
    public void d(String str) {
        this.f22344b.a(new d(str));
    }

    public a7(m6 m6Var) {
        Handler handlerB;
        this.f22343a = m6Var;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            handlerB = looperMyLooper == Looper.getMainLooper() ? com.tapjoy.internal.a.b() : new Handler(looperMyLooper);
        } else {
            handlerB = null;
        }
        if (handlerB != null) {
            this.f22344b = new o(handlerB);
            handlerB.getLooper();
        } else if (Thread.currentThread() == p6.f23072c.a()) {
            this.f22344b = p6.f23073d;
        } else {
            this.f22344b = new o(com.tapjoy.internal.a.b());
        }
    }

    @Override // com.tapjoy.internal.m6
    public void a(String str) {
        this.f22344b.a(new e(str));
    }

    @Override // com.tapjoy.internal.m6
    public void a(String str, k6 k6Var) {
        this.f22344b.a(new f(str, k6Var));
    }

    @Override // com.tapjoy.internal.m6
    public void a(String str, String str2, k6 k6Var) {
        this.f22344b.a(new g(str, str2, k6Var));
    }
}
