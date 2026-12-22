package com.reown.sign.engine.use_case.calls;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class z {
    public static /* synthetic */ Object a(PingUseCaseInterface pingUseCaseInterface, String str, Function1 function1, Function1 function12, long j10, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ping-zkXUZaI");
        }
        if ((i10 & 8) != 0) {
            j10 = a0.f21398a;
        }
        return pingUseCaseInterface.mo4354pingzkXUZaI(str, function1, function12, j10, eVar);
    }
}
