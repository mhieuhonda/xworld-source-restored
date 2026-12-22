package ui;

/* JADX INFO: loaded from: classes7.dex */
public class e extends cj.f {
    public boolean d(Class cls) {
        return junit.framework.g.class.isAssignableFrom(cls);
    }

    @Override // cj.f
    public org.junit.runner.h runnerForClass(Class<?> cls) throws Throwable {
        if (d(cls)) {
            return new org.junit.internal.runners.b(cls);
        }
        return null;
    }
}
