package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s5.a;

/* JADX INFO: loaded from: classes3.dex */
public class q1 {

    @NotNull
    public static final b Companion = new b(null);

    @NotNull
    public static final a.c VIEW_MODEL_KEY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s5.e f14241a;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ q1 create$default(b bVar, t1 t1Var, c cVar, s5.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = t5.g.INSTANCE.getDefaultFactory$lifecycle_viewmodel_release(t1Var);
            }
            if ((i10 & 4) != 0) {
                aVar = t5.g.INSTANCE.getDefaultCreationExtras$lifecycle_viewmodel_release(t1Var);
            }
            return bVar.create(t1Var, cVar, aVar);
        }

        @NotNull
        public final q1 create(@NotNull t1 owner, @NotNull c factory, @NotNull s5.a extras) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new q1(owner.getViewModelStore(), factory, extras);
        }

        public b() {
        }

        @NotNull
        public final q1 create(@NotNull s1 store, @NotNull c factory, @NotNull s5.a extras) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new q1(store, factory, extras);
        }

        public static /* synthetic */ q1 create$default(b bVar, s1 s1Var, c cVar, s5.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = t5.c.INSTANCE;
            }
            if ((i10 & 4) != 0) {
                aVar = a.b.INSTANCE;
            }
            return bVar.create(s1Var, cVar, aVar);
        }
    }

    public interface c {

        @NotNull
        public static final a Companion = a.f14244a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ a f14244a = new a();

            @NotNull
            public final c from(@NotNull s5.d... initializers) {
                Intrinsics.checkNotNullParameter(initializers, "initializers");
                return t5.g.INSTANCE.createInitializerFactory$lifecycle_viewmodel_release((s5.d[]) Arrays.copyOf(initializers, initializers.length));
            }
        }

        @NotNull
        <T extends m1> T create(@NotNull Class<T> cls);

        @NotNull
        <T extends m1> T create(@NotNull Class<T> cls, @NotNull s5.a aVar);

        @NotNull
        <T extends m1> T create(@NotNull kotlin.reflect.d dVar, @NotNull s5.a aVar);
    }

    public static class d implements c {

        @NotNull
        public static final a Companion = new a(null);

        @NotNull
        public static final a.c VIEW_MODEL_KEY = q1.VIEW_MODEL_KEY;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static d f14245a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ void getInstance$annotations() {
            }

            @NotNull
            public final d getInstance() {
                if (d.f14245a == null) {
                    d.f14245a = new d();
                }
                d dVar = d.f14245a;
                Intrinsics.checkNotNull(dVar);
                return dVar;
            }

            public a() {
            }
        }

        @NotNull
        public static final d getInstance() {
            return Companion.getInstance();
        }

        @Override // androidx.lifecycle.q1.c
        @NotNull
        public <T extends m1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) t5.d.INSTANCE.createViewModel(modelClass);
        }

        @Override // androidx.lifecycle.q1.c
        @NotNull
        public <T extends m1> T create(@NotNull Class<T> modelClass, @NotNull s5.a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(modelClass);
        }

        @Override // androidx.lifecycle.q1.c
        @NotNull
        public <T extends m1> T create(@NotNull kotlin.reflect.d modelClass, @NotNull s5.a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(tb.a.getJavaClass(modelClass), extras);
        }
    }

    public static class e {
        public void onRequery(@NotNull m1 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
    }

    public static final class f implements a.c {
    }

    static {
        a.C0657a c0657a = s5.a.Companion;
        VIEW_MODEL_KEY = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q1(@NotNull s1 store, @NotNull c factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    @NotNull
    public static final q1 create(@NotNull s1 s1Var, @NotNull c cVar, @NotNull s5.a aVar) {
        return Companion.create(s1Var, cVar, aVar);
    }

    @NotNull
    public final <T extends m1> T get(@NotNull kotlin.reflect.d modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) s5.e.getViewModel$lifecycle_viewmodel_release$default(this.f14241a, modelClass, null, 2, null);
    }

    public static class a extends d {

        @NotNull
        public static final a.c APPLICATION_KEY;

        @NotNull
        public static final C0208a Companion = new C0208a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static a f14242c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f14243b;

        /* JADX INFO: renamed from: androidx.lifecycle.q1$a$a, reason: collision with other inner class name */
        public static final class C0208a {
            public /* synthetic */ C0208a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a getInstance(@NotNull Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f14242c == null) {
                    a.f14242c = new a(application);
                }
                a aVar = a.f14242c;
                Intrinsics.checkNotNull(aVar);
                return aVar;
            }

            public C0208a() {
            }
        }

        public static final class b implements a.c {
        }

        static {
            a.C0657a c0657a = s5.a.Companion;
            APPLICATION_KEY = new b();
        }

        public a(Application application, int i10) {
            this.f14243b = application;
        }

        @NotNull
        public static final a getInstance(@NotNull Application application) {
            return Companion.getInstance(application);
        }

        public final m1 a(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                m1 m1Var = (m1) cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.checkNotNull(m1Var);
                return m1Var;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.q1.d, androidx.lifecycle.q1.c
        @NotNull
        public <T extends m1> T create(@NotNull Class<T> modelClass, @NotNull s5.a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.f14243b != null) {
                return (T) create(modelClass);
            }
            Application application = (Application) extras.get(APPLICATION_KEY);
            if (application != null) {
                return (T) a(modelClass, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.create(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        @Override // androidx.lifecycle.q1.d, androidx.lifecycle.q1.c
        @NotNull
        public <T extends m1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.f14243b;
            if (application != null) {
                return (T) a(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    public q1(s5.e eVar) {
        this.f14241a = eVar;
    }

    @NotNull
    public static final q1 create(@NotNull t1 t1Var, @NotNull c cVar, @NotNull s5.a aVar) {
        return Companion.create(t1Var, cVar, aVar);
    }

    @NotNull
    public <T extends m1> T get(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) get(tb.a.getKotlinClass(modelClass));
    }

    @NotNull
    public final <T extends m1> T get(@NotNull String key, @NotNull kotlin.reflect.d modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.f14241a.getViewModel$lifecycle_viewmodel_release(modelClass, key);
    }

    public /* synthetic */ q1(s1 s1Var, c cVar, s5.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(s1Var, cVar, (i10 & 4) != 0 ? a.b.INSTANCE : aVar);
    }

    @NotNull
    public <T extends m1> T get(@NotNull String key, @NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.f14241a.getViewModel$lifecycle_viewmodel_release(tb.a.getKotlinClass(modelClass), key);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q1(@NotNull s1 store, @NotNull c factory, @NotNull s5.a defaultCreationExtras) {
        this(new s5.e(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q1(@NotNull t1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        s1 viewModelStore = owner.getViewModelStore();
        t5.g gVar = t5.g.INSTANCE;
        this(viewModelStore, gVar.getDefaultFactory$lifecycle_viewmodel_release(owner), gVar.getDefaultCreationExtras$lifecycle_viewmodel_release(owner));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q1(@NotNull t1 owner, @NotNull c factory) {
        this(owner.getViewModelStore(), factory, t5.g.INSTANCE.getDefaultCreationExtras$lifecycle_viewmodel_release(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
