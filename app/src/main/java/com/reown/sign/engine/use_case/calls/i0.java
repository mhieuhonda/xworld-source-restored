package com.reown.sign.engine.use_case.calls;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class i0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object a(RejectSessionUseCaseInterface rejectSessionUseCaseInterface, String str, String str2, Function0 function0, Function1 function1, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reject");
        }
        if ((i10 & 8) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.engine.use_case.calls.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return i0.b((Throwable) obj2);
                }
            };
        }
        return rejectSessionUseCaseInterface.reject(str, str2, function0, function1, eVar);
    }

    public static Unit b(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
