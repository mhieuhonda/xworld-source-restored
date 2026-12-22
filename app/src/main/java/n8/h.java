package n8;

import com.reown.android.Core;
import com.reown.android.pairing.handler.PairingControllerInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(PairingControllerInterface pairingControllerInterface, Core.Params.Delete delete, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteAndUnsubscribePairing");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: n8.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return h.b((Core.Model.Error) obj2);
                }
            };
        }
        pairingControllerInterface.deleteAndUnsubscribePairing(delete, function1);
    }

    public static Unit b(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(PairingControllerInterface pairingControllerInterface, Core.Params.RequestReceived requestReceived, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRequestReceived");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: n8.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return h.d((Core.Model.Error) obj2);
                }
            };
        }
        pairingControllerInterface.setRequestReceived(requestReceived, function1);
    }

    public static Unit d(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(PairingControllerInterface pairingControllerInterface, Core.Params.UpdateMetadata updateMetadata, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMetadata");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: n8.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return h.f((Core.Model.Error) obj2);
                }
            };
        }
        pairingControllerInterface.updateMetadata(updateMetadata, function1);
    }

    public static Unit f(Core.Model.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
