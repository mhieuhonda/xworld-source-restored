package fe;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inflater f24829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24831d;

    public u(@NotNull f source, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f24828a = source;
        this.f24829b = inflater;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f24831d) {
            return;
        }
        this.f24829b.end();
        this.f24831d = true;
        this.f24828a.close();
    }

    public final void d() throws IOException {
        int i10 = this.f24830c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f24829b.getRemaining();
        this.f24830c -= remaining;
        this.f24828a.skip(remaining);
    }

    @Override // okio.Source
    public long read(@NotNull d sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long orInflate = readOrInflate(sink, j10);
            if (orInflate > 0) {
                return orInflate;
            }
            if (this.f24829b.finished() || this.f24829b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f24828a.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    public final long readOrInflate(@NotNull d sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f24831d) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            z0 z0VarWritableSegment$okio = sink.writableSegment$okio(1);
            int iMin = (int) Math.min(j10, 8192 - z0VarWritableSegment$okio.limit);
            refill();
            int iInflate = this.f24829b.inflate(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, iMin);
            d();
            if (iInflate > 0) {
                z0VarWritableSegment$okio.limit += iInflate;
                long j11 = iInflate;
                sink.setSize$okio(sink.size() + j11);
                return j11;
            }
            if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
                sink.head = z0VarWritableSegment$okio.pop();
                a1.recycle(z0VarWritableSegment$okio);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean refill() throws IOException {
        if (!this.f24829b.needsInput()) {
            return false;
        }
        if (this.f24828a.exhausted()) {
            return true;
        }
        z0 z0Var = this.f24828a.getBuffer().head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.limit;
        int i11 = z0Var.pos;
        int i12 = i10 - i11;
        this.f24830c = i12;
        this.f24829b.setInput(z0Var.data, i11, i12);
        return false;
    }

    @Override // okio.Source
    @NotNull
    public d1 timeout() {
        return this.f24828a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(@NotNull Source source, @NotNull Inflater inflater) {
        this(p0.buffer(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
