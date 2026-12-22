package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ExecutorService f22941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static q1 f22942c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Future<?> f22943a;

    public abstract Object a(z0 z0Var);

    public synchronized /* bridge */ /* synthetic */ void a(s1 s1Var, ExecutorService executorService) {
        b(s1Var, executorService);
    }

    public Map b() {
        return new LinkedHashMap();
    }

    public abstract String c();

    public boolean d() {
        Future<?> future = this.f22943a;
        return future == null || future.isDone();
    }

    private synchronized void b(s1<Object> s1Var, ExecutorService executorService) {
        if (!d()) {
            throw new IllegalStateException("Call has not completed");
        }
        this.f22943a = executorService.submit(new p1(this, s1Var));
    }

    public Object a(URI uri, InputStream inputStream) throws IOException {
        z0 z0VarA = z0.a(inputStream);
        if (z0VarA.f23444a == null) {
            z0VarA.f23444a = new HashMap<>();
        }
        z0VarA.f23444a.put("BASE_URI", uri);
        a1 a1Var = (a1) z0VarA;
        try {
            a1Var.k();
            Object objA = null;
            int iR = 0;
            String strW = null;
            while (a1Var.o()) {
                String strT = a1Var.t();
                if ("status".equals(strT)) {
                    iR = a1Var.r();
                } else if ("message".equals(strT)) {
                    strW = a1Var.w();
                } else if ("data".equals(strT)) {
                    objA = a(z0VarA);
                } else {
                    a1Var.B();
                }
            }
            a1Var.n();
            if (iR != 200) {
                throw new o1(iR, strW);
            }
            a1Var.close();
            return objA;
        } catch (Throwable th2) {
            a1Var.close();
            throw th2;
        }
    }

    public Object a() {
        return ((r1) f22942c).a(this);
    }
}
