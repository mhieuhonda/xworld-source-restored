package fe;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class v implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f24834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f24835b;

    public v(@NotNull InputStream input, @NotNull d1 timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f24834a = input;
        this.f24835b = timeout;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24834a.close();
    }

    @Override // okio.Source
    public long read(@NotNull d sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f24835b.throwIfReached();
            z0 z0VarWritableSegment$okio = sink.writableSegment$okio(1);
            int i10 = this.f24834a.read(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, (int) Math.min(j10, 8192 - z0VarWritableSegment$okio.limit));
            if (i10 != -1) {
                z0VarWritableSegment$okio.limit += i10;
                long j11 = i10;
                sink.setSize$okio(sink.size() + j11);
                return j11;
            }
            if (z0VarWritableSegment$okio.pos != z0VarWritableSegment$okio.limit) {
                return -1L;
            }
            sink.head = z0VarWritableSegment$okio.pop();
            a1.recycle(z0VarWritableSegment$okio);
            return -1L;
        } catch (AssertionError e10) {
            if (okio.internal.v.isAndroidGetsocknameError(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // okio.Source
    @NotNull
    public d1 timeout() {
        return this.f24835b;
    }

    @NotNull
    public String toString() {
        return "source(" + this.f24834a + ')';
    }
}
