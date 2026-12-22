package fe;

import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f24779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cipher f24780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24782d;

    public g(@NotNull e sink, @NotNull Cipher cipher) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.f24779a = sink;
        this.f24780b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f24781c = blockSize;
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f24782d) {
            return;
        }
        this.f24782d = true;
        Throwable thD = d();
        try {
            this.f24779a.close();
        } catch (Throwable th2) {
            if (thD == null) {
                thD = th2;
            }
        }
        if (thD != null) {
            throw thD;
        }
    }

    public final Throwable d() {
        int outputSize = this.f24780b.getOutputSize(0);
        Throwable th2 = null;
        if (outputSize == 0) {
            return null;
        }
        if (outputSize > 8192) {
            try {
                e eVar = this.f24779a;
                byte[] bArrDoFinal = this.f24780b.doFinal();
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                eVar.write(bArrDoFinal);
                return null;
            } catch (Throwable th3) {
                return th3;
            }
        }
        d buffer = this.f24779a.getBuffer();
        z0 z0VarWritableSegment$okio = buffer.writableSegment$okio(outputSize);
        try {
            int iDoFinal = this.f24780b.doFinal(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit);
            z0VarWritableSegment$okio.limit += iDoFinal;
            buffer.setSize$okio(buffer.size() + ((long) iDoFinal));
        } catch (Throwable th4) {
            th2 = th4;
        }
        if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
            buffer.head = z0VarWritableSegment$okio.pop();
            a1.recycle(z0VarWritableSegment$okio);
        }
        return th2;
    }

    public final int e(d dVar, long j10) throws IOException, ShortBufferException {
        z0 z0Var = dVar.head;
        Intrinsics.checkNotNull(z0Var);
        int iMin = (int) Math.min(j10, z0Var.limit - z0Var.pos);
        d buffer = this.f24779a.getBuffer();
        int outputSize = this.f24780b.getOutputSize(iMin);
        int i10 = iMin;
        while (outputSize > 8192) {
            int i11 = this.f24781c;
            if (i10 <= i11) {
                e eVar = this.f24779a;
                byte[] bArrUpdate = this.f24780b.update(dVar.readByteArray(j10));
                Intrinsics.checkNotNullExpressionValue(bArrUpdate, "update(...)");
                eVar.write(bArrUpdate);
                return (int) j10;
            }
            i10 -= i11;
            outputSize = this.f24780b.getOutputSize(i10);
        }
        z0 z0VarWritableSegment$okio = buffer.writableSegment$okio(outputSize);
        int iUpdate = this.f24780b.update(z0Var.data, z0Var.pos, i10, z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit);
        z0VarWritableSegment$okio.limit += iUpdate;
        buffer.setSize$okio(buffer.size() + ((long) iUpdate));
        if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
            buffer.head = z0VarWritableSegment$okio.pop();
            a1.recycle(z0VarWritableSegment$okio);
        }
        this.f24779a.emitCompleteSegments();
        dVar.setSize$okio(dVar.size() - ((long) i10));
        int i12 = z0Var.pos + i10;
        z0Var.pos = i12;
        if (i12 == z0Var.limit) {
            dVar.head = z0Var.pop();
            a1.recycle(z0Var);
        }
        return i10;
    }

    @Override // fe.b1, java.io.Flushable
    public void flush() throws IOException {
        this.f24779a.flush();
    }

    @NotNull
    public final Cipher getCipher() {
        return this.f24780b;
    }

    @Override // fe.b1
    @NotNull
    public d1 timeout() {
        return this.f24779a.timeout();
    }

    @Override // fe.b1
    public void write(@NotNull d source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        a.checkOffsetAndCount(source.size(), 0L, j10);
        if (this.f24782d) {
            throw new IllegalStateException("closed");
        }
        long jE = j10;
        while (jE > 0) {
            jE -= (long) e(source, jE);
        }
    }
}
