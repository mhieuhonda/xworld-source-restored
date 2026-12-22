package com.reown.foundation.network;

import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t8.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class t {
    public static /* synthetic */ void a(RelayInterface relayInterface, q8.e eVar, q8.e eVar2, String str, String str2, long j10, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: approveSession");
        }
        relayInterface.approveSession(eVar, eVar2, str, str2, j10, (i10 & 32) != 0 ? null : l10, function1);
    }

    public static /* synthetic */ void b(RelayInterface relayInterface, List list, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: batchSubscribe");
        }
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        relayInterface.batchSubscribe(list, l10, function1);
    }

    public static /* synthetic */ void c(RelayInterface relayInterface, q8.e eVar, String str, long j10, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: proposeSession");
        }
        if ((i10 & 8) != 0) {
            l10 = null;
        }
        relayInterface.proposeSession(eVar, str, j10, l10, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(RelayInterface relayInterface, String str, String str2, a.c cVar, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: publish");
        }
        if ((i10 & 8) != 0) {
            l10 = null;
        }
        Long l11 = l10;
        if ((i10 & 16) != 0) {
            function1 = new Function1() { // from class: com.reown.foundation.network.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return t.e((Result) obj2);
                }
            };
        }
        relayInterface.publish(str, str2, cVar, l11, function1);
    }

    public static Unit e(Result result) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void f(RelayInterface relayInterface, String str, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
        }
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        relayInterface.subscribe(str, l10, function1);
    }

    public static /* synthetic */ void g(RelayInterface relayInterface, String str, String str2, Long l10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribe");
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        relayInterface.unsubscribe(str, str2, l10, function1);
    }
}
