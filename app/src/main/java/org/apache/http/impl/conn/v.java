package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class v extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f34758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f34759b;

    public v(OutputStream outputStream, f0 f0Var) {
        this.f34758a = outputStream;
        this.f34759b = f0Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f34758a.close();
        } catch (IOException e10) {
            this.f34759b.output("[close] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f34758a.flush();
        } catch (IOException e10) {
            this.f34759b.output("[flush] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        try {
            this.f34759b.output(i10);
        } catch (IOException e10) {
            this.f34759b.output("[write] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f34759b.output(bArr);
            this.f34758a.write(bArr);
        } catch (IOException e10) {
            this.f34759b.output("[write] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.f34759b.output(bArr, i10, i11);
            this.f34758a.write(bArr, i10, i11);
        } catch (IOException e10) {
            this.f34759b.output("[write] I/O error: " + e10.getMessage());
            throw e10;
        }
    }
}
