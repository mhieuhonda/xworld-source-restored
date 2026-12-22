package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class o5 implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread f23021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Looper f23022c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Method f23023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object[] f23024b;

        public a(Method method, Object[] objArr) {
            this.f23023a = method;
            this.f23024b = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f23023a.invoke(o5.this.f23020a, this.f23024b);
            } catch (IllegalAccessException e10) {
                com.tapjoy.internal.a.a(e10);
                throw null;
            } catch (IllegalArgumentException e11) {
                com.tapjoy.internal.a.a(e11);
                throw null;
            } catch (InvocationTargetException e12) {
                com.tapjoy.internal.a.a(e12);
                throw null;
            }
        }
    }

    public o5(Object obj, Thread thread, Looper looper) {
        this.f23020a = obj;
        this.f23021b = thread;
        this.f23022c = looper;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if (this.f23021b == Thread.currentThread()) {
            return method.invoke(this.f23020a, objArr);
        }
        if (!method.getReturnType().equals(Void.TYPE)) {
            StringBuilder sbA = w1.a("method not return void: ");
            sbA.append(method.getName());
            throw new UnsupportedOperationException(sbA.toString());
        }
        a aVar = new a(method, objArr);
        Looper looper = this.f23022c;
        if (looper != null && new Handler(looper).post(aVar)) {
            return null;
        }
        if (this.f23021b == p6.f23072c.a() && p6.f23073d.a(aVar)) {
            return null;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || !new Handler(mainLooper).post(aVar)) {
            return method.invoke(this.f23020a, objArr);
        }
        return null;
    }
}
