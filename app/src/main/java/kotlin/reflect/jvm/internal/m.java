package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m {

    public static class a extends c implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Function0 f32369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile SoftReference f32370c;

        public a(Object obj, @NotNull Function0<Object> function0) {
            if (function0 == null) {
                a(0);
            }
            this.f32370c = null;
            this.f32369b = function0;
            if (obj != null) {
                this.f32370c = new SoftReference(escape(obj));
            }
        }

        public static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.m.c, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj;
            SoftReference softReference = this.f32370c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return unescape(obj);
            }
            Object objInvoke = this.f32369b.invoke();
            this.f32370c = new SoftReference(escape(objInvoke));
            return objInvoke;
        }
    }

    public static class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Function0 f32371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Object f32372c;

        public b(@NotNull Function0<Object> function0) {
            if (function0 == null) {
                a(0);
            }
            this.f32372c = null;
            this.f32371b = function0;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.m.c, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj = this.f32372c;
            if (obj != null) {
                return unescape(obj);
            }
            Object objInvoke = this.f32371b.invoke();
            this.f32372c = escape(objInvoke);
            return objInvoke;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Object f32373a = new a();

        public static class a {
        }

        public Object escape(Object obj) {
            return obj == null ? f32373a : obj;
        }

        public final Object getValue(Object obj, Object obj2) {
            return invoke();
        }

        public abstract Object invoke();

        public Object unescape(Object obj) {
            if (obj == f32373a) {
                return null;
            }
            return obj;
        }
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @NotNull
    public static <T> b lazy(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(0);
        }
        return new b(function0);
    }

    @NotNull
    public static <T> a lazySoft(T t10, @NotNull Function0<T> function0) {
        if (function0 == null) {
            a(1);
        }
        return new a(t10, function0);
    }

    @NotNull
    public static <T> a lazySoft(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(2);
        }
        return lazySoft(null, function0);
    }
}
