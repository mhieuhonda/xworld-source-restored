package sa;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {
    public static final int $stable = 0;

    @Override // sa.a
    @NotNull
    public CoroutineDispatcher getIo() {
        return Dispatchers.getIO();
    }
}
