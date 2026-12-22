package io.adjoe.core.net;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class td {
    public final fe a(Context context) {
        fe feVar;
        Intrinsics.checkNotNullParameter(context, "context");
        fe feVar2 = fe.f26097d;
        if (feVar2 != null) {
            return feVar2;
        }
        synchronized (this) {
            feVar = fe.f26097d;
            if (feVar == null) {
                feVar = new fe(context);
                fe.f26097d = feVar;
            }
        }
        return feVar;
    }
}
