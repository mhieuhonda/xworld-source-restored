package org.apache.http.impl.client;

import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes7.dex */
public class i implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor f34585b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.q f34586a;

    static {
        try {
            f34585b = Proxy.getProxyClass(i.class.getClassLoader(), qe.c.class).getConstructor(InvocationHandler.class);
        } catch (NoSuchMethodException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public i(org.apache.http.q qVar) {
        this.f34586a = qVar;
    }

    public static qe.c newProxy(org.apache.http.q qVar) {
        try {
            return (qe.c) f34585b.newInstance(new i(qVar));
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException(e10);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        } catch (InvocationTargetException e12) {
            throw new IllegalStateException(e12);
        }
    }

    public void close() throws IOException {
        jf.e.consume(this.f34586a.getEntity());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().equals(TJAdUnitConstants.String.CLOSE)) {
            close();
            return null;
        }
        try {
            return method.invoke(this.f34586a, objArr);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e10;
        }
    }
}
