package org.apache.http.impl.io;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class h extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.i f34885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34888d;

    public h(ef.i iVar, long j10) {
        this.f34885a = (ef.i) jf.a.notNull(iVar, "Session output buffer");
        this.f34886b = jf.a.notNegative(j10, "Content length");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34888d) {
            return;
        }
        this.f34888d = true;
        this.f34885a.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f34885a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f34888d) {
            throw new IOException("Attempted write to closed stream.");
        }
        long j10 = this.f34887c;
        long j11 = this.f34886b;
        if (j10 < j11) {
            long j12 = j11 - j10;
            if (i11 > j12) {
                i11 = (int) j12;
            }
            this.f34885a.write(bArr, i10, i11);
            this.f34887c += (long) i11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        if (this.f34888d) {
            throw new IOException("Attempted write to closed stream.");
        }
        if (this.f34887c < this.f34886b) {
            this.f34885a.write(i10);
            this.f34887c++;
        }
    }
}
