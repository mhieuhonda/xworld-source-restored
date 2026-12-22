package com.reown.sign.engine.use_case.calls;

import com.reown.sign.engine.model.EngineDO;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ Object a(EmitEventUseCaseInterface emitEventUseCaseInterface, String str, EngineDO.b bVar, Long l10, Function0 function0, Function1 function1, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: emit");
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        return emitEventUseCaseInterface.emit(str, bVar, l10, function0, function1, eVar);
    }
}
