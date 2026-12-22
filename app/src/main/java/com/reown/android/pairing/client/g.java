package com.reown.android.pairing.client;

import com.reown.android.Core;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Core.Model.Pairing a(PairingInterface pairingInterface, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i10 & 1) != 0) {
            function1 = new Function1() { // from class: com.reown.android.pairing.client.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.c((Core.Model.Error) obj2);
                }
            };
        }
        return pairingInterface.create(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Core.Model.Pairing b(PairingInterface pairingInterface, Function1 function1, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i10 & 1) != 0) {
            function1 = new Function1() { // from class: com.reown.android.pairing.client.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.d((Core.Model.Error) obj2);
                }
            };
        }
        return pairingInterface.create(function1, str);
    }

    public static Unit c(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static Unit d(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(PairingInterface pairingInterface, Core.Params.Disconnect disconnect, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.android.pairing.client.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.h((Core.Model.Error) obj2);
                }
            };
        }
        pairingInterface.disconnect(disconnect, (Function1<? super Core.Model.Error, Unit>) function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(PairingInterface pairingInterface, String str, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.android.pairing.client.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.g((Core.Model.Error) obj2);
                }
            };
        }
        pairingInterface.disconnect(str, (Function1<? super Core.Model.Error, Unit>) function1);
    }

    public static Unit g(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static Unit h(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i(PairingInterface pairingInterface, Core.Params.Pair pair, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pair");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.android.pairing.client.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.j((Core.Params.Pair) obj2);
                }
            };
        }
        if ((i10 & 4) != 0) {
            function12 = new Function1() { // from class: com.reown.android.pairing.client.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return g.k((Core.Model.Error) obj2);
                }
            };
        }
        pairingInterface.pair(pair, function1, function12);
    }

    public static Unit j(Core.Params.Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static Unit k(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void l(PairingInterface pairingInterface, Core.Params.Ping ping, Core.Listeners.PairingPing pairingPing, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ping");
        }
        if ((i10 & 2) != 0) {
            pairingPing = null;
        }
        pairingInterface.ping(ping, pairingPing);
    }
}
