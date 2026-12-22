package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope$-CC, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class LazyStaggeredGridScope$CC {
    public static /* synthetic */ void a(s sVar, Object obj, Object obj2, a0 a0Var, ub.n nVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        if ((i10 & 4) != 0) {
            a0Var = null;
        }
        sVar.item(obj, obj2, a0Var, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(s sVar, int i10, Function1 function1, Function1 function12, Function1 function13, ub.o oVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function12 = new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope$items$1
                public final Void invoke(int i12) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
        }
        if ((i11 & 8) != 0) {
            function13 = null;
        }
        sVar.items(i10, function1, function12, function13, oVar);
    }
}
