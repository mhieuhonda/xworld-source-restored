package ja;

import fa.d;
import fa.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {
    @Override // fa.e
    @NotNull
    public String fromMessage(@NotNull d message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof d.b) {
            return ((d.b) message).getValue();
        }
        throw new IllegalArgumentException("This Message Adapter only supports text Messages");
    }

    @Override // fa.e
    @NotNull
    public d toMessage(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new d.b(data);
    }
}
