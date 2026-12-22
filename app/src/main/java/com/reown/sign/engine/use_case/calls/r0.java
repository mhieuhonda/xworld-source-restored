package com.reown.sign.engine.use_case.calls;

import com.reown.android.internal.common.model.Expiry;
import com.reown.sign.engine.model.EngineDO;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class r0 {
    public static /* synthetic */ Object a(SessionAuthenticateUseCaseInterface sessionAuthenticateUseCaseInterface, EngineDO.a aVar, List list, String str, Expiry expiry, String str2, Function1 function1, Function1 function12, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: authenticate");
        }
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        return sessionAuthenticateUseCaseInterface.authenticate(aVar, list, str, expiry, str2, function1, function12, eVar);
    }
}
