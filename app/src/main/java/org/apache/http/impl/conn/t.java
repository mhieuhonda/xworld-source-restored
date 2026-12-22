package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class t extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f34727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f34728b;

    public t(InputStream inputStream, f0 f0Var) {
        this.f34727a = inputStream;
        this.f34728b = f0Var;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f34727a.available();
        } catch (IOException e10) {
            this.f34728b.input("[available] I/O error : " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f34727a.close();
        } catch (IOException e10) {
            this.f34728b.input("[close] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        super.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i10 = this.f34727a.read();
            if (i10 == -1) {
                this.f34728b.input("end of stream");
                return i10;
            }
            this.f34728b.input(i10);
            return i10;
        } catch (IOException e10) {
            this.f34728b.input("[read] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        super.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return super.skip(j10);
        } catch (IOException e10) {
            this.f34728b.input("[skip] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i10 = this.f34727a.read(bArr);
            if (i10 == -1) {
                this.f34728b.input("end of stream");
                return i10;
            }
            if (i10 > 0) {
                this.f34728b.input(bArr, 0, i10);
            }
            return i10;
        } catch (IOException e10) {
            this.f34728b.input("[read] I/O error: " + e10.getMessage());
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            int i12 = this.f34727a.read(bArr, i10, i11);
            if (i12 == -1) {
                this.f34728b.input("end of stream");
                return i12;
            }
            if (i12 > 0) {
                this.f34728b.input(bArr, i10, i12);
            }
            return i12;
        } catch (IOException e10) {
            this.f34728b.input("[read] I/O error: " + e10.getMessage());
            throw e10;
        }
    }
}
