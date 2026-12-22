package cj;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f16765a = new HashSet();

    public Class a(Class cls) throws InitializationError {
        if (this.f16765a.add(cls)) {
            return cls;
        }
        throw new InitializationError(String.format("class '%s' (possibly indirectly) contains itself as a SuiteClass", cls.getName()));
    }

    public void b(Class cls) {
        this.f16765a.remove(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List c(Class[] clsArr) {
        ArrayList arrayList = new ArrayList();
        for (Class cls : clsArr) {
            org.junit.runner.h hVarSafeRunnerForClass = safeRunnerForClass(cls);
            if (hVarSafeRunnerForClass != null) {
                arrayList.add(hVarSafeRunnerForClass);
            }
        }
        return arrayList;
    }

    public abstract org.junit.runner.h runnerForClass(Class<?> cls) throws Throwable;

    public List<org.junit.runner.h> runners(Class<?> cls, Class<?>[] clsArr) throws InitializationError {
        a(cls);
        try {
            return c(clsArr);
        } finally {
            b(cls);
        }
    }

    public org.junit.runner.h safeRunnerForClass(Class<?> cls) {
        try {
            return runnerForClass(cls);
        } catch (Throwable th2) {
            return new org.junit.internal.runners.a(cls, th2);
        }
    }

    public List<org.junit.runner.h> runners(Class<?> cls, List<Class<?>> list) throws InitializationError {
        return runners(cls, (Class<?>[]) list.toArray(new Class[0]));
    }
}
