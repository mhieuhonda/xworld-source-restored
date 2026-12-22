package ia;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    @NotNull
    public static final C0393a Companion;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25607a;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    public static final class C0393a {
        public /* synthetic */ C0393a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            try {
                Class.forName("j$.util.Optional");
                return new c();
            } catch (ClassNotFoundException unused) {
                return new b();
            }
        }

        @NotNull
        public final a get() {
            return a.f25607a;
        }

        public C0393a() {
        }
    }

    public static final class b extends a {
        public b() {
            super(null);
        }
    }

    public static final class c extends a {
        public c() {
            super(null);
        }

        @Override // ia.a
        @NotNull
        public Object invokeDefaultMethod(@NotNull Method method, @NotNull Class<?> declaringClass, @NotNull Object proxy, @NotNull Object[]... args) throws Throwable {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(declaringClass, "declaringClass");
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Intrinsics.checkNotNullParameter(args, "args");
            Constructor declaredConstructor = ia.c.a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            Object objInvokeWithArguments = d.a(declaredConstructor.newInstance(declaringClass, -1)).unreflectSpecial(method, declaringClass).bindTo(proxy).invokeWithArguments(args);
            Intrinsics.checkNotNullExpressionValue(objInvokeWithArguments, "constructor.newInstance(…invokeWithArguments(args)");
            return objInvokeWithArguments;
        }

        @Override // ia.a
        public boolean isDefaultMethod(@NotNull Method method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return method.isDefault();
        }
    }

    static {
        C0393a c0393a = new C0393a(null);
        Companion = c0393a;
        f25607a = c0393a.a();
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public Object invokeDefaultMethod(@NotNull Method method, @NotNull Class<?> declaringClass, @NotNull Object proxy, @NotNull Object[]... args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(declaringClass, "declaringClass");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(args, "args");
        throw new UnsupportedOperationException();
    }

    public boolean isDefaultMethod(@NotNull Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return false;
    }

    public a() {
    }
}
