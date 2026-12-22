package r8;

import com.reown.foundation.crypto.data.repository.ClientIdJwtRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String a(ClientIdJwtRepository clientIdJwtRepository, String str, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateJWT");
        }
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: r8.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return c.b((String) obj2);
                }
            };
        }
        return clientIdJwtRepository.generateJWT(str, function1);
    }

    public static Unit b(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
