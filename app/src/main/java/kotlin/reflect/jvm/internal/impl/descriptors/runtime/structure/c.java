package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f31015a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f31016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f31017b;

        public a(Method method, Method method2) {
            this.f31016a = method;
            this.f31017b = method2;
        }

        public final Method getGetName() {
            return this.f31017b;
        }

        public final Method getGetParameters() {
            return this.f31016a;
        }
    }

    @NotNull
    public final a buildCache(@NotNull Member member) {
        Intrinsics.checkNotNullParameter(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), ReflectClassUtilKt.getSafeClassLoader(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    public final List<String> loadParameterNames(@NotNull Member member) throws IllegalAccessException, InvocationTargetException {
        Method getName;
        Intrinsics.checkNotNullParameter(member, "member");
        a aVarBuildCache = f31015a;
        if (aVarBuildCache == null) {
            synchronized (this) {
                aVarBuildCache = f31015a;
                if (aVarBuildCache == null) {
                    aVarBuildCache = INSTANCE.buildCache(member);
                    f31015a = aVarBuildCache;
                }
            }
        }
        Method getParameters = aVarBuildCache.getGetParameters();
        if (getParameters == null || (getName = aVarBuildCache.getGetName()) == null) {
            return null;
        }
        Object objInvoke = getParameters.invoke(member, null);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = getName.invoke(obj, null);
            Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
