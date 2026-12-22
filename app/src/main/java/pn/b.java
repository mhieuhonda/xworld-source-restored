package pn;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ void i(c cVar, Object obj, int i10, Runnable runnable, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFragment");
        }
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        if ((i11 & 4) != 0) {
            runnable = null;
        }
        cVar.addFragment(obj, i10, runnable);
    }

    public static /* synthetic */ void j(c cVar, int i10, Runnable runnable, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFragment");
        }
        if ((i11 & 2) != 0) {
            runnable = null;
        }
        cVar.removeFragment(i10, runnable);
    }

    public static /* synthetic */ void k(c cVar, Object obj, Runnable runnable, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFragment");
        }
        if ((i10 & 2) != 0) {
            runnable = null;
        }
        cVar.removeFragment(obj, runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(c cVar, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFragmentListener");
        }
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        cVar.setFragmentListener(function1);
    }

    public static void d(c cVar, Function1 function1) {
    }

    public static void b(c cVar, int i10, Runnable runnable) {
    }

    public static void c(c cVar, Object obj, Runnable runnable) {
    }

    public static void a(c cVar, Object obj, int i10, Runnable runnable) {
    }
}
