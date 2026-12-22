package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.jvm.internal.calls.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d implements kotlin.reflect.jvm.internal.calls.c {

    @NotNull
    public static final C0417d Companion = new C0417d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Member f30627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f30628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f30629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f30630d;

    public static final class a extends d implements kotlin.reflect.jvm.internal.calls.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f30631e;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Constructor<?> constructor, Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : p.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length - 1)), null);
            this.f30631e = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            Constructor constructor = (Constructor) mo5006getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.add(this.f30631e);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }

    public static final class b extends d {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(@NotNull Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : p.copyOfRange(genericParameterTypes, 0, genericParameterTypes.length - 1)), null);
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            Constructor constructor = (Constructor) mo5006getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.addSpread(args);
            spreadBuilder.add(null);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }

    public static final class c extends d implements kotlin.reflect.jvm.internal.calls.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f30632e;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Constructor<?> constructor, Object obj) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "constructor.declaringClass");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, null, genericParameterTypes, null);
            this.f30632e = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            Constructor constructor = (Constructor) mo5006getMember();
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(this.f30632e);
            spreadBuilder.addSpread(args);
            return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.d$d, reason: collision with other inner class name */
    public static final class C0417d {
        public /* synthetic */ C0417d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0417d() {
        }
    }

    public static final class e extends d {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(@NotNull Constructor<?> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "constructor.declaringClass");
            Class<?> declaringClass2 = constructor.getDeclaringClass();
            Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
            Class<?> cls = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "constructor.genericParameterTypes");
            super(constructor, declaringClass, cls, genericParameterTypes, null);
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            return ((Constructor) mo5006getMember()).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    public static abstract class f extends d {

        public static final class a extends f implements kotlin.reflect.jvm.internal.calls.b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Object f30633e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, Object obj) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f30633e = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.f, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                return ((Field) mo5006getMember()).get(this.f30633e);
            }
        }

        public static final class b extends f implements kotlin.reflect.jvm.internal.calls.b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.d$f$d, reason: collision with other inner class name */
        public static final class C0418d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0418d(@NotNull Field field) {
                super(field, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d
            public void checkArguments(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.checkArguments(args);
                checkObjectInstance(z.firstOrNull(args));
            }
        }

        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field) {
                super(field, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10);
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            return ((Field) mo5006getMember()).get(getInstanceClass() != null ? z.first(args) : null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z10) {
            Type genericType = field.getGenericType();
            Intrinsics.checkNotNullExpressionValue(genericType, "field.genericType");
            super(field, genericType, z10 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    public static abstract class g extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f30634e;

        public static final class a extends g implements kotlin.reflect.jvm.internal.calls.b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f30635f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, boolean z10, Object obj) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
                this.f30635f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.g, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            @NotNull
            public Object call(@NotNull Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                ((Field) mo5006getMember()).set(this.f30635f, z.first(args));
                return Unit.INSTANCE;
            }
        }

        public static final class b extends g implements kotlin.reflect.jvm.internal.calls.b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.g, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            @NotNull
            public Object call(@NotNull Object[] args) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                ((Field) mo5006getMember()).set(null, z.last(args));
                return Unit.INSTANCE;
            }
        }

        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.d$g$d, reason: collision with other inner class name */
        public static final class C0419d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0419d(@NotNull Field field, boolean z10) {
                super(field, z10, true, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.g, kotlin.reflect.jvm.internal.calls.d
            public void checkArguments(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                super.checkArguments(args);
                checkObjectInstance(z.firstOrNull(args));
            }
        }

        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Field field, boolean z10) {
                super(field, z10, false, null);
                Intrinsics.checkNotNullParameter(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(field, z10, z11);
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public Object call(@NotNull Object[] args) throws IllegalAccessException {
            Intrinsics.checkNotNullParameter(args, "args");
            checkArguments(args);
            ((Field) mo5006getMember()).set(getInstanceClass() != null ? z.first(args) : null, z.last(args));
            return Unit.INSTANCE;
        }

        @Override // kotlin.reflect.jvm.internal.calls.d
        public void checkArguments(@NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            super.checkArguments(args);
            if (this.f30634e && z.last(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public g(Field field, boolean z10, boolean z11) {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            Class<?> declaringClass = z11 ? field.getDeclaringClass() : null;
            Type genericType = field.getGenericType();
            Intrinsics.checkNotNullExpressionValue(genericType, "field.genericType");
            super(field, TYPE, declaringClass, new Type[]{genericType}, null);
            this.f30634e = z10;
        }
    }

    public static abstract class h extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f30636e;

        public static final class a extends h implements kotlin.reflect.jvm.internal.calls.b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f30637f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Method method, Object obj) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
                this.f30637f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                return callMethod(this.f30637f, args);
            }
        }

        public static final class b extends h implements kotlin.reflect.jvm.internal.calls.b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Method method) {
                super(method, false, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                return callMethod(null, args);
            }
        }

        public static final class c extends h implements kotlin.reflect.jvm.internal.calls.b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Object f30638f;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(@NotNull Method method, Object obj) {
                Intrinsics.checkNotNullParameter(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "method.genericParameterTypes");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : p.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length)), null);
                this.f30638f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(this.f30638f);
                spreadBuilder.addSpread(args);
                return callMethod(null, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.d$h$d, reason: collision with other inner class name */
        public static final class C0420d extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0420d(@NotNull Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                return callMethod(args[0], args.length <= 1 ? new Object[0] : p.copyOfRange(args, 1, args.length));
            }
        }

        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Method method) {
                super(method, true, null, 4, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                checkObjectInstance(z.firstOrNull(args));
                return callMethod(null, args.length <= 1 ? new Object[0] : p.copyOfRange(args, 1, args.length));
            }
        }

        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(@NotNull Method method) {
                super(method, false, null, 6, null);
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.d.h, kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
            public Object call(@NotNull Object[] args) {
                Intrinsics.checkNotNullParameter(args, "args");
                checkArguments(args);
                return callMethod(null, args);
            }
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(method, z10, typeArr);
        }

        @Override // kotlin.reflect.jvm.internal.calls.d, kotlin.reflect.jvm.internal.calls.c
        public abstract /* synthetic */ Object call(@NotNull Object[] objArr);

        public final Object callMethod(Object obj, @NotNull Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return this.f30636e ? Unit.INSTANCE : ((Method) mo5006getMember()).invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            z10 = (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10;
            if ((i10 & 4) != 0) {
                typeArr = method.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(typeArr, "method.genericParameterTypes");
            }
            this(method, z10, typeArr, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public h(Method method, boolean z10, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            Intrinsics.checkNotNullExpressionValue(genericReturnType, "method.genericReturnType");
            super(method, genericReturnType, z10 ? method.getDeclaringClass() : null, typeArr, null);
            this.f30636e = Intrinsics.areEqual(getReturnType(), Void.TYPE);
        }
    }

    public /* synthetic */ d(Member member, Type type, Class cls, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(member, type, cls, typeArr);
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    public abstract /* synthetic */ Object call(@NotNull Object[] objArr);

    public void checkArguments(@NotNull Object[] objArr) {
        c.a.checkArguments(this, objArr);
    }

    public final void checkObjectInstance(Object obj) {
        if (obj == null || !this.f30627a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    public final Class<?> getInstanceClass() {
        return this.f30629c;
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    @NotNull
    /* JADX INFO: renamed from: getMember */
    public final Member mo5006getMember() {
        return this.f30627a;
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    @NotNull
    public List<Type> getParameterTypes() {
        return this.f30630d;
    }

    @Override // kotlin.reflect.jvm.internal.calls.c
    @NotNull
    public final Type getReturnType() {
        return this.f30628b;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(java.lang.reflect.Member r1, java.lang.reflect.Type r2, java.lang.Class r3, java.lang.reflect.Type[] r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f30627a = r1
            r0.f30628b = r2
            r0.f30629c = r3
            if (r3 == 0) goto L27
            kotlin.jvm.internal.SpreadBuilder r1 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r1.<init>(r2)
            r1.add(r3)
            r1.addSpread(r4)
            int r2 = r1.size()
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
            java.lang.Object[] r1 = r1.toArray(r2)
            java.util.List r1 = kotlin.collections.f0.listOf(r1)
            if (r1 != 0) goto L2b
        L27:
            java.util.List r1 = kotlin.collections.z.toList(r4)
        L2b:
            r0.f30630d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.d.<init>(java.lang.reflect.Member, java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type[]):void");
    }
}
