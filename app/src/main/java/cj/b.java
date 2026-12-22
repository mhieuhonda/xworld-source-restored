package cj;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes7.dex */
public class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f16759a;

    public b(Field field) {
        if (field == null) {
            throw new NullPointerException("FrameworkField cannot be created without an underlying field.");
        }
        this.f16759a = field;
    }

    public Object get(Object obj) throws IllegalAccessException, IllegalArgumentException {
        return this.f16759a.get(obj);
    }

    @Override // cj.c, cj.a
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return (T) this.f16759a.getAnnotation(cls);
    }

    @Override // cj.c, cj.a
    public Annotation[] getAnnotations() {
        return this.f16759a.getAnnotations();
    }

    @Override // cj.c
    public Class<?> getDeclaringClass() {
        return this.f16759a.getDeclaringClass();
    }

    public Field getField() {
        return this.f16759a;
    }

    @Override // cj.c
    public int getModifiers() {
        return this.f16759a.getModifiers();
    }

    @Override // cj.c
    public String getName() {
        return getField().getName();
    }

    @Override // cj.c
    public Class<?> getType() {
        return this.f16759a.getType();
    }

    public String toString() {
        return this.f16759a.toString();
    }

    @Override // cj.c
    public boolean isShadowedBy(b bVar) {
        return bVar.getName().equals(getName());
    }
}
