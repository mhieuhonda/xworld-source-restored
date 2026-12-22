package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.collections.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.calls.c;
import kotlin.reflect.jvm.internal.calls.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f30645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f30647c;

    public static final class a extends h implements kotlin.reflect.jvm.internal.calls.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f30648d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Method unboxMethod, Object obj) {
            super(unboxMethod, f0.emptyList(), null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
            this.f30648d = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.h, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            return callMethod(this.f30648d, args);
        }
    }

    public static final class b extends h {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Method unboxMethod) {
            super(unboxMethod, e0.listOf(unboxMethod.getDeclaringClass()), null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
        }

        @Override // kotlin.reflect.jvm.internal.calls.h, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            Object obj = args[0];
            d.C0417d c0417d = d.Companion;
            return callMethod(obj, args.length <= 1 ? new Object[0] : p.copyOfRange(args, 1, args.length));
        }
    }

    public /* synthetic */ h(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    public abstract /* synthetic */ Object call(@NotNull Object[] objArr);

    public final Object callMethod(Object obj, @NotNull Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f30645a.invoke(obj, Arrays.copyOf(args, args.length));
    }

    public void checkArguments(@NotNull Object[] objArr) {
        c.a.checkArguments(this, objArr);
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    /* JADX INFO: renamed from: getMember */
    public final Method mo5006getMember() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    @NotNull
    public final List<Type> getParameterTypes() {
        return this.f30646b;
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    @NotNull
    public final Type getReturnType() {
        return this.f30647c;
    }

    public h(Method method, List list) {
        this.f30645a = method;
        this.f30646b = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "unboxMethod.returnType");
        this.f30647c = returnType;
    }
}
