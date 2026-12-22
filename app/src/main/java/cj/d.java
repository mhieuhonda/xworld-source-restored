package cj;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f16760a;

    public class a extends wi.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f16761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object[] f16762b;

        public a(Object obj, Object[] objArr) {
            this.f16761a = obj;
            this.f16762b = objArr;
        }

        @Override // wi.b
        public Object runReflectiveCall() throws Throwable {
            return d.this.f16760a.invoke(this.f16761a, this.f16762b);
        }
    }

    public d(Method method) {
        if (method == null) {
            throw new NullPointerException("FrameworkMethod cannot be created without an underlying method.");
        }
        this.f16760a = method;
    }

    public final Class[] c() {
        return this.f16760a.getParameterTypes();
    }

    public boolean equals(Object obj) {
        if (d.class.isInstance(obj)) {
            return ((d) obj).f16760a.equals(this.f16760a);
        }
        return false;
    }

    @Override // cj.c, cj.a
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return (T) this.f16760a.getAnnotation(cls);
    }

    @Override // cj.c, cj.a
    public Annotation[] getAnnotations() {
        return this.f16760a.getAnnotations();
    }

    @Override // cj.c
    public Class<?> getDeclaringClass() {
        return this.f16760a.getDeclaringClass();
    }

    public Method getMethod() {
        return this.f16760a;
    }

    @Override // cj.c
    public int getModifiers() {
        return this.f16760a.getModifiers();
    }

    @Override // cj.c
    public String getName() {
        return this.f16760a.getName();
    }

    public Class<?> getReturnType() {
        return this.f16760a.getReturnType();
    }

    @Override // cj.c
    public Class<?> getType() {
        return getReturnType();
    }

    public int hashCode() {
        return this.f16760a.hashCode();
    }

    public Object invokeExplosively(Object obj, Object... objArr) throws Throwable {
        return new a(obj, objArr).run();
    }

    @Deprecated
    public boolean producesType(Type type) {
        return c().length == 0 && (type instanceof Class) && ((Class) type).isAssignableFrom(this.f16760a.getReturnType());
    }

    public String toString() {
        return this.f16760a.toString();
    }

    public void validateNoTypeParametersOnArgs(List<Throwable> list) {
        new e(this.f16760a).a(list);
    }

    public void validatePublicVoid(boolean z10, List<Throwable> list) {
        if (isStatic() != z10) {
            list.add(new Exception("Method " + this.f16760a.getName() + "() " + (z10 ? "should" : "should not") + " be static"));
        }
        if (!isPublic()) {
            list.add(new Exception("Method " + this.f16760a.getName() + "() should be public"));
        }
        if (this.f16760a.getReturnType() != Void.TYPE) {
            list.add(new Exception("Method " + this.f16760a.getName() + "() should be void"));
        }
    }

    public void validatePublicVoidNoArg(boolean z10, List<Throwable> list) {
        validatePublicVoid(z10, list);
        if (this.f16760a.getParameterTypes().length != 0) {
            list.add(new Exception("Method " + this.f16760a.getName() + " should have no parameters"));
        }
    }

    @Override // cj.c
    public boolean isShadowedBy(d dVar) {
        if (!dVar.getName().equals(getName()) || dVar.c().length != c().length) {
            return false;
        }
        for (int i10 = 0; i10 < dVar.c().length; i10++) {
            if (!dVar.c()[i10].equals(c()[i10])) {
                return false;
            }
        }
        return true;
    }
}
