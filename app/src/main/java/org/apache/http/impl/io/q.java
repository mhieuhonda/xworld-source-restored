package org.apache.http.impl.io;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class q extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.i f34897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34898b = false;

    public q(ef.i iVar) {
        this.f34897a = (ef.i) jf.a.notNull(iVar, "Session output buffer");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34898b) {
            return;
        }
        this.f34898b = true;
        this.f34897a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f34897a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f34898b) {
            throw new IOException("Attempted write to closed stream.");
        }
        this.f34897a.write(bArr, i10, i11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        if (!this.f34898b) {
            this.f34897a.write(i10);
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
