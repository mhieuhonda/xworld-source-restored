package com.reown.android.relay;

import com.reown.android.Core;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(RelayConnectionInterface relayConnectionInterface, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        }
        if ((i10 & 1) != 0) {
            function1 = new Function1() { // from class: com.reown.android.relay.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return i.b((Core.Model.Error) obj2);
                }
            };
        }
        relayConnectionInterface.connect(function1, function12);
    }

    public static Unit b(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(RelayConnectionInterface relayConnectionInterface, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
        }
        if ((i10 & 1) != 0) {
            function1 = new Function1() { // from class: com.reown.android.relay.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return i.d((Core.Model.Error) obj2);
                }
            };
        }
        relayConnectionInterface.disconnect(function1, function12);
    }

    public static Unit d(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
