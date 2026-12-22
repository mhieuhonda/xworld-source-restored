package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class[] f18129c = new Class[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class[] f18131b;

    public n(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public int argCount() {
        return this.f18131b.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != n.class) {
            return false;
        }
        n nVar = (n) obj;
        if (!this.f18130a.equals(nVar.f18130a)) {
            return false;
        }
        Class[] clsArr = nVar.f18131b;
        int length = this.f18131b.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (clsArr[i10] != this.f18131b[i10]) {
                return false;
            }
        }
        return true;
    }

    public String getName() {
        return this.f18130a;
    }

    public int hashCode() {
        return this.f18130a.hashCode() + this.f18131b.length;
    }

    public String toString() {
        return this.f18130a + "(" + this.f18131b.length + "-args)";
    }

    public n(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public n(String str, Class<?>[] clsArr) {
        this.f18130a = str;
        this.f18131b = clsArr == null ? f18129c : clsArr;
    }
}
