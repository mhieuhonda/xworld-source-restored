package fe;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f24833b;

    public u0(@NotNull OutputStream out, @NotNull d1 timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f24832a = out;
        this.f24833b = timeout;
    }

    @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24832a.close();
    }

    @Override // fe.b1, java.io.Flushable
    public void flush() throws IOException {
        this.f24832a.flush();
    }

    @Override // fe.b1
    @NotNull
    public d1 timeout() {
        return this.f24833b;
    }

    @NotNull
    public String toString() {
        return "sink(" + this.f24832a + ')';
    }

    @Override // fe.b1
    public void write(@NotNull d source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        a.checkOffsetAndCount(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f24833b.throwIfReached();
            z0 z0Var = source.head;
            Intrinsics.checkNotNull(z0Var);
            int iMin = (int) Math.min(j10, z0Var.limit - z0Var.pos);
            this.f24832a.write(z0Var.data, z0Var.pos, iMin);
            z0Var.pos += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.setSize$okio(source.size() - j11);
            if (z0Var.pos == z0Var.limit) {
                source.head = z0Var.pop();
                a1.recycle(z0Var);
            }
        }
    }
}
