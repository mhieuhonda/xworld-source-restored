package com.reown.android.internal.common.modal.domain.usecase;

import java.util.List;
import kotlin.coroutines.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object a(GetWalletsUseCaseInterface getWalletsUseCaseInterface, String str, int i10, String str2, List list, List list2, e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            list = null;
        }
        if ((i11 & 16) != 0) {
            list2 = null;
        }
        return getWalletsUseCaseInterface.invoke(str, i10, str2, list, list2, eVar);
    }
}
