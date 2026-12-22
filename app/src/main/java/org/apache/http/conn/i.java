package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class i extends InputStream implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f34471b;
    protected InputStream wrappedStream;

    public i(InputStream inputStream, j jVar) {
        jf.a.notNull(inputStream, "Wrapped stream");
        this.wrappedStream = inputStream;
        this.f34470a = false;
        this.f34471b = jVar;
    }

    @Override // org.apache.http.conn.f
    public void abortConnection() throws IOException {
        this.f34470a = true;
        checkAbort();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (!isReadAllowed()) {
            return 0;
        }
        try {
            return this.wrappedStream.available();
        } catch (IOException e10) {
            checkAbort();
            throw e10;
        }
    }

    public void checkAbort() throws IOException {
        InputStream inputStream = this.wrappedStream;
        if (inputStream != null) {
            try {
                j jVar = this.f34471b;
                if (jVar != null ? jVar.streamAbort(inputStream) : true) {
                    inputStream.close();
                }
                this.wrappedStream = null;
            } catch (Throwable th2) {
                this.wrappedStream = null;
                throw th2;
            }
        }
    }

    public void checkClose() throws IOException {
        InputStream inputStream = this.wrappedStream;
        if (inputStream != null) {
            try {
                j jVar = this.f34471b;
                if (jVar != null ? jVar.streamClosed(inputStream) : true) {
                    inputStream.close();
                }
                this.wrappedStream = null;
            } catch (Throwable th2) {
                this.wrappedStream = null;
                throw th2;
            }
        }
    }

    public void checkEOF(int i10) throws IOException {
        InputStream inputStream = this.wrappedStream;
        if (inputStream == null || i10 >= 0) {
            return;
        }
        try {
            j jVar = this.f34471b;
            if (jVar != null ? jVar.eofDetected(inputStream) : true) {
                inputStream.close();
            }
            this.wrappedStream = null;
        } catch (Throwable th2) {
            this.wrappedStream = null;
            throw th2;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f34470a = true;
        checkClose();
    }

    public boolean isReadAllowed() throws IOException {
        if (this.f34470a) {
            throw new IOException("Attempted read on closed stream.");
        }
        return this.wrappedStream != null;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!isReadAllowed()) {
            return -1;
        }
        try {
            int i10 = this.wrappedStream.read();
            checkEOF(i10);
            return i10;
        } catch (IOException e10) {
            checkAbort();
            throw e10;
        }
    }

    @Override // org.apache.http.conn.f
    public void releaseConnection() throws IOException {
        close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!isReadAllowed()) {
            return -1;
        }
        try {
            int i12 = this.wrappedStream.read(bArr, i10, i11);
            checkEOF(i12);
            return i12;
        } catch (IOException e10) {
            checkAbort();
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
