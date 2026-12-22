package ui;

/* JADX INFO: loaded from: classes7.dex */
public class h extends cj.f {
    public boolean hasSuiteMethod(Class<?> cls) {
        try {
            cls.getMethod("suite", null);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    @Override // cj.f
    public org.junit.runner.h runnerForClass(Class<?> cls) throws Throwable {
        if (hasSuiteMethod(cls)) {
            return new org.junit.internal.runners.c(cls);
        }
        return null;
    }
}
