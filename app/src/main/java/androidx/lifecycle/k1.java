package androidx.lifecycle;

import androidx.lifecycle.k1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k1 {

    public static final class a implements l0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f14212a;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f14212a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof l0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final kotlin.f getFunctionDelegate() {
            return this.f14212a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.l0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14212a.invoke(obj);
        }
    }

    public static final class b implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g0 f14213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ v1.a f14214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i0 f14215c;

        public b(v1.a aVar, i0 i0Var) {
            this.f14214b = aVar;
            this.f14215c = i0Var;
        }

        public static final Unit b(i0 i0Var, Object obj) {
            i0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final g0 getLiveData() {
            return this.f14213a;
        }

        @Override // androidx.lifecycle.l0
        public void onChanged(Object obj) {
            g0 g0Var = (g0) this.f14214b.apply(obj);
            g0 g0Var2 = this.f14213a;
            if (g0Var2 == g0Var) {
                return;
            }
            if (g0Var2 != null) {
                i0 i0Var = this.f14215c;
                Intrinsics.checkNotNull(g0Var2);
                i0Var.removeSource(g0Var2);
            }
            this.f14213a = g0Var;
            if (g0Var != null) {
                i0 i0Var2 = this.f14215c;
                Intrinsics.checkNotNull(g0Var);
                final i0 i0Var3 = this.f14215c;
                i0Var2.addSource(g0Var, new a(new Function1() { // from class: androidx.lifecycle.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return k1.b.b(i0Var3, obj2);
                    }
                }));
            }
        }

        public final void setLiveData(g0 g0Var) {
            this.f14213a = g0Var;
        }
    }

    @NotNull
    public static final <X> g0 distinctUntilChanged(@NotNull g0 g0Var) {
        final i0 i0Var;
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (g0Var.isInitialized()) {
            booleanRef.element = false;
            i0Var = new i0(g0Var.getValue());
        } else {
            i0Var = new i0();
        }
        i0Var.addSource(g0Var, new a(new Function1() { // from class: androidx.lifecycle.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k1.f(i0Var, booleanRef, obj);
            }
        }));
        return i0Var;
    }

    public static final Unit f(i0 i0Var, Ref.BooleanRef booleanRef, Object obj) {
        Object value = i0Var.getValue();
        if (booleanRef.element || ((value == null && obj != null) || (value != null && !Intrinsics.areEqual(value, obj)))) {
            booleanRef.element = false;
            i0Var.setValue(obj);
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(i0 i0Var, Function1 function1, Object obj) {
        i0Var.setValue(function1.invoke(obj));
        return Unit.INSTANCE;
    }

    public static final Unit h(i0 i0Var, v1.a aVar, Object obj) {
        i0Var.setValue(aVar.apply(obj));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.lifecycle.g0, java.lang.Object] */
    public static final Unit i(Function1 function1, Ref.ObjectRef objectRef, final i0 i0Var, Object obj) {
        ?? r02 = (g0) function1.invoke(obj);
        T t10 = objectRef.element;
        if (t10 != r02) {
            if (t10 != 0) {
                Intrinsics.checkNotNull(t10);
                i0Var.removeSource((g0) t10);
            }
            objectRef.element = r02;
            if (r02 != 0) {
                Intrinsics.checkNotNull(r02);
                i0Var.addSource(r02, new a(new Function1() { // from class: androidx.lifecycle.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return k1.j(i0Var, obj2);
                    }
                }));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit j(i0 i0Var, Object obj) {
        i0Var.setValue(obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <X, Y> g0 map(@NotNull g0 g0Var, @NotNull final Function1<X, Y> transform) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        final i0 i0Var = g0Var.isInitialized() ? new i0(transform.invoke(g0Var.getValue())) : new i0();
        i0Var.addSource(g0Var, new a(new Function1() { // from class: androidx.lifecycle.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k1.g(i0Var, transform, obj);
            }
        }));
        return i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <X, Y> g0 switchMap(@NotNull g0 g0Var, @NotNull final Function1<X, g0> transform) {
        g0 g0Var2;
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final i0 i0Var = (g0Var.isInitialized() && (g0Var2 = (g0) transform.invoke(g0Var.getValue())) != null && g0Var2.isInitialized()) ? new i0(g0Var2.getValue()) : new i0();
        i0Var.addSource(g0Var, new a(new Function1() { // from class: androidx.lifecycle.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k1.i(transform, objectRef, i0Var, obj);
            }
        }));
        return i0Var;
    }

    public static final /* synthetic */ g0 map(g0 g0Var, final v1.a mapFunction) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        final i0 i0Var = new i0();
        i0Var.addSource(g0Var, new a(new Function1() { // from class: androidx.lifecycle.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k1.h(i0Var, mapFunction, obj);
            }
        }));
        return i0Var;
    }

    public static final /* synthetic */ g0 switchMap(g0 g0Var, v1.a switchMapFunction) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(switchMapFunction, "switchMapFunction");
        i0 i0Var = new i0();
        i0Var.addSource(g0Var, new b(switchMapFunction, i0Var));
        return i0Var;
    }
}
