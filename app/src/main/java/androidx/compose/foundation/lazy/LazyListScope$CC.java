package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListScope$-CC, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class LazyListScope$CC {
    public static void a(v vVar, Object obj, Object obj2, ub.n nVar) {
        throw new IllegalStateException("The method is not implemented");
    }

    public static void c(v vVar, int i10, Function1 function1, Function1 function12, ub.o oVar) {
        throw new IllegalStateException("The method is not implemented");
    }

    public static /* synthetic */ void d(v vVar, int i10, Function1 function1, ub.o oVar) {
        vVar.items(i10, function1, new Function1<Integer, Object>() { // from class: androidx.compose.foundation.lazy.LazyListScope$items$2
            public final Object invoke(int i11) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }
        }, oVar);
    }

    public static /* synthetic */ void i(v vVar, Object obj, Object obj2, ub.n nVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        vVar.item(obj, obj2, nVar);
    }

    public static /* synthetic */ void j(v vVar, Object obj, ub.n nVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        vVar.item(obj, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(v vVar, int i10, Function1 function1, Function1 function12, ub.o oVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function12 = new Function1() { // from class: androidx.compose.foundation.lazy.LazyListScope$items$1
                public final Void invoke(int i12) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
        }
        vVar.items(i10, function1, function12, oVar);
    }

    public static /* synthetic */ void l(v vVar, int i10, Function1 function1, ub.o oVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        vVar.items(i10, function1, oVar);
    }

    public static /* synthetic */ void m(v vVar, Object obj, Object obj2, ub.n nVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        vVar.stickyHeader(obj, obj2, nVar);
    }
}
