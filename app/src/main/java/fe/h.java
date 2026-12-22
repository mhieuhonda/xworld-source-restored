package fe;

import java.io.IOException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cipher f24784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f24786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24788f;

    public h(@NotNull f source, @NotNull Cipher cipher) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.f24783a = source;
        this.f24784b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f24785c = blockSize;
        this.f24786d = new d();
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24788f = true;
        this.f24783a.close();
    }

    public final void d() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int outputSize = this.f24784b.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        z0 z0VarWritableSegment$okio = this.f24786d.writableSegment$okio(outputSize);
        int iDoFinal = this.f24784b.doFinal(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.pos);
        z0VarWritableSegment$okio.limit += iDoFinal;
        d dVar = this.f24786d;
        dVar.setSize$okio(dVar.size() + ((long) iDoFinal));
        if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
            this.f24786d.head = z0VarWritableSegment$okio.pop();
            a1.recycle(z0VarWritableSegment$okio);
        }
    }

    public final void e() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        while (this.f24786d.size() == 0 && !this.f24787e) {
            if (this.f24783a.exhausted()) {
                this.f24787e = true;
                d();
                return;
            }
            f();
        }
    }

    public final void f() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        z0 z0Var = this.f24783a.getBuffer().head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.limit - z0Var.pos;
        int outputSize = this.f24784b.getOutputSize(i10);
        int i11 = i10;
        while (outputSize > 8192) {
            int i12 = this.f24785c;
            if (i11 <= i12) {
                this.f24787e = true;
                d dVar = this.f24786d;
                byte[] bArrDoFinal = this.f24784b.doFinal(this.f24783a.readByteArray());
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                dVar.write(bArrDoFinal);
                return;
            }
            i11 -= i12;
            outputSize = this.f24784b.getOutputSize(i11);
        }
        z0 z0VarWritableSegment$okio = this.f24786d.writableSegment$okio(outputSize);
        int iUpdate = this.f24784b.update(z0Var.data, z0Var.pos, i11, z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.pos);
        this.f24783a.skip(i11);
        z0VarWritableSegment$okio.limit += iUpdate;
        d dVar2 = this.f24786d;
        dVar2.setSize$okio(dVar2.size() + ((long) iUpdate));
        if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
            this.f24786d.head = z0VarWritableSegment$okio.pop();
            a1.recycle(z0VarWritableSegment$okio);
        }
    }

    @NotNull
    public final Cipher getCipher() {
        return this.f24784b;
    }

    @Override // okio.Source
    public long read(@NotNull d sink, long j10) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f24788f) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        e();
        return this.f24786d.read(sink, j10);
    }

    @Override // okio.Source
    @NotNull
    public d1 timeout() {
        return this.f24783a.timeout();
    }
}
