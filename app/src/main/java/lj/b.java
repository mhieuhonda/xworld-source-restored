package lj;

import android.app.Service;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nj.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final yj.b b(Service service) {
        return createServiceScope(service);
    }

    @NotNull
    public static final yj.b createScope(@NotNull Service service, Object obj) {
        Intrinsics.checkNotNullParameter(service, "<this>");
        return mj.a.createScope$default(ij.b.getKoin(service), e.getScopeId(service), e.getScopeName(service), obj, null, 8, null);
    }

    public static /* synthetic */ yj.b createScope$default(Service service, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return createScope(service, obj);
    }

    @NotNull
    public static final yj.b createServiceScope(@NotNull Service service) {
        Intrinsics.checkNotNullParameter(service, "<this>");
        if (!(service instanceof org.koin.android.scope.a)) {
            throw new IllegalStateException("Service should implement AndroidScopeComponent");
        }
        mj.a koin = ij.b.getKoin(service);
        yj.b scopeOrNull = koin.getScopeOrNull(e.getScopeId(service));
        return scopeOrNull == null ? mj.a.createScope$default(koin, e.getScopeId(service), e.getScopeName(service), service, null, 8, null) : scopeOrNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void destroyServiceScope(@NotNull Service service) {
        Intrinsics.checkNotNullParameter(service, "<this>");
        if (!(service instanceof org.koin.android.scope.a)) {
            throw new IllegalStateException("Service should implement AndroidScopeComponent");
        }
        ((org.koin.android.scope.a) service).getScope().close();
    }

    public static final yj.b getScopeOrNull(@NotNull Service service) {
        Intrinsics.checkNotNullParameter(service, "<this>");
        return ij.b.getKoin(service).getScopeOrNull(e.getScopeId(service));
    }

    @NotNull
    public static final i serviceScope(@NotNull final Service service) {
        Intrinsics.checkNotNullParameter(service, "<this>");
        return j.lazy(new Function0() { // from class: lj.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.b(service);
            }
        });
    }
}
