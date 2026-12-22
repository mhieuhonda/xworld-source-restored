package androidx.datastore.core;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f13175a;

    public a0(@NotNull FileOutputStream fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.f13175a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f13175a.flush();
    }

    @NotNull
    public final FileOutputStream getFileOutputStream() {
        return this.f13175a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.f13175a.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] b10) throws IOException {
        Intrinsics.checkNotNullParameter(b10, "b");
        this.f13175a.write(b10);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] bytes, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f13175a.write(bytes, i10, i11);
    }
}
