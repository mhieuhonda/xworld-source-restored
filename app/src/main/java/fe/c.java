package fe;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b1 {
    @Override // fe.b1
    @NotNull
    public d1 timeout() {
        return d1.NONE;
    }

    @Override // fe.b1
    public void write(@NotNull d source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j10);
    }

    @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // fe.b1, java.io.Flushable
    public void flush() {
    }
}
