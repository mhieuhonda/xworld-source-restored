package org.msgpack.core.buffer;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f36426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f36427b;

    public j(OutputStream outputStream) {
        this(outputStream, 8192);
    }

    @Override // org.msgpack.core.buffer.i
    public void add(byte[] bArr, int i10, int i11) throws IOException {
        write(bArr, i10, i11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36426a.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f36426a.flush();
    }

    @Override // org.msgpack.core.buffer.i
    public g next(int i10) throws IOException {
        if (this.f36427b.size() < i10) {
            this.f36427b = g.allocate(i10);
        }
        return this.f36427b;
    }

    public OutputStream reset(OutputStream outputStream) throws IOException {
        OutputStream outputStream2 = this.f36426a;
        this.f36426a = outputStream;
        return outputStream2;
    }

    @Override // org.msgpack.core.buffer.i
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f36426a.write(bArr, i10, i11);
    }

    @Override // org.msgpack.core.buffer.i
    public void writeBuffer(int i10) throws IOException {
        write(this.f36427b.array(), this.f36427b.arrayOffset(), i10);
    }

    public j(OutputStream outputStream, int i10) {
        this.f36426a = (OutputStream) org.msgpack.core.i.checkNotNull(outputStream, "output is null");
        this.f36427b = g.allocate(i10);
    }
}
