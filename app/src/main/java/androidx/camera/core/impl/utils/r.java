package androidx.camera.core.impl.utils;

import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import androidx.lifecycle.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class r extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1.a f2976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f2977d;

    public r(Object obj, @NotNull v1.a mapFunction) {
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        this.f2975b = obj;
        this.f2976c = mapFunction;
    }

    public static final void e(final r rVar, g0 g0Var) {
        final Function1 function1 = new Function1() { // from class: androidx.camera.core.impl.utils.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return r.f(this.f2973a, obj);
            }
        };
        super.addSource(g0Var, new l0() { // from class: androidx.camera.core.impl.utils.q
            @Override // androidx.lifecycle.l0
            public final void onChanged(Object obj) {
                r.g(function1, obj);
            }
        });
    }

    public static final Unit f(r rVar, Object obj) {
        rVar.setValue(rVar.f2976c.apply(obj));
        return Unit.INSTANCE;
    }

    public static final void g(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // androidx.lifecycle.i0
    public <S> void addSource(@NotNull g0 source, @NotNull l0 onChanged) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        throw new UnsupportedOperationException();
    }

    @Override // androidx.lifecycle.g0
    public Object getValue() {
        g0 g0Var = this.f2977d;
        return g0Var == null ? this.f2975b : this.f2976c.apply(g0Var.getValue());
    }

    public final void redirectTo(@NotNull final g0 liveDataSource) {
        Intrinsics.checkNotNullParameter(liveDataSource, "liveDataSource");
        g0 g0Var = this.f2977d;
        if (g0Var != null) {
            Intrinsics.checkNotNull(g0Var);
            super.removeSource(g0Var);
        }
        this.f2977d = liveDataSource;
        z.runOnMain(new Runnable() { // from class: androidx.camera.core.impl.utils.o
            @Override // java.lang.Runnable
            public final void run() {
                r.e(this.f2971a, liveDataSource);
            }
        });
    }
}
