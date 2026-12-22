package kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    static {
        Object objM4919constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4919constructorimpl = Result.m4919constructorimpl(kotlin.l.createFailure(th2));
        }
        if (Result.m4926isSuccessimpl(objM4919constructorimpl)) {
            objM4919constructorimpl = Boolean.TRUE;
        }
        Object objM4919constructorimpl2 = Result.m4919constructorimpl(objM4919constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m4925isFailureimpl(objM4919constructorimpl2)) {
            objM4919constructorimpl2 = bool;
        }
        ((Boolean) objM4919constructorimpl2).getClass();
    }

    @NotNull
    public static final <V> a createCache(@NotNull Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return new c(compute);
    }
}
