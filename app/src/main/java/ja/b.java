package ja;

import fa.d;
import fa.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements e {
    @Override // fa.e
    @NotNull
    public byte[] fromMessage(@NotNull d message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof d.a) {
            return ((d.a) message).getValue();
        }
        throw new IllegalArgumentException("This Message Adapter only supports bytes Messages");
    }

    @Override // fa.e
    @NotNull
    public d toMessage(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new d.a(data);
    }
}
