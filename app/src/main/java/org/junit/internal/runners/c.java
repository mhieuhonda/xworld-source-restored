package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import junit.framework.f;

/* JADX INFO: loaded from: classes7.dex */
public class c extends b {
    public c(Class<?> cls) throws Throwable {
        super(testFromSuiteMethod(cls));
    }

    public static f testFromSuiteMethod(Class<?> cls) throws Exception {
        try {
            Method method = cls.getMethod("suite", null);
            if (Modifier.isStatic(method.getModifiers())) {
                return (f) method.invoke(null, null);
            }
            throw new Exception(cls.getName() + ".suite() must be static");
        } catch (InvocationTargetException e10) {
            throw e10.getCause();
        }
    }
}
