package ko;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f30237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OutputStream f30238b;

    public c(Object obj, OutputStream outputStream) {
        this.f30237a = obj;
        this.f30238b = outputStream;
    }

    public static c open(File file, boolean z10) throws FileNotFoundException {
        return new c(file.getAbsolutePath(), new FileOutputStream(file, z10));
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f30238b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f30238b.flush();
    }

    public Object getExpand() {
        return this.f30237a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.f30238b.write(i10);
    }

    public static c open(Context context, Uri uri, boolean z10) throws FileNotFoundException {
        return new c(uri, context.getContentResolver().openOutputStream(uri, z10 ? "wa" : "w"));
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] bArr) throws IOException {
        this.f30238b.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] bArr, int i10, int i11) throws IOException {
        this.f30238b.write(bArr, i10, i11);
    }
}
