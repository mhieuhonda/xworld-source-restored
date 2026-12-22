package com.reown.sign.client;

import com.reown.sign.client.Sign$Listeners;
import com.reown.sign.client.Sign$Model;
import com.reown.sign.client.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(SignInterface signInterface, a.C0323a c0323a, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: approveSession");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.b((a.C0323a) obj2);
                }
            };
        }
        signInterface.approveSession(c0323a, function1, function12);
    }

    public static Unit b(a.C0323a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void c(SignInterface signInterface, a.c cVar, String str, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: authenticate");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        signInterface.authenticate(cVar, str, function1, function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(SignInterface signInterface, a.g gVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.e((a.g) obj2);
                }
            };
        }
        signInterface.disconnect(gVar, function1, function12);
    }

    public static Unit e(a.g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(SignInterface signInterface, a.h hVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: emit");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.g((a.h) obj2);
                }
            };
        }
        signInterface.emit(hVar, function1, function12);
    }

    public static Unit g(a.h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h(SignInterface signInterface, a.i iVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extend");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.i((a.i) obj2);
                }
            };
        }
        signInterface.extend(iVar, function1, function12);
    }

    public static Unit i(a.i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(SignInterface signInterface, a.k kVar, Function0 function0, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initialize");
        }
        if ((i10 & 2) != 0) {
            function0 = new Function0() { // from class: com.reown.sign.client.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return m.k();
                }
            };
        }
        signInterface.initialize(kVar, function0, function1);
    }

    public static Unit k() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void l(SignInterface signInterface, a.l lVar, Sign$Listeners.SessionPing sessionPing, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ping");
        }
        if ((i10 & 2) != 0) {
            sessionPing = null;
        }
        signInterface.ping(lVar, sessionPing);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(SignInterface signInterface, a.m mVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rejectSession");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.n((a.m) obj2);
                }
            };
        }
        signInterface.rejectSession(mVar, function1, function12);
    }

    public static Unit n(a.m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o(SignInterface signInterface, a.o oVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.p((Sign$Model.p) obj2);
                }
            };
        }
        signInterface.request(oVar, function1, function12);
    }

    public static Unit p(Sign$Model.p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(SignInterface signInterface, a.p pVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: respond");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.r((a.p) obj2);
                }
            };
        }
        signInterface.respond(pVar, function1, function12);
    }

    public static Unit r(a.p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s(SignInterface signInterface, a.q qVar, Function1 function1, Function1 function12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: com.reown.sign.client.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.t((a.q) obj2);
                }
            };
        }
        signInterface.update(qVar, function1, function12);
    }

    public static Unit t(a.q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
