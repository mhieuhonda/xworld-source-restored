package com.reown.sign.engine.use_case.calls;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object a(ApproveSessionUseCaseInterface approveSessionUseCaseInterface, String str, Map map, Map map2, Map map3, Function0 function0, Function1 function1, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: approve");
        }
        if ((i10 & 4) != 0) {
            map2 = null;
        }
        if ((i10 & 8) != 0) {
            map3 = null;
        }
        if ((i10 & 16) != 0) {
            function0 = new Function0() { // from class: com.reown.sign.engine.use_case.calls.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i.b();
                }
            };
        }
        if ((i10 & 32) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.engine.use_case.calls.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return i.c((Throwable) obj2);
                }
            };
        }
        return approveSessionUseCaseInterface.approve(str, map, map2, map3, function0, function1, eVar);
    }

    public static Unit b() {
        return Unit.INSTANCE;
    }

    public static Unit c(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
