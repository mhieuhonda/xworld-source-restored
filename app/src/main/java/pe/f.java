package pe;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f37530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f37531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f37532c;

    public f(InputStream inputStream, e eVar) {
        this.f37530a = inputStream;
        this.f37531b = eVar;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        d();
        return this.f37532c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            InputStream inputStream = this.f37532c;
            if (inputStream != null) {
                inputStream.close();
            }
        } finally {
            this.f37530a.close();
        }
    }

    public final void d() {
        if (this.f37532c == null) {
            this.f37532c = this.f37531b.create(this.f37530a);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        d();
        return this.f37532c.read();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        d();
        return this.f37532c.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        d();
        return this.f37532c.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        d();
        return this.f37532c.read(bArr, i10, i11);
    }
}
