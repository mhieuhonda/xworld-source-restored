package ui;

/* JADX INFO: loaded from: classes7.dex */
public class c extends cj.f {
    @Override // cj.f
    public org.junit.runner.h runnerForClass(Class<?> cls) {
        if (cls.getAnnotation(si.h.class) != null) {
            return new d(cls);
        }
        return null;
    }
}
