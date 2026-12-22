package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0428a f31004a;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.a$a, reason: collision with other inner class name */
    public static final class C0428a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f31005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f31006b;

        public C0428a(Method method, Method method2) {
            this.f31005a = method;
            this.f31006b = method2;
        }

        public final Method getGetAccessor() {
            return this.f31006b;
        }

        public final Method getGetType() {
            return this.f31005a;
        }
    }

    public final C0428a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C0428a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new C0428a(null, null);
        }
    }

    public final C0428a b(Object obj) {
        C0428a c0428a = f31004a;
        if (c0428a != null) {
            return c0428a;
        }
        C0428a c0428aA = a(obj);
        f31004a = c0428aA;
        return c0428aA;
    }

    public final Method loadGetAccessor(@NotNull Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method getAccessor = b(recordComponent).getGetAccessor();
        if (getAccessor == null) {
            return null;
        }
        Object objInvoke = getAccessor.invoke(recordComponent, null);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class<?> loadGetType(@NotNull Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method getType = b(recordComponent).getGetType();
        if (getType == null) {
            return null;
        }
        Object objInvoke = getType.invoke(recordComponent, null);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
